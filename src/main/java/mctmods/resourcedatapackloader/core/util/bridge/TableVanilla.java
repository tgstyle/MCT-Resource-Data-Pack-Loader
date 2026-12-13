package mctmods.resourcedatapackloader.core.util.bridge;

import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;

public final class TableVanilla {
    private TableVanilla() {}

    public static IRecipe build(TableRecipe recipe) {
        NonNullList<Ingredient> ingredients = TableCells.ingredients(recipe.cells);
        if (recipe.shaped && !recipe.mirrored) { return new Unmirrored(recipe.width, recipe.height, ingredients, recipe.output.copy()); }
        if (recipe.shaped) { return new ShapedRecipes("", recipe.width, recipe.height, ingredients, recipe.output.copy()); }
        return new ShapelessRecipes("", recipe.output.copy(), ingredients);
    }

    private static final class Unmirrored extends ShapedRecipes {
        Unmirrored(int width, int height, NonNullList<Ingredient> ingredients, ItemStack output) {
            super("", width, height, ingredients, output);
        }

        @Override public boolean matches(@Nonnull InventoryCrafting inv, @Nonnull World world) {
            for (int left = 0; left <= inv.getWidth() - recipeWidth; left++) {
                for (int top = 0; top <= inv.getHeight() - recipeHeight; top++) {
                    if (fits(inv, left, top)) { return true; }
                }
            }
            return false;
        }

        private boolean fits(InventoryCrafting inv, int left, int top) {
            for (int column = 0; column < inv.getWidth(); column++) {
                for (int row = 0; row < inv.getHeight(); row++) {
                    int x = column - left;
                    int y = row - top;
                    boolean inside = x >= 0 && y >= 0 && x < recipeWidth && y < recipeHeight;
                    Ingredient wanted = inside ? recipeItems.get(x + y * recipeWidth) : Ingredient.EMPTY;
                    if (!wanted.apply(inv.getStackInRowAndColumn(column, row))) { return false; }
                }
            }
            return true;
        }
    }
}
