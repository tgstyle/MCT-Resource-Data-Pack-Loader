package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.TagParser;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;

public final class RecipeRemainders {
    private static final String REMAINDER = "remainder";
    private static final String RECIPES = "recipes";
    private static final String KIND = "Recipe remainder";
    private static final List<String> REMAINDER_KEYS = List.of("ingredient", "returns", "slot", "mode", "amount", "damage", "nbt");
    private static final List<Entry> ENTRIES = new ArrayList<>();
    private static final Map<ResourceLocation, List<Remainder>> BY_RECIPE = new HashMap<>();
    private static final Set<String> OUTSIDE = new HashSet<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private RecipeRemainders() {}

    public static void reload() {
        if (!GENERATION.stale()) { return; }
        ENTRIES.clear();
        if (!Config.recipes.swaps()) { return; }
        Json.eachObject(PackManager.RECIPE_SWAPS, "recipe remainder file", RecipeRemainders::read);
    }

    public static void begin() { BY_RECIPE.clear(); }

    public static boolean deferred() {
        for (Entry entry : ENTRIES) {
            if (entry.scope.deferred()) { return true; }
        }
        return false;
    }

    public static boolean noneMarked() { return BY_RECIPE.isEmpty(); }

    static boolean marked(ResourceLocation id) { return BY_RECIPE.containsKey(id); }

    public static void report() { if (!BY_RECIPE.isEmpty()) { Summary.info("recipes.remainders", "Gave " + BY_RECIPE.size() + " crafting recipe(s) their own remainders"); } }

    public static void mark(Recipe<?> recipe, ItemStack result) {
        if (ENTRIES.isEmpty() || recipe.getType() != RecipeType.CRAFTING) { return; }
        List<Remainder> wanted = new ArrayList<>();
        ResourceLocation id = recipe.getId();
        RecipeFacts facts = RecipeFacts.of(id, recipe, result);
        for (Entry entry : ENTRIES) {
            if (entry.scope.deferred() && RecipeFacts.unbound() || !entry.includeScripted && RecipeLoading.scripted(id)) { continue; }
            if (entry.scope.selects(id, facts)) { wanted.addAll(entry.remainders); }
        }
        if (!wanted.isEmpty()) { BY_RECIPE.put(recipe.getId(), wanted); }
    }

    public static void leaveReturns(ResourceLocation id, CraftingContainer container, NonNullList<ItemStack> left) {
        List<Remainder> remainders = BY_RECIPE.get(id);
        if (remainders == null) { return; }
        for (Remainder remainder : remainders) {
            if (remainder.slot() >= left.size() && OUTSIDE.add(remainder.rule() + "/" + remainder.slot() + "/" + left.size())) { ContentLog.LOGGER.error("{} names grid slot {} but this crafting grid has {} slots (0 to {}, the crafting inventory's own slot index), ignoring that remainder", remainder.rule(), remainder.slot(), left.size(), left.size() - 1); }
        }
        for (int slot = 0; slot < left.size(); slot++) {
            ItemStack used = container.getItem(slot);
            if (used.isEmpty()) { continue; }
            for (Remainder remainder : remainders) {
                if (remainder.slot() >= 0 && remainder.slot() != slot) { continue; }
                if (remainder.matches(used)) {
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

    private static void read(ResourceLocation key, JsonObject json) {
        if (!json.has(REMAINDER)) { return; }
        if (!json.has("swaps") && !json.has("transfer")) { Json.unknownKeys(json, "the top level", SwapEntry.FILE_KEYS); }
        if (!ContentRegistry.available(json, key)) { return; }
        if (RecipeSelector.lacksRecipes(KIND, key, json)) { return; }
        List<Remainder> remainders = fromArray(key, Json.getJsonArray(json, REMAINDER));
        if (remainders.isEmpty()) { return; }
        Json.unknownKeys(json.getAsJsonObject(RECIPES), RECIPES, RecipeSelector.KEYS);
        RecipeSelector scope = RecipeSelector.scopeOf(KIND, key, json.getAsJsonObject(RECIPES));
        if (scope != null) { ENTRIES.add(new Entry(scope, remainders, Json.getBoolean(json, "includeScripted", false))); }
    }

    @Nullable private static Remainder remainder(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, REMAINDER, REMAINDER_KEYS);
        int slot = json.has("slot") ? Json.getInt(json, "slot", -1) : -1;
        if (json.has("slot") && slot < 0) {
            ContentLog.LOGGER.error("A remainder in {} has the slot {}, which is not a grid index of 0 or more", key, json.get("slot"));
            return null;
        }
        Mode mode = mode(key, Json.getString(json, "mode", "fixed"));
        int amount = Json.atLeast(json, "amount", 1, 1);
        int points = Json.atLeast(json, "damage", 1, 0);
        CompoundTag nbt = json.has("nbt") ? nbt(key, Json.getString(json, "nbt", "")) : null;
        return remainder(key, Json.getString(json, "ingredient", ""), Json.getString(json, "returns", ""), slot, mode, json.has("amount") ? amount : 0, points, nbt);
    }

    private static Mode mode(ResourceLocation key, String text) {
        for (Mode mode : Mode.values()) { if (mode.name().equalsIgnoreCase(text.trim())) { return mode; } }
        ContentLog.LOGGER.error("A remainder in {} has the mode '{}', which is not fixed, reuse, damage, none or destroy, using fixed", key, text);
        return Mode.FIXED;
    }

    @Nullable private static CompoundTag nbt(ResourceLocation key, String text) {
        try { return TagParser.parseTag(text); }
        catch (CommandSyntaxException wrong) {
            ContentLog.LOGGER.error("A remainder in {} has an nbt that is not valid SNBT ({}), ignoring the nbt", key, wrong.getMessage());
            return null;
        }
    }

    @Nullable private static Remainder remainder(ResourceLocation key, String ingredient, String returnsText, int slot, Mode mode, int amount, int points, @Nullable CompoundTag nbt) {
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
        Item item = null;
        TagKey<Item> tag = null;
        if (ingredient.startsWith("#")) {
            ResourceLocation name = Registered.tagId(ingredient);
            if (name == null) { return null; }
            tag = TagKey.create(Registries.ITEM, name);
        }
        else {
            item = ContentStacks.find(key, ingredient);
            if (item == null) { return null; }
        }
        return new Remainder(key.toString(), item, tag, returns, slot, effective, Math.max(1, amount), points, nbt);
    }

    private record Entry(RecipeSelector scope, List<Remainder> remainders, boolean includeScripted) {}

    enum Mode { FIXED, REUSE, DAMAGE, NONE, DESTROY }

    record Remainder(String rule, @Nullable Item item, @Nullable TagKey<Item> tag, ItemStack returns, int slot, Mode mode, int amount, int points, @Nullable CompoundTag nbt) {
        boolean matches(ItemStack used) { return item != null ? used.is(item) : tag != null && used.is(tag); }

        ItemStack result(ItemStack used) {
            ItemStack out;
            if (mode == Mode.NONE || mode == Mode.DESTROY) { return ItemStack.EMPTY; }
            if (mode == Mode.FIXED) { out = returns.copy(); }
            else {
                out = used.copyWithCount(amount);
                if (mode == Mode.DAMAGE && out.isDamageableItem()) {
                    int damaged = out.getDamageValue() + points;
                    if (damaged >= out.getMaxDamage()) { return ItemStack.EMPTY; }
                    out.setDamageValue(damaged);
                }
            }
            if (nbt != null) { out.getOrCreateTag().merge(nbt); }
            return out;
        }
    }
}
