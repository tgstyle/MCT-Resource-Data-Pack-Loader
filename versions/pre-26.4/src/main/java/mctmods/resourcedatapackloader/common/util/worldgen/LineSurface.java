package mctmods.resourcedatapackloader.common.util.worldgen;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.RandomState;

public final class LineSurface {
    private LineSurface() {}

    public static int depth(RandomState random, int x, int z) { return random.surfaceSystem().getSurfaceDepth(x, z); }

    public static BlockState band(RandomState random, int x, int y, int z) { return random.surfaceSystem().getBand(x, y, z); }
}
