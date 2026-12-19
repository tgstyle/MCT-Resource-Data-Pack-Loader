package mctmods.resourcedatapackloader.common.util.block;

import net.minecraft.world.level.block.IceBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class LineIce {
    private LineIce() {}

    public static BlockState meltsInto(IceBlock ice) { return ice.meltsInto(); }
}
