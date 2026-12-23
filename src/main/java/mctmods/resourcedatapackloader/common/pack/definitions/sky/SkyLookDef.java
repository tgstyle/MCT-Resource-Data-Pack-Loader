package mctmods.resourcedatapackloader.common.pack.definitions.sky;

import net.minecraft.resources.ResourceLocation;
import java.util.List;
import javax.annotation.Nullable;

public record SkyLookDef(boolean sampleFog, float fogDensity, float fogGroundWeight, int lightSkyColor, int lightBlockColor, float skyFactor, float cloudSpeed, List<CloudLayer> cloudLayers, float sunBrightness, float moonBrightness, @Nullable Heat heat, int snowColor, int waterFogColor, int lavaFogColor, int starColor, float starTwinkle, int lightningColor, @Nullable Skybox skybox, @Nullable Aurora aurora, boolean rainbow, String rainbowGate, float fogDimsSky, int sunColor, int sunAuraColor, float sunAuraSize, float sunAuraHorizon, int sunLineCount, float sunLineStart, float sunLineLength, float sunLineWidth, int sunLineColor, int grassTint, int foliageTint, int birchTint, int nightVisionColor, int tintMode, boolean nightVisionFog) {
    public static final int UNSET = -1;
    public static final int MULTIPLY = 0;
    public static final int OVERLAY = 1;
    public static final int ABSOLUTE = 2;
    public static final float AURA_REACH = 1.5F;

    public boolean tintsPlants() { return grassTint != UNSET || foliageTint != UNSET || birchTint != UNSET; }

    public boolean tintsStars() { return starColor != UNSET || starTwinkle > 0.0F; }

    public boolean tintsLight() { return lightSkyColor != UNSET || lightBlockColor != UNSET || skyFactor < 1.0F; }

    public boolean tintsVision() { return nightVisionColor != UNSET; }

    public boolean movesClouds() { return cloudSpeed != 1.0F || !cloudLayers.isEmpty(); }

    public record CloudLayer(float height, float speed, int color) {}

    public record Skybox(@Nullable ResourceLocation panorama, List<ResourceLocation> faces, float yaw, float pitch, float roll, float spin, boolean followsTime, SkyFlip flip, String gate) {
        public boolean moves() { return yaw != 0.0F || pitch != 0.0F || roll != 0.0F || spin != 0.0F || followsTime; }
    }

    public record Aurora(int color, int topColor, float yaw, String gate) {}

    public record Heat(float strength, float minTemperature, boolean dayOnly, boolean followsWorld, float startDistance) {}
}
