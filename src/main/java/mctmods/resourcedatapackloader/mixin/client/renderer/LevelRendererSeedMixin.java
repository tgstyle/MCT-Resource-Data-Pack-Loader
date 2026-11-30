package mctmods.resourcedatapackloader.mixin.client.renderer;

import mctmods.resourcedatapackloader.common.hardness.ContentHardness;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LevelRenderer.class) public abstract class LevelRendererSeedMixin {
    @Redirect(method = "submitBlockDestroyAnimation(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/LevelRenderState;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;getSeed(Lnet/minecraft/core/BlockPos;)J")) private long rdpl$seedByGroup(BlockState state, BlockPos pos) {
        if (ContentHardness.noRolls()) { return state.getSeed(pos); }
        Long held = ContentHardness.modelSeed(Minecraft.getInstance().level, state, pos);
        return held == null ? state.getSeed(pos) : held;
    }
}
