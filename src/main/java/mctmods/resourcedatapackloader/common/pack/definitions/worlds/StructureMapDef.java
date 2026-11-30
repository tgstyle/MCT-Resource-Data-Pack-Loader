package mctmods.resourcedatapackloader.common.pack.definitions.worlds;

import mctmods.resourcedatapackloader.common.pack.definitions.games.PickDef;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeNames;
import mctmods.resourcedatapackloader.core.util.math.Hashes;

import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public record StructureMapDef(ResourceLocation key, int cell, int ground, int spacing, int chance, @Nullable int[] at, List<String> dimensions, boolean dimensionsAreBlacklist, int minDistanceFromSpawn, boolean noOceans, List<String> biomes, List<String> biomeTypes, boolean biomesAreBlacklist, List<Layer> layers, int cellsWide, int cellsDeep, @Nullable int[] depth, List<PickDef> spawners, @Nullable ResourceLocation loot, @Nullable RespawnDef respawn) {
    public static final int LIMIT = 8;
    public static final int REACH = 8;
    public static final int CELL_MOST = 48;

    public int widest() { return Math.max(cellsWide, cellsDeep) * cell; }

    public boolean fills() { return !spawners.isEmpty() || loot != null; }

    public int baseY(int anchor, long seed) {
        int sink = depth == null ? 0 : depth[0] + Math.floorMod(Hashes.mix(seed, 5, LIMIT, 5), depth[1] - depth[0] + 1);
        return anchor + 1 - ground * cell - sink;
    }

    public boolean allowsBiome(Holder<Biome> biome) {
        if (noOceans && biome.is(BiomeTags.IS_OCEAN)) { return false; }
        if (biomes.isEmpty() && biomeTypes.isEmpty()) { return true; }
        boolean listed = !biomes.isEmpty() && BiomeNames.matches(biomes, biome);
        for (String type : biomeTypes) {
            TagKey<Biome> tag = BiomeNames.tag(type);
            if (tag != null && biome.is(tag)) { listed = true; }
        }
        return listed != biomesAreBlacklist;
    }

    public static int window() { return (REACH + 1) * 16 - CELL_MOST; }

    public record Layer(Map<Character, List<PickDef>> palette, List<String> rows) {}
}
