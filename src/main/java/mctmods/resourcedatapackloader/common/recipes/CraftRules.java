package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.call.ScriptCall;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;

public final class CraftRules {
    private static final String KIND = "Craft rule";
    private static final String PLAYER = "player";
    private static final String RESULT = "result";
    private static final String INPUTS = "inputs";
    private static final List<CraftRule> RULES = new ArrayList<>();
    private static volatile boolean judging;
    private static final Map<ResourceLocation, List<CraftRule>> BY_RECIPE = new HashMap<>();
    @Nullable private static RecipeManager done;

    private CraftRules() {}

    public static void load() {
        RULES.clear();
        judging = false;
        BY_RECIPE.clear();
        if (Config.recipes.swaps()) { Json.eachObject(PackManager.CRAFT_RULES, "craft rule file", CraftRules::read); }
    }

    public static void apply(RecipeManager manager) {
        if (manager == done) { return; }
        done = manager;
        load();
        if (RULES.isEmpty()) { return; }
        List<Recipe<?>> all = new ArrayList<>(manager.getRecipes());
        boolean wrapped = false;
        for (int i = 0; i < all.size(); i++) {
            Recipe<?> recipe = all.get(i);
            List<CraftRule> wanted = wanted(recipe);
            if (wanted.isEmpty()) { continue; }
            BY_RECIPE.put(recipe.getId(), wanted);
            for (CraftRule rule : wanted) { RecipeRemainders.add(recipe.getId(), rule.remainders); }
            if (wanted.stream().noneMatch(CraftRule::wraps) || RecipeTransfer.wrapped(recipe)) { continue; }
            CraftingRecipe shaped = RecipeTransfer.wrap(recipe, List.of());
            if (shaped == null) { ContentLog.LOGGER.error("Recipe {} is not a plain shaped or shapeless recipe, so the result of its craft rule was left alone", recipe.getId()); }
            else {
                all.set(i, shaped);
                wrapped = true;
            }
        }
        if (wrapped) { manager.replaceRecipes(all); }
        if (!BY_RECIPE.isEmpty()) { Summary.info("recipes.craftrules", "Gave " + BY_RECIPE.size() + " crafting recipe(s) a craft rule"); }
    }

    public static boolean ruled(Recipe<?> recipe) { return BY_RECIPE.containsKey(recipe.getId()); }

    public static boolean judgesInputs() { return judging; }

    static boolean listsAny() {
        for (CraftRule rule : RULES) {
            if (rule.listed()) { return true; }
        }
        return false;
    }

    static Set<String> barredIds(ServerPlayer player) {
        Set<CraftRule> bars = new HashSet<>();
        for (CraftRule rule : RULES) {
            if (rule.listed() && rule.barred(player)) { bars.add(rule); }
        }
        Set<String> ids = new HashSet<>();
        if (bars.isEmpty()) { return ids; }
        for (Map.Entry<ResourceLocation, List<CraftRule>> each : BY_RECIPE.entrySet()) {
            for (CraftRule rule : each.getValue()) {
                if (!bars.contains(rule)) { continue; }
                ids.add(each.getKey().toString());
                if (rule.hidesOutput()) { ids.add(RecipeLocks.outputMark(each.getKey().toString())); }
            }
        }
        return ids;
    }

    static List<String> tooltips(ItemStack stack, Player player) {
        List<String> lines = new ArrayList<>();
        for (CraftRule rule : RULES) {
            String line = rule.tooltipFor(stack, player);
            if (line != null) { lines.add(line); }
        }
        return lines;
    }

    static void shape(ResourceLocation id, CraftingContainer matrix, ItemStack result) {
        for (CraftRule rule : BY_RECIPE.getOrDefault(id, List.of())) { rule.shape(matrix, result); }
    }

    static boolean accepts(ResourceLocation id, CraftingContainer grid) { return CraftRule.allAccept(BY_RECIPE.getOrDefault(id, List.of()), grid); }

    static void take(ResourceLocation id, CraftingContainer grid) { CraftRule.takeAll(BY_RECIPE.getOrDefault(id, List.of()), grid); }

    public static ItemStack settle(ServerPlayer player, Recipe<?> recipe, CraftingContainer grid, ItemStack output) {
        List<CraftRule> rules = BY_RECIPE.get(recipe.getId());
        if (rules == null) { return output; }
        if (!CraftRule.allAccept(rules, grid)) { return ItemStack.EMPTY; }
        ItemStack settled = output;
        for (CraftRule rule : rules) {
            if (rule.barred(player)) {
                rule.refuse(player, output);
                return ItemStack.EMPTY;
            }
            if (rule.whenScript != null && whenFails(rule.whenScript, rule.id(), player, grid, settled)) {
                rule.refuse(player, output);
                return ItemStack.EMPTY;
            }
            if (rule.script != null) {
                settled = scripted(rule.script, player, grid, settled);
                if (settled.isEmpty()) { rule.refuse(player, output); }
            }
            if (settled.isEmpty()) { return ItemStack.EMPTY; }
        }
        return settled;
    }

    public static void checkCards() {
        for (CraftRule rule : RULES) { rule.checkCard(); }
    }

    private static List<CraftRule> wanted(Recipe<?> recipe) {
        List<CraftRule> wanted = new ArrayList<>();
        if (recipe.getType() != RecipeType.CRAFTING) { return wanted; }
        ResourceLocation id = recipe.getId();
        RecipeFacts facts = RecipeFacts.of(id, recipe, RecipeTransfer.result(recipe));
        for (CraftRule rule : RULES) {
            if ((rule.includeScripted || !RecipeLoading.scripted(id)) && rule.selector.selects(id, facts)) { wanted.add(rule); }
        }
        return wanted;
    }

    private static boolean whenFails(ScriptRef script, String entry, ServerPlayer player, CraftingContainer grid, ItemStack result) {
        Map<String, Object> values = new LinkedHashMap<>();
        values.put(RESULT, result.copy());
        values.put(INPUTS, inputs(grid));
        return ScriptCall.holdsBack(script, entry, player.level(), player, player.blockPosition(), values);
    }

    private static ItemStack scripted(ScriptRef script, ServerPlayer player, CraftingContainer grid, ItemStack result) {
        Map<String, Object> bindings = ScriptEvents.bind(player.serverLevel(), player);
        bindings.put(PLAYER, player);
        bindings.put(RESULT, result.copy());
        bindings.put(INPUTS, inputs(grid));
        ItemStack returned = ScriptEngine.stack(script, bindings);
        return returned == null ? result : returned.copy();
    }

    private static ItemStack[] inputs(CraftingContainer grid) {
        List<ItemStack> held = new ArrayList<>();
        for (int slot = 0; slot < grid.getContainerSize(); slot++) {
            ItemStack stack = grid.getItem(slot);
            if (!stack.isEmpty()) { held.add(stack.copy()); }
        }
        return held.toArray(new ItemStack[0]);
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", CraftRule.FILE_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        if (RecipeSelector.lacksRecipes(KIND, key, json)) { return; }
        Json.unknownKeys(json.getAsJsonObject("recipes"), "recipes", RecipeSelector.KEYS);
        RecipeSelector scope = RecipeSelector.scopeOf(KIND, key, json.getAsJsonObject("recipes"));
        CraftRule rule = scope == null ? null : CraftRule.read(key, json, scope);
        if (rule != null) {
            RULES.add(rule);
            if (rule.judges()) { judging = true; }
        }
    }
}
