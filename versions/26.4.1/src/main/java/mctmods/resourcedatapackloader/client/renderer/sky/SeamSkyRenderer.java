package mctmods.resourcedatapackloader.client.renderer.sky;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentSeams;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.OptionalDouble;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.RenderPassLayouts;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

public final class SeamSkyRenderer {
    private static final double NEAR = 32.0D;
    @Nullable private static GpuBuffer vertices;

    private SeamSkyRenderer() {}

    public static void onRenderStage(RenderLevelStageEvent.AfterSky event) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) { return; }
        String dimension = level.dimension().identifier().toString();
        Identifier under = ContentSeams.below(dimension);
        Identifier over = ContentSeams.above(dimension);
        if (under == null && over == null) { return; }
        Vec3 eye = event.getLevelRenderState().cameraRenderState.pos;
        if (under != null) { plane(under, level.getMinY() - 1 - eye.y, eye); }
        if (over != null) { plane(over, ContentSeams.ceiling(level) + 1 - eye.y, eye); }
    }

    private static void plane(Identifier dimension, double height, Vec3 eye) {
        if (Math.abs(height) > NEAR) { return; }
        Vec3 tint = skyOf(dimension, eye);
        float extent = Math.max(64, Minecraft.getInstance().options.getEffectiveRenderDistance() * 16);
        float y = (float) height;
        int red = (int) (tint.x * 255.0D);
        int green = (int) (tint.y * 255.0D);
        int blue = (int) (tint.z * 255.0D);
        RenderType type = RenderTypes.debugQuads();
        try (ByteBufferBuilder bytes = ByteBufferBuilder.exactlySized(4 * type.format().getVertexSize())) {
            BufferBuilder buffer = new BufferBuilder(bytes, type.primitiveTopology(), type.format());
            buffer.addVertex(-extent, y, -extent).setColor(red, green, blue, 255);
            buffer.addVertex(-extent, y, extent).setColor(red, green, blue, 255);
            buffer.addVertex(extent, y, extent).setColor(red, green, blue, 255);
            buffer.addVertex(extent, y, -extent).setColor(red, green, blue, 255);
            try (MeshData mesh = buffer.buildOrThrow()) { draw(type, mesh); }
        }
    }

    private static void draw(RenderType type, MeshData mesh) {
        RenderTarget target = Minecraft.getInstance().gameRenderer.mainRenderTarget();
        GpuTextureView color = target.getColorTextureView();
        if (color == null) { return; }
        GpuDevice device = RenderSystem.getDevice();
        ByteBuffer data = mesh.vertexBuffer();
        if (vertices == null) { vertices = device.createBuffer(() -> "RDPL seam sky", GpuBuffer.USAGE_VERTEX | GpuBuffer.USAGE_COPY_DST, data.remaining()); }
        CommandEncoder encoder = device.createCommandEncoder();
        encoder.writeToBuffer(vertices.slice(), data);
        RenderSystem.AutoStorageIndexBuffer indices = RenderSystem.getSequentialBuffer(mesh.drawState().primitiveTopology());
        int count = mesh.drawState().indexCount();
        PreparedRenderType prepared = type.prepare();
        RenderPipeline pipeline = prepared.pipelineProvider().apply(null);
        if (pipeline == null) { return; }
        try (RenderPass pass = encoder.createRenderPass(() -> "RDPL seam sky", RenderPassLayouts.COLOR_DEPTH, color, Optional.empty(), target.getDepthTextureView(), OptionalDouble.empty())) {
            pass.setPipeline(RenderSystem.getCompiledPipeline(pipeline, pass.activeSubpass()));
            RenderSystem.bindDefaultUniforms(pass);
            pass.setUniform("DynamicTransforms", prepared.dynamicTransforms());
            pass.setVertexBuffer(0, vertices.slice());
            for (PreparedRenderType.Texture texture : prepared.textures()) { pass.setUniform(texture.name(), texture.textureView(), texture.sampler()); }
            pass.setIndexBuffer(indices.getBuffer(count), indices.type());
            pass.drawIndexed(count, 1, 0, 0, 0);
        }
    }

    private static Vec3 skyOf(Identifier dimension, Vec3 eye) {
        DimensionDef def = ContentDimensions.def(dimension);
        String base = def == null || !ContentDimensions.shapes(def) ? dimension.toString() : "minecraft:" + def.base();
        MinecraftServer server = Minecraft.getInstance().getSingleplayerServer();
        ServerLevel target = server == null ? null : server.getLevel(ResourceKey.create(Registries.DIMENSION, dimension));
        if (target != null) {
            float brightness = Math.clamp(Mth.cos(target.environmentAttributes().getValue(EnvironmentAttributes.SUN_ANGLE, eye) * Mth.DEG_TO_RAD) * 2.0F + 0.5F, 0.0F, 1.0F);
            return shaded(def != null && def.hasEffects() ? "minecraft:overworld" : base, SeamSkyColors.rgb(def != null && def.fogColor() >= 0 ? def.fogColor() : SeamSkyColors.fogOf(base)), brightness);
        }
        return switch (base) {
            case "minecraft:the_nether" -> new Vec3(0.2D, 0.03D, 0.03D);
            case "minecraft:the_end" -> new Vec3(0.06D, 0.06D, 0.09D);
            default -> new Vec3(0.5D, 0.66D, 1.0D);
        };
    }

    private static Vec3 shaded(String effects, Vec3 color, float brightness) {
        return switch (effects) {
            case "minecraft:the_nether" -> color;
            case "minecraft:the_end" -> color.scale(0.15F);
            default -> color.multiply(brightness * 0.94F + 0.06F, brightness * 0.94F + 0.06F, brightness * 0.91F + 0.09F);
        };
    }
}
