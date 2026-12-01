package mctmods.resourcedatapackloader.client.renderer.sky;

import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyLookDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.core.util.math.MathUtil;

import javax.annotation.Nullable;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ContentEnvironmentFade {
    @Nullable private static DimensionDef shown;
    @Nullable private static DimensionDef before;
    private static int total;
    private static int left;

    private ContentEnvironmentFade() {}

    static void tick(@Nullable World world) {
        DimensionDef now = world == null ? null : ContentEnvironments.looked(world);
        if (now == null || shown == null || shown.id != now.id) {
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

    @Nullable public static DimensionDef before() { return before; }

    @Nullable static SkyLookDef look() { return before == null ? null : before.look; }

    static float progress() { return before == null || total <= 0 ? 1.0F : 1.0F - left / (float) total; }

    static float density(float now) {
        SkyLookDef was = look();
        return before == null ? now : MathUtil.lerp(progress(), was == null ? 0.0F : was.fogDensity, now);
    }

    public static Vec3d mix(Vec3d was, Vec3d now) { return was.add(now.subtract(was).scale(progress())); }
}
