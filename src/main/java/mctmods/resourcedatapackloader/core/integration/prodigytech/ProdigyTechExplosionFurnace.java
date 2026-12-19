package mctmods.resourcedatapackloader.core.integration.prodigytech;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.item.ItemStack;

final class ProdigyTechExplosionFurnace extends ProdigyTechListTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "reagent", "output", "power", "craft_per_reagent"));

    @Override protected List<Object> live() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(ProdigyTechItemMap.PACKAGE + "ExplosionFurnaceManager"), "RECIPES"))); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>(ReflectionUtil.<List<Object>>cast(Objects.requireNonNull(AdapterReflect.call(entry, "getInputs"))));
        if (Boolean.TRUE.equals(AdapterReflect.call(entry, "needReagent"))) { found.addAll(ReflectionUtil.<List<Object>>cast(Objects.requireNonNull(AdapterReflect.call(entry, "getReagents")))); }
        return found;
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        List<ItemStack> inputs = ProdigyTechIngredients.stacks(entry, "input", where);
        List<ItemStack> reagents = entry.has("reagent") ? ProdigyTechIngredients.stacks(entry, "reagent", where) : Collections.emptyList();
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer power = AdapterJson.whole(entry, "power", where, 1, Integer.MAX_VALUE);
        Integer craft = AdapterJson.wholeOr(entry, "craft_per_reagent", where, 1, Integer.MAX_VALUE, 1);
        if (inputs == null || reagents == null || output == null || power == null || craft == null) { return; }
        Class<?> type = AdapterReflect.type(ProdigyTechItemMap.PACKAGE + "ExplosionFurnaceManager$ExplosionFurnaceRecipe");
        List<Object> list = live();
        for (ItemStack input : inputs) {
            if (reagents.isEmpty()) { list.add(AdapterReflect.create(type, input, output.copy(), power)); }
            for (ItemStack reagent : reagents) { list.add(AdapterReflect.create(type, input, output.copy(), power, reagent, craft)); }
        }
    }
}
