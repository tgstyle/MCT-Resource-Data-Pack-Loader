package mctmods.resourcedatapackloader.core.integration.appliedenergistics2;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;

final class Ae2Grinder extends Ae2Machine {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output", "turns", "optional", "optional_chance", "second_optional", "second_chance"));
    private static final AdapterEntry ABSENT = new AdapterEntry(ItemStack.EMPTY, 0.0F);

    Ae2Grinder() { super("grinder", "appeng.api.features.IGrinderRegistry"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(AdapterReflect.call(entry, "getInput")); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>();
        found.add(AdapterReflect.call(entry, "getOutput"));
        for (String getter : Arrays.asList("getOptionalOutput", "getSecondOptionalOutput")) {
            ItemStack extra = unwrap(AdapterReflect.call(entry, getter));
            if (extra != null) { found.add(extra); }
        }
        return found;
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack input = AdapterJson.item(entry, "input", where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer turns = AdapterJson.wholeOr(entry, "turns", where, 1, 1000000, 8);
        AdapterEntry first = bonus(entry, where, "optional", "optional_chance");
        AdapterEntry second = bonus(entry, where, "second_optional", "second_chance");
        if (input == null || output == null || turns == null || first == null || second == null) { return; }
        Object registry = registry();
        Object builder = AdapterReflect.call(registry, "builder");
        AdapterReflect.call(builder, "withInput", input);
        AdapterReflect.call(builder, "withOutput", output);
        AdapterReflect.call(builder, "withTurns", turns);
        if (first != ABSENT) { AdapterReflect.call(builder, "withFirstOptional", first.key, first.values[0]); }
        if (second != ABSENT) { AdapterReflect.call(builder, "withSecondOptional", second.key, second.values[0]); }
        if (!Boolean.TRUE.equals(AdapterReflect.call(registry, "addRecipe", AdapterReflect.call(builder, "build")))) { AdapterJson.fail(where, "the grinder already has a recipe for " + input.getItem().getRegistryName() + ":" + input.getMetadata()); }
    }

    private static AdapterEntry bonus(JsonObject entry, String where, String itemKey, String chanceKey) {
        if (!entry.has(itemKey) && !entry.has(chanceKey)) { return ABSENT; }
        if (!entry.has(itemKey) || !entry.has(chanceKey)) { return AdapterJson.fail(where, itemKey + " and " + chanceKey + " go together"); }
        ItemStack stack = AdapterJson.item(entry, itemKey, where);
        Float chance = Json.within(where, chanceKey, entry.get(chanceKey), false, 0.0F, 1.0F);
        return stack == null || chance == null ? null : new AdapterEntry(stack, chance);
    }
}
