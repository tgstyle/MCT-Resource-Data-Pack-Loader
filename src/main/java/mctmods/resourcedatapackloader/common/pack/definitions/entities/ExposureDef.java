package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.util.entity.Immunity;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class ExposureDef {
    public static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("blocks", "items", "dimensions", "carriers", "weather", "biomes", "environments", "structures", "caveRegions", "heights", "levels", "immunity", "immuneItems", "immuneTeams", "onClear", "scanInterval", "range", "sourcesForNextLevel", "skipsCreative", "contagious", "catchers", "contagionRange", "contagionChance", "contagionDuration", "weatherDimensions", "inDimensions", "seasons", "seasonDimension"));
    public final ResourceLocation registryName;
    public final String name;
    public final int scanInterval;
    public final int range;
    public final boolean skipsCreative;
    public final int sourcesForNextLevel;
    public final Immunity immunity;
    public final Map<ResourceLocation, Integer> blocks;
    public final Map<String, Integer> items;
    public final Map<Integer, Integer> dimensions;
    public final List<ExposureLevelDef> levels;
    public final Map<ResourceLocation, Integer> carriers;
    public final boolean contagious;
    public final Set<ResourceLocation> catchers;
    public final int contagionRange;
    public final float contagionChance;
    public final int contagionDuration;
    public final Map<String, Integer> weather;
    public final Set<Integer> weatherDimensions;
    public final Set<Integer> inDimensions;
    public final Map<String, Integer> biomes;
    public final Map<String, Integer> environments;
    public final Map<String, Integer> structures;
    public final Map<ResourceLocation, Integer> caveRegions;
    public final List<ExposureBandDef> heights;
    public final Map<String, Integer> seasons;
    @Nullable public final ResourceLocation seasonDimension;
    public final RunSpec onClear;

    public ExposureDef(ResourceLocation registryName, int scanInterval, int range, boolean skipsCreative, int sourcesForNextLevel, Immunity immunity, Map<ResourceLocation, Integer> blocks, Map<String, Integer> items, Map<Integer, Integer> dimensions, List<ExposureLevelDef> levels, Map<ResourceLocation, Integer> carriers, boolean contagious, Set<ResourceLocation> catchers, int contagionRange, float contagionChance, int contagionDuration, Map<String, Integer> weather, Set<Integer> weatherDimensions, Set<Integer> inDimensions, Map<String, Integer> biomes, Map<String, Integer> environments, Map<String, Integer> structures, Map<ResourceLocation, Integer> caveRegions, List<ExposureBandDef> heights, Map<String, Integer> seasons, @Nullable ResourceLocation seasonDimension, RunSpec onClear) {
        this.registryName = registryName;
        this.name = registryName.getPath();
        this.scanInterval = scanInterval;
        this.range = range;
        this.skipsCreative = skipsCreative;
        this.sourcesForNextLevel = sourcesForNextLevel;
        this.immunity = immunity;
        this.blocks = blocks;
        this.items = items;
        this.dimensions = dimensions;
        this.levels = levels;
        this.carriers = carriers;
        this.contagious = contagious;
        this.catchers = catchers;
        this.contagionRange = contagionRange;
        this.contagionChance = contagionChance;
        this.contagionDuration = contagionDuration;
        this.weather = weather;
        this.weatherDimensions = weatherDimensions;
        this.inDimensions = inDimensions;
        this.biomes = biomes;
        this.environments = environments;
        this.structures = structures;
        this.caveRegions = caveRegions;
        this.heights = heights;
        this.seasons = seasons;
        this.seasonDimension = seasonDimension;
        this.onClear = onClear;
    }

    public boolean spreads() { return contagionRange > 0 && contagionChance > 0.0F && (contagious || !carriers.isEmpty()); }
}
