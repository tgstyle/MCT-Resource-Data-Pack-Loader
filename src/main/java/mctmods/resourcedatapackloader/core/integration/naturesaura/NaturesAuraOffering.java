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

final class NaturesAuraOffering extends NaturesAuraMapTarget {
    NaturesAuraOffering() { super("offering", "OFFERING_RECIPES", "de.ellpeck.naturesaura.api.recipes.OfferingRecipe", "name", "input", "catalyst", "output"); }

    @Override List<Object> inputsOf(Object recipe) throws ReflectiveOperationException { return inputWithCatalyst(recipe, "startItem"); }

    @Override List<Object> outputsOf(Object recipe) throws ReflectiveOperationException { return Collections.singletonList(member(recipe, "output")); }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation id, String where) throws ReflectiveOperationException {
        String input = Json.text(entry.get("input"));
        String catalyst = Json.text(entry.get("catalyst"));
        ItemStack output = AdapterJson.item(entry, "output", where);
        if (input == null || catalyst == null) { return AdapterJson.fail(where, "input and catalyst must be text"); }
        Ingredient in = AdapterIngredients.ingredient(input, where);
        Ingredient with = AdapterIngredients.ingredient(catalyst, where);
        if (in == null || with == null || output == null) { return null; }
        return AdapterReflect.create(recipeType(), id, in, with, output);
    }
}
