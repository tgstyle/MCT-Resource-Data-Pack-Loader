package mctmods.resourcedatapackloader.common.util.worldgen;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;

public final class LineWorldStone {
    private LineWorldStone() {}

    public static BlockState of(NoiseBasedChunkGenerator noise) { return noise.generatorSettings().value().defaultBlock(); }
}
