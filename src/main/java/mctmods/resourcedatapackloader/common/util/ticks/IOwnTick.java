package mctmods.resourcedatapackloader.common.util.ticks;

import net.minecraft.world.level.block.state.BlockState;

public interface IOwnTick {
    boolean rdpl$ticksOnItsOwn();

    static boolean ticksOnItsOwn(BlockState state) { return ((IOwnTick) state).rdpl$ticksOnItsOwn(); }
}
