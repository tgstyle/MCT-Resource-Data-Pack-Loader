package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeNames;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public record FluidPlace(List<String> biomes, List<String> dimensions) {
    public FluidPlace { dimensions = CardPlace.dimensionIds(dimensions); }
    public boolean matches(Level level, BlockPos pos) { return BiomeNames.matches(biomes, level.getBiome(pos)) && (dimensions.isEmpty() || CardPlace.inAny(dimensions, level)); }
}
