package mctmods.resourcedatapackloader.common.locate;

import mctmods.resourcedatapackloader.core.util.LineCompat;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Direction;
import net.minecraft.core.QuartPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

public final class ContentBiomeSearch {
    private static final int RANGE = 6400;
    private static final int STEP = 32;
    private static final int VERTICAL = 64;

    private ContentBiomeSearch() {}

    @Nullable public static BlockPos find(ServerLevel level, ServerPlayer player, ResourceKey<Biome> target, String named, BlockPos from, boolean next) {
        ChunkGenerator generator = level.getChunkSource().getGenerator();
        if (generator.getBiomeSource().possibleBiomes().stream().noneMatch(held -> held.is(target))) { return null; }
        List<BlockPos> been = new ArrayList<>();
        if (next) {
            been.addAll(ContentStructureSearch.been(player, named));
            been.add(from);
        }
        LineCompat.INoiseBiomes biomes = LineCompat.noiseBiomes(generator.getBiomeSource(), level.getChunkSource().randomState());
        int[] heights = Mth.outFromOrigin(from.getY(), level.getMinY() + 1, level.getMaxY() + 1, VERTICAL).toArray();
        for (BlockPos.MutableBlockPos column : BlockPos.spiralAround(BlockPos.ZERO, RANGE / STEP, Direction.EAST, Direction.SOUTH)) {
            int x = from.getX() + column.getX() * STEP;
            int z = from.getZ() + column.getZ() * STEP;
            if (!somewhere(biomes, target, x, z, heights)) { continue; }
            int surface = generator.getFirstFreeHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, level, level.getChunkSource().randomState());
            BlockPos site = new BlockPos(x, surface, z);
            if (ContentStructureSearch.beenNear(been, site)) { continue; }
            if (biomeAt(biomes, x, surface, z, target)) { return site; }
        }
        return null;
    }

    @Nullable public static BlockPos locate(ServerLevel level, ResourceKey<Biome> target, BlockPos from) {
        Pair<BlockPos, Holder<Biome>> found = level.findClosestBiome3d(held -> held.is(target), from, RANGE, STEP, VERTICAL);
        return found == null ? null : found.getFirst();
    }

    private static boolean somewhere(LineCompat.INoiseBiomes biomes, ResourceKey<Biome> target, int x, int z, int[] heights) {
        for (int y : heights) {
            if (biomeAt(biomes, x, y, z, target)) { return true; }
        }
        return false;
    }

    private static boolean biomeAt(LineCompat.INoiseBiomes biomes, int x, int y, int z, ResourceKey<Biome> target) { return biomes.at(QuartPos.fromBlock(x), QuartPos.fromBlock(y), QuartPos.fromBlock(z)).is(target); }
}
