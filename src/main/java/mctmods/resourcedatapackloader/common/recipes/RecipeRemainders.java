package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistry;

public final class RecipeRemainders {
    private static final List<String> REMAINDER_KEYS = Collections.unmodifiableList(Arrays.asList("ingredient", "returns", "slot"));
    private static final Set<String> OUTSIDE = new HashSet<>();
    private static final List<Entry> ENTRIES = new ArrayList<>();
    private static final Map<ResourceLocation, List<Remainder>> BY_RECIPE = new HashMap<>();

    public static final String KEY = "remainder";
    private static final String KIND = "Recipe remainder";

    private RecipeRemainders() {}

    public static void apply(IForgeRegistry<IRecipe> registry) {
        ENTRIES.clear();
        BY_RECIPE.clear();
        if (!Config.recipes.swaps) { return; }
        Json.eachObject(PackManager.RECIPE_SWAPS, "recipe remainder file", RecipeRemainders::read);
        if (ENTRIES.isEmpty()) { return; }
        RecipeSelector.byRecipe(registry, ENTRIES, entry -> entry.scope, (list, entry) -> list.addAll(entry.remainders), BY_RECIPE);
        if (!BY_RECIPE.isEmpty()) { Summary.info("recipes.remainders", "Gave " + BY_RECIPE.size() + " crafting recipe(s) their own remainders"); }
    }

    public static void leaveReturns(IRecipe recipe, InventoryCrafting inv, NonNullList<ItemStack> left) {
        List<Remainder> remainders = BY_RECIPE.get(recipe.getRegistryName());
        if (remainders == null) { return; }
        for (Remainder remainder : remainders) {
            if (remainder.slot >= left.size() && OUTSIDE.add(remainder.rule + "/" + remainder.slot + "/" + left.size())) { ContentLog.LOGGER.error("{} names grid slot {} but this crafting grid has {} slots (0 to {}, the crafting inventory's own slot index), ignoring that remainder", remainder.rule, remainder.slot, left.size(), left.size() - 1); }
        }
        for (int slot = 0; slot < left.size(); slot++) {
            ItemStack used = inv.getStackInSlot(slot);
            if (used.isEmpty()) { continue; }
            for (Remainder remainder : remainders) {
                if (remainder.slot >= 0 && remainder.slot != slot) { continue; }
                if (remainder.ingredient.matches(used)) {
                    left.set(slot, remainder.returns.copy());
                    break;
                }
            }
        }
    }

    static List<Remainder> parse(ResourceLocation key, @Nullable JsonElement element) {
        List<Remainder> remainders = new ArrayList<>();
        if (element == null) { return remainders; }
        if (element.isJsonArray()) { return fromArray(key, element.getAsJsonArray()); }
        if (!element.isJsonObject()) { return remainders; }
        for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) {
            Remainder remainder = entry.getValue().isJsonPrimitive() ? remainder(key, entry.getKey(), entry.getValue().getAsString(), -1) : null;
            if (remainder == null) { ContentLog.LOGGER.error("A remainder in {} needs an ingredient and a returns item, skipping it", key); }
            else { remainders.add(remainder); }
        }
        return remainders;
    }

    private static List<Remainder> fromArray(ResourceLocation key, JsonArray array) {
        List<Remainder> remainders = new ArrayList<>();
        for (JsonElement element : array) {
            Remainder remainder = element.isJsonObject() ? remainder(key, element.getAsJsonObject()) : null;
            if (remainder == null) { ContentLog.LOGGER.error("A remainder in {} needs an ingredient and a returns item, skipping it", key); }
            else { remainders.add(remainder); }
        }
        return remainders;
    }

    static void add(ResourceLocation recipe, List<Remainder> remainders) { BY_RECIPE.computeIfAbsent(recipe, k -> new ArrayList<>()).addAll(remainders); }

    private static void read(ResourceLocation key, JsonObject json) {
        if (!json.has(KEY)) { return; }
        if (!json.has("swaps") && !json.has("transfer")) { Json.unknownKeys(json, "the top level", SwapEntry.FILE_KEYS); }
        if (!ContentRegistry.available(json, key)) { return; }
        if (RecipeSelector.lacksRecipes(KIND, key, json)) { return; }
        List<Remainder> remainders = fromArray(key, Json.getJsonArray(json, KEY));
        if (remainders.isEmpty()) { return; }
        Json.unknownKeys(json.getAsJsonObject("recipes"), "recipes", RecipeSelector.KEYS);
        RecipeSelector scope = RecipeSelector.scopeOf(KIND, key, json.getAsJsonObject("recipes"));
        if (scope != null) { ENTRIES.add(new Entry(scope, remainders)); }
    }

    @Nullable private static Remainder remainder(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "remainder", REMAINDER_KEYS);
        int slot = json.has("slot") ? Json.getInt(json, "slot", -1) : -1;
        if (json.has("slot") && slot < 0) {
            ContentLog.LOGGER.error("A remainder in {} has the slot {}, which is not a grid index of 0 or more", key, json.get("slot"));
            return null;
        }
        return remainder(key, Json.getString(json, "ingredient", ""), Json.getString(json, "returns", ""), slot);
    }

    @Nullable private static Remainder remainder(ResourceLocation key, String ingredient, String returnsText, int slot) {
        ItemStack returns = ContentStacks.parse(key, returnsText, 1);
        if (ingredient.isEmpty() || returns.isEmpty()) { return null; }
        ItemSelection selection = ItemSelection.fromText(KIND, key, Collections.singletonList(ingredient));
        return selection.any() ? new Remainder(key.toString(), selection, returns, slot) : null;
    }

    private static final class Entry {
        final RecipeSelector scope;
        final List<Remainder> remainders;

        Entry(RecipeSelector scope, List<Remainder> remainders) {
            this.scope = scope;
            this.remainders = remainders;
        }
    }

    static final class Remainder {
        final String rule;
        final ItemSelection ingredient;
        final ItemStack returns;
        final int slot;

        Remainder(String rule, ItemSelection ingredient, ItemStack returns, int slot) {
            this.rule = rule;
            this.ingredient = ingredient;
            this.returns = returns;
            this.slot = slot;
        }
    }
}
