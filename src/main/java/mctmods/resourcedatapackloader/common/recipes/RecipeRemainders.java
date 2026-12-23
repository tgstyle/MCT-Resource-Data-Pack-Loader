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
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistry;

public final class RecipeRemainders {
    private static final List<String> REMAINDER_KEYS = Collections.unmodifiableList(Arrays.asList("ingredient", "returns", "slot", "mode", "amount", "damage", "nbt"));
    private static final Set<String> OUTSIDE = new HashSet<>();
    private static final List<Entry> ENTRIES = new ArrayList<>();
    private static final Map<ResourceLocation, List<Remainder>> BY_RECIPE = new HashMap<>();
    private static final Map<ResourceLocation, List<Remainder>> RULED = new HashMap<>();

    public static final String KEY = "remainder";
    private static final String KIND = "Recipe remainder";

    private RecipeRemainders() {}

    public static void apply(IForgeRegistry<IRecipe> registry) {
        ENTRIES.clear();
        BY_RECIPE.clear();
        RULED.clear();
        if (!Config.recipes.swaps) { return; }
        Json.eachObject(PackManager.RECIPE_SWAPS, "recipe remainder file", RecipeRemainders::read);
        if (ENTRIES.isEmpty()) { return; }
        RecipeSelector.byRecipe(registry, ENTRIES, entry -> entry.scope, (list, entry) -> list.addAll(entry.remainders), BY_RECIPE);
        if (!BY_RECIPE.isEmpty()) { Summary.info("recipes.remainders", "Gave " + BY_RECIPE.size() + " crafting recipe(s) their own remainders"); }
    }

    static void applyLate() {
        if (ENTRIES.isEmpty()) { return; }
        Map<ResourceLocation, List<Remainder>> late = new HashMap<>();
        RecipeLate.each(ENTRIES, entry -> entry.scope, entry -> entry.scripted, (list, entry) -> list.addAll(entry.remainders), late);
        for (Map.Entry<ResourceLocation, List<Remainder>> each : late.entrySet()) { add(each.getKey(), each.getValue()); }
        if (!late.isEmpty()) { Summary.info("recipes.remainders.late", "Gave " + late.size() + " late crafting recipe(s) their own remainders"); }
    }

    public static void leaveReturns(IRecipe recipe, InventoryCrafting inv, NonNullList<ItemStack> left) {
        ResourceLocation key = recipe.getRegistryName();
        List<Remainder> remainders = new ArrayList<>();
        if (BY_RECIPE.containsKey(key)) { remainders.addAll(BY_RECIPE.get(key)); }
        if (RULED.containsKey(key)) { remainders.addAll(RULED.get(key)); }
        if (remainders.isEmpty()) { return; }
        for (Remainder remainder : remainders) {
            if (remainder.slot >= left.size() && OUTSIDE.add(remainder.rule + "/" + remainder.slot + "/" + left.size())) { ContentLog.LOGGER.error("{} names grid slot {} but this crafting grid has {} slots (0 to {}, the crafting inventory's own slot index), ignoring that remainder", remainder.rule, remainder.slot, left.size(), left.size() - 1); }
        }
        for (int slot = 0; slot < left.size(); slot++) {
            ItemStack used = inv.getStackInSlot(slot);
            if (used.isEmpty()) { continue; }
            for (Remainder remainder : remainders) {
                if (remainder.slot >= 0 && remainder.slot != slot) { continue; }
                if (remainder.ingredient.matches(used)) {
                    left.set(slot, remainder.result(used));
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
            Remainder remainder = entry.getValue().isJsonPrimitive() ? remainder(key, entry.getKey(), entry.getValue().getAsString(), -1, Mode.FIXED, 0, 1, null) : null;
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

    static void addRuled(ResourceLocation recipe, List<Remainder> remainders) { RULED.computeIfAbsent(recipe, k -> new ArrayList<>()).addAll(remainders); }

    static void clearRuled() { RULED.clear(); }

    private static void read(ResourceLocation key, JsonObject json) {
        if (!json.has(KEY)) { return; }
        if (!json.has("swaps") && !json.has("transfer")) { Json.unknownKeys(json, "the top level", SwapEntry.FILE_KEYS); }
        if (!ContentRegistry.available(json, key)) { return; }
        if (RecipeSelector.lacksRecipes(KIND, key, json)) { return; }
        List<Remainder> remainders = fromArray(key, Json.getJsonArray(json, KEY));
        if (remainders.isEmpty()) { return; }
        Json.unknownKeys(json.getAsJsonObject("recipes"), "recipes", RecipeSelector.KEYS);
        RecipeSelector scope = RecipeSelector.scopeOf(KIND, key, json.getAsJsonObject("recipes"));
        if (scope != null) { ENTRIES.add(new Entry(scope, remainders, Json.getBoolean(json, "includeScripted", false))); }
    }

    @Nullable private static Remainder remainder(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "remainder", REMAINDER_KEYS);
        int slot = json.has("slot") ? Json.getInt(json, "slot", -1) : -1;
        if (json.has("slot") && slot < 0) {
            ContentLog.LOGGER.error("A remainder in {} has the slot {}, which is not a grid index of 0 or more", key, json.get("slot"));
            return null;
        }
        Mode mode = mode(key, Json.getString(json, "mode", "fixed"));
        int amount = Json.atLeast(json, "amount", 1, 1);
        int points = Json.atLeast(json, "damage", 1, 0);
        NBTTagCompound nbt = json.has("nbt") ? nbt(key, Json.getString(json, "nbt", "")) : null;
        return remainder(key, Json.getString(json, "ingredient", ""), Json.getString(json, "returns", ""), slot, mode, json.has("amount") ? amount : 0, points, nbt);
    }

    private static Mode mode(ResourceLocation key, String text) {
        for (Mode mode : Mode.values()) { if (mode.name().equalsIgnoreCase(text.trim())) { return mode; } }
        ContentLog.LOGGER.error("A remainder in {} has the mode '{}', which is not fixed, reuse, damage, none or destroy, using fixed", key, text);
        return Mode.FIXED;
    }

    @Nullable private static NBTTagCompound nbt(ResourceLocation key, String text) {
        try { return JsonToNBT.getTagFromJson(text); }
        catch (NBTException e) {
            ContentLog.LOGGER.error("A remainder in {} has an nbt that is not valid SNBT ({}), ignoring the nbt", key, e.getMessage());
            return null;
        }
    }

    @Nullable private static Remainder remainder(ResourceLocation key, String ingredient, String returnsText, int slot, Mode mode, int amount, int points, @Nullable NBTTagCompound nbt) {
        String text = returnsText.trim();
        Mode effective = mode;
        if (mode == Mode.FIXED && text.equalsIgnoreCase("self")) { effective = Mode.REUSE; }
        if (mode == Mode.FIXED && text.equalsIgnoreCase("none")) { effective = Mode.NONE; }
        ItemStack returns = ItemStack.EMPTY;
        if (effective == Mode.FIXED) {
            returns = ContentStacks.parse(key, returnsText, 1);
            if (returns.isEmpty()) { return null; }
            if (amount > 0) { returns.setCount(amount); }
        }
        if (ingredient.isEmpty()) { return null; }
        ItemSelection selection = ItemSelection.fromText(KIND, key, Collections.singletonList(ingredient));
        return selection.any() ? new Remainder(key.toString(), selection, returns, slot, effective, Math.max(1, amount), points, nbt) : null;
    }

    enum Mode { FIXED, REUSE, DAMAGE, NONE, DESTROY }

    private static final class Entry {
        final RecipeSelector scope;
        final List<Remainder> remainders;
        final boolean scripted;

        Entry(RecipeSelector scope, List<Remainder> remainders, boolean scripted) {
            this.scope = scope;
            this.remainders = remainders;
            this.scripted = scripted;
        }
    }

    static final class Remainder {
        final String rule;
        final ItemSelection ingredient;
        final ItemStack returns;
        final int slot;
        final Mode mode;
        final int amount;
        final int points;
        @Nullable final NBTTagCompound nbt;

        Remainder(String rule, ItemSelection ingredient, ItemStack returns, int slot, Mode mode, int amount, int points, @Nullable NBTTagCompound nbt) {
            this.rule = rule;
            this.ingredient = ingredient;
            this.returns = returns;
            this.slot = slot;
            this.mode = mode;
            this.amount = amount;
            this.points = points;
            this.nbt = nbt;
        }

        ItemStack result(ItemStack used) {
            ItemStack out;
            if (mode == Mode.NONE || mode == Mode.DESTROY) { return ItemStack.EMPTY; }
            if (mode == Mode.FIXED) { out = returns.copy(); }
            else {
                out = used.copy();
                out.setCount(amount);
                if (mode == Mode.DAMAGE && out.isItemStackDamageable()) {
                    int damaged = out.getItemDamage() + points;
                    if (damaged > out.getMaxDamage()) { return ItemStack.EMPTY; }
                    out.setItemDamage(damaged);
                }
            }
            if (nbt != null) {
                NBTTagCompound tag = new NBTTagCompound();
                NBTTagCompound existing = out.getTagCompound();
                if (existing != null) { tag.merge(existing); }
                tag.merge(nbt.copy());
                out.setTagCompound(tag);
            }
            return out;
        }
    }
}
