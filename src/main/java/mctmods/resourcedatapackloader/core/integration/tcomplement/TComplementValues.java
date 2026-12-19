package mctmods.resourcedatapackloader.core.integration.tcomplement;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.oredict.OreDictionary;

final class TComplementValues {
    static final String REGISTRY = "knightminer.tcomplement.library.TCompRegistry";
    static final String MELTING = "slimeknights.tconstruct.library.smeltery.MeltingRecipe";
    private static final String MATCH = "slimeknights.mantle.util.RecipeMatch";

    private TComplementValues() {}

    @Nullable static Object match(@Nullable String text, int count, String where) throws ReflectiveOperationException {
        if (text == null) { return AdapterJson.fail(where, "an input must be an item or a #ore name"); }
        String trimmed = text.trim();
        Class<?> type = AdapterReflect.type(MATCH);
        if (!trimmed.startsWith("#")) {
            ItemStack stack = AdapterJson.itemText(trimmed, where);
            return stack == null ? null : AdapterReflect.invoke(null, type, "of", stack, count);
        }
        String ore = trimmed.substring(1);
        return OreDictionary.getOres(ore, false).isEmpty() ? AdapterJson.fail(where, "ore name " + ore + " has no items") : AdapterReflect.invoke(null, type, "of", ore, count);
    }

    @Nullable static FluidStack fluidText(JsonObject entry, String member, String where) {
        String text = Json.text(entry.get(member));
        String[] parts = text == null ? new String[0] : text.trim().split("\\s+");
        Fluid fluid = parts.length == 0 ? null : FluidRegistry.getFluid(parts[0]);
        if (fluid == null && parts.length > 0 && parts[0].indexOf(':') >= 0) { fluid = FluidRegistry.getFluid(parts[0].substring(parts[0].indexOf(':') + 1)); }
        if (fluid == null || parts.length > 2) { return AdapterJson.fail(where, member + " must be a known fluid name with an optional amount"); }
        try { return new FluidStack(fluid, parts.length == 2 ? Integer.parseInt(parts[1]) : 1000); }
        catch (NumberFormatException ex) { return AdapterJson.fail(where, member + " has an amount that is not a number"); }
    }

    @Nullable static Integer temperature(JsonObject entry, String where, int fluidTemperature) throws ReflectiveOperationException {
        if (entry.has("time")) {
            Integer time = AdapterJson.whole(entry, "time", where, 1, Integer.MAX_VALUE);
            return time == null ? null : (Integer) AdapterReflect.invoke(null, AdapterReflect.type(MELTING), "calcTemperature", fluidTemperature, time);
        }
        Integer given = AdapterJson.wholeOr(entry, "temperature", where, -299, Integer.MAX_VALUE - 300, 0);
        return given == null ? null : given + 300;
    }

    static Object read(Object target, String name) throws ReflectiveOperationException { return AdapterReflect.access(target.getClass(), name).get(target); }

    static List<Object> stacks(Object match) throws ReflectiveOperationException { return new ArrayList<>((List<?>) AdapterReflect.call(match, "getInputs")); }
}
