package mctmods.resourcedatapackloader.core.integration.betterwithmods;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeText;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.oredict.OreIngredient;

@SuppressWarnings("unused") public final class BetterWithModsIngredients {
    private static final String STACK_INGREDIENT = "betterwithmods.util.StackIngredient";

    private BetterWithModsIngredients() {}

    public static Ingredient counted(String text) throws ReflectiveOperationException {
        String trimmed = text.trim();
        String ore = ItemSelection.oreName(trimmed);
        if (ore != null) {
            int star = ore.lastIndexOf('*');
            String name = star < 0 ? ore : ore.substring(0, star).trim();
            int count = star < 0 ? 1 : Integer.parseInt(ore.substring(star + 1).trim());
            return stacked(count, new OreIngredient(name));
        }
        ItemStack stack = BridgeText.stack(trimmed);
        if (stack.isEmpty()) { throw new IllegalArgumentException("no item for " + trimmed); }
        int count = stack.getCount();
        stack.setCount(1);
        return stacked(count, Ingredient.fromStacks(stack));
    }

    private static Ingredient stacked(int count, Ingredient ingredient) throws ReflectiveOperationException {
        return (Ingredient) AdapterReflect.invoke(null, AdapterReflect.type(STACK_INGREDIENT), "fromIngredient", count, ingredient);
    }
}
