package mctmods.resourcedatapackloader.common.util.dimension;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.environment.ContentSeasons;
import mctmods.resourcedatapackloader.common.environment.SeasonState;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ExposureBandDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ExposureDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.CaveRegionDef;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeNames;
import mctmods.resourcedatapackloader.common.worldgen.carver.ContentCaveRegions;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.biome.Biome;

public final class ExposurePlaces {
    private static final Map<ExposureDef, Boolean> CHECKED = new IdentityHashMap<>();

    private ExposurePlaces() {}

    public static int level(ExposureDef def, ServerPlayer player) {
        if (def.biomes().isEmpty() && def.environments().isEmpty() && def.structures().isEmpty() && def.caveRegions().isEmpty() && def.heights().isEmpty() && def.seasons().isEmpty()) { return 0; }
        ServerLevel level = player.serverLevel();
        BlockPos feet = player.blockPosition();
        warnUnknown(def, level);
        int reached = Math.max(Math.max(Math.max(biomeLevel(def, level, feet), environmentLevel(def, level)), structureLevel(def, level, feet)), Math.max(regionLevel(def, level, feet), heightLevel(def, feet.getY())));
        return Math.max(reached, seasonLevel(def, level));
    }

    private static int seasonLevel(ExposureDef def, ServerLevel level) {
        if (def.seasons().isEmpty()) { return 0; }
        SeasonState state = ContentSeasons.state(def.seasonDimension(), level.dimension().location());
        return state == null ? 0 : best(def.seasons(), name -> state.isOneOf(List.of(name)));
    }

    private static int environmentLevel(ExposureDef def, ServerLevel level) {
        int reached = 0;
        for (String name : ContentEnvironments.active(level.dimension().location())) { reached = Math.max(reached, def.environments().getOrDefault(name, 0)); }
        return reached;
    }

    private static int biomeLevel(ExposureDef def, ServerLevel level, BlockPos feet) {
        if (def.biomes().isEmpty()) { return 0; }
        Holder<Biome> biome = level.getBiome(feet);
        return best(def.biomes(), name -> BiomeNames.matches(List.of(name), biome));
    }

    private static int structureLevel(ExposureDef def, ServerLevel level, BlockPos feet) {
        if (def.structures().isEmpty()) { return 0; }
        return best(def.structures(), name -> CardPlace.inStructure(level, feet, List.of(name), def.range()));
    }

    private static int best(Map<String, Integer> levels, Predicate<String> match) {
        int reached = 0;
        for (Map.Entry<String, Integer> entry : levels.entrySet()) {
            if (entry.getValue() > reached && match.test(entry.getKey())) { reached = entry.getValue(); }
        }
        return reached;
    }

    private static int regionLevel(ExposureDef def, ServerLevel level, BlockPos feet) {
        if (def.caveRegions().isEmpty()) { return 0; }
        CaveRegionDef region = ContentCaveRegions.regionAt(level, feet);
        return region == null ? 0 : def.caveRegions().getOrDefault(region.key(), 0);
    }

    private static int heightLevel(ExposureDef def, int y) {
        int reached = 0;
        for (ExposureBandDef band : def.heights()) {
            if (band.level() > reached && y >= band.from() && y <= band.to()) { reached = band.level(); }
        }
        return reached;
    }

    private static void warnUnknown(ExposureDef def, ServerLevel level) {
        if (CHECKED.put(def, Boolean.TRUE) != null) { return; }
        for (String name : def.biomes().keySet()) {
            if (!name.startsWith("#") && !knownBiome(level, name)) { ContentLog.LOGGER.error("Exposure {} names biome {}, which is not registered, so it is ignored", def.key(), name); }
        }
    }

    private static boolean knownBiome(ServerLevel level, String name) {
        for (ResourceLocation held : level.registryAccess().registryOrThrow(Registries.BIOME).keySet()) {
            if (held.toString().equals(name) || held.getPath().equals(name)) { return true; }
        }
        return false;
    }
}
