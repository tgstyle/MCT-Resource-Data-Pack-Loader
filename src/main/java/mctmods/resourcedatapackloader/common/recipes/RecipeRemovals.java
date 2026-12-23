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
import javax.annotation.Nullable;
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
            if (!selector.selectsNothing()) { (Json.getBoolean(json, INCLUDE_SCRIPTED, false) ? UNSPARED : SPARED).add(selector); }
        });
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

    public static boolean removesNamed(String type, List<ItemStack> inputStacks, List<ItemStack> outputStacks) {
        return Stream.concat(SPARED.stream(), UNSPARED.stream()).anyMatch(selector -> selector.selectsNamedEntry(type, inputStacks, outputStacks));
    }

    @Nullable static String unsparedKey(RecipeSubject subject, ItemStack original) {
        for (RecipeSelector selector : UNSPARED) {
            String key = selector.judge(subject, original);
            if (key != null) { return key; }
        }
        return null;
    }

    @Nullable static String sparedKey(RecipeSubject subject, ItemStack original, boolean crafting) {
        String best = null;
        int bestRank = Integer.MAX_VALUE;
        for (RecipeSelector selector : SPARED) {
            String key = selector.judge(subject, original);
            if (key == null) { continue; }
            Bucket bucket = bucket(key);
            if (!crafting && bucket != Bucket.TYPE) { continue; }
            int rank = bucket.ordinal();
            if (rank < bestRank) {
                best = key;
                bestRank = rank;
            }
        }
        return best;
    }

    static Bucket bucket(String key) {
        return switch (key) {
            case RecipeSelector.TYPES -> Bucket.TYPE;
            case RecipeSelector.OUTPUTS -> Bucket.OUTPUT;
            case RecipeSelector.INPUTS -> Bucket.INPUT;
            default -> Bucket.NAME;
        };
    }

    enum Bucket { TYPE, NAME, OUTPUT, INPUT }
}
