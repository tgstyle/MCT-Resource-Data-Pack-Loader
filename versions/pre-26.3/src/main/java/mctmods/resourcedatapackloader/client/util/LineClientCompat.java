package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.client.integration.betterf3.DebugTextModule;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.PostPass;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.client.event.ViewportEvent;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryStack;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public final class LineClientCompat {
    public static final String SUBMIT_MODEL = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V";

    private LineClientCompat() {}

    public static int hurtCooldown(Player player) { return player.invulnerableTime; }

    public static float swingProgress(LivingEntity entity, float partialTick) { return entity.getAttackAnim(partialTick); }

    public static RenderType translucentBody(Identifier texture) { return RenderTypes.entityTranslucentCullItemTarget(texture); }

    public static Vec3 skyColor(Camera camera, float partialTick) {
        Vector3f tint = ARGB.vector3fFromRGB24(camera.attributeProbe().getValue(EnvironmentAttributes.SKY_COLOR, partialTick));
        return new Vec3(tint.x(), tint.y(), tint.z());
    }

    public static FogType fluidInCamera(Camera camera) { return camera.getFluidInCamera(); }

    public static float partialTick(ViewportEvent event) { return (float) event.getPartialTick(); }

    public static List<PreparableReloadListener> paletteListeners() { return List.of(); }

    public static List<PreparableReloadListener> postEffectListeners() { return List.of(); }

    public static InputConstants.Key keyV() { return InputConstants.Type.KEYSYM.getOrCreate(InputConstants.KEY_V); }

    public static void registerDebugModules() { if (ModList.get().isLoaded("betterf3")) { DebugTextModule.register(); } }

    public static void writeUniform(PostPass pass, String group, float... values) {
        Map<String, GpuBuffer> uniforms = pass.customUniforms;
        GpuBuffer buffer = uniforms.get(group);
        if (buffer == null) { return; }
        if ((buffer.usage() & GpuBuffer.USAGE_COPY_DST) == 0) {
            GpuBuffer writable = RenderSystem.getDevice().createBuffer(() -> group, GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, buffer.size());
            buffer.close();
            uniforms.put(group, writable);
            buffer = writable;
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            Std140Builder builder = Std140Builder.onStack(stack, (int) buffer.size());
            for (float value : values) { builder.putFloat(value); }
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer.slice(), builder.get());
        }
    }

    public static <S> void submitModel(SubmitNodeCollector collector, Model<? super S> model, S state, PoseStack pose, RenderType type, int light, int overlay, int outline, @Nullable ModelFeatureRenderer.CrumblingOverlay crumbling) { collector.submitModel(model, state, pose, type, light, overlay, outline, crumbling); }

    public static <S> void submitModel(SubmitNodeCollector collector, Model<? super S> model, S state, PoseStack pose, Identifier texture, int light, int overlay, int outline) { collector.submitModel(model, state, pose, texture, light, overlay, outline, null); }

    public static boolean keyDown(int key) { return InputConstants.isKeyDown(Minecraft.getInstance().getWindow(), key); }

    public abstract static class ForwardingVertices implements VertexConsumer {
        protected final VertexConsumer inner;

        protected ForwardingVertices(VertexConsumer inner) { this.inner = inner; }
    }
}
