package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.util.entity.Immunity;

import net.minecraft.resources.ResourceLocation;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

public record ExposureDef(ResourceLocation key, int scanInterval, int range, boolean skipsCreative, int sourcesForNextLevel, Immunity immunity, Map<ResourceLocation, Integer> blocks, Map<String, Integer> items, Map<ResourceLocation, Integer> dimensions, List<ExposureLevelDef> levels, Map<ResourceLocation, Integer> carriers, boolean contagious, Set<ResourceLocation> catchers, int contagionRange, float contagionChance, int contagionDuration, Map<String, Integer> weather, Set<ResourceLocation> weatherDimensions, Set<ResourceLocation> inDimensions, Map<String, Integer> biomes, Map<String, Integer> environments, Map<String, Integer> structures, Map<ResourceLocation, Integer> caveRegions, List<ExposureBandDef> heights, Map<String, Integer> seasons, @Nullable ResourceLocation seasonDimension, RunSpec onClear) {
    public static final List<String> KEYS = List.of("blocks", "items", "dimensions", "carriers", "weather", "biomes", "environments", "structures", "caveRegions", "heights", "levels", "immunity", "immuneItems", "immuneTeams", "onClear", "scanInterval", "range", "sourcesForNextLevel", "skipsCreative", "contagious", "catchers", "contagionRange", "contagionChance", "contagionDuration", "weatherDimensions", "inDimensions", "seasons", "seasonDimension");

    public String name() { return key.getPath(); }

    public boolean spreads() { return contagionRange > 0 && contagionChance > 0.0F && (contagious || !carriers.isEmpty()); }
}
