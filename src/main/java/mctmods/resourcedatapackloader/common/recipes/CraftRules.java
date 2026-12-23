package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.call.ScriptCall;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.core.config.Config;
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
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;

public final class CraftRules {
    private static final String KIND = "Craft rule";
    private static final String PLAYER = "player";
    private static final String RESULT = "result";
    private static final String INPUTS = "inputs";
    private static final List<CraftRule> RULES = new ArrayList<>();
    private static final Map<ResourceLocation, List<CraftRule>> BY_RECIPE = new HashMap<>();
    private static volatile boolean judging;

    private CraftRules() {}

    public static void load() {
        RULES.clear();
        judging = false;
        BY_RECIPE.clear();
        if (Config.recipes.swaps()) { Json.eachObject(PackManager.CRAFT_RULES, "craft rule file", CraftRules::read); }
    }

    public static void apply() {
        load();
        RecipeManager recipes = RecipeTransfer.manager();
        HolderLookup.Provider lookup = RecipeTransfer.registries();
        if (recipes == null || lookup == null || RULES.isEmpty()) { return; }
        List<RecipeHolder<?>> all = new ArrayList<>();
        boolean rewrapped = false;
        for (RecipeHolder<?> holder : recipes.getRecipes()) {
            List<CraftRule> wanted = holder.value() instanceof CraftingRecipe ? wanted(holder, lookup) : List.of();
            RecipeHolder<?> made = wanted.isEmpty() ? holder : withRules(holder, lookup, wanted);
            rewrapped |= made != holder;
            all.add(made);
        }
        if (rewrapped) { recipes.replaceRecipes(all); }
        if (!BY_RECIPE.isEmpty()) { Summary.info("recipes.craftrules", "Gave " + BY_RECIPE.size() + " crafting recipe(s) a craft rule"); }
    }

    public static boolean ruled(RecipeHolder<?> holder) { return BY_RECIPE.containsKey(holder.id()); }

    public static boolean judgesInputs() { return judging; }

    static boolean listsAny() {
        for (CraftRule rule : RULES) {
            if (rule.listed()) { return true; }
        }
        return false;
    }

    static Set<String> barredIds(Player player) {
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

    public static ItemStack settle(Player player, RecipeHolder<?> holder, CraftingContainer grid, ItemStack output) {
        List<CraftRule> rules = BY_RECIPE.get(holder.id());
        if (rules == null) { return output; }
        if (!CraftRule.allAccept(rules, grid.asCraftInput())) { return ItemStack.EMPTY; }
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

    private static List<CraftRule> wanted(RecipeHolder<?> holder, HolderLookup.Provider lookup) {
        List<CraftRule> wanted = new ArrayList<>();
        RecipeSubject subject = RecipeSubject.ofRecipe(holder.id(), holder.value(), holder.value().getResultItem(lookup), lookup);
        boolean scripted = RecipeLoading.scripted(holder.id());
        for (CraftRule rule : RULES) {
            if ((rule.scripted || !scripted) && rule.selector.selects(subject)) { wanted.add(rule); }
        }
        return wanted;
    }

    private static RecipeHolder<?> withRules(RecipeHolder<?> holder, HolderLookup.Provider lookup, List<CraftRule> wanted) {
        BY_RECIPE.put(holder.id(), wanted);
        for (CraftRule rule : wanted) { RecipeRemainders.add(holder.id(), rule.remainders); }
        List<CraftRule> wrapping = wanted.stream().filter(CraftRule::wraps).toList();
        if (wrapping.isEmpty()) { return holder; }
        RecipeHolder<?> wrapped = holder.value() instanceof TransferShaped || holder.value() instanceof TransferShapeless ? holder : RecipeTransfer.wrap(holder, lookup, List.of(), "craft rule result");
        if (wrapped == null) { return holder; }
        if (wrapped.value() instanceof TransferShaped shaped) { shaped.rule(wrapping); }
        if (wrapped.value() instanceof TransferShapeless shapeless) { shapeless.rule(wrapping); }
        return wrapped;
    }

    private static boolean whenFails(ScriptRef script, String entry, Player player, CraftingContainer grid, ItemStack result) {
        Map<String, Object> values = new LinkedHashMap<>();
        values.put(RESULT, result.copy());
        values.put(INPUTS, inputs(grid));
        return ScriptCall.holdsBack(script, entry, player.level(), player, player.blockPosition(), values);
    }

    private static ItemStack scripted(ScriptRef script, Player player, CraftingContainer grid, ItemStack result) {
        if (!(player.level() instanceof ServerLevel level)) { return result; }
        Map<String, Object> bindings = ScriptEvents.bind(level, player);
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
