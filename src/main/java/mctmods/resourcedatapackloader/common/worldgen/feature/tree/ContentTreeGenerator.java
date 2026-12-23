package mctmods.resourcedatapackloader.common.worldgen.feature.tree;

import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.blocks.BlockGroup;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentPlacer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Set;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSapling;
import net.minecraft.block.BlockVine;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;

public class ContentTreeGenerator extends WorldGenAbstractTree {
    private final IBlockState log;
    private final IBlockState leaves;
    private final int minHeight;
    private final BlockGroup soil;

    private final boolean vines;

    public ContentTreeGenerator(boolean notify, int minHeight, IBlockState log, IBlockState leaves, Set<Block> soil) { this(notify, minHeight, log, leaves, BlockGroup.of(soil, Collections.emptySet()), false); }

    public ContentTreeGenerator(boolean notify, int minHeight, IBlockState log, IBlockState leaves, BlockGroup soil, boolean vines) {
        super(notify);
        this.minHeight = Math.max(1, minHeight);
        this.log = log;
        this.leaves = leaves;
        this.soil = soil;
        this.vines = vines;
    }

    @Override public boolean generate(@Nonnull World world, @Nonnull Random random, @Nonnull BlockPos position) {
        int height = random.nextInt(3) + minHeight;
        if (position.getY() < 1 || position.getY() >= world.getHeight() - height - 1) { return false; }
        if (ContentPlacer.keepsAny(position.getX() - 2, position.getZ() - 2, position.getX() + 2, position.getZ() + 2)) { return false; }
        if (!rooted(world, position.down())) { return false; }
        if (!clear(world, position, height)) { return false; }
        IBlockState under = world.getBlockState(position.down());
        under.getBlock().onPlantGrow(under, world, position.down(), position);
        List<BlockPos> grown = new ArrayList<>();
        canopy(world, random, position, height, grown);
        trunk(world, position, height);
        if (vines) { hang(world, random, grown); }
        return true;
    }

    private void hang(World world, Random random, List<BlockPos> grown) {
        for (BlockPos leaf : grown) {
            for (EnumFacing side : EnumFacing.Plane.HORIZONTAL) {
                BlockPos at = leaf.offset(side);
                if (random.nextInt(4) != 0 || !world.isAirBlock(at)) { continue; }
                IBlockState vine = Blocks.VINE.getDefaultState().withProperty(BlockVine.getPropertyFor(side.getOpposite()), true);
                for (int drop = 0; drop < 4 && world.isAirBlock(at); drop++) {
                    setBlockAndNotifyAdequately(world, at, vine);
                    at = at.down();
                }
            }
        }
    }

    private boolean rooted(World world, BlockPos below) { return ContentSetup.sustains(soil, world, below, (BlockSapling) Blocks.SAPLING); }

    private boolean clear(World world, BlockPos position, int height) {
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int y = position.getY(); y <= position.getY() + 1 + height; y++) {
            int reach = 1;
            if (y == position.getY()) { reach = 0; }
            if (y >= position.getY() + 1 + height - 2) { reach = 2; }
            for (int x = position.getX() - reach; x <= position.getX() + reach; x++) {
                for (int z = position.getZ() - reach; z <= position.getZ() + reach; z++) {
                    if (y < 0 || y >= world.getHeight()) { return false; }
                    if (!isReplaceable(world, cursor.setPos(x, y, z))) { return false; }
                }
            }
        }
        return true;
    }

    private void canopy(World world, Random random, BlockPos position, int height, List<BlockPos> grown) {
        for (int y = position.getY() - 3 + height; y <= position.getY() + height; y++) {
            int depth = y - (position.getY() + height);
            int reach = 1 - depth / 2;
            for (int x = position.getX() - reach; x <= position.getX() + reach; x++) {
                int dx = x - position.getX();
                for (int z = position.getZ() - reach; z <= position.getZ() + reach; z++) {
                    int dz = z - position.getZ();
                    if (Math.abs(dx) == reach && Math.abs(dz) == reach && (random.nextInt(2) == 0 || depth == 0)) { continue; }
                    BlockPos at = new BlockPos(x, y, z);
                    IBlockState state = world.getBlockState(at);
                    if (!open(world, at, state)) { continue; }
                    setBlockAndNotifyAdequately(world, at, leaves);
                    grown.add(at);
                }
            }
        }
    }

    private void trunk(World world, BlockPos position, int height) {
        for (int y = 0; y < height; y++) {
            BlockPos at = position.up(y);
            IBlockState state = world.getBlockState(at);
            if (!open(world, at, state)) { continue; }
            setBlockAndNotifyAdequately(world, at, log);
        }
    }

    static boolean open(World world, BlockPos at, IBlockState state) { return state.getBlock().isAir(state, world, at) || state.getBlock().isLeaves(state, world, at) || state.getMaterial() == Material.VINE; }
}
