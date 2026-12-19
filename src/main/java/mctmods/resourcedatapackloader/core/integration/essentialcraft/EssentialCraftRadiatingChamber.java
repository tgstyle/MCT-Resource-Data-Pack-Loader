package mctmods.resourcedatapackloader.core.integration.essentialcraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

final class EssentialCraftRadiatingChamber extends EssentialCraftRecipeList {
    private static final String RECIPE = "essentialcraft.api.RadiatingChamberRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("inputs", "output", "mru", "upper", "lower", "modifier"));

    EssentialCraftRadiatingChamber() { super("essentialcraft.api.RadiatingChamberRecipes", "recipeItems", 2); }

    @Nullable private static Float balance(JsonObject entry, String key, String where, float fallback) {
        return entry.has(key) ? Json.within(where, key, entry.get(key), false, 0.0F, 2.0F) : Float.valueOf(fallback);
    }

    @Nullable private static Float modifier(JsonObject entry, String where) {
        return entry.has("modifier") ? Json.within(where, "modifier", entry.get("modifier"), false, 1.0F, Float.MAX_VALUE) : Float.valueOf(1.0F);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Ingredient[] inputs = ingredients(entry, where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer mru = AdapterJson.whole(entry, "mru", where, 1, Integer.MAX_VALUE);
        Float upper = balance(entry, "upper", where, 2.0F);
        Float lower = balance(entry, "lower", where, 0.0F);
        Float modifier = modifier(entry, where);
        if (inputs == null || output == null || mru == null || upper == null || lower == null || modifier == null) { return; }
        Class<?>[] params = {Ingredient[].class, ItemStack.class, int.class, float.class, float.class, float.class};
        append(AdapterReflect.createExact(AdapterReflect.type(RECIPE), params, inputs, output, mru, upper, lower, modifier));
    }
}
