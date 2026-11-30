package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;

public final class RecipeRemovals {
    private static final String REMOVE = "remove";
    private static final String REQUIRES = "requires";
    private static final String INCLUDE_SCRIPTED = "includeScripted";
    private static final List<String> FILE_KEYS = withOwnKeys();
    private static final RecipeSelector SELECTOR = new RecipeSelector();
    private static final RecipeSelector UNSPARED = new RecipeSelector();
    private static final PackGeneration GENERATION = new PackGeneration();

    private RecipeRemovals() {}

    public static void reload() {
        if (!GENERATION.stale()) { return; }
        SELECTOR.clear();
        UNSPARED.clear();
        if (!Config.recipes.removals()) { return; }
        Json.eachObject(PackManager.RECIPE_REMOVALS, "recipe removal file", (key, json) -> {
            Json.unknownKeys(json, "the top level", FILE_KEYS);
            if (!ContentRegistry.available(json, key)) { return; }
            (Json.getBoolean(json, INCLUDE_SCRIPTED, false) ? UNSPARED : SELECTOR).read(key, json);
        });
    }

    private static List<String> withOwnKeys() {
        List<String> keys = new ArrayList<>(List.of(REQUIRES, INCLUDE_SCRIPTED));
        keys.addAll(RecipeSelector.KEYS);
        return List.copyOf(keys);
    }

    public static boolean isRemoval(JsonElement json) {
        if (!json.isJsonObject()) { return false; }
        try { return Json.getBoolean(json.getAsJsonObject(), REMOVE, false); }
        catch (RuntimeException notBoolean) { return false; }
    }

    public static boolean removesName(ResourceLocation id) { return SELECTOR.matchesName(id); }

    public static boolean removesOutput(ItemStack result) { return SELECTOR.matchesOutput(result); }

    public static boolean removesType(Recipe<?> recipe) { return SELECTOR.matchesType(recipe); }

    public static boolean removesLate(Recipe<?> recipe, ItemStack result) { return recipe.getType() == RecipeType.CRAFTING && (SELECTOR.matchesOutput(result) || SELECTOR.matchesInput(recipe)); }

    public static boolean removesUnspared(ResourceLocation id, Recipe<?> recipe, ItemStack result) { return UNSPARED.matchesName(id) || UNSPARED.matchesOutput(result) || UNSPARED.matchesType(recipe) || UNSPARED.matchesInput(recipe); }

    public static boolean deferred() { return SELECTOR.deferred() || UNSPARED.deferred(); }
}
