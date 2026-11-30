package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.common.recipes.TransferRecipe;

import javax.annotation.Nonnull;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IStackHelper;
import mezz.jei.api.recipe.VanillaRecipeCategoryUid;
import mezz.jei.api.recipe.wrapper.ICraftingRecipeWrapper;
import mezz.jei.api.recipe.wrapper.IShapedCraftingRecipeWrapper;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.crafting.IShapedRecipe;

class JEITransferRecipe implements ICraftingRecipeWrapper {
    private final TransferRecipe recipe;
    private final IStackHelper stacks;

    private JEITransferRecipe(TransferRecipe recipe, IStackHelper stacks) {
        this.recipe = recipe;
        this.stacks = stacks;
    }

    static void register(IModRegistry registry) {
        IStackHelper stacks = registry.getJeiHelpers().getStackHelper();
        registry.handleRecipes(TransferRecipe.class, recipe -> recipe.bare() instanceof IShapedRecipe ? new Shaped(recipe, stacks, (IShapedRecipe) recipe.bare()) : new JEITransferRecipe(recipe, stacks), VanillaRecipeCategoryUid.CRAFTING);
    }

    @Override public void getIngredients(@Nonnull IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, stacks.expandRecipeItemStackInputs(recipe.getIngredients()));
        ingredients.setOutput(VanillaTypes.ITEM, recipe.getRecipeOutput());
    }

    @Override public ResourceLocation getRegistryName() { return recipe.getRegistryName(); }

    private static final class Shaped extends JEITransferRecipe implements IShapedCraftingRecipeWrapper {
        private final IShapedRecipe shape;

        private Shaped(TransferRecipe recipe, IStackHelper stacks, IShapedRecipe shape) {
            super(recipe, stacks);
            this.shape = shape;
        }

        @Override public int getWidth() { return shape.getRecipeWidth(); }

        @Override public int getHeight() { return shape.getRecipeHeight(); }
    }
}
