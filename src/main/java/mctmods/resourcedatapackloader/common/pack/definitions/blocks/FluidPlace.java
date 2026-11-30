package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeNames;

import java.util.List;
import net.minecraft.world.biome.Biome;

public final class FluidPlace {
    private final List<String> biomes;
    private final List<String> dimensions;

    public FluidPlace(List<String> biomes, List<String> dimensions) {
        this.biomes = biomes;
        this.dimensions = dimensions;
    }

    public boolean matches(Biome biome, int dimension) { return BiomeNames.matches(biomes, biome) && (dimensions.isEmpty() || CardPlace.inAny(dimensions, dimension)); }
}
