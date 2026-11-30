package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.blocks.shield.ShieldIndexes;
import mctmods.resourcedatapackloader.common.dimension.ContentDimensionRules;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.RuleSwitchDef;
import mctmods.resourcedatapackloader.common.util.dimension.DimensionHeights;
import mctmods.resourcedatapackloader.core.config.Config;

import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

public final class ContentWeather {
    private static final float RAIN_LEAST = 0.15F;
    private static final DimensionHeights HEIGHTS = new DimensionHeights("weatherCeiling");

    private ContentWeather() {}

    public static boolean above(@Nullable World world, int y) {
        if (world == null) { return false; }
        Integer ceiling = ceilingFor(world.provider.getDimension());
        return ceiling != null && y > ceiling;
    }

    public static boolean shut(World world, BlockPos pos) { return above(world, pos.getY()) || ShieldIndexes.weatherShut(world, pos.getX(), pos.getZ()); }

    public static int rain(World world, BlockPos pos) { return ContentEnvironments.rules(world, pos).rain; }

    public static boolean rainy(World world) {
        for (RuleSwitchDef rules : ContentEnvironments.rulings(world.provider.getDimension())) {
            if (rules.rain == RuleSwitchDef.ALWAYS_RAINS) { return true; }
        }
        return false;
    }

    public static boolean rains(World world, BlockPos pos) {
        int rain = rain(world, pos);
        return rain == RuleSwitchDef.ALWAYS_RAINS || rain != RuleSwitchDef.NEVER_RAINS && world.getBiome(pos).canRain();
    }

    public static float fallTemperature(World world, BlockPos pos, float own) {
        float chilled = ContentDimensionRules.chilled(world, pos, own);
        return rain(world, pos) == RuleSwitchDef.ALWAYS_RAINS ? Math.max(chilled, RAIN_LEAST) : chilled;
    }

    public static boolean dry(World world, BlockPos top) {
        int rain = rain(world, top);
        if (rain == RuleSwitchDef.ALWAYS_RAINS) { return false; }
        Biome biome = world.getBiome(top);
        if (!biome.canRain() && !biome.getEnableSnow()) { return true; }
        return rain == RuleSwitchDef.NEVER_RAINS && warm(world, top);
    }

    public static boolean warm(World world, BlockPos pos) { return ContentDimensionRules.chilled(world, pos, world.getBiome(pos).getTemperature(pos)) >= RAIN_LEAST; }

    @Nullable public static Integer ceilingFor(int dimension) { return HEIGHTS.terrain(dimension, () -> Config.worldgen.weatherCeiling); }
}
