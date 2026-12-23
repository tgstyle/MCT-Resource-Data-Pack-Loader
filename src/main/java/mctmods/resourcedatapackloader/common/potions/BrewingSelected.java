package mctmods.resourcedatapackloader.common.potions;

import mctmods.resourcedatapackloader.common.recipes.RecipeRemovals;
import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;
import mctmods.resourcedatapackloader.core.util.Summary;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.brewing.BrewingRecipe;
import net.neoforged.neoforge.common.brewing.IBrewingRecipe;

final class BrewingSelected {
    private BrewingSelected() {}

    static void remove(@Nullable List<IBrewingRecipe> recipes, @Nullable List<Object> mixes) {
        int removed = 0;
        if (recipes != null) { removed += removeRecipes(recipes); }
        if (mixes != null) { removed += removeMixes(mixes); }
        if (removed > 0) { Summary.info("recipes.removed.brewing", "Removed " + removed + " brewing recipe(s)"); }
    }

    private static int removeRecipes(List<IBrewingRecipe> recipes) {
        int before = recipes.size();
        recipes.removeIf(recipe -> recipe instanceof BrewingRecipe each && RecipeRemovals.removesNamed(RecipeSelector.BREWING, inputs(each), List.of(each.getOutput())));
        return before - recipes.size();
    }

    private static int removeMixes(List<Object> mixes) {
        int before = mixes.size();
        mixes.removeIf(BrewingSelected::selected);
        return before - mixes.size();
    }

    @SuppressWarnings("unchecked") private static boolean selected(Object mix) {
        if (!(BrewingRecipes.part(mix, "from") instanceof Holder<?> from) || !(BrewingRecipes.part(mix, "to") instanceof Holder<?> to) || !(BrewingRecipes.part(mix, "ingredient") instanceof Ingredient reagent)) { return false; }
        List<ItemStack> inputs = new ArrayList<>(Arrays.asList(reagent.getItems()));
        inputs.add(potion((Holder<Potion>) from));
        return RecipeRemovals.removesNamed(RecipeSelector.BREWING, inputs, List.of(potion((Holder<Potion>) to)));
    }

    private static ItemStack potion(Holder<Potion> type) {
        ItemStack stack = new ItemStack(Items.POTION);
        stack.set(DataComponents.POTION_CONTENTS, new PotionContents(type));
        return stack;
    }

    static List<ItemStack> inputs(BrewingRecipe recipe) {
        List<ItemStack> inputs = new ArrayList<>(Arrays.asList(recipe.getInput().getItems()));
        inputs.addAll(Arrays.asList(recipe.getIngredient().getItems()));
        return inputs;
    }
}
