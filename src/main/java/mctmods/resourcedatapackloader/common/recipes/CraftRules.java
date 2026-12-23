package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.call.ScriptCall;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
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
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.item.crafting.display.SlotDisplayContext;

public final class CraftRules {
    private static final String KIND = "Craft rule";
    private static final String PLAYER = "player";
    private static final String RESULT = "result";
    private static final String INPUTS = "inputs";
    private static final List<CraftRule> RULES = new ArrayList<>();
    private static final Map<Identifier, List<CraftRule>> BY_RECIPE = new HashMap<>();
    private static volatile boolean judging;
    private static final PackGeneration GENERATION = new PackGeneration();

    private CraftRules() {}

    public static void reload() {
        if (!GENERATION.stale()) { return; }
        RULES.clear();
        if (!Config.recipes.swaps()) { return; }
        Json.eachObject(PackManager.CRAFT_RULES, "craft rule file", CraftRules::read);
    }

    public static void begin() { BY_RECIPE.clear(); judging = false; }

    public static RecipeHolder<?> wrap(RecipeHolder<?> holder, ItemStack result) {
        if (RULES.isEmpty() || !(holder.value() instanceof CraftingRecipe recipe)) { return holder; }
        Identifier id = holder.id().identifier();
        RecipeSubject subject = RecipeSubject.of(id, recipe);
        List<CraftRule> wanted = new ArrayList<>();
        boolean scripted = RecipeLoading.scripted(id);
        for (CraftRule rule : RULES) {
            if ((rule.includeScripted || !scripted) && rule.selector.selects(subject, result)) { wanted.add(rule); }
        }
        return wanted.isEmpty() ? holder : withRules(holder, recipe, wanted);
    }

    public static void report() {
        if (!BY_RECIPE.isEmpty()) { Summary.info("recipes.craftrules", "Gave " + BY_RECIPE.size() + " crafting recipe(s) a craft rule"); }
    }

    public static boolean ruled(RecipeHolder<?> holder) { return BY_RECIPE.containsKey(holder.id().identifier()); }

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
        for (Map.Entry<Identifier, List<CraftRule>> each : BY_RECIPE.entrySet()) {
            for (CraftRule rule : each.getValue()) {
                if (!bars.contains(rule)) { continue; }
                ids.add(each.getKey().toString());
                if (rule.hidesOutput()) { markOutput(player, each.getKey(), ids); }
            }
        }
        return ids;
    }

    private static void markOutput(ServerPlayer player, Identifier id, Set<String> ids) {
        RecipeHolder<?> holder = player.level().getServer().getRecipeManager().byKey(keyOf(id)).orElse(null);
        if (holder == null) { return; }
        ItemStack output = RecipeLoading.result(holder.value(), SlotDisplayContext.fromLevel(player.level()), player.level().registryAccess());
        if (!output.isEmpty()) { RecipeLocks.outputMark(output, player.level().registryAccess()).ifPresent(ids::add); }
    }

    static List<String> tooltips(ItemStack stack, Player player) {
        List<String> lines = new ArrayList<>();
        for (CraftRule rule : RULES) {
            String line = rule.tooltipFor(stack, player);
            if (line != null) { lines.add(line); }
        }
        return lines;
    }

    private static RecipeHolder<?> withRules(RecipeHolder<?> holder, CraftingRecipe recipe, List<CraftRule> wanted) {
        Identifier id = holder.id().identifier();
        BY_RECIPE.put(id, List.copyOf(wanted));
        if (wanted.stream().anyMatch(CraftRule::judges)) { judging = true; }
        for (CraftRule rule : wanted) { RecipeRemainders.add(id, rule.remainders); }
        if (wanted.stream().noneMatch(CraftRule::wraps)) { return holder; }
        CraftingRecipe made = recipe.getClass() == ShapedRecipe.class ? new TransferShaped((ShapedRecipe) recipe, List.of()) : recipe.getClass() == ShapelessRecipe.class ? new TransferShapeless((ShapelessRecipe) recipe, List.of()) : recipe;
        if (!(made instanceof RuledRecipe ruled)) {
            ContentLog.LOGGER.error("Recipe {} is not a plain shaped or shapeless crafting recipe, so its craft rule result is not applied", id);
            return holder;
        }
        ruled.rule(id, wanted);
        if (made == recipe) { return holder; }
        RecipeSubject.rebind(id, recipe, made);
        return new RecipeHolder<>(keyOf(id), made);
    }

    private static ResourceKey<Recipe<?>> keyOf(Identifier id) { return ResourceKey.create(Registries.RECIPE, id); }

    public static ItemStack settle(ServerPlayer player, RecipeHolder<?> holder, CraftingInput input, ItemStack output) {
        List<CraftRule> rules = BY_RECIPE.get(holder.id().identifier());
        if (rules == null) { return output; }
        if (!CraftRule.allAccept(rules, input)) { return ItemStack.EMPTY; }
        ItemStack settled = output;
        for (CraftRule rule : rules) {
            if (rule.barred(player)) {
                rule.refuse(player, output);
                return ItemStack.EMPTY;
            }
            if (rule.whenScript != null && whenFails(rule.whenScript, rule.id(), player, input, settled)) {
                rule.refuse(player, output);
                return ItemStack.EMPTY;
            }
            if (rule.script != null) {
                settled = scripted(rule.script, player, input, settled);
                if (settled.isEmpty()) { rule.refuse(player, output); }
            }
            if (settled.isEmpty()) { return ItemStack.EMPTY; }
        }
        return settled;
    }

    public static void checkCards() {
        for (CraftRule rule : RULES) { rule.checkCard(); }
    }

    private static boolean whenFails(ScriptRef script, String entry, ServerPlayer player, CraftingInput input, ItemStack result) {
        Map<String, Object> values = new LinkedHashMap<>();
        values.put(RESULT, result.copy());
        values.put(INPUTS, inputs(input));
        return ScriptCall.holdsBack(script, entry, player.level(), player, player.blockPosition(), values);
    }

    private static ItemStack scripted(ScriptRef script, ServerPlayer player, CraftingInput input, ItemStack result) {
        Map<String, Object> bindings = ScriptEvents.bind(player.level(), player);
        bindings.put(PLAYER, player);
        bindings.put(RESULT, result.copy());
        bindings.put(INPUTS, inputs(input));
        ItemStack returned = ScriptEngine.stack(script, bindings);
        return returned == null ? result : returned.copy();
    }

    private static ItemStack[] inputs(CraftingInput input) {
        List<ItemStack> held = new ArrayList<>();
        for (int slot = 0; slot < input.size(); slot++) {
            ItemStack stack = input.getItem(slot);
            if (!stack.isEmpty()) { held.add(stack.copy()); }
        }
        return held.toArray(new ItemStack[0]);
    }

    private static void read(Identifier key, JsonObject json) {
        Json.unknownKeys(json, "the top level", CraftRule.FILE_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        if (RecipeSelector.lacksRecipes(KIND, key, json)) { return; }
        Json.unknownKeys(json.getAsJsonObject("recipes"), "recipes", RecipeSelector.KEYS);
        RecipeSelector scope = RecipeSelector.scopeOf(KIND, key, json.getAsJsonObject("recipes"));
        CraftRule rule = scope == null ? null : CraftRule.read(key, json, scope);
        if (rule != null) { RULES.add(rule); }
    }
}
