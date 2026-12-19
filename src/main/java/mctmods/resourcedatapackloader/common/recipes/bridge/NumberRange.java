package mctmods.resourcedatapackloader.common.recipes.bridge;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

final class NumberRange {
    static final Pattern SUFFIX = Pattern.compile("@(-?\\d+(?:\\.\\d+)?)?\\.\\.(-?\\d+(?:\\.\\d+)?)?$");
    @Nullable private final Double min;
    @Nullable private final Double max;

    private NumberRange(@Nullable Double min, @Nullable Double max) {
        this.min = min;
        this.max = max;
    }

    @Nullable static NumberRange of(Matcher found) {
        Double min = found.group(1) == null ? null : Double.valueOf(found.group(1));
        Double max = found.group(2) == null ? null : Double.valueOf(found.group(2));
        if (min == null && max == null || min != null && max != null && min > max) { return null; }
        return new NumberRange(min, max);
    }

    boolean contains(double number) { return (min == null || number >= min) && (max == null || number <= max); }

    @Override public String toString() { return (min == null ? "" : trimmed(min)) + ".." + (max == null ? "" : trimmed(max)); }

    private static String trimmed(double number) { return number == Math.rint(number) ? String.valueOf((long) number) : String.valueOf(number); }
}
