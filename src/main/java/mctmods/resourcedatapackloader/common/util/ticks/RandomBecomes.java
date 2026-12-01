package mctmods.resourcedatapackloader.common.util.ticks;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.RandomBecomesDef;
import mctmods.resourcedatapackloader.common.util.world.WorldFx;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;

public final class RandomBecomes {
    private RandomBecomes() {}

    public static void tick(ServerLevel level, BlockPos pos, RandomSource random, @Nullable RandomBecomesDef def, Object owner) {
        if (def == null || random.nextFloat() >= def.chance()) { return; }
        BlockState to = ContentStates.parse(def.block(), owner);
        if (to == null) { return; }
        level.setBlockAndUpdate(pos, to);
        WorldFx.play(level, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, def.sound(), SoundSource.BLOCKS);
    }
}
