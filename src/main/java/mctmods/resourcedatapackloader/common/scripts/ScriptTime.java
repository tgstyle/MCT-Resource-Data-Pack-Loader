package mctmods.resourcedatapackloader.common.scripts;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ScriptTime {
    private static final Pattern TEXT = Pattern.compile("(\\d+(?:\\.\\d+)?|\\.\\d+)(ms|s)");
    private static final BigDecimal TICKS_PER_SECOND = BigDecimal.valueOf(20);

    private ScriptTime() {}

    public static int ticks(Object delay) {
        if (delay instanceof Number) { return ((Number) delay).intValue(); }
        Matcher match = delay instanceof CharSequence ? TEXT.matcher((CharSequence) delay) : null;
        if (match == null || !match.matches()) {
            throw new IllegalArgumentException("A script gives the time " + (delay instanceof CharSequence ? "\"" + delay + "\"" : String.valueOf(delay)) + ", which is neither a number of ticks nor text such as \"500ms\" or \"1.5s\", so nothing is done");
        }
        BigDecimal seconds = new BigDecimal(match.group(1));
        if (match.group(2).equals("ms")) { seconds = seconds.movePointLeft(3); }
        BigDecimal ticks = seconds.multiply(TICKS_PER_SECOND).setScale(0, RoundingMode.CEILING);
        if (ticks.compareTo(BigDecimal.valueOf(Integer.MAX_VALUE)) > 0) { return Integer.MAX_VALUE; }
        return Math.max(1, ticks.intValue());
    }
}
