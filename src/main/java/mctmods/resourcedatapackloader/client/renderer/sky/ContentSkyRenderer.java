package mctmods.resourcedatapackloader.client.renderer.sky;

import static mctmods.resourcedatapackloader.client.renderer.sky.SkyMesh.SIZE;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyFlip;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyPoseDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Axis;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

final class ContentSkyRenderer {
    private static final ResourceLocation MOON_PHASES = ResourceLocation.withDefaultNamespace("textures/environment/moon_phases.png");
    private final DimensionTraitsDef.Sky sky;
    private final ResourceLocation moonTexture;
    private final float moonSize;
    private final float moonTilt;
    private final SkyPoseDef moonPose;
    private final boolean moonPhases;
    @Nullable private VertexBuffer skyBuffer;
    @Nullable private VertexBuffer darkBuffer;
    private final ContentStars stars;

    ContentSkyRenderer(DimensionTraitsDef.Sky sky, @Nullable DimensionTraitsDef.Moon moon) {
        this.sky = sky;
        moonTexture = moon == null ? MOON_PHASES : moon.texture();
        moonSize = moon == null ? DimensionTraitsDef.VANILLA_MOON : moon.size();
        moonTilt = moon == null ? 0.0F : moon.tilt();
        moonPose = moon == null ? SkyPoseDef.NONE : moon.pose();
        moonPhases = moon == null || moon.phases();
        stars = new ContentStars(sky.starCount(), sky.starSize(), occluders(sky, moonTexture, moonSize, moonTilt, moonPose, moonPhases));
    }

    private static SkyOccluder[] occluders(DimensionTraitsDef.Sky sky, ResourceLocation moonTexture, float moonSize, float moonTilt, SkyPoseDef moonPose, boolean moonPhases) {
        List<SkyOccluder> bodies = new ArrayList<>();
        if (sky.sunSize() > 0.0F) { bodies.add(new SkyOccluder(0.0F, rad(sky.sunTilt()), sky.sunSize(), sky.sunPose(), false, false, new ResourceLocation[] {sky.sunTexture()}, 1, 1).gated(sky.sunGate())); }
        if (sky.bodies() == null) {
            if (moonSize > 0.0F) { bodies.add(new SkyOccluder((float) Math.PI, rad(moonTilt), moonSize, moonPose, true, false, new ResourceLocation[] {moonTexture}, moonPhases ? 4 : 1, moonPhases ? 2 : 1)); }
        }
        else {
            for (DimensionTraitsDef.Body body : sky.bodies()) {
                bodies.add(new SkyOccluder(rad(body.angle()), rad(body.tilt()), body.size(), body.pose(), false, !body.followsTime(), new ResourceLocation[] {body.texture()}, 1, 1).gated(body.gate()));
            }
        }
        return bodies.toArray(new SkyOccluder[0]);
    }

    private static float rad(float degrees) { return (float) Math.toRadians(degrees); }

    void render(ClientLevel level, float partialTick, PoseStack poseStack, Camera camera, Matrix4f projection, boolean foggy, Runnable setupFog) {
        setupFog.run();
        if (foggy || hidden(camera)) { return; }
        if (skyBuffer == null || darkBuffer == null) {
            skyBuffer = upload(disc(16.0F));
            darkBuffer = upload(disc(-16.0F));
        }
        Vec3 color = ContentFogSampler.vision(level, camera.getEntity(), partialTick, level.getSkyColor(camera.getPosition(), partialTick));
        FogRenderer.levelFogColor();
        RenderSystem.depthMask(false);
        RenderSystem.setShaderColor((float) color.x, (float) color.y, (float) color.z, 1.0F);
        ShaderInstance shader = RenderSystem.getShader();
        draw(skyBuffer, poseStack, projection, shader);
        ContentSkyExtras.backdrop(level, poseStack.last().pose(), partialTick);
        RenderSystem.enableBlend();
        sunrise(level, partialTick, poseStack);
        RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        poseStack.pushPose();
        float clear = (1.0F - level.getRainLevel(partialTick)) * (1.0F - ContentFogSampler.skyDim(level));
        poseStack.mulPose(Axis.YP.rotationDegrees(-90.0F));
        float turn = level.getTimeOfDay(partialTick) * 360.0F;
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        poseStack.pushPose();
        poseStack.mulPose(Axis.XP.rotationDegrees(turn));
        double ticks = level.getGameTime() + (double) partialTick;
        if (sky.sunSize() > 0.0F && !ContentSkyGates.hides(sky.sunGate())) {
            poseStack.pushPose();
            poseStack.mulPose(Axis.ZP.rotationDegrees(sky.sunTilt()));
            poseStack.mulPose(Axis.YP.rotationDegrees(sky.sunPose().degrees(ticks)));
            ContentDimensionEffects.sunHaze(level, clear * ContentDimensionEffects.sun(level), sky.sunSize(), poseStack.last().pose(), sky.sunTexture(), sky.sunPose().flip());
            quad(poseStack.last().pose(), sky.sunTexture(), sky.sunSize(), sky.sunPose().flip());
            poseStack.popPose();
        }
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, clear * ContentDimensionEffects.moon(level));
        if (sky.bodies() == null && moonSize > 0.0F) {
            poseStack.pushPose();
            poseStack.mulPose(Axis.ZP.rotationDegrees(-moonTilt));
            poseStack.mulPose(Axis.YP.rotationDegrees(-moonPose.degrees(ticks)));
            moon(poseStack.last().pose(), moonPhases ? level.getMoonPhase() : 0);
            poseStack.popPose();
        }
        poseStack.popPose();
        if (sky.bodies() != null) {
            for (DimensionTraitsDef.Body body : sky.bodies()) {
                if (ContentSkyGates.hides(body.gate())) { continue; }
                poseStack.pushPose();
                float shine = clear * (body.brightness() == DimensionTraitsDef.Body.UNSET_BRIGHTNESS ? ContentDimensionEffects.moon(level) : body.brightness());
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, shine);
                if (body.followsTime()) { poseStack.mulPose(Axis.XP.rotationDegrees(turn)); }
                poseStack.mulPose(Axis.XP.rotationDegrees(body.angle()));
                poseStack.mulPose(Axis.ZP.rotationDegrees(body.tilt()));
                poseStack.mulPose(Axis.YP.rotationDegrees(body.pose().degrees(ticks)));
                if (body.haze() != null) {
                    ContentDimensionEffects.bodyHaze(body.haze(), shine, body.size(), poseStack.last().pose());
                    RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, shine);
                }
                quad(poseStack.last().pose(), body.texture(), body.size(), body.pose().flip());
                poseStack.popPose();
            }
        }
        float bright = level.getStarBrightness(partialTick) * clear;
        if (bright > 0.0F) {
            poseStack.pushPose();
            poseStack.mulPose(Axis.XP.rotationDegrees(turn));
            FogRenderer.setupNoFog();
            stars.draw(level, bright, poseStack.last().pose(), projection, partialTick, (float) Math.toRadians(turn));
            setupFog.run();
            poseStack.popPose();
        }
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.disableBlend();
        RenderSystem.defaultBlendFunc();
        poseStack.popPose();
        ContentSkyExtras.overlay(level, poseStack.last().pose(), partialTick);
        RenderSystem.setShaderColor(0.0F, 0.0F, 0.0F, 1.0F);
        if (camera.getEntity().getEyePosition(partialTick).y - level.getLevelData().getHorizonHeight(level) < 0.0D) {
            poseStack.pushPose();
            poseStack.translate(0.0F, 12.0F, 0.0F);
            draw(darkBuffer, poseStack, projection, shader);
            poseStack.popPose();
        }
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.depthMask(true);
    }

    private static boolean hidden(Camera camera) {
        FogType fluid = camera.getFluidInCamera();
        if (fluid == FogType.POWDER_SNOW || fluid == FogType.LAVA) { return true; }
        return camera.getEntity() instanceof LivingEntity living && (living.hasEffect(MobEffects.BLINDNESS) || living.hasEffect(MobEffects.DARKNESS));
    }

    private static void sunrise(ClientLevel level, float partialTick, PoseStack poseStack) {
        float[] glow = level.effects().getSunriseColor(level.getTimeOfDay(partialTick), partialTick);
        if (glow == null) { return; }
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        poseStack.pushPose();
        poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.sin(level.getSunAngle(partialTick)) < 0.0F ? 180.0F : 0.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
        Matrix4f pose = poseStack.last().pose();
        BufferBuilder buffer = SkyMesh.begin(VertexFormat.Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
        buffer.vertex(pose, 0.0F, SIZE, 0.0F).color(glow[0], glow[1], glow[2], glow[3]).endVertex();
        for (int step = 0; step <= 16; ++step) {
            float at = step * ((float) Math.PI * 2.0F) / 16.0F;
            float sin = Mth.sin(at);
            float cos = Mth.cos(at);
            buffer.vertex(pose, sin * 120.0F, cos * 120.0F, -cos * 40.0F * glow[3]).color(glow[0], glow[1], glow[2], 0.0F).endVertex();
        }
        BufferUploader.drawWithShader(buffer.end());
        poseStack.popPose();
    }

    private void moon(Matrix4f pose, int phase) {
        float size = moonSize;
        int columns = moonPhases ? 4 : 1;
        int rows = moonPhases ? 2 : 1;
        int column = phase % 4;
        int row = phase / 4 % 2;
        SkyFlip flip = moonPose.flip();
        float left = flip.horizontal() ? (column + 1) / (float) columns : column / (float) columns;
        float top = flip.vertical() ? (row + 1) / (float) rows : row / (float) rows;
        float right = flip.horizontal() ? column / (float) columns : (column + 1) / (float) columns;
        float bottom = flip.vertical() ? row / (float) rows : (row + 1) / (float) rows;
        RenderSystem.setShaderTexture(0, moonTexture);
        BufferBuilder buffer = SkyMesh.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        buffer.vertex(pose, -size, -SIZE, size).uv(right, bottom).endVertex();
        buffer.vertex(pose, size, -SIZE, size).uv(left, bottom).endVertex();
        buffer.vertex(pose, size, -SIZE, -size).uv(left, top).endVertex();
        buffer.vertex(pose, -size, -SIZE, -size).uv(right, top).endVertex();
        BufferUploader.drawWithShader(buffer.end());
    }

    static void quad(Matrix4f pose, ResourceLocation texture, float size, SkyFlip flip) {
        RenderSystem.setShaderTexture(0, texture);
        BufferBuilder buffer = SkyMesh.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        buffer.vertex(pose, -size, SIZE, -size).uv(flip.u(0.0F), flip.v(0.0F)).endVertex();
        buffer.vertex(pose, size, SIZE, -size).uv(flip.u(1.0F), flip.v(0.0F)).endVertex();
        buffer.vertex(pose, size, SIZE, size).uv(flip.u(1.0F), flip.v(1.0F)).endVertex();
        buffer.vertex(pose, -size, SIZE, size).uv(flip.u(0.0F), flip.v(1.0F)).endVertex();
        BufferUploader.drawWithShader(buffer.end());
    }

    private static void draw(VertexBuffer buffer, PoseStack poseStack, Matrix4f projection, @Nullable ShaderInstance shader) {
        if (shader == null) { return; }
        buffer.bind();
        buffer.drawWithShader(poseStack.last().pose(), projection, shader);
        VertexBuffer.unbind();
    }

    static VertexBuffer upload(BufferBuilder.RenderedBuffer built) {
        VertexBuffer buffer = new VertexBuffer(VertexBuffer.Usage.STATIC);
        buffer.bind();
        buffer.upload(built);
        VertexBuffer.unbind();
        return buffer;
    }

    private static BufferBuilder.RenderedBuffer disc(float height) {
        float reach = Math.signum(height) * 512.0F;
        RenderSystem.setShader(GameRenderer::getPositionShader);
        BufferBuilder buffer = SkyMesh.begin(VertexFormat.Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION);
        buffer.vertex(0.0D, height, 0.0D).endVertex();
        for (int degrees = -180; degrees <= 180; degrees += 45) {
            float at = degrees * ((float) Math.PI / 180.0F);
            buffer.vertex(reach * Mth.cos(at), height, 512.0F * Mth.sin(at)).endVertex();
        }
        return buffer.end();
    }
}
