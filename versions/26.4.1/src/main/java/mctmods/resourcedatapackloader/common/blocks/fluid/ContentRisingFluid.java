package mctmods.resourcedatapackloader.common.blocks.fluid;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidDef;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.shorts.Short2BooleanMap;
import it.unimi.dsi.fastutil.shorts.Short2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.shorts.Short2ObjectMap;
import it.unimi.dsi.fastutil.shorts.Short2ObjectOpenHashMap;
import java.util.Map;
import java.util.function.Supplier;
import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.Shapes;
import net.neoforged.neoforge.event.EventHooks;

@SuppressWarnings("deprecation") public class ContentRisingFluid extends ContentFlowingFluid {
    private static final int FAR = 1000;
    private static final int SIDES_FROM_SOURCES = 3;

    public ContentRisingFluid(Fluid.Properties properties, Supplier<? extends LiquidBlock> block, FluidDef def) { super(properties, block, def); }

    @Override protected void spread(@Nonnull ServerLevel level, @Nonnull BlockPos pos, @Nonnull BlockState here, @Nonnull FluidState state) {
        if (state.isEmpty()) { return; }
        BlockPos up = pos.above();
        BlockState upState = level.getBlockState(up);
        FluidState rising = getNewLiquid(level, up, upState);
        if (canSpreadTo(level, pos, here, Direction.UP, up, upState, level.getFluidState(up), rising)) {
            spreadTo(level, up, upState, Direction.UP, rising);
            if (sourceNeighbors(level, pos) >= SIDES_FROM_SOURCES) { spreadToSides(level, pos, state, here); }
        }
        else if (state.isSource() || !hole(level, pos, here, up, upState, rising)) { spreadToSides(level, pos, state, here); }
    }

    private void spreadToSides(ServerLevel level, BlockPos pos, FluidState state, BlockState here) {
        int amount = state.isFalling() ? 7 : state.getAmount() - getDropOff(level);
        if (amount <= 0) { return; }
        for (Map.Entry<Direction, FluidState> entry : getSpread(level, pos, here).entrySet()) {
            BlockPos side = pos.relative(entry.getKey());
            BlockState sideState = level.getBlockState(side);
            if (canSpreadTo(level, pos, here, entry.getKey(), side, sideState, level.getFluidState(side), entry.getValue())) { spreadTo(level, side, sideState, entry.getKey(), entry.getValue()); }
        }
    }

    @Override @Nonnull protected FluidState getNewLiquid(@Nonnull ServerLevel level, @Nonnull BlockPos pos, @Nonnull BlockState state) {
        int most = 0;
        int sources = 0;
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            BlockPos side = pos.relative(direction);
            BlockState sideState = level.getBlockState(side);
            FluidState fluid = sideState.getFluidState();
            if (fluid.is(this) && through(level, pos, state, direction, side, sideState, flowingState())) {
                if (fluid.isSource() && EventHooks.canCreateFluidSource(this, level, side, sideState)) { sources++; }
                most = Math.max(most, fluid.getAmount());
            }
        }
        if (sources >= 2) {
            BlockState above = level.getBlockState(pos.above());
            if (above.isSolid() || sourceOfThis(above.getFluidState())) { return getSource(); }
        }
        BlockPos below = pos.below();
        BlockState belowState = level.getBlockState(below);
        FluidState belowFluid = belowState.getFluidState();
        if (!belowFluid.isEmpty() && belowFluid.is(this) && through(level, pos, state, Direction.DOWN, below, belowState, flowingState())) { return getFlowing(8); }
        int amount = most - getDropOff(level);
        return amount <= 0 ? Fluids.EMPTY.defaultFluidState() : limit(level, pos, getFlowing(amount));
    }

    @Override @Nonnull protected Map<Direction, FluidState> getSpread(@Nonnull ServerLevel level, @Nonnull BlockPos pos, @Nonnull BlockState state) {
        int best = FAR;
        Map<Direction, FluidState> spread = Maps.newEnumMap(Direction.class);
        Short2ObjectMap<Pair<BlockState, FluidState>> states = new Short2ObjectOpenHashMap<>();
        Short2BooleanMap holes = new Short2BooleanOpenHashMap();
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            BlockPos side = pos.relative(direction);
            short key = key(pos, side);
            Pair<BlockState, FluidState> held = states.computeIfAbsent(key, ignored -> read(level, side));
            FluidState next = getNewLiquid(level, side, held.getFirst());
            if (blocked(level, next, pos, state, direction, side, held)) { continue; }
            int distance = holes.computeIfAbsent(key, ignored -> holeAbove(level, side, held.getFirst())) ? 0 : slopeDistance(level, side, 1, direction.getOpposite(), held.getFirst(), pos, states, holes);
            if (distance < best) { spread.clear(); }
            if (distance <= best) {
                spread.put(direction, next);
                best = distance;
            }
        }
        return filled(spread);
    }

    private int slopeDistance(LevelReader level, BlockPos pos, int distance, Direction from, BlockState state, BlockPos origin, Short2ObjectMap<Pair<BlockState, FluidState>> states, Short2BooleanMap holes) {
        int best = FAR;
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            if (direction == from) { continue; }
            BlockPos side = pos.relative(direction);
            short key = key(origin, side);
            Pair<BlockState, FluidState> held = states.computeIfAbsent(key, ignored -> read(level, side));
            if (blocked(level, flowingState(), pos, state, direction, side, held)) { continue; }
            if (holes.computeIfAbsent(key, ignored -> holeAbove(level, side, held.getFirst()))) { return distance; }
            if (distance < getSlopeFindDistance(level)) { best = Math.min(best, slopeDistance(level, side, distance + 1, direction.getOpposite(), held.getFirst(), origin, states, holes)); }
        }
        return best;
    }

    private FluidState flowingState() { return getFlowing(8); }

    private boolean holeAbove(BlockGetter level, BlockPos pos, BlockState state) { return hole(level, pos, state, pos.above(), level.getBlockState(pos.above()), flowingState()); }

    private boolean hole(BlockGetter level, BlockPos pos, BlockState state, BlockPos up, BlockState upState, FluidState next) { return through(level, pos, state, Direction.UP, up, upState, upState.getFluidState().is(this) ? flowingState() : next); }

    private boolean blocked(BlockGetter level, FluidState next, BlockPos pos, BlockState state, Direction direction, BlockPos side, Pair<BlockState, FluidState> held) { return sourceOfThis(held.getSecond()) || !through(level, pos, state, direction, side, held.getFirst(), next); }

    private boolean through(BlockGetter level, BlockPos pos, BlockState state, Direction direction, BlockPos side, BlockState sideState, FluidState next) { return canSpreadTo(level, pos, state, direction, side, sideState, Fluids.EMPTY.defaultFluidState(), next); }

    private static boolean canSpreadTo(BlockGetter level, BlockPos from, BlockState fromState, Direction direction, BlockPos to, BlockState toState, FluidState toFluid, FluidState next) { return toFluid.canBeReplacedWith(level, to, next, direction) && !Shapes.mergedFaceOccludes(fromState.getCollisionShape(level, from), toState.getCollisionShape(level, to), direction) && holds(level, to, toState, next); }

    private static boolean holds(BlockGetter level, BlockPos pos, BlockState state, FluidState next) {
        Block block = state.getBlock();
        if (block instanceof LiquidBlockContainer container) { return container.canPlaceLiquid(null, level, pos, state, next); }
        if (block instanceof DoorBlock || state.is(BlockTags.SIGNS) || state.is(Blocks.LADDER) || state.is(Blocks.SUGAR_CANE) || state.is(Blocks.BUBBLE_COLUMN)) { return false; }
        if (state.is(Blocks.NETHER_PORTAL) || state.is(Blocks.END_PORTAL) || state.is(Blocks.END_GATEWAY) || state.is(Blocks.STRUCTURE_VOID)) { return false; }
        return LineCompat.passable(state);
    }

    private boolean sourceOfThis(FluidState state) { return state.is(this) && state.isSource(); }

    private int sourceNeighbors(LevelReader level, BlockPos pos) {
        int count = 0;
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            if (sourceOfThis(level.getFluidState(pos.relative(direction)))) { count++; }
        }
        return count;
    }

    private static Pair<BlockState, FluidState> read(BlockGetter level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return Pair.of(state, state.getFluidState());
    }

    private static short key(BlockPos origin, BlockPos pos) { return (short) ((pos.getX() - origin.getX() + 128 & 0xFF) << 8 | pos.getZ() - origin.getZ() + 128 & 0xFF); }

}
