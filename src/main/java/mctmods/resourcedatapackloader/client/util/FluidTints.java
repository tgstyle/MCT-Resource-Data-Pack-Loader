package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.core.util.Fields;

import com.mojang.blaze3d.shaders.FogShape;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;
import org.joml.Vector3f;

public final class FluidTints {
    private static final int OPAQUE = 0xFF000000;
    private static final Field EXTENSIONS = Fields.open("net.neoforged.neoforge.client.extensions.common.ClientExtensionsManager", "FLUID_TYPE_EXTENSIONS");

    private FluidTints() {}

    public static Runnable held(FluidType type) {
        Map<FluidType, IClientFluidTypeExtensions> all = registered();
        IClientFluidTypeExtensions was = all.get(type);
        return () -> {
            if (was != null) { all.put(type, was); }
        };
    }

    public static void paint(FluidType type, int color, boolean keepsWorld) {
        Map<FluidType, IClientFluidTypeExtensions> all = registered();
        IClientFluidTypeExtensions own = all.get(type);
        if (own != null) { all.put(type, painted(own, color, keepsWorld)); }
    }

    @SuppressWarnings("unchecked") private static Map<FluidType, IClientFluidTypeExtensions> registered() { return (Map<FluidType, IClientFluidTypeExtensions>) Objects.requireNonNull(Fields.read(EXTENSIONS, null)); }

    private static IClientFluidTypeExtensions painted(IClientFluidTypeExtensions own, int color, boolean keepsWorld) {
        int shown = OPAQUE | color;
        return new IClientFluidTypeExtensions() {
            @Override public int getTintColor() { return shown; }

            @Override public int getTintColor(@Nonnull FluidStack stack) { return shown; }

            @Override public int getTintColor(@Nonnull FluidState state, @Nonnull BlockAndTintGetter getter, @Nonnull BlockPos pos) { return keepsWorld ? own.getTintColor(state, getter, pos) : shown; }

            @Override @Nonnull public ResourceLocation getStillTexture() { return own.getStillTexture(); }

            @Override @Nonnull public ResourceLocation getFlowingTexture() { return own.getFlowingTexture(); }

            @Override @Nullable public ResourceLocation getOverlayTexture() { return own.getOverlayTexture(); }

            @Override @Nullable public ResourceLocation getRenderOverlayTexture(@Nonnull Minecraft mc) { return own.getRenderOverlayTexture(mc); }

            @Override public void renderOverlay(@Nonnull Minecraft mc, @Nonnull PoseStack poseStack) { own.renderOverlay(mc, poseStack); }

            @Override @Nonnull public Vector3f modifyFogColor(@Nonnull Camera camera, float partialTick, @Nonnull ClientLevel level, int renderDistance, float darkenWorldAmount, @Nonnull Vector3f fluidFogColor) { return own.modifyFogColor(camera, partialTick, level, renderDistance, darkenWorldAmount, fluidFogColor); }

            @Override public void modifyFogRender(@Nonnull Camera camera, @Nonnull FogRenderer.FogMode mode, float renderDistance, float partialTick, float nearDistance, float farDistance, @Nonnull FogShape shape) { own.modifyFogRender(camera, mode, renderDistance, partialTick, nearDistance, farDistance, shape); }

            @Override @Nonnull public ResourceLocation getStillTexture(@Nonnull FluidState state, @Nonnull BlockAndTintGetter getter, @Nonnull BlockPos pos) { return own.getStillTexture(state, getter, pos); }

            @Override @Nonnull public ResourceLocation getFlowingTexture(@Nonnull FluidState state, @Nonnull BlockAndTintGetter getter, @Nonnull BlockPos pos) { return own.getFlowingTexture(state, getter, pos); }

            @Override @Nonnull public ResourceLocation getOverlayTexture(@Nonnull FluidState state, @Nonnull BlockAndTintGetter getter, @Nonnull BlockPos pos) { return own.getOverlayTexture(state, getter, pos); }

            @Override @Nonnull public ResourceLocation getStillTexture(@Nonnull FluidStack stack) { return own.getStillTexture(stack); }

            @Override @Nonnull public ResourceLocation getFlowingTexture(@Nonnull FluidStack stack) { return own.getFlowingTexture(stack); }

            @Override @Nonnull public ResourceLocation getOverlayTexture(@Nonnull FluidStack stack) { return own.getOverlayTexture(stack); }

            @Override public boolean renderFluid(@Nonnull FluidState fluidState, @Nonnull BlockAndTintGetter getter, @Nonnull BlockPos pos, @Nonnull VertexConsumer vertexConsumer, @Nonnull BlockState blockState) { return own.renderFluid(fluidState, getter, pos, vertexConsumer, blockState); }
        };
    }
}
