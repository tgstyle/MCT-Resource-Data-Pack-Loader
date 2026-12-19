package mctmods.resourcedatapackloader.core.integration.techreborn;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.oredict.OreDictionary;

final class TechRebornJson {
    private static final String INGREDIENTS = "reborncore.api.praescriptum.ingredients.";
    private static final String INPUTS = INGREDIENTS + "input.";
    private static final String FLUID_PREFIX = "fluid:";
    private static final int BUCKET = 1000;

    private TechRebornJson() {}

    static Object unwrap(Object ingredient) throws ReflectiveOperationException { return AdapterReflect.access(AdapterReflect.type(INGREDIENTS + "Ingredient"), "ingredient").get(ingredient); }

    @Nullable static Object input(String text, String where) throws ReflectiveOperationException {
        String trimmed = text.trim();
        if (trimmed.startsWith(FLUID_PREFIX)) {
            FluidStack fluid = fluid(trimmed.substring(FLUID_PREFIX.length()), where);
            return fluid == null ? null : AdapterReflect.invoke(null, AdapterReflect.type(INPUTS + "FluidStackInputIngredient"), "of", fluid);
        }
        if (!trimmed.startsWith("#")) {
            ItemStack stack = AdapterJson.itemText(trimmed, where);
            return stack == null ? null : AdapterReflect.invoke(null, AdapterReflect.type(INPUTS + "ItemStackInputIngredient"), "of", stack);
        }
        int star = trimmed.indexOf('*');
        String ore = (star < 0 ? trimmed.substring(1) : trimmed.substring(1, star)).trim();
        Integer count = count(star < 0 ? "1" : trimmed.substring(star + 1), trimmed, where);
        if (count == null) { return null; }
        if (OreDictionary.getOres(ore, false).isEmpty()) { return AdapterJson.fail(where, "ore name " + ore + " has no items"); }
        return AdapterReflect.invoke(null, AdapterReflect.type(INPUTS + "OreDictionaryInputIngredient"), "of", ore, count);
    }

    @Nullable static FluidStack fluid(String text, String where) {
        int star = text.indexOf('*');
        String name = (star < 0 ? text : text.substring(0, star)).trim();
        Fluid fluid = AdapterJson.fluid(name);
        if (fluid == null) { return AdapterJson.fail(where, "fluid " + name + " is unknown"); }
        Integer amount = count(star < 0 ? String.valueOf(BUCKET) : text.substring(star + 1), text, where);
        return amount == null ? null : new FluidStack(fluid, amount);
    }

    @Nullable private static Integer count(String number, String text, String where) {
        try {
            int value = Integer.parseInt(number.trim());
            return value > 0 ? Integer.valueOf(value) : AdapterJson.<Integer>fail(where, text + " needs a count above zero");
        }
        catch (NumberFormatException ex) { return AdapterJson.fail(where, text + " has a count that is not a number"); }
    }
}
