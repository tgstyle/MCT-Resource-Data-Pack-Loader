package mctmods.resourcedatapackloader.common.pack.definitions.worlds;

import mctmods.resourcedatapackloader.common.pack.definitions.games.PickDef;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeFilter;
import mctmods.resourcedatapackloader.common.util.worldgen.Biomes;
import mctmods.resourcedatapackloader.common.util.worldgen.FillRules;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.math.MathUtil;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;

public final class StructureMapDef {
    public static final int LIMIT = 8;
    public final ResourceLocation key;
    public final int cell;
    public final int ground;
    public final int spacing;
    public final int chance;
    @Nullable public final int[] at;
    public final Set<Integer> dimensions;
    public final Layer[] layers;
    @Nullable public final int[] depth;
    public final List<PickDef> spawners;
    @Nullable public final ResourceLocation loot;
    public final FillRules fillRules;
    public final int cellsWide;
    public final int cellsDeep;
    public final int widest;
    @Nullable public final RespawnDef respawn;
    public final boolean dimensionsAreBlacklist;
    public final int minDistanceFromSpawn;
    public final boolean noOceans;
    public final List<String> biomes;
    public final List<String> biomeTypes;
    public final boolean biomesAreBlacklist;
    private volatile Resolved resolved;

    public StructureMapDef(ResourceLocation key, int cell, int ground, int spacing, int chance, @Nullable int[] at, Set<Integer> dimensions, boolean dimensionsAreBlacklist, int minDistanceFromSpawn, boolean noOceans, List<String> biomes, List<String> biomeTypes, boolean biomesAreBlacklist, Layer[] layers, @Nullable int[] depth, List<PickDef> spawners, @Nullable ResourceLocation loot, @Nullable RespawnDef respawn) {
        this.dimensionsAreBlacklist = dimensionsAreBlacklist;
        this.minDistanceFromSpawn = minDistanceFromSpawn;
        this.noOceans = noOceans;
        this.biomes = biomes;
        this.biomeTypes = biomeTypes;
        this.biomesAreBlacklist = biomesAreBlacklist;
        this.key = key;
        this.cell = cell;
        this.ground = ground;
        this.spacing = spacing;
        this.chance = chance;
        this.at = at;
        this.dimensions = dimensions;
        this.layers = layers;
        this.depth = depth;
        this.spawners = spawners;
        this.loot = loot;
        this.fillRules = new FillRules(key, spawners, loot);
        this.respawn = respawn;
        int wide = 1;
        int deep = 1;
        for (Layer layer : layers) {
            deep = Math.max(deep, layer.rows.length);
            for (String row : layer.rows) { wide = Math.max(wide, row.length()); }
        }
        this.cellsWide = wide;
        this.cellsDeep = deep;
        this.widest = Math.max(wide, deep) * cell;
    }

    public boolean fills() { return !spawners.isEmpty() || loot != null; }

    public int baseY(int anchor, long seed) {
        int sink = depth == null ? 0 : depth[0] + (int) Math.floorMod(MathUtil.mix(seed, 5, LIMIT, 5), depth[1] - depth[0] + 1);
        return anchor + 1 - ground * cell - sink;
    }

    public boolean allowsDimension(int dimension) { return BiomeFilter.allowsDimension(dimensions, dimensionsAreBlacklist, dimension); }

    public boolean allowsBiome(Biome biome) {
        if (noOceans && BiomeDictionary.hasType(biome, BiomeDictionary.Type.OCEAN)) { return false; }
        if (biomes.isEmpty() && biomeTypes.isEmpty()) { return true; }
        Resolved held = resolved;
        if (held == null) {
            held = new Resolved(this);
            resolved = held;
        }
        return !BiomeFilter.blocked(held.named, held.types, biomesAreBlacklist, biome);
    }

    private static final class Resolved {
        private final Set<Biome> named = new HashSet<>();
        private final List<BiomeDictionary.Type> types = new ArrayList<>();

        private Resolved(StructureMapDef def) {
            for (String name : def.biomes) {
                Biome found = Biomes.byName(name, def.key.getNamespace());
                if (found != null) { named.add(found); }
                else { ContentLog.LOGGER.onceWarn("Structure map {} names biome {}, which is not registered, leaving it out", def.key, name); }
            }
            for (String name : def.biomeTypes) {
                BiomeDictionary.Type type = WorldgenDef.knownType(name);
                if (type != null) { types.add(type); }
                else { ContentLog.LOGGER.onceWarn("Structure map {} names biome type '{}', which no biome type answers to", def.key, name); }
            }
        }
    }

    public static final class Layer {
        public final Map<Character, List<PickDef>> palette;
        public final String[] rows;

        public Layer(Map<Character, List<PickDef>> palette, String[] rows) {
            this.palette = palette;
            this.rows = rows;
        }
    }
}
