package mctmods.resourcedatapackloader.common.potions;

import mctmods.resourcedatapackloader.common.recipes.RecipeSwaps;
import mctmods.resourcedatapackloader.common.recipes.SwapEntry;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.brewing.BrewingOreRecipe;
import net.minecraftforge.common.brewing.BrewingRecipe;
import net.minecraftforge.common.brewing.IBrewingRecipe;

final class BrewingSwaps {
    private BrewingSwaps() {}

    static void apply() {
        List<SwapEntry> entries = new ArrayList<>();
        for (SwapEntry entry : SwapEntry.all()) {
            if (entry.names(BrewingSelected.TYPE)) { entries.add(entry); }
        }
        if (entries.isEmpty()) { return; }
        List<IBrewingRecipe> recipes = BrewingRecipes.recipes();
        int swapped = 0;
        for (SwapEntry entry : entries) {
            for (int i = 0; i < recipes.size(); i++) {
                IBrewingRecipe recipe = recipes.get(i);
                List<ItemStack> inputs = new ArrayList<>();
                List<ItemStack> outputs = new ArrayList<>();
                if (BrewingSelected.unread(recipe, inputs, outputs) || !entry.reaches(BrewingSelected.TYPE, inputs, outputs)) { continue; }
                IBrewingRecipe next = rebuilt(entry, recipe);
                if (next == null) { continue; }
                recipes.set(i, next);
                BrewingRecipes.changed(() -> {
                    int at = recipes.indexOf(next);
                    if (at >= 0) { recipes.set(at, recipe); }
                });
                swapped++;
            }
        }
        ContentLog.LOGGER.info("Brewing swaps leave the vanilla potion mixes alone: they name potion types, which an item swap cannot name");
        if (swapped > 0) { Summary.info("recipes.swapped.brewing", "Replaced items in " + swapped + " brewing recipe(s)"); }
    }

    @Nullable private static IBrewingRecipe rebuilt(SwapEntry entry, IBrewingRecipe recipe) {
        if (recipe instanceof BrewingRecipe) {
            BrewingRecipe each = (BrewingRecipe) recipe;
            ItemStack input = slot(entry, each.getInput(), true);
            ItemStack output = slot(entry, each.getOutput(), entry.output());
            ItemStack ingredient = each.getIngredient();
            String ore = null;
            if (entry.matches(ingredient)) {
                if (entry.ore() != null) { ore = entry.ore(); }
                else { ingredient = entry.result(ingredient.getCount()); }
            }
            if (ore == null && input == each.getInput() && output == each.getOutput() && ingredient == each.getIngredient()) { return null; }
            return ore != null ? new BrewingOreRecipe(input, ore, output) : new BrewingRecipe(input, ingredient, output);
        }
        BrewingOreRecipe each = (BrewingOreRecipe) recipe;
        ItemStack input = slot(entry, each.getInput(), true);
        ItemStack output = slot(entry, each.getOutput(), entry.output());
        List<ItemStack> kept = new ArrayList<>();
        boolean hit = false;
        for (ItemStack member : each.getIngredient()) {
            if (entry.matches(member)) { hit = true; }
            else { RecipeSwaps.include(kept, member.copy()); }
        }
        if (hit && entry.ore() == null) { RecipeSwaps.include(kept, entry.result(1)); }
        else if (hit) {
            ContentLog.LOGGER.info("Did not swap the ore reagent of a brewing recipe to the ore name {}: only an item reagent can be swapped", entry.ore());
            hit = false;
            kept = each.getIngredient();
        }
        if (!hit && input == each.getInput() && output == each.getOutput()) { return null; }
        return new BrewingOreRecipe(input, kept, output);
    }

    private static ItemStack slot(SwapEntry entry, ItemStack stack, boolean allowed) { return allowed && entry.ore() == null && entry.matches(stack) ? entry.result(stack.getCount()) : stack; }
}
