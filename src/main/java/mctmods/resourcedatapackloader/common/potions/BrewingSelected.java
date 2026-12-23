package mctmods.resourcedatapackloader.common.potions;

import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionType;
import net.minecraft.potion.PotionUtils;
import net.minecraftforge.common.brewing.BrewingOreRecipe;
import net.minecraftforge.common.brewing.BrewingRecipe;
import net.minecraftforge.common.brewing.IBrewingRecipe;

final class BrewingSelected {
    static final String TYPE = "minecraft:brewing";

    private BrewingSelected() {}

    static int remove(List<RecipeSelector> selectors) {
        if (!typed(selectors)) { return 0; }
        return removeRecipes(selectors) + removeMixes(selectors);
    }

    private static boolean typed(List<RecipeSelector> selectors) {
        for (RecipeSelector selector : selectors) {
            if (selector.selectsNamedType(TYPE)) { return true; }
        }
        return false;
    }

    private static int removeRecipes(List<RecipeSelector> selectors) {
        List<IBrewingRecipe> recipes = BrewingRecipes.recipes();
        int removed = 0;
        for (int i = recipes.size() - 1; i >= 0; i--) {
            IBrewingRecipe recipe = recipes.get(i);
            List<ItemStack> inputs = new ArrayList<>();
            List<ItemStack> outputs = new ArrayList<>();
            if (unread(recipe, inputs, outputs) || spared(selectors, inputs, outputs)) { continue; }
            recipes.remove(i);
            int at = i;
            BrewingRecipes.changed(() -> recipes.add(Math.min(at, recipes.size()), recipe));
            removed++;
        }
        return removed;
    }

    private static int removeMixes(List<RecipeSelector> selectors) {
        List<Object> mixes = BrewingRecipes.mixes();
        if (mixes == null) { return 0; }
        int removed = 0;
        for (int i = mixes.size() - 1; i >= 0; i--) {
            Object mix = mixes.get(i);
            BrewingRecipes.Mix parts = BrewingRecipes.mixOf(mix);
            if (parts == null || !(parts.input.get() instanceof PotionType) || !(parts.output.get() instanceof PotionType)) { continue; }
            List<ItemStack> inputs = new ArrayList<>();
            Collections.addAll(inputs, parts.reagent.getMatchingStacks());
            inputs.add(potion((PotionType) parts.input.get()));
            if (spared(selectors, inputs, Collections.singletonList(potion((PotionType) parts.output.get())))) { continue; }
            mixes.remove(i);
            int at = i;
            BrewingRecipes.changed(() -> mixes.add(Math.min(at, mixes.size()), mix));
            removed++;
        }
        return removed;
    }

    private static ItemStack potion(PotionType type) { return PotionUtils.addPotionToItemStack(new ItemStack(Items.POTIONITEM), type); }

    static boolean unread(IBrewingRecipe recipe, List<ItemStack> inputs, List<ItemStack> outputs) {
        if (recipe instanceof BrewingRecipe) {
            BrewingRecipe each = (BrewingRecipe) recipe;
            inputs.add(each.getInput());
            inputs.add(each.getIngredient());
            outputs.add(each.getOutput());
            return false;
        }
        if (recipe instanceof BrewingOreRecipe) {
            BrewingOreRecipe each = (BrewingOreRecipe) recipe;
            inputs.add(each.getInput());
            inputs.addAll(each.getIngredient());
            outputs.add(each.getOutput());
            return false;
        }
        return true;
    }

    private static boolean spared(List<RecipeSelector> selectors, List<ItemStack> inputs, List<ItemStack> outputs) {
        for (RecipeSelector selector : selectors) {
            if (selector.selectsNamedEntry(TYPE, inputs, outputs)) { return false; }
        }
        return true;
    }
}
