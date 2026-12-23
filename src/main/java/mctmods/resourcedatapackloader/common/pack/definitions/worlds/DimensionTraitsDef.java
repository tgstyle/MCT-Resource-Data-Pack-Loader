package mctmods.resourcedatapackloader.common.pack.definitions.worlds;

import mctmods.resourcedatapackloader.common.pack.definitions.sky.AmbienceDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.RainDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyEventDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyHazeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyPoseDef;
import mctmods.resourcedatapackloader.common.util.entity.Immunity;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class DimensionTraitsDef {
    public static final long VANILLA_DAY = 24000L;
    public static final long NO_DAY = 0L;
    public static final float VANILLA_SUN = 30.0F;
    public static final float VANILLA_MOON = 20.0F;
    public static final ResourceLocation VANILLA_SUN_TEXTURE = new ResourceLocation("textures/environment/sun.png");
    public static final ResourceLocation VANILLA_MOON_TEXTURE = new ResourceLocation("textures/environment/moon_phases.png");

    public static boolean inWindow(long tick, long from, long to, boolean endInclusive) {
        boolean beforeEnd = endInclusive ? tick <= to : tick < to;
        return from <= to ? tick >= from && beforeEnd : tick >= from || beforeEnd;
    }

    public final double gravity;
    public final double fallDamage;
    public final double arrowGravity;
    public final long dayLength;
    public final boolean precipitation;
    public final boolean lightning;
    public final boolean snow;
    public final boolean freeze;
    public final boolean alwaysRain;
    @Nullable public final Cycle cycle;
    @Nullable public final RainDef rain;
    @Nullable public final Sky sky;
    @Nullable public final Moon moon;
    @Nullable public final AmbienceDef ambience;
    @Nullable public final DarkDamage darkDamage;
    public final List<SkyEventDef> skyEvents;

    public DimensionTraitsDef(double gravity, double fallDamage, double arrowGravity, long dayLength, boolean precipitation, boolean lightning, boolean snow, boolean freeze, boolean alwaysRain, @Nullable Cycle cycle, @Nullable RainDef rain,
                              @Nullable Sky sky, @Nullable Moon moon, @Nullable AmbienceDef ambience, @Nullable DarkDamage darkDamage, List<SkyEventDef> skyEvents) {
        this.gravity = gravity;
        this.fallDamage = fallDamage;
        this.arrowGravity = arrowGravity;
        this.dayLength = dayLength;
        this.precipitation = precipitation;
        this.lightning = lightning;
        this.snow = snow;
        this.freeze = freeze;
        this.alwaysRain = alwaysRain;
        this.cycle = cycle;
        this.rain = rain;
        this.sky = sky;
        this.moon = moon;
        this.ambience = ambience;
        this.darkDamage = darkDamage;
        this.skyEvents = skyEvents;
    }

    public static final class Moon {
        public final ResourceLocation texture;
        public final float size;
        public final float tilt;
        public final SkyPoseDef pose;
        public final boolean phases;

        public Moon(ResourceLocation texture, float size, float tilt, SkyPoseDef pose, boolean phases) {
            this.texture = texture;
            this.size = size;
            this.tilt = tilt;
            this.pose = pose;
            this.phases = phases;
        }
    }

    public static final class Cycle {
        public final int rainMin;
        public final int rainMax;
        public final int clearMin;
        public final int clearMax;
        public final float strength;
        public final int thunderMin;
        public final int thunderMax;
        public final int calmMin;
        public final int calmMax;
        public final float thunderStrength;

        public Cycle(int[] rain, int[] clear, float strength, int[] thunder, int[] calm, float thunderStrength) {
            this.rainMin = rain[0];
            this.rainMax = rain[1];
            this.clearMin = clear[0];
            this.clearMax = clear[1];
            this.strength = strength;
            this.thunderMin = thunder[0];
            this.thunderMax = thunder[1];
            this.calmMin = calm[0];
            this.calmMax = calm[1];
            this.thunderStrength = thunderStrength;
        }
    }

    public static final class Sky {
        public final ResourceLocation sunTexture;
        public final float sunSize;
        public final float sunTilt;
        public final SkyPoseDef sunPose;
        public final String sunGate;
        @Nullable public final List<Body> bodies;
        public final int starCount;
        public final float starSize;

        public Sky(ResourceLocation sunTexture, float sunSize, float sunTilt, SkyPoseDef sunPose, String sunGate, @Nullable List<Body> bodies, int starCount, float starSize) {
            this.sunGate = sunGate;
            this.sunTexture = sunTexture;
            this.sunSize = sunSize;
            this.sunTilt = sunTilt;
            this.sunPose = sunPose;
            this.bodies = bodies;
            this.starCount = starCount;
            this.starSize = starSize;
        }
    }

    public static final class Body {
        public final ResourceLocation texture;
        public final float size;
        public final float angle;
        public final float tilt;
        public final boolean followsTime;
        public final SkyPoseDef pose;
        @Nullable public final String ringBody;
        public final String gate;
        public static final float UNSET_BRIGHTNESS = -1.0F;
        public final float brightness;
        @Nullable public final SkyHazeDef haze;

        public Body(ResourceLocation texture, float size, float angle, float tilt, boolean followsTime, SkyPoseDef pose, @Nullable String ringBody, String gate, float brightness, @Nullable SkyHazeDef haze) {
            this.brightness = brightness;
            this.haze = haze;
            this.pose = pose;
            this.ringBody = ringBody;
            this.gate = gate;
            this.texture = texture;
            this.size = size;
            this.angle = angle;
            this.tilt = tilt;
            this.followsTime = followsTime;
        }
    }

    public static final class DarkDamage {
        public final float damage;
        public final int interval;
        public final float brightness;
        public final Immunity immunity;

        public DarkDamage(float damage, int interval, float brightness, Immunity immunity) {
            this.damage = damage;
            this.interval = interval;
            this.brightness = brightness;
            this.immunity = immunity;
        }
    }
}
