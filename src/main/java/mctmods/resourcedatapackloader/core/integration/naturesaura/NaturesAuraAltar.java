package mctmods.resourcedatapackloader.core.integration.naturesaura;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;

final class NaturesAuraAltar extends NaturesAuraMapTarget {
    NaturesAuraAltar() { super("altar", "ALTAR_RECIPES", "de.ellpeck.naturesaura.api.recipes.AltarRecipe", "name", "input", "output", "catalyst", "aura", "time"); }

    @Override List<Object> inputsOf(Object recipe) throws ReflectiveOperationException { return inputWithCatalyst(recipe, "catalyst"); }

    @Override List<Object> outputsOf(Object recipe) throws ReflectiveOperationException { return Collections.singletonList(member(recipe, "output")); }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation id, String where) throws ReflectiveOperationException {
        String input = Json.text(entry.get("input"));
        String catalyst = Json.text(entry.get("catalyst"));
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer aura = AdapterJson.whole(entry, "aura", where, 1, Integer.MAX_VALUE);
        Integer time = AdapterJson.whole(entry, "time", where, 1, Integer.MAX_VALUE);
        if (input == null) { return AdapterJson.fail(where, "input must be text"); }
        Ingredient in = AdapterIngredients.ingredient(input, where);
        Ingredient with = catalyst == null ? Ingredient.EMPTY : AdapterIngredients.ingredient(catalyst, where);
        if (in == null || with == null || output == null || aura == null || time == null) { return null; }
        return AdapterReflect.create(recipeType(), id, in, output, with, aura, time);
    }
}
