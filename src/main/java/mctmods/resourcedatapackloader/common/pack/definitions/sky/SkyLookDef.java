package mctmods.resourcedatapackloader.common.pack.definitions.sky;

import net.minecraft.util.ResourceLocation;
import java.util.List;
import javax.annotation.Nullable;

public final class SkyLookDef {
    public static final int UNSET = -1;
    public static final int MULTIPLY = 0;
    public static final int OVERLAY = 1;
    public static final int ABSOLUTE = 2;
    public final boolean sampleFog;
    public final float fogDensity;
    public final float fogGroundWeight;
    public final int lightSkyColor;
    public final int lightBlockColor;
    public final float skyFactor;
    public final float cloudSpeed;
    public final List<CloudLayer> cloudLayers;
    public final float sunBrightness;
    public final float moonBrightness;
    @Nullable public final Heat heat;
    public final int snowColor;
    public final int waterFogColor;
    public final int lavaFogColor;
    public final int starColor;
    public final float starTwinkle;
    public final int lightningColor;
    @Nullable public final Skybox skybox;
    @Nullable public final Aurora aurora;
    public final boolean rainbow;
    public final String rainbowGate;
    public final float fogDimsSky;
    public final int sunColor;
    public final int sunAuraColor;
    public final float sunAuraSize;
    public final float sunAuraHorizon;
    public final int sunLineCount;
    public final float sunLineStart;
    public final float sunLineLength;
    public final float sunLineWidth;
    public final int sunLineColor;
    public final int grassTint;
    public final int foliageTint;
    public final int birchTint;
    public final int nightVisionColor;
    public final int tintMode;
    public final boolean nightVisionFog;

    public SkyLookDef(boolean sampleFog, float fogDensity, float fogGroundWeight, int lightSkyColor, int lightBlockColor, float skyFactor, float cloudSpeed, List<CloudLayer> cloudLayers, float sunBrightness, float moonBrightness, @Nullable Heat heat, int snowColor, int waterFogColor, int lavaFogColor, int starColor, float starTwinkle, int lightningColor, @Nullable Skybox skybox, @Nullable Aurora aurora, boolean rainbow, String rainbowGate, float fogDimsSky, int sunColor, int sunAuraColor, float sunAuraSize, float sunAuraHorizon, int sunLineCount, float sunLineStart, float sunLineLength, float sunLineWidth, int sunLineColor, int grassTint, int foliageTint, int birchTint, int nightVisionColor, int tintMode, boolean nightVisionFog) {
        this.sampleFog = sampleFog;
        this.fogDensity = fogDensity;
        this.fogGroundWeight = fogGroundWeight;
        this.lightSkyColor = lightSkyColor;
        this.lightBlockColor = lightBlockColor;
        this.skyFactor = skyFactor;
        this.cloudSpeed = cloudSpeed;
        this.cloudLayers = cloudLayers;
        this.sunBrightness = sunBrightness;
        this.moonBrightness = moonBrightness;
        this.heat = heat;
        this.snowColor = snowColor;
        this.waterFogColor = waterFogColor;
        this.lavaFogColor = lavaFogColor;
        this.starColor = starColor;
        this.starTwinkle = starTwinkle;
        this.lightningColor = lightningColor;
        this.skybox = skybox;
        this.aurora = aurora;
        this.rainbow = rainbow;
        this.rainbowGate = rainbowGate;
        this.fogDimsSky = fogDimsSky;
        this.sunColor = sunColor;
        this.sunAuraColor = sunAuraColor;
        this.sunAuraSize = sunAuraSize;
        this.sunAuraHorizon = sunAuraHorizon;
        this.sunLineCount = sunLineCount;
        this.sunLineStart = sunLineStart;
        this.sunLineLength = sunLineLength;
        this.sunLineWidth = sunLineWidth;
        this.sunLineColor = sunLineColor;
        this.grassTint = grassTint;
        this.foliageTint = foliageTint;
        this.birchTint = birchTint;
        this.nightVisionColor = nightVisionColor;
        this.tintMode = tintMode;
        this.nightVisionFog = nightVisionFog;
    }

    public boolean tintsPlants() { return grassTint != UNSET || foliageTint != UNSET || birchTint != UNSET; }

    public boolean tintsStars() { return starColor != UNSET || starTwinkle > 0.0F; }

    public boolean tintsLight() { return lightSkyColor != UNSET || lightBlockColor != UNSET || skyFactor < 1.0F; }

    public boolean tintsVision() { return nightVisionColor != UNSET; }

    public boolean movesClouds() { return cloudSpeed != 1.0F || !cloudLayers.isEmpty(); }

    public static final class CloudLayer {
        public final float height;
        public final float speed;
        public final int color;

        public CloudLayer(float height, float speed, int color) {
            this.height = height;
            this.speed = speed;
            this.color = color;
        }
    }

    public static final class Skybox {
        @Nullable public final ResourceLocation panorama;
        public final List<ResourceLocation> faces;
        public final float yaw;
        public final float pitch;
        public final float roll;
        public final float spin;
        public final boolean flipU;
        public final boolean flipV;
        public final boolean followsTime;
        public final String gate;

        public Skybox(@Nullable ResourceLocation panorama, List<ResourceLocation> faces, float yaw, float pitch, float roll, float spin, boolean flipU, boolean flipV, boolean followsTime, String gate) {
            this.gate = gate;
            this.panorama = panorama;
            this.faces = faces;
            this.yaw = yaw;
            this.pitch = pitch;
            this.roll = roll;
            this.spin = spin;
            this.flipU = flipU;
            this.flipV = flipV;
            this.followsTime = followsTime;
        }
    }

    public static final class Aurora {
        public final int color;
        public final int topColor;
        public final float yaw;
        public final String gate;

        public Aurora(int color, int topColor, float yaw, String gate) {
            this.gate = gate;
            this.color = color;
            this.topColor = topColor;
            this.yaw = yaw;
        }
    }

    public static final class Heat {
        public final float strength;
        public final float minTemperature;
        public final boolean dayOnly;
        public final boolean followsWorld;
        public final float startDistance;

        public Heat(float strength, float minTemperature, boolean dayOnly, boolean followsWorld, float startDistance) {
            this.strength = strength;
            this.minTemperature = minTemperature;
            this.dayOnly = dayOnly;
            this.followsWorld = followsWorld;
            this.startDistance = startDistance;
        }
    }
}
