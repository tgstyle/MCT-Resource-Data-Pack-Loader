package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonElement;
import javax.annotation.Nullable;

final class BridgeNumbers {
    private BridgeNumbers() {}

    @Nullable static Object integer(ArgSpec spec, JsonElement value, Class<?> wanted, String where) {
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) { return BridgeArgs.bad(where, spec, value, "int", null); }
        double number = value.getAsDouble();
        if (number != Math.rint(number) || Math.abs(number) > Integer.MAX_VALUE) { return BridgeArgs.bad(where, spec, value, "int", null); }
        if (outside(spec, number)) { return outOfRange(spec, value, where); }
        Class<?> type = BridgeArgs.wrap(wanted);
        if (type == Byte.class) { return number < Byte.MIN_VALUE || number > Byte.MAX_VALUE ? BridgeArgs.bad(where, spec, value, "int", null) : (Object) (byte) number; }
        if (type == Short.class) { return number < Short.MIN_VALUE || number > Short.MAX_VALUE ? BridgeArgs.bad(where, spec, value, "int", null) : (Object) (short) number; }
        return type == Long.class ? (Object) (long) number : (Object) (int) number;
    }

    @Nullable static Object whole(ArgSpec spec, JsonElement value, Class<?> wanted, String where) {
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) { return BridgeArgs.bad(where, spec, value, "long", null); }
        long number;
        try { number = value.getAsBigDecimal().longValueExact(); }
        catch (ArithmeticException ex) { return BridgeArgs.bad(where, spec, value, "long", null); }
        if (outside(spec, (double) number)) { return outOfRange(spec, value, where); }
        if (BridgeArgs.wrap(wanted) != Integer.class) { return number; }
        return number < Integer.MIN_VALUE || number > Integer.MAX_VALUE ? BridgeArgs.bad(where, spec, value, "long", null) : (Object) (int) number;
    }

    @Nullable static Object decimal(ArgSpec spec, JsonElement value, Class<?> wanted, String where) {
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) { return BridgeArgs.bad(where, spec, value, "float", null); }
        if (outside(spec, value.getAsDouble())) { return outOfRange(spec, value, where); }
        return BridgeArgs.wrap(wanted) == Double.class ? (Object) value.getAsDouble() : (Object) value.getAsFloat();
    }

    private static boolean outside(ArgSpec spec, double number) {
        NumberRange range = spec.range();
        return range != null && !range.contains(number);
    }

    @Nullable private static Object outOfRange(ArgSpec spec, JsonElement value, String where) {
        ContentLog.LOGGER.error("{}: {} is {}, which is outside the range {}, skipping it", where, spec.name(), value, spec.range());
        return null;
    }
}
