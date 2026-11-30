package mctmods.resourcedatapackloader.common.util.world;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.level.Level;

public final class DayPhase {
    public static final String ALWAYS = "always";
    public static final String DAY = "day";
    public static final String NIGHT = "night";
    public static final List<String> NAMES = List.of(ALWAYS, DAY, NIGHT);
    private static final long TICKS = 24000L;
    private static final long DAY_END = 12000L;
    private static final long NIGHT_START = 13000L;
    private static final long NIGHT_END = 23000L;

    private DayPhase() {}

    public static boolean holds(String when, @Nullable Level level) {
        if (when.equals(ALWAYS)) { return true; }
        if (level == null) { return false; }
        long time = Math.floorMod(level.getOverworldClockTime(), TICKS);
        return when.equals(DAY) ? time <= DAY_END : time >= NIGHT_START && time <= NIGHT_END;
    }
}
