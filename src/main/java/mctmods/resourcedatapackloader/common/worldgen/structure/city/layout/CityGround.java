package mctmods.resourcedatapackloader.common.worldgen.structure.city.layout;

import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.pregen.ContentPregen;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeNames;
import mctmods.resourcedatapackloader.common.util.worldgen.LineSurface;
import mctmods.resourcedatapackloader.common.util.worldgen.LineWorldStone;
import mctmods.resourcedatapackloader.common.worldgen.biome.ContentBiomes;
import mctmods.resourcedatapackloader.common.worldgen.structure.ContentStructureControl;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.ContentCity;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.piece.ContentCitySewerPiece;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.LineCompat;
import mctmods.resourcedatapackloader.core.util.concurrent.Capped;
import mctmods.resourcedatapackloader.core.util.concurrent.Parallel;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.QuartPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;

public final class CityGround {
    public static final List<String> VILLAGE_TYPES = List.of("plains", "desert", "savanna", "snowy", "taiga");
    private static final Identifier MANSIONS = Identifier.withDefaultNamespace("woodland_mansions");
    private static final int HEIGHTS_HELD = 1 << 18;
    private static final Map<Column, Integer> HEIGHTS = new ConcurrentHashMap<>();
    private static final int CELLS_HELD = 256;
    private static final Map<Cell, CityCells> CELLS = new ConcurrentHashMap<>();
    private final long seed;
    private final ChunkGenerator generator;
    private final RandomState random;
    private final LevelHeightAccessor height;
    private final HolderGetter.Provider registries;
    @Nullable private LineCompat.INoiseBiomes biomes;

    private CityGround(long seed, ChunkGenerator generator, RandomState random, LevelHeightAccessor height, HolderGetter.Provider registries) {
        this.seed = seed;
        this.generator = generator;
        this.random = random;
        this.height = height;
        this.registries = registries;
    }

    private record Column(ChunkGenerator generator, RandomState random, int bottom, int depth, Heightmap.Types type, int x, int z) {}

    private record Cell(ChunkGenerator generator, RandomState random, int bottom, int depth, int x, int z) {}

    public static CityGround of(Structure.GenerationContext context) { return new CityGround(context.seed(), context.chunkGenerator(), context.randomState(), context.heightAccessor(), context.registryAccess()); }

    public static CityGround of(WorldGenLevel level) { return new CityGround(level.getSeed(), level.getLevel().getChunkSource().getGenerator(), level.getLevel().getChunkSource().randomState(), level, level.registryAccess()); }

    public static CityGround of(long seed, ChunkGenerator generator, RandomState random, HolderGetter.Provider registries) { return new CityGround(seed, generator, random, LevelHeightAccessor.create(generator.getMinY(), generator.getGenDepth()), registries); }

    public long seed() { return seed; }

    public int sea() { return generator.getSeaLevel(); }

    public int surface(int x, int z) { return height(x, z, Heightmap.Types.WORLD_SURFACE_WG); }

    public int floor(int x, int z) { return height(x, z, Heightmap.Types.OCEAN_FLOOR_WG); }

    private int height(int x, int z, Heightmap.Types type) {
        Column key = column(type, x, z);
        Integer known = HEIGHTS.get(key);
        if (known != null) { return known; }
        ContentPregen.worldgenMoved();
        if (generator.getClass() != NoiseBasedChunkGenerator.class) {
            int found = generator.getFirstFreeHeight(x, z, type, height, random) - 1;
            hold(key, found);
            return found;
        }
        NoiseBasedChunkGenerator noise = (NoiseBasedChunkGenerator) generator;
        NoiseSettings shape = shape(noise);
        int width = CityCells.width(shape);
        if (width <= 0) {
            hold(key, height.getMinY() - 1);
            return height.getMinY() - 1;
        }
        Cell cellKey = new Cell(generator, random, height.getMinY(), height.getHeight(), Math.floorDiv(x, width), Math.floorDiv(z, width));
        CityCells cell = CELLS.get(cellKey);
        if (cell == null) {
            CityCells made = new CityCells(noise, random, shape, cellKey.x() * width, cellKey.z() * width);
            Capped.room(CELLS, CELLS_HELD, "terrain cell");
            CityCells kept = CELLS.putIfAbsent(cellKey, made);
            cell = kept == null ? made : kept;
        }
        return held(cell, x, z, type);
    }

    public void warm(int minX, int minZ, int maxX, int maxZ) {
        if (generator.getClass() != NoiseBasedChunkGenerator.class) { return; }
        NoiseBasedChunkGenerator noise = (NoiseBasedChunkGenerator) generator;
        NoiseSettings shape = shape(noise);
        int width = CityCells.width(shape);
        if (width <= 0) { return; }
        List<int[]> open = new ArrayList<>();
        for (int cellX = Math.floorDiv(minX, width); cellX <= Math.floorDiv(maxX, width); cellX++) {
            for (int cellZ = Math.floorDiv(minZ, width); cellZ <= Math.floorDiv(maxZ, width); cellZ++) {
                if (unknown(cellX * width, cellZ * width, width)) { open.add(new int[] {cellX, cellZ}); }
            }
        }
        if (open.isEmpty()) { return; }
        ContentPregen.worldgenMoved();
        Parallel.each(open.size(), at -> {
            int originX = open.get(at)[0] * width;
            int originZ = open.get(at)[1] * width;
            CityCells cell = new CityCells(noise, random, shape, originX, originZ);
            for (int x = originX; x < originX + width; x++) {
                for (int z = originZ; z < originZ + width; z++) { held(cell, x, z, Heightmap.Types.OCEAN_FLOOR_WG); }
            }
        });
    }

    private boolean unknown(int originX, int originZ, int width) {
        for (int x = originX; x < originX + width; x++) {
            for (int z = originZ; z < originZ + width; z++) {
                if (!HEIGHTS.containsKey(column(Heightmap.Types.WORLD_SURFACE_WG, x, z)) || !HEIGHTS.containsKey(column(Heightmap.Types.OCEAN_FLOOR_WG, x, z))) { return true; }
            }
        }
        return false;
    }

    private int held(CityCells cell, int x, int z, Heightmap.Types type) {
        int[] tops = cell.tops(x, z, height.getMinY());
        hold(column(Heightmap.Types.WORLD_SURFACE_WG, x, z), tops[0] - 1);
        hold(column(Heightmap.Types.OCEAN_FLOOR_WG, x, z), tops[1] - 1);
        return (type == Heightmap.Types.WORLD_SURFACE_WG ? tops[0] : tops[1]) - 1;
    }

    private static void hold(Column key, int found) {
        Capped.room(HEIGHTS, HEIGHTS_HELD, "ground height");
        HEIGHTS.put(key, found);
    }

    private Column column(Heightmap.Types type, int x, int z) { return new Column(generator, random, height.getMinY(), height.getHeight(), type, x, z); }

    private NoiseSettings shape(NoiseBasedChunkGenerator noise) { return noise.generatorSettings().value().noiseSettings().clampToHeightAccessor(height); }

    public static void forget() {
        HEIGHTS.clear();
        CELLS.clear();
    }

    public int bottom() { return height.getMinY(); }

    public int lined() { return bottom() + ContentCitySewerPiece.FLOOR_LEAST; }

    public int surfaceDepth(int x, int z) { return LineSurface.depth(random, x, z); }

    public double surfaceNoise(int x, int z) { return LineCompat.surfaceNoise(random, x, z); }

    public BlockState band(int x, int y, int z) { return LineSurface.band(random, x, y, z); }

    public BlockState stone() { return generator instanceof NoiseBasedChunkGenerator noise ? LineWorldStone.of(noise) : Blocks.STONE.defaultBlockState(); }

    public Holder<Biome> biome(int x, int z) {
        LineCompat.INoiseBiomes held = biomes;
        if (held == null) {
            held = LineCompat.noiseBiomes(generator.getBiomeSource(), random);
            biomes = held;
        }
        return held.at(QuartPos.fromBlock(x), QuartPos.fromBlock(sea()), QuartPos.fromBlock(z));
    }

    @Nullable public String villageType(int x, int z) { return villageTag(biome(x, z)); }

    public String villageStyle(int x, int z) {
        Holder<Biome> held = biome(x, z);
        String pack = held.unwrapKey().map(key -> ContentBiomes.villageKind(key.identifier())).orElse(null);
        if (pack != null) { return pack; }
        String tagged = villageTag(held);
        if (tagged != null) { return tagged; }
        if (held.is(BiomeTags.IS_SAVANNA)) { return "savanna"; }
        if (held.is(BiomeTags.IS_TAIGA)) { return "taiga"; }
        return VILLAGE_TYPES.getFirst();
    }

    @Nullable private static String villageTag(Holder<Biome> held) {
        for (String type : VILLAGE_TYPES) {
            if (held.is(TagKey.create(Registries.BIOME, Identifier.withDefaultNamespace("has_structure/village_" + type)))) { return type; }
        }
        return null;
    }

    public boolean barren(int x, int z) {
        String entry = biomeEntry();
        if (entry == null) { return villageType(x, z) == null; }
        Holder<Biome> held = biome(x, z);
        String[] parts = ContentStructureControl.split(entry, "structureBiomes");
        if (parts == null) { return villageType(x, z) == null; }
        return listed(held, parts[1]) == ContentStructureControl.blacklisted(parts[0]);
    }

    @Nullable private static String biomeEntry() {
        for (String entry : ContentControl.list(ContentControl.STRUCTURES, "structureBiomes", List.of())) {
            String[] sides = Settings.split(entry);
            if (sides == null || sides[0].isEmpty()) { continue; }
            String name = sides[0].toLowerCase(Locale.ROOT);
            if (name.equals("villages") || name.equals(ContentCity.STRUCTURE)) { return entry; }
        }
        return null;
    }

    private static boolean listed(Holder<Biome> held, String names) {
        Identifier id = held.unwrapKey().map(ResourceKey::identifier).orElse(null);
        for (String named : names.split(",")) {
            String biome = Settings.lower(named);
            if (biome.isEmpty()) { continue; }
            Set<String> found = new LinkedHashSet<>();
            if (biome.contains(":")) { found.add(biome); }
            else {
                String tag = ContentFormats.biomeTag(biome);
                if (tag != null) { found.add("#" + tag); }
                found.add("minecraft:" + biome);
                found.addAll(BiomeNames.ids(List.of(biome)));
            }
            for (String value : found) {
                if (value.startsWith("#")) {
                    TagKey<Biome> tag = BiomeNames.tagged(value);
                    if (tag != null && held.is(tag)) { return true; }
                }
                else if (id != null && id.toString().equals(value)) { return true; }
            }
        }
        return false;
    }

    public boolean mansionNear(int chunkX, int chunkZ) {
        StructureSet set = registries.lookupOrThrow(Registries.STRUCTURE_SET).get(ResourceKey.create(Registries.STRUCTURE_SET, MANSIONS)).map(Holder::value).orElse(null);
        if (set == null || set.structures().isEmpty()) { return false; }
        StructurePlacement placement = set.placement();
        if (!(placement instanceof RandomSpreadStructurePlacement spread)) { return false; }
        for (int x = chunkX - 6; x <= chunkX + 2; x++) {
            for (int z = chunkZ - 6; z <= chunkZ + 2; z++) {
                ChunkPos potential = spread.getPotentialStructureChunk(seed, x, z);
                if (potential.x() != x || potential.z() != z) { continue; }
                Holder<Biome> held = biome(potential.getMiddleBlockX(), potential.getMiddleBlockZ());
                for (StructureSet.StructureSelectionEntry entry : set.structures()) {
                    if (entry.structure().value().biomes().contains(held)) { return true; }
                }
            }
        }
        return false;
    }
}
