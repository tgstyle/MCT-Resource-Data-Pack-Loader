package mctmods.resourcedatapackloader.common.util.block;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.scripts.ScriptWorldEvents;

import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public final class Detectors {
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    private static final ThreadLocal<BlockDef> BUILDING = new ThreadLocal<>();

    private Detectors() {}

    public static <T extends Block> T build(BlockDef def, Supplier<T> maker) {
        BUILDING.set(def);
        try { return maker.get(); }
        finally { BUILDING.remove(); }
    }

    public static void declare(StateDefinition.Builder<Block, BlockState> builder) {
        BlockDef def = BUILDING.get();
        if (def != null && def.detector() != null) { builder.add(POWERED); }
    }

    public static BlockState initial(BlockDef def, BlockState base) { return def.detector() == null ? base : base.setValue(POWERED, false); }

    public static void placed(BlockDef def, Level level, BlockPos pos, BlockState state, BlockState oldState) {
        if (oldState.is(state.getBlock()) || !watching(def, level)) { return; }
        repowered(level, pos, state);
        if (def.detectorOnPlace()) { ScriptWorldEvents.detectorChanged(level, pos, level.getBlockState(pos), def.detector()); }
    }

    public static void neighborChanged(BlockDef def, Level level, BlockPos pos, BlockState state) {
        if (watching(def, level) && repowered(level, pos, state)) { ScriptWorldEvents.detectorChanged(level, pos, level.getBlockState(pos), def.detector()); }
    }

    private static boolean watching(BlockDef def, Level level) { return def.detector() != null && !level.isClientSide(); }

    private static boolean repowered(Level level, BlockPos pos, BlockState state) {
        boolean powered = level.hasNeighborSignal(pos);
        if (powered == state.getValue(POWERED)) { return false; }
        level.setBlock(pos, state.setValue(POWERED, powered), Block.UPDATE_CLIENTS);
        return true;
    }
}
