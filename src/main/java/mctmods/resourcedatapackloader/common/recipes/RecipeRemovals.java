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
import net.minecraft.world.item.ItemStack;

public final class RecipeRemovals {
    enum Removal { NONE, FILE, TYPE, NAME, OUTPUT }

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

    public static boolean allEarly() {
        for (RecipeSelector selector : SPARED) {
            if (selector.deferred()) { return false; }
        }
        for (RecipeSelector selector : UNSPARED) {
            if (selector.deferred()) { return false; }
        }
        return true;
    }

    static Removal early(RecipeSubject subject, boolean spared, boolean crafting) {
        if (allEarly()) {
            for (RecipeSelector selector : UNSPARED) {
                if (selector.hit(subject, true) != null) { return Removal.FILE; }
            }
        }
        if (spared) { return Removal.NONE; }
        Removal best = Removal.NONE;
        for (RecipeSelector selector : SPARED) {
            String hit = selector.earlyHit(subject, crafting);
            if (hit == null) { continue; }
            Removal removal = bucket("match".equals(hit) ? selector.firstListed() : hit);
            if (removal == Removal.TYPE) { return removal; }
            if (best == Removal.NONE || removal == Removal.NAME) { best = removal; }
        }
        return best;
    }

    static boolean late(RecipeSubject subject, boolean spared, boolean crafting) {
        for (RecipeSelector selector : UNSPARED) {
            if (selector.hit(subject, true) != null) { return true; }
        }
        if (spared) { return false; }
        for (RecipeSelector selector : SPARED) {
            if (selector.deferred() && selector.hit(subject, crafting) != null) { return true; }
        }
        return false;
    }

    private static Removal bucket(String key) {
        return switch (key) {
            case "types" -> Removal.TYPE;
            case "names", "namespaces", "regex", "groups" -> Removal.NAME;
            case "outputs" -> Removal.OUTPUT;
            default -> Removal.NONE;
        };
    }
}
