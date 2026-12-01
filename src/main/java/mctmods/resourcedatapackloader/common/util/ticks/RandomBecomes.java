package mctmods.resourcedatapackloader.common.util.ticks;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.RandomBecomesDef;
import mctmods.resourcedatapackloader.common.util.world.WorldFx;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class RandomBecomes {
    private RandomBecomes() {}

    public static void tick(World world, BlockPos pos, Random random, @Nullable RandomBecomesDef def, Object owner) {
        if (def == null || world.isRemote || random.nextFloat() >= def.chance) { return; }
        IBlockState to = ContentStates.parse(def.block, owner);
        if (to == null) { return; }
        world.setBlockState(pos, to);
        WorldFx.play(world, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, def.sound, SoundCategory.BLOCKS);
    }
}
