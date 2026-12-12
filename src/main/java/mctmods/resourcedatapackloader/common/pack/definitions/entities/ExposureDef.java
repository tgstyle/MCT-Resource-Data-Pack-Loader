package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.util.entity.Immunity;

import net.minecraft.resources.Identifier;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

public record ExposureDef(Identifier key, int scanInterval, int range, boolean skipsCreative, int sourcesForNextLevel, Immunity immunity, Map<Identifier, Integer> blocks, Map<String, Integer> items, Map<Identifier, Integer> dimensions, List<ExposureLevelDef> levels, Map<Identifier, Integer> carriers, boolean contagious, Set<Identifier> catchers, int contagionRange, float contagionChance, int contagionDuration, Map<String, Integer> weather, Set<Identifier> weatherDimensions, Set<Identifier> inDimensions, Map<String, Integer> biomes, Map<String, Integer> environments, Map<String, Integer> structures, Map<Identifier, Integer> caveRegions, List<ExposureBandDef> heights, Map<String, Integer> seasons, @Nullable Identifier seasonDimension, RunSpec onClear) {
    public static final List<String> KEYS = List.of("blocks", "items", "dimensions", "carriers", "weather", "biomes", "environments", "structures", "caveRegions", "heights", "levels", "immunity", "immuneItems", "immuneTeams", "onClear", "scanInterval", "range", "sourcesForNextLevel", "skipsCreative", "contagious", "catchers", "contagionRange", "contagionChance", "contagionDuration", "weatherDimensions", "inDimensions", "seasons", "seasonDimension");

    public String name() { return key.getPath(); }

    public boolean spreads() { return contagionRange > 0 && contagionChance > 0.0F && (contagious || !carriers.isEmpty()); }
}
