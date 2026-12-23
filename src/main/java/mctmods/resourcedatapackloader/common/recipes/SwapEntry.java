package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeMatch;
import mctmods.resourcedatapackloader.common.recipes.bridge.RecipeBridge;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;

public final class SwapEntry {
    public static final String KEY = "swaps";
    static final List<String> FILE_KEYS = Collections.unmodifiableList(Arrays.asList("requires", "swaps", "remainder", "transfer", "recipes", "template", "edit", "scriptFile", "script", "includeScripted"));
    private static final List<String> SWAP_KEYS = Collections.unmodifiableList(Arrays.asList("from", "to", "output", "recipes", "except", "types", "paths"));
    private static final List<String> FROM_KEYS = Collections.unmodifiableList(Arrays.asList("names", "namespaces", "oreDict"));
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final List<SwapEntry> ALL = new ArrayList<>();
    private final ItemSelection from = new ItemSelection("Recipe swap", "replaces");
    private final RecipeSelector scope = new RecipeSelector();
    private final RecipeSelector except = new RecipeSelector();
    private final ItemStack to;
    @Nullable private final String ore;
    private final boolean output;
    private final boolean scoped;

    private SwapEntry(ItemStack to, @Nullable String ore, boolean output, boolean scoped) {
        this.to = to;
        this.ore = ore;
        this.output = output;
        this.scoped = scoped;
    }

    public static List<SwapEntry> all() {
        if (GENERATION.stale()) {
            ALL.clear();
            if (Config.recipes.swaps) { Json.eachObject(PackManager.RECIPE_SWAPS, "recipe swap file", SwapEntry::readFile); }
        }
        return Collections.unmodifiableList(ALL);
    }

    public boolean matches(ItemStack stack) { return from.matches(stack) && !ItemStack.areItemsEqual(to, stack); }

    public boolean output() { return output; }

    boolean scoped() { return scoped; }

    public boolean special() { return ore != null || to.hasTagCompound(); }

    @Nullable public String ore() { return ore; }

    public boolean reaches(String type, List<ItemStack> inputStacks, List<ItemStack> outputStacks) {
        return scoped && scope.selectsNamedEntry(type, inputStacks, outputStacks) && !except.selectsNamedEntry(type, inputStacks, outputStacks);
    }

    public boolean names(String type) { return scoped && scope.selectsNamedType(type); }

    boolean inScope(ResourceLocation key) {
        IRecipe recipe = ForgeRegistries.RECIPES.getValue(key);
        return (!scoped || scope.selects(key, recipe)) && !except.selects(key, recipe);
    }

    boolean inBridgeScope(RecipeBridge bridge, Object entry) {
        return (!scoped || BridgeMatch.matches(bridge, entry, scope)) && !BridgeMatch.matches(bridge, entry, except);
    }

    Ingredient ingredient(ItemStack[] kept) { return new SwapIngredient(kept, to, ore); }

    public ItemStack result(int count) {
        ItemStack made = to.copy();
        made.setCount(count);
        return made;
    }

    private static void readFile(ResourceLocation key, JsonObject json) {
        if (!ContentRegistry.available(json, key)) { return; }
        if (!json.has(KEY) && (json.has(RecipeRemainders.KEY) || json.has(RecipeTransfer.KEY) || RecipeRewrites.reads(json))) { return; }
        if (!json.has(KEY)) {
            ContentLog.LOGGER.error("Recipe swap file {} has no swaps array, ignoring it", key);
            return;
        }
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        for (JsonObject element : Json.objectsOrSkip(Json.getJsonArray(json, KEY), "A swap in {} is not an object, skipping it", key)) {
            SwapEntry entry = read(key, element);
            if (entry != null) { ALL.add(entry); }
        }
    }

    @Nullable private static SwapEntry read(ResourceLocation key, JsonObject json) {
        if (!json.has("from") || !json.get("from").isJsonObject()) {
            ContentLog.LOGGER.error("A swap in {} needs a from object, skipping it", key);
            return null;
        }
        Json.unknownKeys(json, "swaps", SWAP_KEYS);
        Json.unknownKeys(json.getAsJsonObject("from"), "from", FROM_KEYS);
        if (json.has("types")) { ContentLog.LOGGER.error("A swap in {} has types, which 1.12.2 does not read, ignoring it", key); }
        if (json.has("paths")) { ContentLog.LOGGER.error("A swap in {} has paths, which 1.12.2 does not read, ignoring it", key); }
        String target = Json.getString(json, "to", "");
        String tag = ItemSelection.oreName(target);
        if (tag != null && OreDictionary.getOres(tag, false).isEmpty()) {
            ContentLog.LOGGER.error("A swap in {} swaps to the ore dictionary name {}, which holds no item, skipping it", key, tag);
            return null;
        }
        ItemStack to = tag == null ? ContentStacks.parse(key, target, 1) : ItemStack.EMPTY;
        if (tag == null && to.isEmpty()) {
            ContentLog.LOGGER.error("A swap in {} needs a valid to item, skipping it", key);
            return null;
        }
        if (to.getMetadata() == OreDictionary.WILDCARD_VALUE) {
            ContentLog.LOGGER.error("The to item of a swap in {} must not be a wildcard, skipping it", key);
            return null;
        }
        if (json.has("recipes") && !json.get("recipes").isJsonObject()) {
            ContentLog.LOGGER.error("The recipes of a swap in {} is not an object, skipping it", key);
            return null;
        }
        if (json.has("except") && !json.get("except").isJsonObject()) {
            ContentLog.LOGGER.error("The except of a swap in {} is not an object, skipping it", key);
            return null;
        }
        boolean scoped = json.has("recipes");
        boolean output = Json.getBoolean(json, "output", false);
        if (output && tag != null) { ContentLog.LOGGER.error("A swap in {} cannot make the ore dictionary name {} a result, ignoring its output", key, tag); }
        SwapEntry entry = new SwapEntry(to, tag, output && tag == null, scoped);
        entry.from.read(json.getAsJsonObject("from"), key);
        if (entry.from.unnamed()) {
            ContentLog.LOGGER.error("The from of a swap in {} names nothing, skipping it", key);
            return null;
        }
        entry.from.resolve();
        if (!entry.from.any()) { return null; }
        if (scoped) {
            Json.unknownKeys(json.getAsJsonObject("recipes"), "recipes", RecipeSelector.KEYS);
            entry.scope.read(key, json.getAsJsonObject("recipes"));
        }
        if (json.has("except")) {
            Json.unknownKeys(json.getAsJsonObject("except"), "except", RecipeSelector.KEYS);
            entry.except.read(key, json.getAsJsonObject("except"));
        }
        return entry;
    }
}
