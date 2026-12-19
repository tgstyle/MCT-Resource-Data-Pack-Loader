package mctmods.resourcedatapackloader.core.integration.bloodarsenal;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeText;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.oredict.OreIngredient;

@SuppressWarnings("unused")
public final class BloodArsenalInputs {
    private static final String FILTER = "filter:";
    private static final String FILTER_CLASS = "arcaratus.bloodarsenal.recipe.RecipeFilter";
    private static final String ORE = "#";
    private static final String ALTERNATIVE = "\\|";

    private BloodArsenalInputs() {}

    public static Object input(String text) throws ReflectiveOperationException {
        String trimmed = text.trim();
        if (trimmed.regionMatches(true, 0, FILTER, 0, FILTER.length())) { return filter(trimmed.substring(FILTER.length())); }
        if (trimmed.startsWith(ORE)) { return trimmed.substring(ORE.length()).trim(); }
        return stack(trimmed.split(ALTERNATIVE)[0]);
    }

    private static Object filter(String text) throws ReflectiveOperationException {
        List<Ingredient> options = new ArrayList<>();
        for (String part : text.split(ALTERNATIVE)) {
            String each = part.trim();
            options.add(each.startsWith(ORE) ? new OreIngredient(each.substring(ORE.length()).trim()) : Ingredient.fromStacks(stack(each)));
        }
        Predicate<ItemStack> predicate = candidate -> {
            for (Ingredient option : options) {
                if (option.apply(candidate)) { return true; }
            }
            return false;
        };
        return AdapterReflect.create(AdapterReflect.type(FILTER_CLASS), predicate);
    }

    private static ItemStack stack(String text) {
        ItemStack stack = BridgeText.stack(text);
        if (stack.isEmpty()) { throw new IllegalArgumentException("item " + text.trim() + " is unknown"); }
        return stack;
    }
}
