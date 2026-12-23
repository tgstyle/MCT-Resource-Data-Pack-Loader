package mctmods.resourcedatapackloader.common.potions;

import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;
import mctmods.resourcedatapackloader.common.recipes.SwapEntry;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.brewing.BrewingRecipe;
import net.neoforged.neoforge.common.brewing.IBrewingRecipe;

final class BrewingSwaps {
    private BrewingSwaps() {}

    static void apply(@Nullable List<IBrewingRecipe> recipes) {
        List<SwapEntry> entries = SwapEntry.naming(RecipeSelector.BREWING);
        if (entries.isEmpty() || recipes == null) { return; }
        int swapped = 0;
        for (SwapEntry entry : entries) {
            for (int i = 0; i < recipes.size(); i++) {
                if (!(recipes.get(i) instanceof BrewingRecipe each)) { continue; }
                List<ItemStack> outputs = List.of(each.getOutput());
                if (!entry.reaches(RecipeSelector.BREWING, BrewingSelected.inputs(each), outputs)) { continue; }
                Ingredient input = entry.swapped(each.getInput());
                Ingredient reagent = entry.swapped(each.getIngredient());
                ItemStack output = entry.result(each.getOutput());
                if (input == each.getInput() && reagent == each.getIngredient() && output == each.getOutput()) { continue; }
                recipes.set(i, new BrewingRecipe(input, reagent, output));
                swapped++;
            }
        }
        ContentLog.LOGGER.info("Brewing swaps leave the vanilla potion mixes alone: they name potion types, which an item swap cannot name");
        if (swapped > 0) { Summary.info("recipes.swapped.brewing", "Replaced items in " + swapped + " brewing recipe(s)"); }
    }
}
