package mctmods.resourcedatapackloader.client.renderer.sky;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.environment.ContentTimeWindows;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyHazeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyLookDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.TimeWindowDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;

import java.util.function.ToIntFunction;
import javax.annotation.Nullable;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class ContentWindowLook {
    private static final float EASE = 0.1F;
    private static final float AURA_ALPHA = 0.5F;
    private static final int WHITE = 0xFFFFFF;
    private static final float[] NO_WEIGHTS = new float[0];
    @Nullable private static DimensionDef held;
    private static float[] weights = NO_WEIGHTS;

    private ContentWindowLook() {}

    static void tick(@Nullable Level level) {
        DimensionDef def = ContentDimensions.def(level);
        if (level == null || def == null || def.windows().isEmpty()) {
            held = null;
            weights = NO_WEIGHTS;
            return;
        }
        TimeWindowDef active = ContentTimeWindows.active(level, def);
        boolean arrived = def != held;
        if (arrived) {
            held = def;
            weights = new float[def.windows().size()];
        }
        for (int index = 0; index < weights.length; index++) {
            float aim = def.windows().get(index) == active ? 1.0F : 0.0F;
            weights[index] = arrived ? aim : Mth.lerp(EASE, weights[index], aim);
        }
    }

    static boolean samples(DimensionDef def) { return def.windows().stream().anyMatch(TimeWindowDef::sampleFog); }

    @Nullable private static DimensionDef current(@Nullable Level level) { return held != null && ContentDimensions.def(level) == held ? held : null; }

    static float fogDensity(@Nullable Level level, float base) {
        float now = windowed(level, base);
        DimensionDef earlier = ContentEnvironmentFade.before();
        if (level == null || earlier == null) { return now; }
        SkyLookDef was = ContentEnvironmentFade.look();
        float from = was == null ? 0.0F : was.fogDensity();
        TimeWindowDef open = ContentTimeWindows.active(level, earlier);
        if (open != null && open.gives(TimeWindowDef.FOG_DENSITY)) { from = open.fogDensity(); }
        return Mth.lerp(ContentEnvironmentFade.progress(), from, now);
    }

    private static float windowed(@Nullable Level level, float base) {
        DimensionDef def = current(level);
        if (def == null) { return base; }
        float[] density = {base};
        each(def, TimeWindowDef.FOG_DENSITY, (window, weight) -> density[0] = Mth.lerp(weight, density[0], window.fogDensity()));
        return density[0];
    }

    static boolean colorsFog(@Nullable Level level) {
        DimensionDef def = current(level);
        if (def == null) { return false; }
        for (int index = 0; index < weights.length; index++) {
            if (weights[index] > 0.0F && def.windows().get(index).gives(TimeWindowDef.FOG_COLOR)) { return true; }
        }
        return false;
    }

    static Vec3 fogColor(@Nullable Level level, Vec3 base, Vec3 sampled, float sunAngle) {
        DimensionDef def = current(level);
        if (def == null) { return base; }
        float daylight = Math.clamp(Mth.cos(sunAngle * Mth.DEG_TO_RAD) * 2.0F + 0.5F, 0.0F, 1.0F);
        Vec3[] color = {base};
        each(def, TimeWindowDef.FOG_COLOR, (window, weight) -> {
            if (weight <= 0.0F) { return; }
            Vec3 aim = window.sampleFog() ? sampled : lit(window.fogColor(), daylight);
            color[0] = color[0].add(aim.subtract(color[0]).scale(weight));
        });
        return color[0];
    }

    private static Vec3 lit(int rgb, float daylight) { return new Vec3(ARGB.redFloat(rgb) * (daylight * 0.94F + 0.06F), ARGB.greenFloat(rgb) * (daylight * 0.94F + 0.06F), ARGB.blueFloat(rgb) * (daylight * 0.91F + 0.09F)); }

    @Nullable public static float[] sunTint(@Nullable Level level) {
        SkyLookDef look = ContentFogSampler.look(level);
        boolean based = look != null && look.sunColor() != SkyLookDef.UNSET;
        SkyLookDef was = ContentEnvironmentFade.look();
        boolean wasLit = was != null && was.sunColor() != SkyLookDef.UNSET;
        if (!based && first(level, TimeWindowDef.SUN_COLOR) == null && !wasLit) { return null; }
        float[] tint = rgba(based ? look.sunColor() : WHITE, 1.0F);
        if (ContentEnvironmentFade.active()) { blend(tint, rgba(wasLit ? was.sunColor() : WHITE, 1.0F), 1.0F - ContentEnvironmentFade.progress()); }
        blendWindows(level, tint, TimeWindowDef.SUN_COLOR, TimeWindowDef::sunColor);
        return tint;
    }

    @Nullable static float[] aura(@Nullable Level level, float alpha, float sunHeight) {
        SkyLookDef look = ContentFogSampler.look(level);
        TimeWindowDef first = first(level, TimeWindowDef.SUN_AURA);
        boolean based = look != null && look.sunAuraColor() != SkyLookDef.UNSET;
        if (!based && first == null || look != null && look.sunAuraSize() <= 0.0F) { return null; }
        float[] aura = based ? rgba(look.sunAuraColor(), 1.0F) : rgba(first.sunAuraColor(), 0.0F);
        blendWindows(level, aura, TimeWindowDef.SUN_AURA, TimeWindowDef::sunAuraColor);
        aura[3] *= alpha * AURA_ALPHA * nearHorizon(look, sunHeight);
        return aura;
    }

    @Nullable static float[] bodyAura(SkyHazeDef haze, float alpha, float sunHeight) {
        if (haze.auraColor() == SkyLookDef.UNSET || haze.auraSize() <= 0.0F) { return null; }
        float[] aura = rgba(haze.auraColor(), 1.0F);
        aura[3] *= alpha * AURA_ALPHA * nearHorizon(haze.auraHorizon(), sunHeight);
        return aura[3] > 0.0F ? aura : null;
    }

    static boolean lined(@Nullable SkyLookDef look, float fade) { return look != null && lined(look.sunLineCount(), look.sunLineLength(), look.sunLineWidth(), look.sunLineColor(), fade); }

    static boolean lined(int count, float length, float width, int argb, float fade) { return count > 0 && length > 0.0F && width > 0.0F && ARGB.alphaFloat(argb) * fade > 0.0F; }

    static float[] lineColor(SkyLookDef look, float fade) { return lineColor(look.sunLineColor(), fade); }

    static float[] lineColor(int argb, float fade) { return new float[] {ARGB.redFloat(argb), ARGB.greenFloat(argb), ARGB.blueFloat(argb), ARGB.alphaFloat(argb) * fade}; }

    static Matrix4f auraPlaced(@Nullable Level level, Matrix4f placed) {
        SkyLookDef look = ContentFogSampler.look(level);
        return auraScaled(placed, look == null ? ContentSkyShapes.AURA_REACH : look.sunAuraSize());
    }

    static Matrix4f auraScaled(Matrix4f placed, float auraSize) {
        float scale = auraSize / ContentSkyShapes.AURA_REACH;
        return new Matrix4f(placed).scale(scale, 1.0F, scale);
    }

    private static float nearHorizon(@Nullable SkyLookDef look, float sunHeight) { return nearHorizon(look == null ? 0.0F : look.sunAuraHorizon(), sunHeight); }

    private static float nearHorizon(float horizon, float sunHeight) {
        if (horizon <= 0.0F) { return 1.0F; }
        float elevation = (float) Math.toDegrees(Math.asin(Math.clamp(sunHeight, -1.0F, 1.0F)));
        return 1.0F - Math.clamp(Math.abs(elevation) / horizon, 0.0F, 1.0F);
    }

    @Nullable private static TimeWindowDef first(@Nullable Level level, String key) {
        DimensionDef def = ContentDimensions.def(level);
        return def == null ? null : def.windows().stream().filter(window -> window.gives(key)).findFirst().orElse(null);
    }

    private static void blendWindows(@Nullable Level level, float[] color, String key, ToIntFunction<TimeWindowDef> read) {
        DimensionDef def = current(level);
        if (def == null) { return; }
        each(def, key, (window, weight) -> blend(color, rgba(read.applyAsInt(window), 1.0F), weight));
    }

    private static float[] rgba(int rgb, float alpha) { return new float[] {ARGB.redFloat(rgb), ARGB.greenFloat(rgb), ARGB.blueFloat(rgb), alpha}; }

    private static void each(DimensionDef def, String key, WindowStep step) {
        for (int index = 0; index < weights.length; index++) {
            TimeWindowDef window = def.windows().get(index);
            if (window.gives(key)) { step.apply(window, weights[index]); }
        }
    }

    private interface WindowStep { void apply(TimeWindowDef window, float weight); }

    private static void blend(float[] color, float[] aim, float weight) {
        for (int channel = 0; channel < color.length; channel++) { color[channel] = Mth.lerp(weight, color[channel], aim[channel]); }
    }
}
