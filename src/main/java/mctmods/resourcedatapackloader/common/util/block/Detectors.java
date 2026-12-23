package mctmods.resourcedatapackloader.common.util.block;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.scripts.ScriptWorldEvents;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public final class Detectors {
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    private static final ThreadLocal<BlockDef> CONSTRUCTING = new ThreadLocal<>();

    private Detectors() {}

    public static BlockBehaviour.Properties arm(BlockDef def, BlockBehaviour.Properties properties) {
        CONSTRUCTING.set(def);
        return properties;
    }

    public static void disarm() { CONSTRUCTING.remove(); }

    public static void declare(StateDefinition.Builder<Block, BlockState> builder) {
        BlockDef def = CONSTRUCTING.get();
        if (def != null && def.detector() != null) { builder.add(POWERED); }
    }

    public static BlockState initial(BlockDef def, BlockState state) { return def.detector() == null ? state : state.setValue(POWERED, false); }

    public static void placed(BlockDef def, Level level, BlockPos pos, BlockState state) {
        if (def.detector() == null || level.isClientSide()) { return; }
        repowered(level, pos, state);
        if (def.detectorOnPlace()) { ScriptWorldEvents.detectorChanged(level, pos, level.getBlockState(pos), def.detector()); }
    }

    public static void neighborChanged(BlockDef def, Level level, BlockPos pos, BlockState state) {
        if (def.detector() != null && !level.isClientSide() && repowered(level, pos, state)) { ScriptWorldEvents.detectorChanged(level, pos, level.getBlockState(pos), def.detector()); }
    }

    private static boolean repowered(Level level, BlockPos pos, BlockState state) {
        boolean powered = level.hasNeighborSignal(pos);
        if (powered == state.getValue(POWERED)) { return false; }
        level.setBlock(pos, state.setValue(POWERED, powered), Block.UPDATE_CLIENTS);
        return true;
    }
}
