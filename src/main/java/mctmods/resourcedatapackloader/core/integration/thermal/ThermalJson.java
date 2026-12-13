package mctmods.resourcedatapackloader.core.integration.thermal;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeText;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

final class ThermalJson {
    private static final int DEFAULT_AMOUNT = 1000;

    private ThermalJson() {}

    @Nullable static ItemStack item(JsonObject entry, String member, String where) {
        String text = Json.text(entry.get(member));
        if (text == null) { return fail(where, member + " must be an item"); }
        try {
            ItemStack stack = BridgeText.stack(text);
            return stack.isEmpty() ? fail(where, "item " + text + " is unknown") : stack;
        }
        catch (NumberFormatException ex) { return fail(where, "item " + text + " has a meta or count that is not a number"); }
    }

    @Nullable static FluidStack fluid(JsonObject entry, String member, String where) {
        String text = Json.text(entry.get(member));
        if (text == null) { return fail(where, member + " must be a fluid"); }
        String[] parts = text.trim().split("\\s+");
        Fluid fluid = find(parts[0]);
        if (fluid == null || parts.length > 2) { return fail(where, "fluid " + text + " is unknown"); }
        try { return new FluidStack(fluid, parts.length == 2 ? Integer.parseInt(parts[1]) : DEFAULT_AMOUNT); }
        catch (NumberFormatException ex) { return fail(where, "fluid " + text + " has an amount that is not a number"); }
    }

    @Nullable static String fluidName(JsonObject entry, String where) {
        String text = Json.text(entry.get("input"));
        Fluid fluid = text == null ? null : find(text.trim());
        return fluid == null ? fail(where, "input must be a fluid name") : fluid.getName();
    }

    @Nullable static Integer number(JsonObject entry, String member, String where) {
        JsonElement value = entry.get(member);
        if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) { return fail(where, member + " must be a whole number"); }
        double number = value.getAsDouble();
        return number == Math.rint(number) ? Integer.valueOf((int) number) : fail(where, member + " must be a whole number");
    }

    @Nullable static IBlockState state(JsonObject entry, String member, String where) {
        String text = Json.text(entry.get(member));
        IBlockState state = text == null ? null : ContentStates.parse(text.trim(), where);
        return state == null ? fail(where, member + " must be a block like modid:name or modid:name:meta") : state;
    }

    @Nullable static <T> T fail(String where, String why) {
        ContentLog.LOGGER.error("{}: {}, skipping it", where, why);
        return null;
    }

    @Nullable private static Fluid find(String name) {
        Fluid fluid = FluidRegistry.getFluid(name);
        int colon = name.indexOf(':');
        return fluid == null && colon >= 0 ? FluidRegistry.getFluid(name.substring(colon + 1)) : fluid;
    }
}
