package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.blocks.shield.ShieldIndexes;
import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.RuleSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.util.dimension.DimensionValues;
import mctmods.resourcedatapackloader.core.config.Config;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;

public final class ContentWeather {
    private static final String KEY = "weatherCeiling";
    private static final DimensionValues<Integer> HEIGHTS = new DimensionValues<>(KEY, ContentDimensions::height, "which is not a whole number");

    private ContentWeather() {}

    public static boolean above(@Nullable LevelReader world, int y) {
        Level level = level(world);
        if (level == null) { return false; }
        Integer ceiling = ceilingFor(level);
        return ceiling != null && y > ceiling;
    }

    public static boolean shut(@Nullable LevelReader world, BlockPos pos) { return above(world, pos.getY()) || ShieldIndexes.weatherShut(world, pos.getX(), pos.getZ()); }

    public static DimensionTraitsDef traits(@Nullable LevelReader world) {
        Level level = level(world);
        DimensionDef def = ContentDimensions.def(level);
        return def == null ? DimensionTraitsDef.DEFAULTS : def.traits();
    }

    public static Biome.Precipitation fallsAs(Level level, Biome biome, Biome.Precipitation found) {
        if (found != Biome.Precipitation.SNOW || traits(level).snow()) { return found; }
        return biome.getBaseTemperature() >= 0.15F ? Biome.Precipitation.RAIN : found;
    }

    @SuppressWarnings("deprecation") public static Biome.Precipitation chilled(Level level, BlockPos pos, Biome biome, Biome.Precipitation found) {
        if (found != Biome.Precipitation.RAIN) { return found; }
        float chill = ContentEnvironments.snow(level, pos).chill();
        return chill > 0.0F && biome.getTemperature(pos) - chill < 0.15F ? Biome.Precipitation.SNOW : found;
    }

    public static boolean rainy(Level level) {
        for (RuleSwitchDef rules : ContentEnvironments.rulings(level.dimension().location())) {
            if (rules.rain() == RuleSwitchDef.ALWAYS_RAINS) { return true; }
        }
        return false;
    }

    public static Biome.Precipitation rained(Level level, BlockPos pos, Biome.Precipitation found) {
        int rain = ContentEnvironments.rain(level, pos);
        if (rain == RuleSwitchDef.ALWAYS_RAINS) { return Biome.Precipitation.RAIN; }
        return rain == RuleSwitchDef.NEVER_RAINS && found == Biome.Precipitation.RAIN ? Biome.Precipitation.NONE : found;
    }

    public static Biome.Precipitation falls(Level level, BlockPos pos, Biome biome, Biome.Precipitation found) { return rained(level, pos, chilled(level, pos, biome, found)); }

    @Nullable public static Level level(@Nullable LevelReader world) { return world instanceof Level own ? own : world instanceof WorldGenLevel region ? region.getLevel() : null; }

    @Nullable private static Integer ceilingFor(Level level) {
        if (ContentControl.off(ContentControl.TERRAIN)) { return null; }
        return HEIGHTS.at(level.dimension().location().toString(), ContentControl.lines(ContentControl.TERRAIN, KEY, Config.worldgen.weatherCeiling()));
    }
}
