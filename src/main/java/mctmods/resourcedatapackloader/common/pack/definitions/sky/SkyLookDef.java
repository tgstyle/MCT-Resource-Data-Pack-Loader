package mctmods.resourcedatapackloader.common.pack.definitions.sky;

import net.minecraft.resources.Identifier;
import java.util.List;
import javax.annotation.Nullable;

public record SkyLookDef(boolean sampleFog, float fogDensity, float fogGroundWeight, int lightSkyColor, int lightBlockColor, float skyFactor, float cloudSpeed, List<CloudLayer> cloudLayers, float sunBrightness, float moonBrightness, @Nullable Heat heat, int snowColor, int waterFogColor, int lavaFogColor, int starColor, float starTwinkle, int lightningColor, @Nullable Skybox skybox, @Nullable Aurora aurora, boolean rainbow, @Nullable String rainbowGate, float fogDimsSky, int sunColor, int sunAuraColor, float sunAuraSize, float sunAuraHorizon, int sunLineCount, float sunLineStart, float sunLineLength, float sunLineWidth, int sunLineColor, int grassTint, int foliageTint, int birchTint, int nightVisionColor, int tintMode, boolean nightVisionFog) {
    public static final int UNSET = -1;
    public static final int MULTIPLY = 0;
    public static final int OVERLAY = 1;
    public static final int ABSOLUTE = 2;

    public boolean tintsPlants() { return grassTint != UNSET || foliageTint != UNSET || birchTint != UNSET; }

    public boolean tintsVision() { return nightVisionColor != UNSET; }

    public boolean tintsStars() { return starColor != UNSET || starTwinkle > 0.0F; }

    public record Skybox(@Nullable Identifier panorama, List<Identifier> faces, float yaw, float pitch, float roll, float spin, SkyFlip flip, boolean followsTime, @Nullable String gate) {}

    public record Aurora(int color, int topColor, float yaw, @Nullable String gate) {}

    public record CloudLayer(float height, float speed, int color) {}

    public record Heat(float strength, float minTemperature, boolean dayOnly, boolean followsWorld, float startDistance) {}
}
