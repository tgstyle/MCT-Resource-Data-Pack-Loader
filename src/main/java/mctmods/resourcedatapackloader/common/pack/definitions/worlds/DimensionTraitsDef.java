package mctmods.resourcedatapackloader.common.pack.definitions.worlds;

import mctmods.resourcedatapackloader.common.pack.definitions.sky.AmbienceDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.RainDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyEventDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyHazeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyPoseDef;
import mctmods.resourcedatapackloader.common.util.entity.Immunity;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.SharedConstants;
import net.minecraft.resources.Identifier;

public record DimensionTraitsDef(double gravity, double fallDamage, double arrowGravity, long dayLength, boolean precipitation, boolean lightning, boolean snow, boolean freeze, boolean alwaysRain,
                                 @Nullable Cycle cycle, @Nullable RainDef rain, @Nullable Sky sky, @Nullable Moon moon, @Nullable AmbienceDef ambience, @Nullable DarkDamage darkDamage, List<SkyEventDef> skyEvents) {
    public static final long VANILLA_DAY = SharedConstants.TICKS_PER_GAME_DAY;
    public static final float VANILLA_SUN = 30.0F;
    public static final float VANILLA_MOON = 20.0F;
    public static final DimensionTraitsDef DEFAULTS = new DimensionTraitsDef(-1.0D, -1.0D, -1.0D, VANILLA_DAY, true, true, true, true, false, null, null, null, null, null, null, List.of());

    public static boolean inWindow(long tick, long from, long to, boolean endInclusive) {
        boolean beforeEnd = endInclusive ? tick <= to : tick < to;
        return from <= to ? tick >= from && beforeEnd : tick >= from || beforeEnd;
    }

    public record Cycle(int rainMin, int rainMax, int clearMin, int clearMax, float strength, int thunderMin, int thunderMax, int calmMin, int calmMax, float thunderStrength) {}

    public record Sky(Identifier sunTexture, float sunSize, float sunTilt, SkyPoseDef sunPose, @Nullable String sunGate, @Nullable List<Body> bodies, int starCount, float starSize) {}

    public record Moon(@Nullable Identifier texture, float size, float tilt, SkyPoseDef pose, boolean phases) {}

    public record Body(Identifier texture, float size, float angle, float tilt, boolean followsTime, SkyPoseDef pose, @Nullable String gate, float brightness, @Nullable SkyHazeDef haze) {
        public static final float UNSET_BRIGHTNESS = -1.0F;
    }

    public record DarkDamage(float damage, int interval, float brightness, Immunity immunity) {}
}
