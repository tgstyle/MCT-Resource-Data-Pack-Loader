package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

final class AstralMapEffect implements AdapterTarget {
    private static final String REGISTRY = "hellfirepvp.astralsorcery.common.constellation.starmap.ConstellationMapEffectRegistry";
    private static final String EFFECT = REGISTRY + "$MapEffect";
    private static final String ENCHANTMENT = REGISTRY + "$EnchantmentMapEffect";
    private static final String POTION = REGISTRY + "$PotionMapEffect";
    private static final String CONSTELLATIONS = "hellfirepvp.astralsorcery.common.constellation.ConstellationRegistry";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("constellation", "enchantments", "potions"));
    private static final List<String> ENCHANTMENT_KEYS = Collections.unmodifiableList(Arrays.asList("enchantment", "min", "max", "ignoreCompatibility"));
    private static final List<String> POTION_KEYS = Collections.unmodifiableList(Arrays.asList("potion", "min", "max"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Map<Object, Object> effects() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(REGISTRY), "effectRegistry")); }

    private static Collection<Object> part(Object effect, String member) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(EFFECT), member).get(effect)); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<Object, Object> held : effects().entrySet()) { fresh.add(new AdapterEntry(held.getKey(), held.getValue())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(AdapterReflect.call(((AdapterEntry) entry).key, "getUnlocalizedName")); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        Object effect = ((AdapterEntry) entry).values[0];
        List<Object> ids = new ArrayList<>();
        for (Object each : part(effect, "enchantmentEffects")) { ids.add(String.valueOf(((Enchantment) AdapterReflect.access(AdapterReflect.type(ENCHANTMENT), "ench").get(each)).getRegistryName())); }
        for (Object each : part(effect, "potionEffects")) { ids.add(String.valueOf(((Potion) AdapterReflect.access(AdapterReflect.type(POTION), "potion").get(each)).getRegistryName())); }
        return ids;
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        Map<Object, Object> map = effects();
        if (map.get(held.key) != held.values[0]) { return -1; }
        map.remove(held.key);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        effects().put(held.key, held.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String name = Json.text(entry.get("constellation"));
        Object constellation = name == null ? null : AdapterReflect.invoke(null, AdapterReflect.type(CONSTELLATIONS), "getConstellationByName", name.trim());
        if (constellation == null) { AdapterJson.fail(where, "constellation " + name + " is unknown, use its unlocalized name such as astralsorcery.constellation.discidia"); return; }
        List<Object> enchantments = new ArrayList<>();
        for (JsonElement each : array(entry, "enchantments")) {
            Object made = each.isJsonObject() ? enchantment(each.getAsJsonObject(), where) : AdapterJson.fail(where, "an enchantments entry must be an object");
            if (made == null) { return; }
            enchantments.add(made);
        }
        List<Object> potions = new ArrayList<>();
        for (JsonElement each : array(entry, "potions")) {
            Object made = each.isJsonObject() ? potion(each.getAsJsonObject(), where) : AdapterJson.fail(where, "a potions entry must be an object");
            if (made == null) { return; }
            potions.add(made);
        }
        AdapterReflect.invoke(null, AdapterReflect.type(REGISTRY), "registerMapEffect", constellation, enchantments, potions);
    }

    private static JsonArray array(JsonObject entry, String member) { return entry.has(member) && entry.get(member).isJsonArray() ? entry.getAsJsonArray(member) : new JsonArray(); }

    private static Object enchantment(JsonObject json, String where) throws ReflectiveOperationException {
        Json.unknownKeys(json, where, ENCHANTMENT_KEYS);
        String id = Json.text(json.get("enchantment"));
        Enchantment enchantment = id == null ? null : ForgeRegistries.ENCHANTMENTS.getValue(new ResourceLocation(id.trim()));
        if (enchantment == null) { return AdapterJson.fail(where, "enchantment " + id + " is unknown"); }
        Integer min = AdapterJson.whole(json, "min", where, 0, 255);
        Integer max = AdapterJson.whole(json, "max", where, 0, 255);
        if (min == null || max == null) { return null; }
        Object made = AdapterReflect.create(AdapterReflect.type(ENCHANTMENT), enchantment, min, max);
        if (Json.flag(json, "ignoreCompatibility")) { AdapterReflect.call(made, "setIgnoreCompatibility"); }
        return made;
    }

    private static Object potion(JsonObject json, String where) throws ReflectiveOperationException {
        Json.unknownKeys(json, where, POTION_KEYS);
        String id = Json.text(json.get("potion"));
        Potion potion = id == null ? null : ForgeRegistries.POTIONS.getValue(new ResourceLocation(id.trim()));
        if (potion == null) { return AdapterJson.fail(where, "potion " + id + " is unknown"); }
        Integer min = AdapterJson.whole(json, "min", where, 0, 255);
        Integer max = AdapterJson.whole(json, "max", where, 0, 255);
        if (min == null || max == null) { return null; }
        return AdapterReflect.create(AdapterReflect.type(POTION), potion, min, max);
    }
}
