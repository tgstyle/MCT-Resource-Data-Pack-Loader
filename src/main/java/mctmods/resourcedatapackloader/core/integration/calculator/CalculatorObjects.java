package mctmods.resourcedatapackloader.core.integration.calculator;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraftforge.oredict.OreDictionary;

final class CalculatorObjects {
    private static final String MOD = "sonar.calculator.mod.Calculator";
    private static final String ORE_STACK = "sonar.core.recipes.RecipeOreStack";
    private static final String CHAMBER_OUTPUT = "sonar.calculator.mod.common.recipes.ExtractionChamberRecipes$ExtractionChamberOutput";
    private static final int ANY_DAMAGE = 32767;

    private CalculatorObjects() {}

    @Nullable static Object input(String text, String where) throws ReflectiveOperationException {
        String trimmed = text.trim();
        if (!trimmed.startsWith("#")) { return stack(trimmed, where); }
        String body = trimmed.substring(1);
        int star = body.indexOf('*');
        String ore = (star < 0 ? body : body.substring(0, star)).trim();
        int count = 1;
        if (star >= 0) {
            try { count = Integer.parseInt(body.substring(star + 1).trim()); }
            catch (NumberFormatException ex) { return AdapterJson.fail(where, "ore count in " + text + " is not a number"); }
            if (count < 1) { return AdapterJson.fail(where, "ore count in " + text + " must be at least 1"); }
        }
        if (OreDictionary.getOres(ore, false).isEmpty()) { return AdapterJson.fail(where, "ore name " + ore + " has no items"); }
        return count == 1 ? ore : AdapterReflect.create(AdapterReflect.type(ORE_STACK), ore, count);
    }

    @Nullable private static ItemStack stack(String text, String where) {
        int brace = text.indexOf('{');
        if (brace < 0) { return AdapterJson.itemText(text, where); }
        ItemStack stack = AdapterJson.itemText(text.substring(0, brace).trim(), where);
        if (stack == null) { return null; }
        try { stack.setTagCompound(JsonToNBT.getTagFromJson(text.substring(brace))); }
        catch (NBTException ex) { return AdapterJson.fail(where, "the NBT in " + text + " is not valid: " + ex.getMessage()); }
        return stack;
    }

    static Object extractionOutput(boolean damaged) throws ReflectiveOperationException {
        Item circuit = (Item) Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(MOD), damaged ? "circuitDamaged" : "circuitDirty"));
        return AdapterReflect.create(AdapterReflect.type(CHAMBER_OUTPUT), new ItemStack(circuit, 1, ANY_DAMAGE));
    }
}
