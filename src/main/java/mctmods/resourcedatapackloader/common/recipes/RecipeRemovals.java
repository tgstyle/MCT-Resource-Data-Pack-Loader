package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public final class RecipeRemovals {
    private static final String REMOVE = "remove";
    private static final String REQUIRES = "requires";
    private static final String INCLUDE_SCRIPTED = "includeScripted";
    private static final List<String> FILE_KEYS = withOwnKeys();
    private static final List<RecipeSelector> SPARED = new ArrayList<>();
    private static final List<RecipeSelector> UNSPARED = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private RecipeRemovals() {}

    public static void reload() {
        if (!GENERATION.stale()) { return; }
        SPARED.clear();
        UNSPARED.clear();
        if (!Config.recipes.removals()) { return; }
        Json.eachObject(PackManager.RECIPE_REMOVALS, "recipe removal file", (key, json) -> {
            Json.unknownKeys(json, "the top level", FILE_KEYS);
            if (!ContentRegistry.available(json, key)) { return; }
            RecipeSelector selector = new RecipeSelector();
            selector.read(key, json);
            if (selector.selectsNothing()) { return; }
            (Json.getBoolean(json, INCLUDE_SCRIPTED, false) ? UNSPARED : SPARED).add(selector);
        });
    }

    public static boolean removesNamed(String type, List<ItemStack> inputStacks, List<ItemStack> outputStacks) {
        return Stream.concat(SPARED.stream(), UNSPARED.stream()).anyMatch(selector -> selector.selectsNamedEntry(type, inputStacks, outputStacks));
    }

    static RecipeSelector.Hit hitSpared(ResourceLocation id, RecipeFacts facts, boolean late) {
        RecipeSelector.Phase phase = late ? RecipeSelector.Phase.LATE : RecipeSelector.Phase.EARLY;
        RecipeSelector.Hit best = RecipeSelector.Hit.NONE;
        for (RecipeSelector selector : SPARED) {
            RecipeSelector.Hit hit = selector.judge(id, facts, phase);
            if (hit == RecipeSelector.Hit.NONE || !reaches(selector, facts, hit)) { continue; }
            if (hit == RecipeSelector.Hit.TYPE) { return hit; }
            if (best == RecipeSelector.Hit.NONE || hit.ordinal() < best.ordinal()) { best = hit; }
        }
        return best;
    }

    private static boolean reaches(RecipeSelector selector, RecipeFacts facts, RecipeSelector.Hit hit) {
        return hit == RecipeSelector.Hit.TYPE || selector.isAll() && selector.listsTypes() || facts.crafting();
    }

    static boolean removesUnspared(ResourceLocation id, RecipeFacts facts, boolean late) {
        if (late != deferred()) { return false; }
        for (RecipeSelector selector : UNSPARED) {
            if (selector.judge(id, facts, RecipeSelector.Phase.FULL) != RecipeSelector.Hit.NONE) { return true; }
        }
        return false;
    }

    private static List<String> withOwnKeys() {
        List<String> keys = new ArrayList<>(List.of(REQUIRES, INCLUDE_SCRIPTED, "outputNbt", "grid"));
        keys.addAll(RecipeSelector.KEYS);
        return List.copyOf(keys);
    }

    public static boolean isRemoval(JsonElement json) {
        if (!json.isJsonObject()) { return false; }
        try { return Json.getBoolean(json.getAsJsonObject(), REMOVE, false); }
        catch (RuntimeException notBoolean) { return false; }
    }

    public static boolean deferred() { return anyDeferred(SPARED) || anyDeferred(UNSPARED); }

    private static boolean anyDeferred(List<RecipeSelector> selectors) {
        for (RecipeSelector selector : selectors) {
            if (selector.deferred()) { return true; }
        }
        return false;
    }
}
