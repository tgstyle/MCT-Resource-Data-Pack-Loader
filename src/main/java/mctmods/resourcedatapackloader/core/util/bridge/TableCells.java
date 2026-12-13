package mctmods.resourcedatapackloader.core.util.bridge;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraftforge.oredict.OreIngredient;

public final class TableCells {
    private TableCells() {}

    public static Ingredient ingredient(@Nullable Object cell) {
        if (cell == null) { return Ingredient.EMPTY; }
        if (cell instanceof String) { return new OreIngredient((String) cell); }
        return Ingredient.fromStacks(((ItemStack) cell).copy());
    }

    public static NonNullList<Ingredient> ingredients(List<Object> cells) {
        NonNullList<Ingredient> found = NonNullList.withSize(cells.size(), Ingredient.EMPTY);
        for (int i = 0; i < cells.size(); i++) { found.set(i, ingredient(cells.get(i))); }
        return found;
    }

    @Nullable public static Object legacy(@Nullable Object cell) { return cell instanceof ItemStack ? ((ItemStack) cell).copy() : cell; }
}
