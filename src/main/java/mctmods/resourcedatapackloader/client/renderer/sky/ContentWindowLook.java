package mctmods.resourcedatapackloader.client.renderer.sky;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.environment.ContentTimeWindows;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyLookDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.TimeWindowDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.core.util.math.Rgb;

import javax.annotation.Nullable;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

final class ContentWindowLook {
    private static final float EASE = 0.1F;
    private static final float[] NO_WEIGHTS = new float[0];
    @Nullable private static DimensionDef held;
    private static float[] weights = NO_WEIGHTS;

    private ContentWindowLook() {}

    static void tick(@Nullable ClientLevel level) {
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

    @Nullable private static DimensionDef current(@Nullable DimensionDef def) { return held != null && def == held ? held : null; }

    static float fogDensity(@Nullable ClientLevel level, @Nullable DimensionDef def, float base) {
        float now = windowed(def, base);
        DimensionDef earlier = ContentEnvironmentFade.before();
        if (level == null || earlier == null) { return now; }
        SkyLookDef was = ContentEnvironmentFade.look();
        float from = was == null ? 0.0F : was.fogDensity();
        TimeWindowDef open = ContentTimeWindows.active(level, earlier);
        if (open != null && open.gives(TimeWindowDef.FOG_DENSITY)) { from = open.fogDensity(); }
        return Mth.lerp(ContentEnvironmentFade.progress(), from, now);
    }

    private static float windowed(@Nullable DimensionDef owner, float base) {
        DimensionDef def = current(owner);
        if (def == null) { return base; }
        float[] density = {base};
        each(def, TimeWindowDef.FOG_DENSITY, (window, weight) -> density[0] = Mth.lerp(weight, density[0], window.fogDensity()));
        return density[0];
    }

    static Vec3 fogColor(@Nullable DimensionDef owner, Vec3 base, float brightness) {
        DimensionDef def = current(owner);
        if (def == null) { return base; }
        Vec3[] color = {base};
        each(def, TimeWindowDef.FOG_COLOR, (window, weight) -> {
            if (weight <= 0.0F) { return; }
            Vec3 aim = window.sampleFog() ? ContentFogSampler.color(base) : ContentDimensionEffects.litFog(window.fogColor(), brightness);
            color[0] = color[0].add(aim.subtract(color[0]).scale(weight));
        });
        return color[0];
    }

    @Nullable static float[] sunTint(@Nullable ClientLevel level) {
        SkyLookDef look = ContentFogSampler.look(level);
        DimensionDef own = ContentDimensions.def(level);
        TimeWindowDef first = first(own, TimeWindowDef.SUN_COLOR);
        SkyLookDef was = ContentEnvironmentFade.look();
        boolean wasLit = was != null && was.sunColor() != SkyLookDef.UNSET;
        if ((look == null || look.sunColor() == SkyLookDef.UNSET) && first == null && !wasLit) { return null; }
        float[] tint = look == null || look.sunColor() == SkyLookDef.UNSET ? new float[] {1.0F, 1.0F, 1.0F, 1.0F} : rgba(look.sunColor(), 1.0F);
        if (ContentEnvironmentFade.active()) { blend(tint, wasLit ? rgba(was.sunColor(), 1.0F) : new float[] {1.0F, 1.0F, 1.0F, 1.0F}, 1.0F - ContentEnvironmentFade.progress()); }
        DimensionDef def = current(own);
        if (def == null) { return tint; }
        each(def, TimeWindowDef.SUN_COLOR, (window, weight) -> blend(tint, rgba(window.sunColor(), 1.0F), weight));
        return tint;
    }

    @Nullable static float[] aura(@Nullable ClientLevel level) {
        SkyLookDef look = ContentFogSampler.look(level);
        DimensionDef own = ContentDimensions.def(level);
        TimeWindowDef first = first(own, TimeWindowDef.SUN_AURA);
        if ((look == null || look.sunAuraColor() == SkyLookDef.UNSET) && first == null) { return null; }
        float[] aura = look == null || look.sunAuraColor() == SkyLookDef.UNSET ? rgba(first.sunAuraColor(), 0.0F) : rgba(look.sunAuraColor(), 1.0F);
        DimensionDef def = current(own);
        if (def == null) { return aura; }
        each(def, TimeWindowDef.SUN_AURA, (window, weight) -> blend(aura, rgba(window.sunAuraColor(), 1.0F), weight));
        return aura;
    }

    @Nullable private static TimeWindowDef first(@Nullable DimensionDef def, String key) { return def == null ? null : def.windows().stream().filter(window -> window.gives(key)).findFirst().orElse(null); }

    private static float[] rgba(int rgb, float alpha) { return new float[] {Rgb.red(rgb), Rgb.green(rgb), Rgb.blue(rgb), alpha}; }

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
