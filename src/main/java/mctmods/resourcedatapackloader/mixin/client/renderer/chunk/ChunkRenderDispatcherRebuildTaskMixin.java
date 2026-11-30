package mctmods.resourcedatapackloader.mixin.client.renderer.chunk;

import mctmods.resourcedatapackloader.common.hardness.ContentHardness;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "net.minecraft.client.renderer.chunk.ChunkRenderDispatcher$RenderChunk$RebuildTask") public abstract class ChunkRenderDispatcherRebuildTaskMixin {
    @Redirect(method = "compile", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;getSeed(Lnet/minecraft/core/BlockPos;)J")) private long rdpl$seedByGroup(BlockState state, BlockPos pos) {
        if (ContentHardness.noRolls()) { return state.getSeed(pos); }
        Long held = ContentHardness.modelSeed(Minecraft.getInstance().level, state, pos);
        return held == null ? state.getSeed(pos) : held;
    }
}
