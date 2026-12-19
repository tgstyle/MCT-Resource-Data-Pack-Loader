package mctmods.resourcedatapackloader.common.util.worldgen;

import mctmods.resourcedatapackloader.core.util.LineCompat;

import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.levelgen.RandomState;

public final class LineBiomes {
    private LineBiomes() {}

    public static BiomeManager with(WorldGenLevel level, @SuppressWarnings("unused") RandomState random, LineCompat.INoiseBiomes biomes) { return new BiomeManager(biomes::at, BiomeManager.obfuscateSeed(level.getSeed())); }
}
