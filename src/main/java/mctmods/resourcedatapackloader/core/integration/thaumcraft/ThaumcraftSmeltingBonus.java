package mctmods.resourcedatapackloader.core.integration.thaumcraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.TableLists;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;

final class ThaumcraftSmeltingBonus implements AdapterTarget {
    private static final String BONUS = "thaumcraft.api.ThaumcraftApi$SmeltBonus";
    private static final float CHANCE = 0.33F;
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "chance"));
    private final AdapterIssued issued = new AdapterIssued();

    private static List<Object> bonuses() throws ReflectiveOperationException { return ThaumcraftAspects.internal("smeltingBonus"); }

    private static Object member(Object bonus, String name) throws ReflectiveOperationException { return AdapterReflect.access(AdapterReflect.type(BONUS), name).get(bonus); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object each : bonuses()) { fresh.add(new AdapterEntry(each, each)); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(member(((AdapterEntry) entry).key, "in")); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(member(((AdapterEntry) entry).key, "out")); }

    @Override public int remove(Object entry) throws ReflectiveOperationException { return TableLists.remove(bonuses(), ((AdapterEntry) entry).key); }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { TableLists.restore(bonuses(), ((AdapterEntry) entry).key, index); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Object in = input(entry, where);
        ItemStack out = AdapterJson.item(entry, "output", where);
        Float chance = chance(entry.get("chance"), where);
        if (in == null || out == null || chance == null) { return; }
        bonuses().add(AdapterReflect.createExact(AdapterReflect.type(BONUS), new Class<?>[] {Object.class, ItemStack.class, float.class}, in, out, chance));
    }

    @Nullable private static Object input(JsonObject entry, String where) {
        String text = Json.text(entry.get("input"));
        if (text == null) { return AdapterJson.fail(where, "input must be an item or an ore name"); }
        String trimmed = text.trim();
        if (trimmed.contains("|")) { return AdapterJson.fail(where, "input takes one item or one ore name, not a list"); }
        if (!trimmed.startsWith("#")) { return AdapterJson.itemText(trimmed, where); }
        String ore = trimmed.substring(1);
        return OreDictionary.getOres(ore, false).isEmpty() ? AdapterJson.fail(where, "ore name " + ore + " has no items") : ore;
    }

    @Nullable private static Float chance(@Nullable JsonElement value, String where) {
        if (value == null) { return CHANCE; }
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) { return AdapterJson.fail(where, "chance must be a number"); }
        float number = value.getAsFloat();
        return number < 0.0F ? CHANCE : number;
    }
}
