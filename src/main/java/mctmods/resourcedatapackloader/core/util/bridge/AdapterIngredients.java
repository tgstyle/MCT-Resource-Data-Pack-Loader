package mctmods.resourcedatapackloader.core.util.bridge;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.OreIngredient;

public final class AdapterIngredients {
    private AdapterIngredients() {}

    @Nullable public static Ingredient ingredient(String text, String where) {
        String trimmed = text.trim();
        if (trimmed.startsWith("#")) {
            String ore = trimmed.substring(1);
            return OreDictionary.getOres(ore, false).isEmpty() ? AdapterJson.fail(where, "ore name " + ore + " has no items") : new OreIngredient(ore);
        }
        ItemStack stack = AdapterJson.itemText(trimmed, where);
        return stack == null ? null : Ingredient.fromStacks(stack);
    }
}
