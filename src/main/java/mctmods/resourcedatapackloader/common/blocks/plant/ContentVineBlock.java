package mctmods.resourcedatapackloader.common.blocks.plant;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.GrowthDef;
import mctmods.resourcedatapackloader.common.util.block.EnchantPower;
import mctmods.resourcedatapackloader.common.util.plant.TallPlants;
import mctmods.resourcedatapackloader.common.util.world.BlockEffects;

import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.CommonHooks;

public final class ContentVineBlock extends VineBlock {
    private final BlockDef def;
    private final GrowthDef growth;

    public ContentVineBlock(BlockDef def, GrowthDef growth, Properties properties) {
        super(properties);
        this.def = def;
        this.growth = growth;
    }

    @Override public float getEnchantPowerBonus(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos) { return EnchantPower.of(def); }

    @Override public void animateTick(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull RandomSource random) {
        super.animateTick(state, level, pos, random);
        BlockEffects.display(state, level, pos, random);
    }

    @Override protected boolean isRandomlyTicking(@Nonnull BlockState state) { return growth.maxHeight() > 1 || growth.spread() > 0; }

    @Override protected void randomTick(@Nonnull BlockState state, @Nonnull ServerLevel level, @Nonnull BlockPos pos, @Nonnull RandomSource random) {
        if (random.nextInt(Math.max(1, growth.stages())) != 0) { return; }
        if (growth.spread() > 0 && spread(level, pos, random)) { return; }
        if (growth.maxHeight() <= 1) { return; }
        BlockPos below = pos.below();
        if (!level.isEmptyBlock(below)) { return; }
        if (TallPlants.run(level, pos, this, Direction.UP) >= growth.maxHeight()) { return; }
        if (!CommonHooks.canCropGrow(level, pos, state, true)) { return; }
        level.setBlock(below, state, Block.UPDATE_CLIENTS);
        CommonHooks.fireCropGrowPost(level, pos, state);
    }

    private boolean spread(ServerLevel level, BlockPos pos, RandomSource random) {
        if (crowded(level, pos)) { return false; }
        BlockPos beside = pos.relative(Direction.Plane.HORIZONTAL.getRandomDirection(random));
        if (!level.isEmptyBlock(beside)) { return false; }
        BlockState carried = defaultBlockState();
        boolean anchored = false;
        for (Direction wall : Direction.Plane.HORIZONTAL) {
            if (!isAcceptableNeighbour(level, beside.relative(wall), wall)) { continue; }
            carried = carried.setValue(getPropertyForFace(wall), Boolean.TRUE);
            anchored = true;
        }
        if (!anchored) { return false; }
        BlockState here = level.getBlockState(pos);
        if (!CommonHooks.canCropGrow(level, pos, here, true)) { return true; }
        level.setBlock(beside, carried, Block.UPDATE_CLIENTS);
        CommonHooks.fireCropGrowPost(level, pos, here);
        return true;
    }

    private boolean crowded(ServerLevel level, BlockPos pos) {
        int found = 0;
        for (BlockPos near : BlockPos.betweenClosed(pos.offset(-2, -1, -2), pos.offset(2, 1, 2))) {
            if (level.getBlockState(near).is(this) && ++found >= growth.spread()) { return true; }
        }
        return false;
    }
}
