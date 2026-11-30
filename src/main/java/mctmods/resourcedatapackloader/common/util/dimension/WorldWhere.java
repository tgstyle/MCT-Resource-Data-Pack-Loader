package mctmods.resourcedatapackloader.common.util.dimension;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.environment.ContentSeasons;
import mctmods.resourcedatapackloader.common.environment.SeasonState;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.CaveRegionDef;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeNames;
import mctmods.resourcedatapackloader.common.worldgen.carver.ContentCaveRegions;

import java.util.Collections;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class WorldWhere {
    private WorldWhere() {}

    public static boolean outsideBiomes(World world, BlockPos pos, List<String> wanted) { return !BiomeNames.matches(wanted, world.getBiome(pos)); }

    public static boolean outsideEnvironments(World world, BlockPos pos, List<String> wanted) { return Collections.disjoint(wanted, ContentEnvironments.activeAt(world, pos)); }

    public static boolean inDimensions(World world, List<String> wanted) { return CardPlace.inAny(wanted, world.provider.getDimension()); }

    public static boolean outsideSeasons(World world, String dimension, List<String> wanted) {
        SeasonState state = ContentSeasons.state(dimension.isEmpty() ? null : new ResourceLocation(dimension), world.provider.getDimension());
        return state == null || !state.isOneOf(wanted);
    }

    public static boolean inStructures(World world, BlockPos pos, List<String> wanted, int radius) { return CardPlace.inStructure(world, pos, wanted, radius); }

    public static boolean inCaveRegions(World world, BlockPos pos, List<ResourceLocation> wanted) {
        CaveRegionDef region = ContentCaveRegions.regionAt(world, pos.getX(), pos.getY(), pos.getZ());
        return region != null && wanted.contains(region.key);
    }
}
