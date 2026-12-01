package mctmods.resourcedatapackloader.client.renderer.sky;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyLookDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;

import javax.annotation.Nullable;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class ContentEnvironmentFade {
    @Nullable private static DimensionDef shown;
    @Nullable private static DimensionDef before;
    private static int total;
    private static int left;

    private ContentEnvironmentFade() {}

    static void tick(@Nullable ClientLevel level) {
        DimensionDef now = ContentDimensions.def(level);
        if (now == null || shown == null || !shown.key().equals(now.key())) {
            shown = now;
            before = null;
            return;
        }
        if (now != shown) {
            total = ContentEnvironments.fade(now, shown);
            left = total;
            before = total > 0 ? shown : null;
            shown = now;
        }
        else if (left > 0) {
            left--;
            if (left == 0) { before = null; }
        }
    }

    static boolean active() { return before != null; }

    @Nullable static DimensionDef before() { return before; }

    @Nullable static SkyLookDef look() { return before == null ? null : before.look(); }

    static float progress() { return before == null || total <= 0 ? 1.0F : 1.0F - left / (float) total; }

    static float density(float now) {
        SkyLookDef was = look();
        return before == null ? now : Mth.lerp(progress(), was == null ? 0.0F : was.fogDensity(), now);
    }

    static Vec3 mix(Vec3 was, Vec3 now) { return was.lerp(now, progress()); }
}
