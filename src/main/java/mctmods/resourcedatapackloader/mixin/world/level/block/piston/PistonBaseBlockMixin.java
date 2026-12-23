package mctmods.resourcedatapackloader.mixin.world.level.block.piston;

import mctmods.resourcedatapackloader.common.blocks.PistonConversions;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(PistonBaseBlock.class) public abstract class PistonBaseBlockMixin {
    @ModifyArg(method = "moveBlocks(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;Z)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/piston/MovingPistonBlock;newMovingBlockEntity(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/Direction;ZZ)Lnet/minecraft/world/level/block/entity/BlockEntity;", ordinal = 0), index = 2) private BlockState rdpl$convertPushed(BlockPos moved, BlockState blockState, BlockState movedState, Direction direction, boolean extending, boolean isSourcePiston, @Local(argsOnly = true) Level level) { return extending ? PistonConversions.pushed(level, movedState, moved) : movedState; }
}
