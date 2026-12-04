package mctmods.resourcedatapackloader.client.renderer.sky;

import mctmods.resourcedatapackloader.client.util.RainSplash;
import mctmods.resourcedatapackloader.client.util.TrueDarkness;
import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.DarknessDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.RainDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyFlip;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyHazeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyLookDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;
import mctmods.resourcedatapackloader.core.util.math.Rgb;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.event.RegisterDimensionSpecialEffectsEvent;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

public final class ContentDimensionEffects extends DimensionSpecialEffects {
    private static final double DRIFT = 0.03D;
    private static final float SKY_FLOOR = 0.35F;
    private static final float GRAY_PULL = 0.04F;
    private static final Vector3f BOSS_SHADE = new Vector3f(0.7F, 0.6F, 0.6F);
    private static final Vector3f GRAY = new Vector3f(0.75F, 0.75F, 0.75F);
    private static final DimensionSpecialEffects DAYLIT = new OverworldEffects();
    private static final List<String> WHOLE_SKY = List.of("sky.bodies", "sky.stars", "sky.sun.size", "sky.sun.tilt", "sky.sun.roll", "sky.sun.spin", "sky.moon.size", "sky.moon.tilt", "sky.moon.roll", "sky.moon.spin");
    private static final float AURA_ALPHA = 0.5F;
    private static final int AURA_STEPS = 32;
    private static final Map<DimensionTraitsDef.Sky, ContentSkyRenderer> SKIES = new IdentityHashMap<>();
    private static final Drawn NOTHING = new Drawn(null, null, null);
    private final ResourceLocation key;
    private final DimensionSpecialEffects base;
    private final Map<DimensionDef, Drawn> drawn = new IdentityHashMap<>();
    @Nullable private SkyLookDef.CloudLayer drawing;

    private ContentDimensionEffects(DimensionDef def, DimensionSpecialEffects base, float cloudHeight, SkyType skyType) {
        super(cloudHeight, base.hasGround(), skyType, base.forceBrightLightmap(), base.constantAmbientLight());
        this.key = def.key();
        this.base = base;
    }

    @Nullable private DimensionDef def() { return ContentDimensions.def(key); }

    private Drawn drawn(@Nullable DimensionDef def) { return def == null ? NOTHING : drawn.computeIfAbsent(def, Drawn::of); }

    private record Drawn(@Nullable ContentSkyRenderer sky, @Nullable RainDef rain, @Nullable ContentWeatherRenderer weather) {
        private static Drawn of(DimensionDef def) {
            RainDef rain = def.traits().rain();
            return new Drawn(def.traits().sky() == null || !drawsWholeSky(def) ? null : SKIES.computeIfAbsent(def.traits().sky(), held -> new ContentSkyRenderer(held, def.traits().moon())), rain, rain == null ? null : new ContentWeatherRenderer(rain));
        }
    }

    private static boolean drawsWholeSky(DimensionDef def) {
        if (!ContentDimensions.existing(def.key())) { return true; }
        return WHOLE_SKY.stream().anyMatch(def::gives) || def.gives("sky.moon.phases") && def.traits().moon() != null && !def.traits().moon().phases();
    }

    public static DimensionSpecialEffects existing(DimensionSpecialEffects base, @Nullable DimensionDef def) {
        if (def == null || !ContentEnvironments.hasEffects(def.key(), def) || !ContentDimensions.existing(def.key())) { return base; }
        if (def.gives("sky.surfaceWorld") && !def.surfaceWorld()) { return new ContentDimensionEffects(def, base, Float.NaN, SkyType.NONE); }
        SkyType skyType = def.gives("sky.surfaceWorld") && base.skyType() == SkyType.NONE ? SkyType.NORMAL : base.skyType();
        return new ContentDimensionEffects(def, base, def.gives("sky.cloudHeight") ? def.cloudHeight() : base.getCloudHeight(), skyType);
    }

    public static ResourceLocation sunTexture(@Nullable ClientLevel level, ResourceLocation vanilla) {
        DimensionDef def = ContentDimensions.def(level);
        return def == null || def.traits().sky() == null ? vanilla : def.traits().sky().sunTexture();
    }

    public static ResourceLocation moonTexture(@Nullable ClientLevel level, ResourceLocation vanilla) {
        DimensionDef def = ContentDimensions.def(level);
        return def == null || def.traits().moon() == null ? vanilla : def.traits().moon().texture();
    }

    public static void register(RegisterDimensionSpecialEffectsEvent event) {
        for (DimensionDef def : ContentDimensions.available()) {
            if (!ContentEnvironments.hasEffects(def.key(), def) || ContentDimensions.existing(def.key())) { continue; }
            DimensionSpecialEffects base = new OverworldEffects();
            if (def.surfaceWorld()) { event.register(def.key(), new ContentDimensionEffects(def, base, def.cloudHeight() >= 0 ? def.cloudHeight() : base.getCloudHeight(), SkyType.NORMAL)); }
            else { event.register(def.key(), new ContentDimensionEffects(def, base, Float.NaN, SkyType.NONE)); }
        }
    }

    @Nullable private SkyLookDef look() {
        DimensionDef def = def();
        return def == null ? null : def.look();
    }

    public static float sun(@Nullable ClientLevel level) {
        SkyLookDef look = ContentFogSampler.look(level);
        return look == null ? 1.0F : look.sunBrightness();
    }

    public static float moon(@Nullable ClientLevel level) {
        SkyLookDef look = ContentFogSampler.look(level);
        return look == null ? 1.0F : look.moonBrightness();
    }

    public boolean drawsLayer() { return drawing != null && !Float.isNaN(drawing.height()); }

    public int layerColor() { return drawing == null ? SkyLookDef.UNSET : drawing.color(); }

    @Override @Nonnull public Vec3 getBrightnessDependentFogColor(@Nonnull Vec3 color, float brightness) {
        DimensionDef def = def();
        SkyLookDef look = def == null ? null : def.look();
        Vec3 own = def == null || def.fogColor() < 0 ? base.getBrightnessDependentFogColor(color, brightness) : litFog(def.fogColor(), brightness);
        if (look != null && look.sampleFog()) { return ContentWindowLook.fogColor(def, ContentFogSampler.color(own), brightness); }
        DimensionDef before = ContentEnvironmentFade.before();
        if (before != null) { own = ContentEnvironmentFade.mix(before.fogColor() < 0 ? base.getBrightnessDependentFogColor(color, brightness) : litFog(before.fogColor(), brightness), own); }
        return ContentWindowLook.fogColor(def, own, brightness);
    }

    static Vec3 litFog(int rgb, float brightness) { return DAYLIT.getBrightnessDependentFogColor(Vec3.fromRGB24(rgb), brightness); }

    public static void sunHaze(@Nullable ClientLevel level, float alpha, float size, Matrix4f pose, ResourceLocation texture, SkyFlip flip) {
        int[] blend = {GL11.glGetInteger(GL14.GL_BLEND_SRC_RGB), GL11.glGetInteger(GL14.GL_BLEND_DST_RGB), GL11.glGetInteger(GL14.GL_BLEND_SRC_ALPHA), GL11.glGetInteger(GL14.GL_BLEND_DST_ALPHA)};
        float[] aura = ContentWindowLook.aura(level);
        SkyLookDef look = ContentFogSampler.look(level);
        float reach = look == null ? SkyLookDef.AURA_SIZE : look.sunAuraSize();
        float lift = look == null ? 1.0F : horizon(pose, look.sunAuraHorizon());
        if (aura != null && aura[3] > 0.0F && reach > 0.0F && lift > 0.0F) {
            aura(pose, aura, alpha * aura[3] * AURA_ALPHA * lift, size * reach);
            RenderSystem.blendFuncSeparate(blend[0], blend[1], blend[2], blend[3]);
        }
        float lineAlpha = look == null ? 0.0F : alpha * (look.sunLineColor() >>> 24) / 255.0F;
        if (look != null && look.sunLineCount() > 0 && look.sunLineLength() > 0.0F && look.sunLineWidth() > 0.0F && lineAlpha > 0.0F) {
            lines(pose, look.sunLineCount(), look.sunLineStart(), look.sunLineLength(), look.sunLineWidth(), look.sunLineColor(), lineAlpha, size);
            RenderSystem.blendFuncSeparate(blend[0], blend[1], blend[2], blend[3]);
        }
        float[] tint = ContentWindowLook.sunTint(level);
        if (tint == null) {
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, alpha);
            return;
        }
        RenderSystem.blendFunc(GlStateManager.SourceFactor.ZERO, GlStateManager.DestFactor.ONE_MINUS_SRC_COLOR);
        RenderSystem.setShaderColor(alpha, alpha, alpha, 1.0F);
        ContentSkyRenderer.quad(pose, texture, size, flip);
        RenderSystem.blendFuncSeparate(blend[0], blend[1], blend[2], blend[3]);
        RenderSystem.setShaderColor(tint[0], tint[1], tint[2], alpha);
    }

    public static void bodyHaze(SkyHazeDef haze, float alpha, float size, Matrix4f pose) {
        float lineAlpha = alpha * (haze.lineColor() >>> 24) / 255.0F;
        boolean lines = haze.lineCount() > 0 && haze.lineLength() > 0.0F && haze.lineWidth() > 0.0F && lineAlpha > 0.0F;
        boolean hazed = haze.auraColor() != SkyLookDef.UNSET && haze.auraSize() > 0.0F;
        if (!hazed && !lines) { return; }
        int[] blend = {GL11.glGetInteger(GL14.GL_BLEND_SRC_RGB), GL11.glGetInteger(GL14.GL_BLEND_DST_RGB), GL11.glGetInteger(GL14.GL_BLEND_SRC_ALPHA), GL11.glGetInteger(GL14.GL_BLEND_DST_ALPHA)};
        if (hazed) {
            float[] aura = {Rgb.red(haze.auraColor()), Rgb.green(haze.auraColor()), Rgb.blue(haze.auraColor()), horizon(pose, haze.auraHorizon())};
            if (aura[3] > 0.0F) { aura(pose, aura, alpha * aura[3] * AURA_ALPHA, size * haze.auraSize()); }
        }
        if (lines) { lines(pose, haze.lineCount(), haze.lineStart(), haze.lineLength(), haze.lineWidth(), haze.lineColor(), lineAlpha, size); }
        RenderSystem.blendFuncSeparate(blend[0], blend[1], blend[2], blend[3]);
    }

    private static float horizon(Matrix4f pose, float degrees) {
        if (degrees <= 0.0F) { return 1.0F; }
        Vector3f up = pose.transformDirection(0.0F, 1.0F, 0.0F, new Vector3f()).normalize();
        Camera camera = Minecraft.getInstance().gameRenderer.getMainCamera();
        new Matrix4f().rotateY((float) Math.toRadians(-camera.getYRot() - 180.0F)).rotateX((float) Math.toRadians(-camera.getXRot())).transformDirection(up);
        float elevation = (float) Math.toDegrees(Math.asin(Mth.clamp(up.y, -1.0F, 1.0F)));
        return 1.0F - Mth.clamp(Math.abs(elevation) / degrees, 0.0F, 1.0F);
    }

    private static void aura(Matrix4f pose, float[] aura, float alpha, float wide) {
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.defaultBlendFunc();
        BufferBuilder buffer = SkyMesh.begin(VertexFormat.Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
        buffer.vertex(pose, 0.0F, SkyMesh.SIZE, 0.0F).color(aura[0], aura[1], aura[2], alpha).endVertex();
        for (int step = 0; step <= AURA_STEPS; step++) {
            float at = step * ((float) Math.PI * 2.0F) / AURA_STEPS;
            buffer.vertex(pose, Mth.cos(at) * wide, SkyMesh.SIZE, Mth.sin(at) * wide).color(aura[0], aura[1], aura[2], 0.0F).endVertex();
        }
        BufferUploader.drawWithShader(buffer.end());
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
    }

    private static void lines(Matrix4f pose, int count, float start, float length, float width, int argb, float alpha, float size) {
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.defaultBlendFunc();
        float red = Rgb.channel(argb, 16);
        float green = Rgb.channel(argb, 8);
        float blue = Rgb.channel(argb, 0);
        float half = size * width / 2.0F;
        BufferBuilder buffer = SkyMesh.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        for (int line = 0; line < count; line++) {
            float at = line * (float) Math.PI * 2.0F / count;
            float dx = Mth.cos(at);
            float dz = Mth.sin(at);
            float near = size * start / Math.max(Math.abs(dx), Math.abs(dz));
            float far = near + size * length;
            float sideX = -dz * half;
            float sideZ = dx * half;
            buffer.vertex(pose, dx * near + sideX, SkyMesh.SIZE, dz * near + sideZ).color(red, green, blue, alpha).endVertex();
            buffer.vertex(pose, dx * near - sideX, SkyMesh.SIZE, dz * near - sideZ).color(red, green, blue, alpha).endVertex();
            buffer.vertex(pose, dx * far - sideX, SkyMesh.SIZE, dz * far - sideZ).color(red, green, blue, 0.0F).endVertex();
            buffer.vertex(pose, dx * far + sideX, SkyMesh.SIZE, dz * far + sideZ).color(red, green, blue, 0.0F).endVertex();
        }
        BufferUploader.drawWithShader(buffer.end());
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
    }

    @Override public float getCloudHeight() {
        SkyLookDef.CloudLayer layer = drawing;
        if (layer != null && !Float.isNaN(layer.height())) { return layer.height(); }
        float own = super.getCloudHeight();
        DimensionDef def = def();
        if (Float.isNaN(own) || def == null) { return own; }
        return ContentDimensions.existing(key) && !def.gives("sky.cloudHeight") ? base.getCloudHeight() : def.cloudHeight();
    }

    @Override public void adjustLightmapColors(@Nonnull ClientLevel level, float partialTicks, float skyDarken, float blockLightRedFlicker, float skyLight, int pixelX, int pixelY, @Nonnull Vector3f colors) {
        base.adjustLightmapColors(level, partialTicks, skyDarken, blockLightRedFlicker, skyLight, pixelX, pixelY, colors);
        SkyLookDef look = look();
        if (look != null && look.tintsLight() && !forceBrightLightmap()) { tint(look, level, partialTicks, skyDarken, blockLightRedFlicker, skyLight, pixelX, colors); }
    }

    private static void tint(SkyLookDef look, ClientLevel level, float partialTicks, float skyDarken, float blockLightRedFlicker, float skyLight, int pixelX, Vector3f colors) {
        DarknessDef dark = TrueDarkness.of(level);
        float block = TrueDarkness.table(dark, level.dimensionType().ambientLight(), LightTexture.getBrightness(level.dimensionType(), pixelX)) * blockLightRedFlicker;
        float sky = skyLight * look.skyFactor();
        float skyRed = sky * Mth.lerp(SKY_FLOOR, skyDarken, 1.0F);
        float blockGreen = block * ((block * 0.6F + 0.4F) * 0.6F + 0.4F);
        float blockBlue = block * (block * block * 0.6F + 0.4F);
        colors.set(skyRed * channel(look.lightSkyColor(), 16) + block * channel(look.lightBlockColor(), 16), skyRed * channel(look.lightSkyColor(), 8) + blockGreen * channel(look.lightBlockColor(), 8),
                sky * channel(look.lightSkyColor(), 0) + blockBlue * channel(look.lightBlockColor(), 0));
        if (dark == null) { colors.lerp(GRAY, GRAY_PULL); }
        float darken = Minecraft.getInstance().gameRenderer.getDarkenWorldAmount(partialTicks);
        if (darken > 0.0F) { colors.lerp(new Vector3f(colors).mul(BOSS_SHADE), darken); }
    }

    private static float channel(int rgb, int shift) { return rgb == SkyLookDef.UNSET ? 1.0F : Rgb.channel(rgb, shift); }

    @Override public boolean isFoggyAt(int x, int z) {
        DimensionDef def = def();
        return (def == null || (ContentDimensions.existing(key) && !def.gives("sky.showFog"))) && base.isFoggyAt(x, z);
    }

    @Override @Nullable public float[] getSunriseColor(float timeOfDay, float partialTicks) {
        DimensionDef def = def();
        if (def != null && !def.sunriseColors()) { return null; }
        return base.getSunriseColor(timeOfDay, partialTicks);
    }

    @Override public boolean renderSky(@Nonnull ClientLevel level, int ticks, float partialTick, @Nonnull PoseStack poseStack, @Nonnull Camera camera, @Nonnull Matrix4f projectionMatrix, boolean isFoggy, @Nonnull Runnable setupFog) {
        DimensionDef def = def();
        if (def != null && (!def.renderSky() || (def.showFog() && skyType() == SkyType.END))) { return true; }
        ContentSkyRenderer sky = drawn(def).sky();
        if (sky == null) { return base.renderSky(level, ticks, partialTick, poseStack, camera, projectionMatrix, isFoggy, setupFog); }
        sky.render(level, partialTick, poseStack, camera, projectionMatrix, isFoggy, setupFog);
        return true;
    }

    @Override public boolean renderClouds(@Nonnull ClientLevel level, int ticks, float partialTick, @Nonnull PoseStack poseStack, double camX, double camY, double camZ, @Nonnull Matrix4f projectionMatrix) {
        DimensionDef def = def();
        if (def != null && !def.renderClouds()) { return true; }
        SkyLookDef look = def == null ? null : def.look();
        if (drawing != null || look == null || !look.movesClouds()) { return base.renderClouds(level, ticks, partialTick, poseStack, camX, camY, camZ, projectionMatrix); }
        LevelRenderer renderer = Minecraft.getInstance().levelRenderer;
        double drift = (ticks + partialTick) * DRIFT;
        List<SkyLookDef.CloudLayer> layers = look.cloudLayers().isEmpty() ? List.of(new SkyLookDef.CloudLayer(Float.NaN, look.cloudSpeed(), SkyLookDef.UNSET)) : look.cloudLayers();
        try {
            for (SkyLookDef.CloudLayer layer : layers) {
                drawing = layer;
                renderer.renderClouds(poseStack, projectionMatrix, partialTick, camX + (layer.speed() - 1.0D) * drift, camY, camZ);
            }
        }
        finally { drawing = null; }
        return true;
    }

    @Override public boolean renderSnowAndRain(@Nonnull ClientLevel level, int ticks, float partialTick, @Nonnull LightTexture lightTexture, double camX, double camY, double camZ) {
        DimensionDef def = def();
        if (def != null && !def.renderWeather()) { return true; }
        ContentWeatherRenderer weather = drawn(def).weather();
        if (weather == null) { return base.renderSnowAndRain(level, ticks, partialTick, lightTexture, camX, camY, camZ); }
        weather.render(level, ticks, partialTick, lightTexture, camX, camY, camZ);
        return true;
    }

    @Override public boolean tickRain(@Nonnull ClientLevel level, int ticks, @Nonnull Camera camera) {
        RainDef rain = drawn(def()).rain();
        if (rain == null) { return base.tickRain(level, ticks, camera); }
        RainSplash.tick(level, rain, ticks, camera);
        return true;
    }
}
