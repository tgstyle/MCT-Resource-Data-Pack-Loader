package mctmods.resourcedatapackloader.client.renderer.sky;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyLookDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserSkyLook;
import mctmods.resourcedatapackloader.core.util.math.Rgb;

import com.mojang.blaze3d.shaders.FogShape;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;

public final class ContentFogSampler {
    private static final int REACH = 16;
    private static final int STEP = 4;
    private static final int INTERVAL = 20;
    private static final double EASE = 0.1D;
    private static final float NEAR = 8.0F;
    private static final float START = 0.75F;
    private static final float SHOWN_START = 0.05F;
    private static final float SHOWN_REACH = 192.0F;
    private static final float SHOWN_END = 0.5F;
    private static final float TERRAIN_MIN = 32.0F;
    @Nullable private static Vec3 target;
    @Nullable private static Vec3 current;
    @Nullable private static ResourceKey<Level> sampledIn;
    private static Vec3 shown = new Vec3(1.0D, 1.0D, 1.0D);

    private ContentFogSampler() {}

    @Nullable public static SkyLookDef look(@Nullable Level level) {
        DimensionDef def = ContentDimensions.def(level);
        return def == null ? null : def.look();
    }

    public static Vec3 color(Vec3 fallback) { return current == null ? fallback : current; }

    public static int waterFog(int biome) {
        SkyLookDef look = look(Minecraft.getInstance().level);
        return look == null || look.waterFogColor() == SkyLookDef.UNSET ? biome : look.waterFogColor();
    }

    public static int lavaFog() {
        SkyLookDef look = look(Minecraft.getInstance().level);
        return look == null ? SkyLookDef.UNSET : look.lavaFogColor();
    }

    public static int lightning() {
        SkyLookDef look = look(Minecraft.getInstance().level);
        return look == null ? SkyLookDef.UNSET : look.lightningColor();
    }

    @Nullable public static SkyLookDef visionLook(@Nullable Level level) { SkyLookDef look = look(level); return look != null && look.tintsVision() ? look : null; }

    public static boolean tintsFog(@Nullable Level level) {
        SkyLookDef look = visionLook(level);
        return look != null && look.nightVisionFog();
    }

    public static Vec3 vision(@Nullable Level level, @Nullable Entity camera, float partialTick, Vec3 own) {
        SkyLookDef look = visionLook(level);
        if (look == null || !(camera instanceof LivingEntity living) || !living.hasEffect(MobEffects.NIGHT_VISION)) { return own; }
        return own.lerp(Vec3.fromRGB24(look.nightVisionColor()), GameRenderer.getNightVisionScale(living, partialTick));
    }

    public static void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) { return; }
        Minecraft mc = Minecraft.getInstance();
        ClientLevel level = mc.level;
        Entity camera = mc.getCameraEntity();
        if (level != null && camera != null) { ContentEnvironments.view(level.getBiome(camera.blockPosition())); }
        ContentEnvironmentFade.tick(level);
        ContentWindowLook.tick(level);
        DimensionDef def = ContentDimensions.def(level);
        SkyLookDef look = def == null ? null : def.look();
        if (level == null || def == null || camera == null || !(look != null && look.sampleFog() || ContentWindowLook.samples(def))) {
            sampledIn = null;
            target = null;
            current = null;
            return;
        }
        if (!level.dimension().equals(sampledIn)) {
            sampledIn = level.dimension();
            target = null;
            current = null;
        }
        if (target == null || level.getGameTime() % INTERVAL == 0L) { target = sample(level, camera, look == null ? ContentParserSkyLook.GROUND_WEIGHT : look.fogGroundWeight()); }
        current = current == null ? target : current.add(target.subtract(current).scale(EASE));
    }

    private static Vec3 sample(ClientLevel level, Entity camera, float weight) {
        int x = Mth.floor(camera.getX());
        int z = Mth.floor(camera.getZ());
        double red = 0.0D;
        double green = 0.0D;
        double blue = 0.0D;
        int count = 0;
        for (int dx = -REACH; dx <= REACH; dx += STEP) {
            for (int dz = -REACH; dz <= REACH; dz += STEP) {
                BlockPos top = new BlockPos(x + dx, level.getHeight(Heightmap.Types.WORLD_SURFACE, x + dx, z + dz) - 1, z + dz);
                MapColor map = level.getBlockState(top).getMapColor(level, top);
                if (map == MapColor.NONE) { continue; }
                red += Rgb.red(map.col);
                green += Rgb.green(map.col);
                blue += Rgb.blue(map.col);
                count++;
            }
        }
        Vec3 sky = level.getSkyColor(camera.position(), 1.0F);
        if (count == 0) { return sky; }
        double light = level.getSkyDarken(1.0F);
        Vec3 ground = new Vec3(red / count * light, green / count * light, blue / count * light);
        return sky.scale(1.0D - weight).add(ground.scale(weight));
    }

    private static float density(@Nullable ClientLevel level, @Nullable DimensionDef def, @Nullable SkyLookDef look) { return ContentWindowLook.fogDensity(level, def, look == null ? 0.0F : look.fogDensity()); }

    public static float skyDim(@Nullable ClientLevel level) {
        DimensionDef def = ContentDimensions.def(level);
        SkyLookDef look = def == null ? null : def.look();
        if (look == null || look.fogDimsSky() <= 0.0F) { return 0.0F; }
        return look.fogDimsSky() * Mth.clamp(density(level, def, look), 0.0F, 1.0F);
    }

    public static Vec3 shownFog() { return shown; }

    public static void onFog(ViewportEvent.RenderFog event) {
        ClientLevel level = Minecraft.getInstance().level;
        DimensionDef def = ContentDimensions.def(level);
        float density = density(level, def, def == null ? null : def.look());
        if ((density <= 0.0F && (def == null || !def.showFog() || event.getMode() == FogRenderer.FogMode.FOG_SKY)) || event.getType() != FogType.NONE) { return; }
        if (event.getCamera().getEntity() instanceof LivingEntity living && (living.hasEffect(MobEffects.BLINDNESS) || living.hasEffect(MobEffects.DARKNESS))) { return; }
        if (density > 0.0F) {
            float far = event.getFarPlaneDistance();
            float end = Mth.lerp(density, far, NEAR);
            event.setNearPlaneDistance(event.getMode() == FogRenderer.FogMode.FOG_SKY ? 0.0F : end * START);
            event.setFarPlaneDistance(end);
        }
        else {
            float far = Math.max(event.getRenderer().getRenderDistance(), TERRAIN_MIN);
            event.setNearPlaneDistance(far * SHOWN_START);
            event.setFarPlaneDistance(Math.min(far, SHOWN_REACH) * SHOWN_END);
        }
        event.setFogShape(FogShape.SPHERE);
        event.setCanceled(true);
    }

    public static void onFogColor(ViewportEvent.ComputeFogColor event) {
        Level level = Minecraft.getInstance().level;
        Vec3 own = new Vec3(event.getRed(), event.getGreen(), event.getBlue());
        shown = tintsFog(level) ? vision(level, Minecraft.getInstance().getCameraEntity(), (float) event.getPartialTick(), own) : own;
        event.setRed((float) shown.x);
        event.setGreen((float) shown.y);
        event.setBlue((float) shown.z);
    }
}
