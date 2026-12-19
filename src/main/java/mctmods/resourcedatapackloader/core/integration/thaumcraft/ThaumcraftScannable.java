package mctmods.resourcedatapackloader.core.integration.thaumcraft;

import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.TableLists;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;

final class ThaumcraftScannable implements AdapterTarget {
    private static final String MANAGER = "thaumcraft.api.research.ScanningManager";
    private static final String ITEM = "thaumcraft.api.research.ScanItem";
    private static final String BLOCK = "thaumcraft.api.research.ScanBlock";
    private static final String ENTITY = "thaumcraft.api.research.ScanEntity";
    private static final String MATERIAL = "thaumcraft.api.research.ScanMaterial";
    private static final String ENCHANTMENT = "thaumcraft.common.lib.research.ScanEnchantment";
    private static final String POTION = "thaumcraft.common.lib.research.ScanPotion";
    private static final String TAGS_NBT = "thaumcraft.api.ThaumcraftApi$EntityTagsNBT";
    private static final List<String> TARGETS = Collections.unmodifiableList(Arrays.asList("item", "block", "entity", "material", "enchantment", "potion"));
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("research", "item", "block", "entity", "material", "enchantment", "potion", "inherited", "nbt"));
    private final AdapterIssued issued = new AdapterIssued();

    private static List<Object> things() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(MANAGER), "things")); }

    private static Object thing(Object entry) { return ((AdapterEntry) entry).values[0]; }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object each : things()) { fresh.add(new AdapterEntry(each, each)); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        Object thing = thing(entry);
        if (AdapterReflect.type(ENTITY).isInstance(thing)) { return entityIds(AdapterReflect.access(AdapterReflect.type(ENTITY), "entityClass").get(thing)); }
        if (!AdapterReflect.type(ITEM).isInstance(thing)) { return Collections.emptyList(); }
        return Collections.singletonList(AdapterReflect.access(AdapterReflect.type(ITEM), "stack").get(thing));
    }

    private static List<Object> entityIds(Object type) {
        List<Object> found = new ArrayList<>();
        for (EntityEntry each : ForgeRegistries.ENTITIES) {
            if (each.getEntityClass() == type && each.getRegistryName() != null) { found.add(each.getRegistryName().toString()); }
        }
        return found;
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException { return TableLists.remove(things(), thing(entry)); }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { TableLists.restore(things(), thing(entry), index); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String kind = null;
        int given = 0;
        for (String each : TARGETS) {
            if (!entry.has(each)) { continue; }
            kind = each;
            given++;
        }
        if (given != 1) { AdapterJson.fail(where, "give exactly one of item, block, entity, material, enchantment or potion"); return; }
        if (!"entity".equals(kind) && (entry.has("inherited") || entry.has("nbt"))) { AdapterJson.fail(where, "inherited and nbt belong to an entity entry"); return; }
        String research = entry.has("research") ? Json.text(entry.get("research")) : "";
        if (research == null) { AdapterJson.fail(where, "research must be a research key"); return; }
        research = research.trim();
        boolean needs = "entity".equals(kind) || "material".equals(kind);
        boolean forbids = "enchantment".equals(kind) || "potion".equals(kind);
        if (needs && research.isEmpty()) { AdapterJson.fail(where, kind + " needs a research key"); return; }
        if (forbids && !research.isEmpty()) { AdapterJson.fail(where, kind + " takes no research key, its research is made from its name"); return; }
        Object made = made(kind, entry, research, where);
        if (made != null) { things().add(made); }
    }

    @Nullable private static Object made(String kind, JsonObject entry, String research, String where) throws ReflectiveOperationException {
        switch (kind) {
            case "item": return item(entry, research, where);
            case "block": return block(entry, research, where);
            case "entity": return entity(entry, research, where);
            case "material": return material(entry, research, where);
            case "enchantment": return named(ENCHANTMENT, Enchantment.class, registered(ForgeRegistries.ENCHANTMENTS, entry, kind, where));
            default: return named(POTION, Potion.class, registered(ForgeRegistries.POTIONS, entry, kind, where));
        }
    }

    @Nullable private static <T extends IForgeRegistryEntry<T>> T registered(IForgeRegistry<T> registry, JsonObject entry, String member, String where) {
        String text = Json.text(entry.get(member));
        ResourceLocation name = text == null ? null : new ResourceLocation(text.trim());
        if (name == null || !registry.containsKey(name)) { return AdapterJson.fail(where, member + " must be a registered id"); }
        return registry.getValue(name);
    }

    @Nullable private static Object named(String type, Class<?> param, @Nullable Object value) throws ReflectiveOperationException {
        return value == null ? null : AdapterReflect.createExact(AdapterReflect.type(type), new Class<?>[] {param}, value);
    }

    @Nullable private static Object entity(JsonObject entry, String research, String where) throws ReflectiveOperationException {
        EntityEntry found = registered(ForgeRegistries.ENTITIES, entry, "entity", where);
        Object nbts = nbts(entry, where);
        if (found == null || nbts == null) { return null; }
        Class<?>[] params = {String.class, Class.class, boolean.class, nbts.getClass()};
        return AdapterReflect.createExact(AdapterReflect.type(ENTITY), params, research, found.getEntityClass(), Json.flag(entry, "inherited"), nbts);
    }

    @Nullable private static Object nbts(JsonObject entry, String where) throws ReflectiveOperationException {
        Class<?> type = AdapterReflect.type(TAGS_NBT);
        if (!entry.has("nbt")) { return Array.newInstance(type, 0); }
        if (!entry.get("nbt").isJsonObject()) { return AdapterJson.fail(where, "nbt must be an object of entity tag names and values"); }
        JsonObject tags = entry.getAsJsonObject("nbt");
        Object made = Array.newInstance(type, tags.size());
        int slot = 0;
        for (Map.Entry<String, JsonElement> each : tags.entrySet()) {
            Object value = tagValue(each.getValue());
            if (value == null) { return AdapterJson.fail(where, "nbt " + each.getKey() + " must be text, true or false, or a whole number"); }
            Array.set(made, slot++, AdapterReflect.create(type, each.getKey(), value));
        }
        return made;
    }

    @Nullable private static Object tagValue(JsonElement value) {
        if (Json.isString(value)) { return value.getAsString(); }
        if (Json.isBoolean(value)) { return (byte) (value.getAsBoolean() ? 1 : 0); }
        return Json.whole(value, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    @Nullable private static Object material(JsonObject entry, String research, String where) throws ReflectiveOperationException {
        String text = Json.text(entry.get("material"));
        Material found = text == null ? null : ContentTypes.material(text.trim(), where);
        if (found == null || found == Material.ROCK && !"rock".equalsIgnoreCase(text.trim())) { return AdapterJson.fail(where, "material must be a known material name"); }
        Object mats = Array.newInstance(Material.class, 1);
        Array.set(mats, 0, found);
        return AdapterReflect.createExact(AdapterReflect.type(MATERIAL), new Class<?>[] {String.class, Material[].class}, research, mats);
    }

    private static Object item(JsonObject entry, String research, String where) throws ReflectiveOperationException {
        ItemStack stack = AdapterJson.item(entry, "item", where);
        if (stack == null) { return null; }
        return AdapterReflect.createExact(AdapterReflect.type(ITEM), new Class<?>[] {String.class, ItemStack.class}, research, stack);
    }

    private static Object block(JsonObject entry, String research, String where) throws ReflectiveOperationException {
        Block found = registered(ForgeRegistries.BLOCKS, entry, "block", where);
        if (found == null) { return null; }
        if (research.isEmpty()) { return AdapterReflect.createExact(AdapterReflect.type(BLOCK), new Class<?>[] {Block.class}, found); }
        Object blocks = Array.newInstance(Block.class, 1);
        Array.set(blocks, 0, found);
        return AdapterReflect.createExact(AdapterReflect.type(BLOCK), new Class<?>[] {String.class, Block[].class}, research, blocks);
    }
}
