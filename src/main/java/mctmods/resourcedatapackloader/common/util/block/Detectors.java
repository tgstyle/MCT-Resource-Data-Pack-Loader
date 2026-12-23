package mctmods.resourcedatapackloader.common.util.block;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.scripts.ScriptWorldEvents;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public final class Detectors {
    private static final ThreadLocal<BlockDef> PENDING = new ThreadLocal<>();

    private Detectors() {}

    public static void expect(BlockDef def) { PENDING.set(def.detector() == null ? null : def); }

    public static void clear() { PENDING.remove(); }

    public static void addProperty(StateDefinition.Builder<Block, BlockState> builder) { if (PENDING.get() != null) { builder.add(BlockStateProperties.POWERED); } }

    public static BlockState initial(BlockState state, BlockDef def) { return def.detector() == null ? state : state.setValue(BlockStateProperties.POWERED, false); }

    public static void placed(Level level, BlockPos pos, BlockState state, BlockState oldState, BlockDef def) {
        if (oldState.is(state.getBlock()) || def.detector() == null || !(level instanceof ServerLevel server)) { return; }
        repowered(level, pos, state);
        if (def.detectorOnPlace()) { ScriptWorldEvents.detectorChanged(server, pos, level.getBlockState(pos), def.detector()); }
    }

    public static void neighborChanged(Level level, BlockPos pos, BlockState state, BlockDef def) {
        if (def.detector() != null && level instanceof ServerLevel server && repowered(level, pos, state)) { ScriptWorldEvents.detectorChanged(server, pos, level.getBlockState(pos), def.detector()); }
    }

    private static boolean repowered(Level level, BlockPos pos, BlockState state) {
        boolean powered = level.hasNeighborSignal(pos);
        if (powered == state.getValue(BlockStateProperties.POWERED)) { return false; }
        level.setBlock(pos, state.setValue(BlockStateProperties.POWERED, powered), Block.UPDATE_CLIENTS);
        return true;
    }
}
