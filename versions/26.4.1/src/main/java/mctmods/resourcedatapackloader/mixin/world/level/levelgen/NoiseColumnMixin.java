package mctmods.resourcedatapackloader.mixin.world.level.levelgen;

import mctmods.resourcedatapackloader.common.worldgen.surface.INoiseColumnSetter;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.NoiseColumn;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(NoiseColumn.class) public abstract class NoiseColumnMixin implements INoiseColumnSetter {
    @Shadow @Final private int minBlockY;
    @Shadow @Final BlockState[] blocks;
    @Shadow int topIndexY;

    @Override public void rdpl$set(int blockY, BlockState state) { blocks[blockY - minBlockY] = state; }

    @Override public void rdpl$top(int blockY) { topIndexY = blockY - minBlockY; }
}
