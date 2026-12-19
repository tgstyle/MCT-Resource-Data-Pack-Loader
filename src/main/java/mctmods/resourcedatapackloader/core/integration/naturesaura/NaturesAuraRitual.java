package mctmods.resourcedatapackloader.core.integration.naturesaura;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;

final class NaturesAuraRitual extends NaturesAuraMapTarget {
    private static final int MAX_INPUTS = 8;

    NaturesAuraRitual() { super("ritual", "TREE_RITUAL_RECIPES", "de.ellpeck.naturesaura.api.recipes.TreeRitualRecipe", "name", "sapling", "output", "time", "input"); }

    @Override List<Object> inputsOf(Object recipe) throws ReflectiveOperationException {
        List<Object> found = new ArrayList<>(Arrays.asList((Object[]) member(recipe, "ingredients")));
        found.addAll(tokens("sapling", member(recipe, "saplingType")));
        return found;
    }

    @Override List<Object> outputsOf(Object recipe) throws ReflectiveOperationException { return Collections.singletonList(member(recipe, "result")); }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation id, String where) throws ReflectiveOperationException {
        String sapling = Json.text(entry.get("sapling"));
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer time = AdapterJson.whole(entry, "time", where, 1, Integer.MAX_VALUE);
        if (sapling == null) { return AdapterJson.fail(where, "sapling must be text"); }
        Ingredient base = AdapterIngredients.ingredient(sapling, where);
        Ingredient[] around = ingredients(entry, where, MAX_INPUTS);
        if (base == null || output == null || time == null || around == null) { return null; }
        return AdapterReflect.create(recipeType(), id, base, output, time, around);
    }
}
