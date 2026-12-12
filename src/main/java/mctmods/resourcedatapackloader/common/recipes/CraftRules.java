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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldServer;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryModifiable;

public final class CraftRules {
    private static final String KIND = "Craft rule";
    private static final String PLAYER = "player";
    private static final String RESULT = "result";
    private static final String INPUTS = "inputs";
    private static final List<CraftRule> RULES = new ArrayList<>();

    private CraftRules() {}

    public static void apply(IForgeRegistry<IRecipe> registry) {
        RULES.clear();
        if (!Config.recipes.swaps) { return; }
        Json.eachObject(PackManager.CRAFT_RULES, "craft rule file", CraftRules::read);
        if (RULES.isEmpty()) { return; }
        IForgeRegistryModifiable<IRecipe> modifiable = RecipeRemovals.modifiable(registry, "no recipe was given a craft rule");
        if (modifiable == null) { return; }
        Map<ResourceLocation, List<CraftRule>> byRecipe = new LinkedHashMap<>();
        RecipeSelector.byRecipe(registry, RULES, rule -> rule.selector, List::add, byRecipe);
        for (Map.Entry<ResourceLocation, List<CraftRule>> each : byRecipe.entrySet()) {
            ResourceLocation key = each.getKey();
            IRecipe current = registry.getValue(key);
            TransferRecipe wrapped = current instanceof TransferRecipe ? (TransferRecipe) current : new TransferRecipe(current, Collections.emptyList());
            wrapped.rule(each.getValue());
            for (CraftRule rule : each.getValue()) { RecipeRemainders.add(key, rule.remainders); }
            if (wrapped != current) {
                modifiable.remove(key);
                RecipeRemovals.register(registry, key, wrapped);
            }
        }
        if (!byRecipe.isEmpty()) { Summary.info("recipes.craftrules", "Gave " + byRecipe.size() + " crafting recipe(s) a craft rule"); }
    }

    public static boolean ruled(IRecipe recipe) { return recipe instanceof TransferRecipe && !((TransferRecipe) recipe).rules().isEmpty(); }

    public static ItemStack settle(EntityPlayer player, IRecipe recipe, InventoryCrafting grid, ItemStack output) {
        if (!ruled(recipe)) { return output; }
        ItemStack settled = output;
        for (CraftRule rule : ((TransferRecipe) recipe).rules()) {
            if (rule.barred(player)) {
                rule.refuse(player);
                return ItemStack.EMPTY;
            }
            if (rule.whenScript != null && whenFails(rule.whenScript, rule.id(), player, grid, settled)) {
                rule.refuse(player);
                return ItemStack.EMPTY;
            }
            if (rule.script != null) {
                settled = scripted(rule.script, player, grid, settled);
                if (settled.isEmpty()) { rule.refuse(player); }
            }
            if (settled.isEmpty()) { return ItemStack.EMPTY; }
        }
        return settled;
    }

    public static void checkCards() {
        for (CraftRule rule : RULES) { rule.checkCard(); }
    }

    private static boolean whenFails(ScriptRef script, String entry, EntityPlayer player, InventoryCrafting grid, ItemStack result) {
        Map<String, Object> values = new LinkedHashMap<>();
        values.put(RESULT, result.copy());
        values.put(INPUTS, inputs(grid));
        return ScriptCall.holdsBack(script, entry, player.world, player, player.getPosition(), values);
    }

    private static ItemStack scripted(ScriptRef script, EntityPlayer player, InventoryCrafting grid, ItemStack result) {
        if (!(player.world instanceof WorldServer)) { return result; }
        Map<String, Object> bindings = ScriptEvents.bind((WorldServer) player.world, player);
        bindings.put(PLAYER, player);
        bindings.put(RESULT, result.copy());
        bindings.put(INPUTS, inputs(grid));
        ItemStack returned = ScriptEngine.stack(script, bindings);
        return returned == null ? result : returned.copy();
    }

    private static ItemStack[] inputs(InventoryCrafting grid) {
        List<ItemStack> held = new ArrayList<>();
        for (int slot = 0; slot < grid.getSizeInventory(); slot++) {
            ItemStack stack = grid.getStackInSlot(slot);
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
        if (rule != null) { RULES.add(rule); }
    }
}
