package mctmods.resourcedatapackloader.core.integration.enderio;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;

import com.google.common.collect.Table;
import com.google.gson.JsonObject;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;
import net.minecraftforge.fluids.FluidStack;

final class EnderIoAdjust {
    private static final String[] TABLE_FIELDS = {"inputFluidStacks", "outputFluidStacks"};

    private EnderIoAdjust() {}

    static void apply(String machine, JsonObject entry, Object added) throws ReflectiveOperationException {
        switch (machine) {
            case "alloying": alloying(entry, added); break;
            case "sagmilling": sagmilling(entry, added); break;
            case "slicing": slicing(entry, added); break;
            case "grinding": grinding(entry, added); break;
            case "fermenting": fermenting(entry, added); break;
            default: break;
        }
    }

    private static void alloying(JsonObject entry, Object added) throws ReflectiveOperationException {
        Double exp = EnderIoXmlWriter.decimal(entry, "exp");
        if (exp == null || exp <= 1) { return; }
        writeExp(added, exp.floatValue());
    }

    private static void writeExp(Object added, float exp) throws ReflectiveOperationException {
        Object outputs = EnderIoReflect.call(added, "getOutputs");
        for (int i = 0; i < Array.getLength(outputs); i++) { EnderIoReflect.write(Array.get(outputs, i), "exp", exp); }
    }

    private static void sagmilling(JsonObject entry, Object added) throws ReflectiveOperationException {
        String level = EnderIoXmlWriter.level(entry);
        if (level == null) { return; }
        Class<?> type = EnderIoReflect.type("recipe.RecipeLevel");
        String name = level.toUpperCase(Locale.ROOT);
        for (Object constant : type.getEnumConstants()) {
            if (((Enum<?>) constant).name().equals(name)) { EnderIoReflect.write(added, "recipeLevel", constant); }
        }
    }

    private static void slicing(JsonObject entry, Object added) throws ReflectiveOperationException {
        Double xp = EnderIoXmlWriter.decimal(entry, "xp");
        if (xp != null && xp > 0) { writeExp(added, xp.floatValue()); }
        int count = EnderIoXmlWriter.inputCount(entry);
        Object recipe = EnderIoReflect.read(added, "recipe");
        if (recipe == null) { return; }
        Object[] inputs = (Object[]) EnderIoReflect.read(recipe, "inputs");
        if (inputs != null && count < inputs.length) { EnderIoReflect.write(recipe, "inputs", Arrays.copyOf(inputs, count)); }
    }

    private static void fermenting(JsonObject entry, Object added) throws ReflectiveOperationException {
        FluidStack in = AdapterJson.fluidText(entry, "inputFluid", "vat");
        FluidStack out = AdapterJson.fluidText(entry, "outputFluid", "vat");
        if (in == null || out == null) { return; }
        for (Object input : (Object[]) EnderIoReflect.call(added, "getInputs")) {
            FluidStack fluid = (FluidStack) EnderIoReflect.call(input, "getFluidInput");
            if (fluid != null) { fluid.amount = in.amount; }
        }
        for (Object output : (Object[]) EnderIoReflect.call(added, "getOutputs")) {
            FluidStack fluid = (FluidStack) EnderIoReflect.call(output, "getFluidOutput");
            if (fluid != null) { fluid.amount = out.amount; }
        }
        for (String table : TABLE_FIELDS) {
            Table<?, ?, FluidStack> cells = ReflectionUtil.cast(EnderIoReflect.read(added, table));
            if (cells == null) { continue; }
            int amount = table.startsWith("input") ? in.amount : out.amount;
            for (FluidStack fluid : cells.values()) { fluid.amount = amount; }
        }
    }

    private static void grinding(JsonObject entry, Object added) throws ReflectiveOperationException {
        EnderIoReflect.call(added, "setChanceMultiplier", EnderIoXmlWriter.multiplier(entry, "chance"));
        EnderIoReflect.call(added, "setPowerMultiplier", EnderIoXmlWriter.multiplier(entry, "power"));
        EnderIoReflect.call(added, "setGrindingMultiplier", EnderIoXmlWriter.multiplier(entry, "grinding"));
    }
}
