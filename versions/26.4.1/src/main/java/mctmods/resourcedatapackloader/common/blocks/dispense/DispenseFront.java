package mctmods.resourcedatapackloader.common.blocks.dispense;

import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;

final class DispenseFront {
    private DispenseFront() {}

    static BlockPos pos(BlockSource source) { return source.pos().relative(source.state().getValue(DispenserBlock.FACING)); }

    static boolean occupied(Level level, BlockPos pos) { return !level.getBlockState(pos).canBeReplaced(); }
}
