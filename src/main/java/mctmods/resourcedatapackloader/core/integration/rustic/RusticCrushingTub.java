package mctmods.resourcedatapackloader.core.integration.rustic;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.fluids.FluidStack;

final class RusticCrushingTub extends RusticListTarget {
    private static final String RECIPE = "rustic.common.crafting.CrushingTubRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "fluid", "amount", "byproduct"));

    RusticCrushingTub() { super("crushingTubRecipes"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(entry, "getInput"); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.pair(entry, "getResult", "getByproduct"); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String text = Json.text(entry.get("input"));
        Ingredient input = text == null ? AdapterJson.fail(where, "input must be an item or an ore name") : AdapterIngredients.ingredient(text, where);
        FluidStack output = RusticJson.fluid(entry, where, null, null);
        ItemStack byproduct = entry.has("byproduct") ? AdapterJson.item(entry, "byproduct", where) : ItemStack.EMPTY;
        if (input == null || output == null || byproduct == null) { return; }
        Class<?> type = AdapterReflect.type(RECIPE);
        for (ItemStack stack : input.getMatchingStacks()) { append(AdapterReflect.create(type, output.copy(), stack.copy(), byproduct.copy())); }
    }
}
