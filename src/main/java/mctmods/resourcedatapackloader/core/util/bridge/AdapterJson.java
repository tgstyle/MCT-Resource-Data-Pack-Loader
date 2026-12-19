package mctmods.resourcedatapackloader.core.util.bridge;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeText;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;

public final class AdapterJson {
    private static final int DEFAULT_AMOUNT = 1000;

    private AdapterJson() {}

    @Nullable public static ItemStack item(JsonObject entry, String member, String where) {
        String text = Json.text(entry.get(member));
        if (text == null) { return fail(where, member + " must be an item"); }
        return itemText(text, where);
    }

    @Nullable public static ItemStack itemText(String text, String where) {
        try {
            ItemStack stack = BridgeText.stack(text);
            return stack.isEmpty() ? fail(where, "item " + text + " is unknown") : stack;
        }
        catch (NumberFormatException ex) { return fail(where, "item " + text + " has a meta or count that is not a number"); }
    }

    @Nullable public static Integer whole(JsonObject entry, String member, String where, int least, int most) {
        JsonElement value = entry.get(member);
        Integer number = value == null ? null : Json.whole(value, least, most);
        return number == null ? fail(where, member + " must be a whole number from " + least + " to " + most) : number;
    }

    @Nullable public static Integer wholeOr(JsonObject entry, String member, String where, int least, int most, int fallback) { return entry.has(member) ? whole(entry, member, where, least, most) : Integer.valueOf(fallback); }

    @Nullable public static List<ItemStack> outputItems(JsonObject entry, String where) {
        List<String> texts = Json.strings(entry, "outputs");
        if (texts.isEmpty()) { return fail(where, "outputs must be a list of one or more items"); }
        List<ItemStack> found = new ArrayList<>();
        for (String text : texts) {
            ItemStack stack = itemText(text, where);
            if (stack == null) { return null; }
            found.add(stack);
        }
        return found;
    }

    @Nullable public static Fluid fluid(String name) {
        Fluid fluid = FluidRegistry.getFluid(name);
        int colon = name.indexOf(':');
        return fluid == null && colon >= 0 ? FluidRegistry.getFluid(name.substring(colon + 1)) : fluid;
    }

    @Nullable public static FluidStack fluidText(JsonObject entry, String member, String where) {
        String text = Json.text(entry.get(member));
        if (text == null) { return fail(where, member + " must be a fluid"); }
        String[] parts = text.trim().split("\\s+");
        Fluid fluid = fluid(parts[0]);
        if (fluid == null || parts.length > 2) { return fail(where, "fluid " + text + " is unknown"); }
        try { return new FluidStack(fluid, parts.length == 2 ? Integer.parseInt(parts[1]) : DEFAULT_AMOUNT); }
        catch (NumberFormatException ex) { return fail(where, "fluid " + text + " has an amount that is not a number"); }
    }

    @Nullable public static FluidStack fluidAmount(JsonObject entry, String member, String amountMember, String where) {
        String name = Json.text(entry.get(member));
        Integer amount = whole(entry, amountMember, where, 1, Integer.MAX_VALUE);
        if (name == null) { return fail(where, member + " must be a fluid name"); }
        Fluid fluid = FluidRegistry.getFluid(name);
        if (fluid == null) { return fail(where, "fluid " + name + " is unknown"); }
        return amount == null ? null : new FluidStack(fluid, amount);
    }

    @Nullable public static <T> T fail(String where, String why) {
        ContentLog.LOGGER.error("{}: {}, skipping it", where, why);
        return null;
    }
}
