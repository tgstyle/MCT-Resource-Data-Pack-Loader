package mctmods.resourcedatapackloader.common.worldgen.feature.tree;

import mctmods.resourcedatapackloader.common.blocks.BlockGroup;
import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.ShapeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.world.BlockFlags;
import mctmods.resourcedatapackloader.common.worldgen.feature.IContentShape;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentImprint;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentPlacer;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.ContentPalette;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

public final class ContentTree implements IContentShape {
    private final AmountDef count;
    private final AmountDef height;
    private final int scatterX;
    private final int scatterZ;
    private final int drift;
    @Nullable private final BlockState log;
    @Nullable private final BlockState leaves;
    private final boolean templated;
    private final boolean vines;
    private final ContentImprint imprint;

    public ContentTree(AmountDef count, ShapeDef shape, @Nullable BlockState log, @Nullable BlockState leaves, ResourceLocation key, ContentImprint imprint) {
        this.count = count;
        this.height = shape.height();
        this.scatterX = shape.scatterX();
        this.scatterZ = shape.scatterZ();
        this.drift = Math.max(1, shape.scatterY());
        this.log = log;
        this.leaves = leaves;
        this.templated = !shape.structures().isEmpty() || !shape.structure().isEmpty();
        this.imprint = imprint;
        this.vines = shape.vines();
        if (!templated && (log == null || leaves == null)) { ContentLog.LOGGER.error("Worldgen {} grows a tree but its log '{}' or leaves '{}' are not registered, so nothing generates", key, shape.log(), shape.leaves()); }
    }

    @Override public boolean places(WorldGenLevel level, ContentPalette palette, BlockState wood, List<BlockState> canopies) {
        if (templated) { return imprint.places(level, palette, wood, canopies); }
        if (log == null || leaves == null || !ContentStates.alike(log, wood)) { return false; }
        for (BlockState canopy : canopies) {
            if (ContentStates.alike(leaves, canopy)) { return true; }
        }
        return canopies.isEmpty();
    }

    @Override public int reach(WorldGenLevel level) { return (templated ? imprint.reach(level) : 0) + Math.max(scatterX, scatterZ); }

    @Override @Nullable public BoundingBox footprint(WorldGenLevel level, RandomSource random, int originX, int originZ) {
        if (count.pick(random) < 1) { return null; }
        int x = originX + ContentPlacer.scatter(random, scatterX);
        int z = originZ + ContentPlacer.scatter(random, scatterZ);
        return templated ? imprint.footprint(level, random, x, z) : new BoundingBox(x, 0, z, x, 0, z);
    }

    @Override public boolean generate(ContentPlacer placer, RandomSource random, BlockPos origin) {
        if (!templated && (log == null || leaves == null)) { return false; }
        WorldGenLevel level = placer.level();
        BlockGroup surface = placer.palette().surface();
        boolean placed = false;
        int attempts = count.pick(random);
        for (int attempt = 0; attempt < attempts; attempt++) {
            int x = origin.getX() + ContentPlacer.scatter(random, scatterX);
            int z = origin.getZ() + ContentPlacer.scatter(random, scatterZ);
            BlockPos top = new BlockPos(x, level.getHeight(Heightmap.Types.MOTION_BLOCKING, x, z), z);
            if (placer.unreadable(top)) { continue; }
            if (Math.abs(top.getY() - origin.getY()) > drift) { continue; }
            if (!surface.isEmpty() && !surface.contains(level.getBlockState(top.below()))) { continue; }
            if (!level.isEmptyBlock(top)) { continue; }
            if (templated) { placed |= imprint.generate(placer, random, top); }
            else { placed |= grow(placer, random, top, Math.max(1, height.pick(random)), surface); }
        }
        return placed;
    }

    private boolean grow(ContentPlacer placer, RandomSource random, BlockPos position, int least, BlockGroup surface) {
        WorldGenLevel level = placer.level();
        int tall = random.nextInt(3) + least;
        if (position.getY() < placer.floorY() || position.getY() >= placer.ceilingY() - tall - 1) { return false; }
        if (placer.keepsAny(position.getX() - 2, position.getZ() - 2, position.getX() + 2, position.getZ() + 2)) { return false; }
        if (!rooted(level, position.below(), surface)) { return false; }
        if (!clear(placer, position, tall)) { return false; }
        BlockPos below = position.below();
        BlockState soil = level.getBlockState(below);
        if (soil.is(Blocks.GRASS_BLOCK) || soil.is(Blocks.FARMLAND)) { level.setBlock(below, Blocks.DIRT.defaultBlockState(), BlockFlags.UPDATE_CLIENTS_KNOWN_SHAPE); }
        Set<BlockPos> canopy = canopy(placer, random, position, tall);
        Set<BlockPos> logs = trunk(placer, position, tall);
        canopy.removeAll(logs);
        settle(placer, canopy, logs);
        if (vines) { hang(placer, random, canopy); }
        return true;
    }

    private static void hang(ContentPlacer placer, RandomSource random, Set<BlockPos> canopy) {
        WorldGenLevel level = placer.level();
        for (BlockPos leaf : canopy) {
            for (Direction side : Direction.Plane.HORIZONTAL) {
                BlockPos at = leaf.relative(side);
                if (random.nextInt(4) != 0 || placer.unreadable(at) || !level.isEmptyBlock(at)) { continue; }
                BlockState vine = Blocks.VINE.defaultBlockState().setValue(VineBlock.getPropertyForFace(side.getOpposite()), true);
                for (int drop = 0; drop < 4 && !placer.unreadable(at) && level.isEmptyBlock(at); drop++) {
                    placer.placeExactly(vine, at.getX(), at.getY(), at.getZ());
                    at = at.below();
                }
            }
        }
    }

    private static boolean rooted(WorldGenLevel level, BlockPos below, BlockGroup surface) { return ContentRegistry.sustains(surface, level, below, (SaplingBlock) Blocks.OAK_SAPLING); }

    private static boolean clear(ContentPlacer placer, BlockPos position, int tall) {
        for (int y = position.getY(); y <= position.getY() + 1 + tall; y++) {
            int reach = 1;
            if (y == position.getY()) { reach = 0; }
            if (y >= position.getY() + 1 + tall - 2) { reach = 2; }
            for (int x = position.getX() - reach; x <= position.getX() + reach; x++) {
                for (int z = position.getZ() - reach; z <= position.getZ() + reach; z++) {
                    BlockPos at = new BlockPos(x, y, z);
                    if (y < placer.floorY() || y >= placer.ceilingY() || placer.unreadable(at)) { return false; }
                    if (!replaceable(placer.level(), at)) { return false; }
                }
            }
        }
        return true;
    }

    private static boolean replaceable(WorldGenLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return state.isAir() || state.is(BlockTags.LEAVES) || state.is(BlockTags.LOGS) || state.is(Blocks.GRASS_BLOCK) || state.is(Blocks.DIRT) || state.is(Blocks.COARSE_DIRT) || state.is(Blocks.PODZOL) || state.is(BlockTags.SAPLINGS) || state.is(Blocks.VINE);
    }

    private Set<BlockPos> canopy(ContentPlacer placer, RandomSource random, BlockPos position, int tall) {
        Set<BlockPos> placed = new HashSet<>();
        for (int y = position.getY() - 3 + tall; y <= position.getY() + tall; y++) {
            int depth = y - (position.getY() + tall);
            int reach = 1 - depth / 2;
            for (int x = position.getX() - reach; x <= position.getX() + reach; x++) {
                int offX = x - position.getX();
                for (int z = position.getZ() - reach; z <= position.getZ() + reach; z++) {
                    int offZ = z - position.getZ();
                    if (Math.abs(offX) == reach && Math.abs(offZ) == reach && (random.nextInt(2) == 0 || depth == 0)) { continue; }
                    if (blocked(placer.level(), new BlockPos(x, y, z))) { continue; }
                    if (placer.placeExactly(leaves, x, y, z)) { placed.add(new BlockPos(x, y, z)); }
                }
            }
        }
        return placed;
    }

    private Set<BlockPos> trunk(ContentPlacer placer, BlockPos position, int tall) {
        Set<BlockPos> placed = new HashSet<>();
        for (int y = 0; y < tall; y++) {
            BlockPos at = position.above(y);
            if (blocked(placer.level(), at)) { continue; }
            if (placer.placeExactly(log, at.getX(), at.getY(), at.getZ())) { placed.add(at); }
        }
        return placed;
    }

    private void settle(ContentPlacer placer, Set<BlockPos> canopy, Set<BlockPos> logs) {
        if (leaves == null || !leaves.hasProperty(LeavesBlock.DISTANCE)) { return; }
        Map<BlockPos, Integer> reached = new HashMap<>();
        ArrayDeque<BlockPos> open = new ArrayDeque<>();
        for (BlockPos wood : logs) {
            reached.put(wood, 0);
            open.add(wood);
        }
        while (!open.isEmpty()) {
            BlockPos at = open.poll();
            int step = reached.get(at) + 1;
            if (step >= LeavesBlock.DECAY_DISTANCE) { continue; }
            for (Direction side : Direction.values()) {
                BlockPos next = at.relative(side);
                if (!canopy.contains(next) || reached.containsKey(next)) { continue; }
                reached.put(next, step);
                open.add(next);
            }
        }
        for (BlockPos leaf : canopy) {
            int distance = reached.getOrDefault(leaf, LeavesBlock.DECAY_DISTANCE);
            placer.placeExactly(leaves.setValue(LeavesBlock.DISTANCE, distance), leaf.getX(), leaf.getY(), leaf.getZ());
        }
    }

    private static boolean blocked(WorldGenLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return !state.isAir() && !state.is(BlockTags.LEAVES) && !state.is(Blocks.VINE);
    }
}
