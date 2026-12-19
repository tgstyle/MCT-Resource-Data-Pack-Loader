package mctmods.resourcedatapackloader.core.integration.enderio;

import com.google.gson.JsonObject;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

final class EnderIoAdjust {
    private EnderIoAdjust() {}

    static void apply(String machine, JsonObject entry, Object added) throws ReflectiveOperationException {
        switch (machine) {
            case "alloying": alloying(entry, added); break;
            case "sagmilling": sagmilling(entry, added); break;
            case "slicing": slicing(entry, added); break;
            case "grinding": grinding(entry, added); break;
            default: break;
        }
    }

    private static void alloying(JsonObject entry, Object added) throws ReflectiveOperationException {
        Double exp = EnderIoXmlWriter.decimal(entry, "exp");
        if (exp == null || exp <= 1) { return; }
        Object outputs = EnderIoReflect.call(added, "getOutputs");
        for (int i = 0; i < Array.getLength(outputs); i++) { EnderIoReflect.write(Array.get(outputs, i), "exp", exp.floatValue()); }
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
        int count = EnderIoXmlWriter.inputCount(entry);
        Object recipe = EnderIoReflect.read(added, "recipe");
        if (recipe == null) { return; }
        Object[] inputs = (Object[]) EnderIoReflect.read(recipe, "inputs");
        if (inputs != null && count < inputs.length) { EnderIoReflect.write(recipe, "inputs", Arrays.copyOf(inputs, count)); }
    }

    private static void grinding(JsonObject entry, Object added) throws ReflectiveOperationException {
        EnderIoReflect.call(added, "setChanceMultiplier", EnderIoXmlWriter.multiplier(entry, "chance"));
        EnderIoReflect.call(added, "setPowerMultiplier", EnderIoXmlWriter.multiplier(entry, "power"));
        EnderIoReflect.call(added, "setGrindingMultiplier", EnderIoXmlWriter.multiplier(entry, "grinding"));
    }
}
