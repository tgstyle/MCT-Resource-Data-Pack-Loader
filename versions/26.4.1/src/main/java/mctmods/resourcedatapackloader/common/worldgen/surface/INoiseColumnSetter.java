package mctmods.resourcedatapackloader.common.worldgen.surface;

import net.minecraft.world.level.block.state.BlockState;

public interface INoiseColumnSetter {
    void rdpl$set(int blockY, BlockState state);

    void rdpl$top(int blockY);
}
