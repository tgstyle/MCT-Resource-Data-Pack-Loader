package mctmods.resourcedatapackloader.client.renderer.sky;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyFlip;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyPoseDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.texture.TextureHandle;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Vector4f;

public final class ContentSkyRenderer {
    private static final Identifier[] MOONS = Stream.of("full_moon", "waning_gibbous", "third_quarter", "waning_crescent", "new_moon", "waxing_crescent", "first_quarter", "waxing_gibbous").map(name -> Identifier.withDefaultNamespace("textures/environment/celestial/moon/" + name + ".png")).toArray(Identifier[]::new);
    private static final Map<DimensionTraitsDef.Sky, ContentSkyRenderer> RENDERERS = new IdentityHashMap<>();
    private static final int PHASES = 8;
    private static final float[] UNTINTED = {1.0F, 1.0F, 1.0F};
    private static final GpuBuffer[] QUADS = new GpuBuffer[SkyFlip.values().length];
    private static final GpuBuffer[] PHASE_QUADS = new GpuBuffer[SkyFlip.values().length];
    private final RenderSystem.AutoStorageIndexBuffer quadIndices = RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS);
    private final DimensionTraitsDef.Sky sky;
    private final ContentStars stars;
    @Nullable private final Identifier moonTexture;
    private final float moonSize;
    private final float moonTilt;
    private final SkyPoseDef moonPose;
    private final boolean moonPhases;
    private final float[] offsets;

    private ContentSkyRenderer(DimensionTraitsDef.Sky sky, @Nullable DimensionTraitsDef.Moon moon) {
        this.sky = sky;
        this.moonTexture = moon == null ? null : moon.texture();
        this.moonSize = moon == null ? DimensionTraitsDef.VANILLA_MOON : moon.size();
        this.moonTilt = moon == null ? 0.0F : moon.tilt();
        this.moonPose = moon == null ? SkyPoseDef.NONE : moon.pose();
        this.moonPhases = moon == null || moon.phases();
        SkyOccluder[] bodies = occluders();
        this.offsets = new float[bodies.length];
        this.stars = new ContentStars(sky.starCount(), sky.starSize(), bodies);
    }

    @Nullable public static ContentSkyRenderer of(@Nullable ClientLevel level) {
        DimensionDef def = level == null ? null : ContentDimensions.def(level);
        DimensionTraitsDef.Sky sky = def == null ? null : def.traits().sky();
        return sky == null ? null : RENDERERS.computeIfAbsent(sky, held -> new ContentSkyRenderer(held, def.traits().moon()));
    }

    private SkyOccluder[] occluders() {
        List<SkyOccluder> bodies = new ArrayList<>();
        if (sky.sunSize() > 0.0F) { bodies.add(new SkyOccluder((float) Math.toRadians(sky.sunTilt()), sky.sunSize(), sky.sunPose(), false, false, new Identifier[] {sky.sunTexture()}, 1, 1).gated(sky.sunGate())); }
        if (sky.bodies() == null) {
            if (moonSize > 0.0F) { bodies.add(moonTexture == null ? new SkyOccluder((float) Math.toRadians(moonTilt), moonSize, moonPose, true, false, MOONS, 1, 1) : new SkyOccluder((float) Math.toRadians(moonTilt), moonSize, moonPose, true, false, new Identifier[] {moonTexture}, moonPhases ? 4 : 1, moonPhases ? 2 : 1)); }
        }
        else {
            for (DimensionTraitsDef.Body body : sky.bodies()) { bodies.add(new SkyOccluder((float) Math.toRadians(body.tilt()), body.size(), body.pose(), false, !body.followsTime(), new Identifier[] {body.texture()}, 1, 1).gated(body.gate())); }
        }
        return bodies.toArray(new SkyOccluder[0]);
    }

    private float[] angles(float sunAngle, float moonAngle, float starAngle) {
        int at = 0;
        if (sky.sunSize() > 0.0F) { offsets[at++] = quantized(sunAngle - starAngle); }
        if (sky.bodies() == null) {
            if (moonSize > 0.0F) { offsets[at] = quantized(moonAngle - starAngle); }
        }
        else {
            for (DimensionTraitsDef.Body body : sky.bodies()) { offsets[at++] = body.followsTime() ? quantized(sunAngle - starAngle + (float) Math.toRadians(body.angle())) : quantized((float) Math.toRadians(body.angle()) - Math.round(starAngle * 1.0E3F) / 1.0E3F); }
        }
        return offsets;
    }

    private static float quantized(float angle) { return Math.round(Mth.positiveModulo(angle, Mth.TWO_PI) * 1.0E4F) / 1.0E4F; }

    @SuppressWarnings("resource") public void prepare(float sunAngle, float moonAngle, float starAngle, float starBrightness) {
        for (SkyFlip flip : SkyFlip.values()) {
            if (QUADS[flip.ordinal()] == null) { QUADS[flip.ordinal()] = corners(flip); }
            if (PHASE_QUADS[flip.ordinal()] == null) { PHASE_QUADS[flip.ordinal()] = phases(flip); }
        }
        stars.hide(angles(sunAngle, moonAngle, starAngle));
        stars.prepare();
        if (starBrightness > 0.0F) { stars.retime(); }
        TextureManager textures = Minecraft.getInstance().getTextureManager();
        if (sky.sunSize() > 0.0F) { textures.getTexture(sky.sunTexture()); }
        if (moonTexture != null) { textures.getTexture(moonTexture); }
        else if (moonPose.flip() != SkyFlip.NONE) {
            for (Identifier texture : MOONS) { textures.getTexture(texture); }
        }
        if (sky.bodies() == null) { return; }
        for (DimensionTraitsDef.Body body : sky.bodies()) {
            textures.getTexture(body.texture());
            if (body.haze() != null) { ContentSkyExtras.prepareBody(body.haze()); }
        }
    }

    public void render(RenderPass renderPass, PoseStack poseStack, float sunAngle, float moonAngle, float starAngle, int phase, float rainBrightness, float starBrightness, Consumer<PoseStack> moon) {
        poseStack.pushPose();
        double ticks = ContentSkyShapes.ticks();
        poseStack.rotateDegrees(Axis.YP, -90.0F);
        poseStack.pushPose();
        poseStack.rotate(Axis.XP, sunAngle);
        poseStack.rotateDegrees(Axis.ZP, sky.sunTilt());
        poseStack.rotateDegrees(Axis.YP, sky.sunPose().degrees(ticks));
        if (sky.sunSize() > 0.0F && !ContentSkyGates.hides(sky.sunGate())) { sun(renderPass, poseStack, rainBrightness * ContentFogSampler.sun(Minecraft.getInstance().level)); }
        poseStack.popPose();
        float lit = rainBrightness * (1.0F - ContentFogSampler.skyDim(Minecraft.getInstance().level));
        if (sky.bodies() == null) {
            if (moonSize > 0.0F) {
                poseStack.pushPose();
                poseStack.rotate(Axis.XP, moonAngle);
                poseStack.rotateDegrees(Axis.ZP, moonTilt);
                poseStack.rotateDegrees(Axis.YP, moonPose.degrees(ticks));
                if (moonTexture != null && moonPhases) { draw(renderPass, poseStack, moonTexture, moonSize, UNTINTED, lit, PHASE_QUADS[moonPose.flip().ordinal()], Math.floorMod(phase, PHASES) * 4); }
                else if (moonTexture != null) { draw(renderPass, poseStack, moonTexture, moonSize, UNTINTED, lit, QUADS[moonPose.flip().inverse().ordinal()], 0); }
                else if (moonPose.flip() != SkyFlip.NONE || !moonPhases) { quad(renderPass, poseStack, MOONS[moonPhases ? Math.floorMod(phase, PHASES) : 0], moonSize, rainBrightness * ContentFogSampler.moon(Minecraft.getInstance().level), QUADS[moonPose.flip().inverse().ordinal()]); }
                else {
                    poseStack.scale(moonSize / DimensionTraitsDef.VANILLA_MOON, 1.0F, moonSize / DimensionTraitsDef.VANILLA_MOON);
                    moon.accept(poseStack);
                }
                poseStack.popPose();
            }
        }
        else {
            for (DimensionTraitsDef.Body body : sky.bodies()) {
                if (ContentSkyGates.hides(body.gate())) { continue; }
                poseStack.pushPose();
                if (body.followsTime()) { poseStack.rotate(Axis.XP, sunAngle); }
                poseStack.rotateDegrees(Axis.XP, body.angle());
                poseStack.rotateDegrees(Axis.ZP, body.tilt());
                poseStack.rotateDegrees(Axis.YP, body.pose().degrees(ticks));
                float shine = body.brightness() < 0.0F ? rainBrightness * ContentFogSampler.moon(Minecraft.getInstance().level) : lit * body.brightness();
                if (body.haze() != null) { ContentSkyExtras.underBody(renderPass, poseStack, body.size(), shine, body.haze(), sunHeight(poseStack, sunAngle)); }
                quad(renderPass, poseStack, body.texture(), body.size(), shine, QUADS[body.pose().flip().ordinal()]);
                poseStack.popPose();
            }
        }
        if (starBrightness > 0.0F) {
            poseStack.pushPose();
            poseStack.rotate(Axis.XP, starAngle);
            stars.draw(renderPass, poseStack, starBrightness);
            poseStack.popPose();
        }
        poseStack.popPose();
    }

    private float sunHeight(PoseStack poseStack, float sunAngle) {
        poseStack.pushPose();
        poseStack.rotate(Axis.XP, sunAngle);
        poseStack.rotateDegrees(Axis.ZP, sky.sunTilt());
        float height = ContentSkyShapes.height(poseStack);
        poseStack.popPose();
        return height;
    }

    private void sun(RenderPass renderPass, PoseStack poseStack, float rainBrightness) {
        GpuBuffer vertices = QUADS[sky.sunPose().flip().ordinal()];
        float[] tint = ContentSkyExtras.underSun(renderPass, poseStack, sky.sunSize(), rainBrightness, Minecraft.getInstance().getTextureManager().getTexture(sky.sunTexture()), vertices);
        draw(renderPass, poseStack, sky.sunTexture(), sky.sunSize(), tint == null ? UNTINTED : tint, rainBrightness, vertices, 0);
    }

    private void quad(RenderPass renderPass, PoseStack poseStack, Identifier texture, float size, float rainBrightness, @Nullable GpuBuffer vertices) { draw(renderPass, poseStack, texture, size, UNTINTED, rainBrightness, vertices, 0); }

    private void draw(RenderPass renderPass, PoseStack poseStack, Identifier texture, float size, float[] tint, float rainBrightness, @Nullable GpuBuffer vertices, int baseVertex) {
        if (vertices == null) { return; }
        TextureHandle image = Minecraft.getInstance().getTextureManager().getTexture(texture);
        Matrix4fStack modelView = RenderSystem.getModelViewStack();
        modelView.pushMatrix();
        modelView.mul(poseStack.last().pose());
        modelView.translate(0.0F, ContentSkyShapes.SIZE, 0.0F);
        modelView.scale(size, 1.0F, size);
        GpuBufferSlice transforms = RenderSystem.getDynamicUniforms().writeTransform(new Matrix4f(modelView), new Vector4f(tint[0], tint[1], tint[2], rainBrightness));
        modelView.popMatrix();
        renderPass.pushDebugGroup(() -> "RDPL sky body");
        renderPass.setPipeline(RenderSystem.getCompiledPipeline(RenderPipelines.sky(new RenderPipelines.SkyParameters(SkyRenderer.SkyElement.CELESTIAL)), renderPass.activeSubpass()));
        RenderSystem.bindDefaultUniforms(renderPass);
        renderPass.setUniform("DynamicTransforms", transforms);
        renderPass.setUniform("Sampler0", image.textureView(), image.sampler());
        renderPass.setVertexBuffer(0, vertices.slice());
        renderPass.setIndexBuffer(quadIndices.getBuffer(6), quadIndices.type());
        renderPass.drawIndexed(6, 1, 0, baseVertex, 0);
        renderPass.popDebugGroup();
    }

    private static GpuBuffer phases(SkyFlip flip) {
        try (ByteBufferBuilder bytes = ByteBufferBuilder.exactlySized(PHASES * 4 * DefaultVertexFormat.POSITION_TEX.getVertexSize())) {
            BufferBuilder buffer = new BufferBuilder(bytes, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX);
            for (int phase = 0; phase < PHASES; phase++) {
                float u0 = (phase % 4) * 0.25F;
                float v0 = phase < 4 ? 0.0F : 0.5F;
                float left = flip.horizontal() ? u0 : u0 + 0.25F;
                float right = flip.horizontal() ? u0 + 0.25F : u0;
                float top = flip.vertical() ? v0 : v0 + 0.5F;
                float bottom = flip.vertical() ? v0 + 0.5F : v0;
                buffer.addVertex(-1.0F, 0.0F, -1.0F).setUv(left, top);
                buffer.addVertex(1.0F, 0.0F, -1.0F).setUv(right, top);
                buffer.addVertex(1.0F, 0.0F, 1.0F).setUv(right, bottom);
                buffer.addVertex(-1.0F, 0.0F, 1.0F).setUv(left, bottom);
            }
            try (MeshData mesh = buffer.buildOrThrow()) { return RenderSystem.getDevice().createBuffer(() -> "RDPL moon phases", GpuBuffer.USAGE_VERTEX, mesh.vertexBuffer()); }
        }
    }

    private static GpuBuffer corners(SkyFlip flip) {
        try (ByteBufferBuilder bytes = ByteBufferBuilder.exactlySized(4 * DefaultVertexFormat.POSITION_TEX.getVertexSize())) {
            BufferBuilder buffer = new BufferBuilder(bytes, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX);
            float left = flip.horizontal() ? 1.0F : 0.0F;
            float right = 1.0F - left;
            float top = flip.vertical() ? 1.0F : 0.0F;
            float bottom = 1.0F - top;
            buffer.addVertex(-1.0F, 0.0F, -1.0F).setUv(left, top);
            buffer.addVertex(1.0F, 0.0F, -1.0F).setUv(right, top);
            buffer.addVertex(1.0F, 0.0F, 1.0F).setUv(right, bottom);
            buffer.addVertex(-1.0F, 0.0F, 1.0F).setUv(left, bottom);
            try (MeshData mesh = buffer.buildOrThrow()) { return RenderSystem.getDevice().createBuffer(() -> "RDPL sky body", GpuBuffer.USAGE_VERTEX, mesh.vertexBuffer()); }
        }
    }
}
