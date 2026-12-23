package mctmods.resourcedatapackloader.client.renderer.sky;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyHazeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyLookDef;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BlendFactor;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.texture.TextureHandle;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Vector4f;

public final class ContentSkyExtras {
    private static final RenderPipeline BOX = sky(SkyRenderer.SkyElement.CELESTIAL).toBuilder().withLocation(ResourceDataPackLoader.id("pipeline/sky_box")).withColorTargetState(ColorTargetState.DEFAULT).withCull(false).build();
    private static final RenderPipeline DIM_BOX = BOX.toBuilder().withLocation(ResourceDataPackLoader.id("pipeline/sky_box_dimmed")).withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).build();
    private static final RenderPipeline GLOW = sky(SkyRenderer.SkyElement.SUNRISE_SUNSET).toBuilder().withLocation(ResourceDataPackLoader.id("pipeline/sky_glow")).withColorTargetState(new ColorTargetState(BlendFunction.OVERLAY)).withPrimitiveTopology(PrimitiveTopology.QUADS).withCull(false).build();
    private static final RenderPipeline AURA = sky(SkyRenderer.SkyElement.SUNRISE_SUNSET).toBuilder().withLocation(ResourceDataPackLoader.id("pipeline/sun_aura")).withColorTargetState(new ColorTargetState(new BlendFunction(BlendFactor.SRC_ALPHA, BlendFactor.ONE_MINUS_SRC_ALPHA, BlendFactor.ONE, BlendFactor.ZERO))).withPrimitiveTopology(PrimitiveTopology.QUADS).withCull(false).build();
    private static final RenderPipeline SHADE = sky(SkyRenderer.SkyElement.CELESTIAL).toBuilder().withLocation(ResourceDataPackLoader.id("pipeline/sun_shade")).withColorTargetState(new ColorTargetState(new BlendFunction(BlendFactor.ZERO, BlendFactor.ONE_MINUS_SRC_COLOR))).build();
    private static final RenderSystem.AutoStorageIndexBuffer QUAD_INDICES = RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS);
    private static final Map<SkyHazeDef, GpuBuffer> BODY_LINES = new HashMap<>();
    @Nullable private static GpuBuffer sunAura;
    @Nullable private static GpuBuffer sunLines;
    @Nullable private static SkyLookDef linesLook;
    @Nullable private static GpuBuffer box;
    @Nullable private static GpuBuffer panorama;
    @Nullable private static GpuBuffer aurora;
    @Nullable private static GpuBuffer bow;
    @Nullable private static SkyLookDef.Skybox skybox;
    private static TextureHandle[] images = new TextureHandle[0];
    private static float glow;
    private static float arc;
    private static float turn;
    private static float auroraYaw;

    private ContentSkyExtras() {}

    private static RenderPipeline sky(SkyRenderer.SkyElement element) { return RenderPipelines.sky(new RenderPipelines.SkyParameters(element)); }

    public static void prepare(float sunAngle, float starAngle) {
        ClientLevel level = Minecraft.getInstance().level;
        SkyLookDef look = ContentFogSampler.look(level);
        skybox = ContentSkyShapes.skybox(level);
        turn = starAngle;
        auroraYaw = look == null || look.aurora() == null ? 0.0F : look.aurora().yaw();
        glow = 0.0F;
        arc = 0.0F;
        if (sunAura == null) { sunAura = colored(null, "RDPL sun aura", ContentSkyShapes.aura()); }
        if (level == null || look == null) { return; }
        if (look != linesLook && look.sunLineCount() > 0) {
            sunLines = colored(sunLines, "RDPL sun lines", ContentSkyShapes.lines(look.sunLineCount(), look.sunLineStart(), look.sunLineLength(), look.sunLineWidth()));
            linesLook = look;
        }
        if (skybox != null) {
            images = ContentSkyShapes.images(skybox);
            if (skybox.panorama() != null && panorama == null) { panorama = textured("RDPL sky panorama", ContentSkyShapes.panorama()); }
            if (skybox.panorama() == null && box == null) { box = textured("RDPL skybox", ContentSkyShapes.box()); }
        }
        float partialTick = ContentSkyShapes.partialTick();
        glow = ContentSkyShapes.aurora(level, partialTick, sunAngle);
        arc = ContentSkyShapes.rainbow(level, partialTick, sunAngle);
        if (glow > 0.0F && look.aurora() != null) { aurora = colored(aurora, "RDPL aurora", ContentSkyShapes.aurora(look.aurora(), glow, level.getGameTime() + partialTick)); }
        if (arc > 0.0F) { bow = colored(bow, "RDPL rainbow", ContentSkyShapes.bow(sunAngle, arc)); }
    }

    public static void backdrop(RenderPass renderPass) {
        if (skybox == null) { return; }
        Vector4f tinted = ContentFogSampler.boxTint(Minecraft.getInstance().level);
        GpuBufferSlice transforms = RenderSystem.getDynamicUniforms().writeTransform(ContentSkyShapes.oriented(RenderSystem.getModelViewMatrixCopy(), skybox, ContentSkyShapes.ticks(), turn), tinted);
        renderPass.pushDebugGroup(() -> "RDPL skybox");
        renderPass.setPipeline(RenderSystem.getCompiledPipeline(tinted.w < 1.0F ? DIM_BOX : BOX, renderPass.activeSubpass()));
        RenderSystem.bindDefaultUniforms(renderPass);
        renderPass.setUniform("DynamicTransforms", transforms);
        if (skybox.panorama() != null && panorama != null) {
            texture(renderPass, images[0]);
            renderPass.setVertexBuffer(0, panorama.slice());
            renderPass.setIndexBuffer(QUAD_INDICES.getBuffer(ContentSkyShapes.PANORAMA_VERTICES / 4 * 6), QUAD_INDICES.type());
            renderPass.drawIndexed(ContentSkyShapes.PANORAMA_VERTICES / 4 * 6, 1, 0, 0, 0);
        }
        else if (skybox.panorama() == null && box != null) {
            renderPass.setVertexBuffer(0, box.slice());
            renderPass.setIndexBuffer(QUAD_INDICES.getBuffer(6), QUAD_INDICES.type());
            for (int face = 0; face < ContentSkyShapes.FACE_COUNT; ++face) {
                texture(renderPass, images[face]);
                renderPass.drawIndexed(6, 1, 0, face * 4, 0);
            }
        }
        renderPass.popDebugGroup();
    }

    public static void overlay(RenderPass renderPass, PoseStack poseStack) {
        boolean showsAurora = glow > 0.0F && aurora != null;
        boolean showsBow = arc > 0.0F && bow != null;
        if (!showsAurora && !showsBow) { return; }
        Matrix4fStack modelView = RenderSystem.getModelViewStack();
        modelView.pushMatrix();
        modelView.mul(poseStack.last().pose());
        GpuBufferSlice transforms = RenderSystem.getDynamicUniforms().writeTransform(new Matrix4f(modelView), new Vector4f(1.0F, 1.0F, 1.0F, 1.0F));
        GpuBufferSlice yawed = RenderSystem.getDynamicUniforms().writeTransform(ContentSkyShapes.yawed(new Matrix4f(modelView), auroraYaw), new Vector4f(1.0F, 1.0F, 1.0F, 1.0F));
        modelView.popMatrix();
        renderPass.pushDebugGroup(() -> "RDPL sky glow");
        renderPass.setPipeline(RenderSystem.getCompiledPipeline(GLOW, renderPass.activeSubpass()));
        RenderSystem.bindDefaultUniforms(renderPass);
        renderPass.setUniform("DynamicTransforms", yawed);
        renderPass.setIndexBuffer(QUAD_INDICES.getBuffer(ContentSkyShapes.BOW_VERTICES / 4 * 6), QUAD_INDICES.type());
        if (showsAurora) {
            renderPass.setVertexBuffer(0, aurora.slice());
            renderPass.drawIndexed(ContentSkyShapes.AURORA_VERTICES / 4 * 6, 1, 0, 0, 0);
        }
        if (showsBow) {
            renderPass.setUniform("DynamicTransforms", transforms);
            renderPass.setVertexBuffer(0, bow.slice());
            renderPass.drawIndexed(ContentSkyShapes.BOW_VERTICES / 4 * 6, 1, 0, 0, 0);
        }
        renderPass.popDebugGroup();
    }

    @Nullable public static float[] underSun(RenderPass renderPass, PoseStack poseStack, float size, float fade, TextureHandle image, @Nullable GpuBuffer vertices) {
        ClientLevel level = Minecraft.getInstance().level;
        float[] aura = ContentWindowLook.aura(level, fade, ContentSkyShapes.height(poseStack));
        float[] tint = ContentWindowLook.sunTint(level);
        SkyLookDef look = ContentFogSampler.look(level);
        boolean lines = ContentWindowLook.lined(look, fade);
        if (aura == null && tint == null && !lines) { return null; }
        Matrix4fStack modelView = RenderSystem.getModelViewStack();
        modelView.pushMatrix();
        modelView.mul(poseStack.last().pose());
        modelView.translate(0.0F, ContentSkyShapes.SIZE, 0.0F);
        modelView.scale(size, 1.0F, size);
        Matrix4f placed = new Matrix4f(modelView);
        GpuBufferSlice glow = aura == null ? null : RenderSystem.getDynamicUniforms().writeTransform(ContentWindowLook.auraPlaced(level, placed), new Vector4f(aura[0], aura[1], aura[2], aura[3]));
        float[] line = lines ? ContentWindowLook.lineColor(look, fade) : null;
        GpuBufferSlice stroke = line == null ? null : RenderSystem.getDynamicUniforms().writeTransform(placed, new Vector4f(line[0], line[1], line[2], line[3]));
        GpuBufferSlice shade = tint == null ? null : RenderSystem.getDynamicUniforms().writeTransform(placed, new Vector4f(fade, fade, fade, 1.0F));
        modelView.popMatrix();
        renderPass.pushDebugGroup(() -> "RDPL sun haze");
        RenderSystem.bindDefaultUniforms(renderPass);
        renderPass.setIndexBuffer(QUAD_INDICES.getBuffer(Math.max(ContentSkyShapes.AURA_VERTICES / 4 * 6, lines ? look.sunLineCount() * 6 : 0)), QUAD_INDICES.type());
        if (glow != null && sunAura != null) {
            renderPass.setPipeline(RenderSystem.getCompiledPipeline(AURA, renderPass.activeSubpass()));
            renderPass.setUniform("DynamicTransforms", glow);
            renderPass.setVertexBuffer(0, sunAura.slice());
            renderPass.drawIndexed(ContentSkyShapes.AURA_VERTICES / 4 * 6, 1, 0, 0, 0);
        }
        if (stroke != null && sunLines != null) {
            renderPass.setPipeline(RenderSystem.getCompiledPipeline(AURA, renderPass.activeSubpass()));
            renderPass.setUniform("DynamicTransforms", stroke);
            renderPass.setVertexBuffer(0, sunLines.slice());
            renderPass.drawIndexed(look.sunLineCount() * 6, 1, 0, 0, 0);
        }
        if (shade != null && vertices != null) {
            renderPass.setPipeline(RenderSystem.getCompiledPipeline(SHADE, renderPass.activeSubpass()));
            renderPass.setUniform("DynamicTransforms", shade);
            texture(renderPass, image);
            renderPass.setVertexBuffer(0, vertices.slice());
            renderPass.drawIndexed(6, 1, 0, 0, 0);
        }
        renderPass.popDebugGroup();
        return tint;
    }

    @SuppressWarnings("resource") public static void prepareBody(SkyHazeDef haze) {
        if (haze.lineCount() > 0) { BODY_LINES.computeIfAbsent(haze, held -> colored(null, "RDPL body lines", ContentSkyShapes.lines(held.lineCount(), held.lineStart(), held.lineLength(), held.lineWidth()))); }
    }

    public static void underBody(RenderPass renderPass, PoseStack poseStack, float size, float alpha, SkyHazeDef haze, float sunHeight) {
        float[] aura = ContentWindowLook.bodyAura(haze, alpha, sunHeight);
        GpuBuffer stroked = BODY_LINES.get(haze);
        boolean lines = stroked != null && ContentWindowLook.lined(haze.lineCount(), haze.lineLength(), haze.lineWidth(), haze.lineColor(), alpha);
        if (aura == null && !lines) { return; }
        Matrix4fStack modelView = RenderSystem.getModelViewStack();
        modelView.pushMatrix();
        modelView.mul(poseStack.last().pose());
        modelView.translate(0.0F, ContentSkyShapes.SIZE, 0.0F);
        modelView.scale(size, 1.0F, size);
        Matrix4f placed = new Matrix4f(modelView);
        GpuBufferSlice glow = aura == null ? null : RenderSystem.getDynamicUniforms().writeTransform(ContentWindowLook.auraScaled(placed, haze.auraSize()), new Vector4f(aura[0], aura[1], aura[2], aura[3]));
        float[] line = lines ? ContentWindowLook.lineColor(haze.lineColor(), alpha) : null;
        GpuBufferSlice stroke = line == null ? null : RenderSystem.getDynamicUniforms().writeTransform(placed, new Vector4f(line[0], line[1], line[2], line[3]));
        modelView.popMatrix();
        renderPass.pushDebugGroup(() -> "RDPL body haze");
        RenderSystem.bindDefaultUniforms(renderPass);
        renderPass.setIndexBuffer(QUAD_INDICES.getBuffer(Math.max(ContentSkyShapes.AURA_VERTICES / 4 * 6, lines ? haze.lineCount() * 6 : 0)), QUAD_INDICES.type());
        renderPass.setPipeline(RenderSystem.getCompiledPipeline(AURA, renderPass.activeSubpass()));
        if (glow != null && sunAura != null) {
            renderPass.setUniform("DynamicTransforms", glow);
            renderPass.setVertexBuffer(0, sunAura.slice());
            renderPass.drawIndexed(ContentSkyShapes.AURA_VERTICES / 4 * 6, 1, 0, 0, 0);
        }
        if (stroke != null) {
            renderPass.setUniform("DynamicTransforms", stroke);
            renderPass.setVertexBuffer(0, stroked.slice());
            renderPass.drawIndexed(haze.lineCount() * 6, 1, 0, 0, 0);
        }
        renderPass.popDebugGroup();
    }

    private static void texture(RenderPass renderPass, TextureHandle image) { renderPass.setUniform("Sampler0", image.textureView(), image.sampler()); }

    private static GpuBuffer colored(@Nullable GpuBuffer target, String label, float[] vertices) {
        try (ByteBufferBuilder bytes = ByteBufferBuilder.exactlySized(vertices.length / ContentSkyShapes.COLORED * DefaultVertexFormat.POSITION_COLOR.getVertexSize())) {
            BufferBuilder buffer = new BufferBuilder(bytes, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_COLOR);
            for (int at = 0; at < vertices.length; at += ContentSkyShapes.COLORED) { buffer.addVertex(vertices[at], vertices[at + 1], vertices[at + 2]).setColor(vertices[at + 3], vertices[at + 4], vertices[at + 5], vertices[at + 6]); }
            try (MeshData mesh = buffer.buildOrThrow()) {
                if (target == null) { return RenderSystem.getDevice().createBuffer(() -> label, GpuBuffer.USAGE_VERTEX | GpuBuffer.USAGE_COPY_DST, mesh.vertexBuffer()); }
                RenderSystem.getDevice().createCommandEncoder().writeToBuffer(target.slice(), mesh.vertexBuffer());
                return target;
            }
        }
    }

    private static GpuBuffer textured(String label, float[] vertices) {
        try (ByteBufferBuilder bytes = ByteBufferBuilder.exactlySized(vertices.length / ContentSkyShapes.TEXTURED * DefaultVertexFormat.POSITION_TEX.getVertexSize())) {
            BufferBuilder buffer = new BufferBuilder(bytes, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX);
            for (int at = 0; at < vertices.length; at += ContentSkyShapes.TEXTURED) { buffer.addVertex(vertices[at], vertices[at + 1], vertices[at + 2]).setUv(vertices[at + 3], vertices[at + 4]); }
            try (MeshData mesh = buffer.buildOrThrow()) { return RenderSystem.getDevice().createBuffer(() -> label, GpuBuffer.USAGE_VERTEX, mesh.vertexBuffer()); }
        }
    }
}
