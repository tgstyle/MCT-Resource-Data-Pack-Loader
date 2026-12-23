package mctmods.resourcedatapackloader.client.util;

import com.mojang.blaze3d.shaders.FogShape;
import com.mojang.blaze3d.vertex.PoseStack;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.FluidState;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidType;
import org.joml.Vector3f;

public final class FluidTints {
    private static final int OPAQUE = 0xFF000000;

    private FluidTints() {}

    public static Object painted(FluidType type, int color, boolean keepsWorld) {
        IClientFluidTypeExtensions own = IClientFluidTypeExtensions.of(type);
        int shown = OPAQUE | color;
        return new IClientFluidTypeExtensions() {
            @Override public int getTintColor() { return shown; }

            @Override public int getTintColor(FluidStack stack) { return shown; }

            @Override public int getTintColor(FluidState state, BlockAndTintGetter getter, BlockPos pos) { return keepsWorld ? own.getTintColor(state, getter, pos) : shown; }

            @Override public ResourceLocation getStillTexture() { return own.getStillTexture(); }

            @Override public ResourceLocation getFlowingTexture() { return own.getFlowingTexture(); }

            @Override @Nullable public ResourceLocation getOverlayTexture() { return own.getOverlayTexture(); }

            @Override @Nullable public ResourceLocation getRenderOverlayTexture(Minecraft mc) { return own.getRenderOverlayTexture(mc); }

            @Override public void renderOverlay(Minecraft mc, PoseStack poseStack) { own.renderOverlay(mc, poseStack); }

            @Override @Nonnull public Vector3f modifyFogColor(Camera camera, float partialTick, ClientLevel level, int renderDistance, float darkenWorldAmount, Vector3f fluidFogColor) { return own.modifyFogColor(camera, partialTick, level, renderDistance, darkenWorldAmount, fluidFogColor); }

            @Override public void modifyFogRender(Camera camera, FogRenderer.FogMode mode, float renderDistance, float partialTick, float nearDistance, float farDistance, FogShape shape) { own.modifyFogRender(camera, mode, renderDistance, partialTick, nearDistance, farDistance, shape); }

            @Override public ResourceLocation getStillTexture(FluidState state, BlockAndTintGetter getter, BlockPos pos) { return own.getStillTexture(state, getter, pos); }

            @Override public ResourceLocation getFlowingTexture(FluidState state, BlockAndTintGetter getter, BlockPos pos) { return own.getFlowingTexture(state, getter, pos); }

            @Override public ResourceLocation getOverlayTexture(FluidState state, BlockAndTintGetter getter, BlockPos pos) { return own.getOverlayTexture(state, getter, pos); }

            @Override public ResourceLocation getStillTexture(FluidStack stack) { return own.getStillTexture(stack); }

            @Override public ResourceLocation getFlowingTexture(FluidStack stack) { return own.getFlowingTexture(stack); }

            @Override public ResourceLocation getOverlayTexture(FluidStack stack) { return own.getOverlayTexture(stack); }
        };
    }
}
