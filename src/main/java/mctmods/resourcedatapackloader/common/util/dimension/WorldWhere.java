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
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

public final class WorldWhere {
    private WorldWhere() {}

    public static boolean outsideBiomes(Level level, BlockPos pos, List<String> wanted) { return !BiomeNames.matches(wanted, level.getBiome(pos)); }

    public static boolean outsideEnvironments(Level level, BlockPos pos, List<String> wanted) { return Collections.disjoint(wanted, ContentEnvironments.activeAt(level, pos)); }

    public static boolean outsideDimensions(Level level, List<String> wanted) { return !CardPlace.inAny(wanted, level); }

    public static boolean outsideSeasons(Level level, String dimension, List<String> wanted) {
        SeasonState state = ContentSeasons.state(dimension.isEmpty() ? null : ResourceLocation.tryParse(dimension), level.dimension().location());
        return state == null || !state.isOneOf(wanted);
    }

    public static boolean inStructures(Level level, BlockPos pos, List<String> wanted, int radius) { return level instanceof ServerLevel server && CardPlace.inStructure(server, pos, wanted, radius); }

    public static boolean inCaveRegions(ServerLevel level, BlockPos pos, List<ResourceLocation> wanted) {
        CaveRegionDef region = ContentCaveRegions.regionAt(level, pos);
        return region != null && wanted.contains(region.key());
    }
}
