package mctmods.resourcedatapackloader.common.pack.definitions.worlds;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockWeightDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.ShapeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.FollowDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;
import mctmods.resourcedatapackloader.common.blocks.BlockGroup;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeFilter;
import mctmods.resourcedatapackloader.common.util.worldgen.Biomes;
import mctmods.resourcedatapackloader.common.util.worldgen.WeightedPicks;
import mctmods.resourcedatapackloader.common.worldgen.feature.IContentShape;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentBasin;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentBelt;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentDecoration;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentFieldShape;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentGeode;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentImprint;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentLargeVein;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentNodule;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentOreVein;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentPlate;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentSpire;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentSpring;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentVein;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentVent;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentVines;
import mctmods.resourcedatapackloader.common.worldgen.feature.tree.ContentTree;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentPlacer;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.ints.IntSets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;

public final class WorldgenDef {
    public final ResourceLocation registryName;
    public final ResourceLocation block;
    public final int meta;
    public final List<BlockWeightDef> blocks;
    public final AmountDef size;
    public final AmountDef attempts;
    public final int minHeight;
    public final int maxHeight;
    public final List<BlockMatchDef> replaces;
    public final List<BlockMatchDef> adjacent;
    public final boolean replacesGiven;
    public final boolean sparse;
    public final ShapeDef shape;
    public final float leastTemperature;
    public final float mostTemperature;
    public final float leastRainfall;
    public final float mostRainfall;
    public final List<Integer> dimensions;
    public final boolean dimensionsAreBlacklist;
    public final List<String> biomes;
    public final List<String> biomeTypes;
    public final boolean biomesAreBlacklist;
    public final List<String> requires;
    public final boolean retrogen;
    public final String retrogenKey;
    public final int minDistanceFromSpawn;
    public final SpreadDef spread;
    public List<ResourceLocation> caveRegions = Collections.emptyList();
    public String snap = "";
    public int snapDepth;
    public WeightedPicks indicators = new WeightedPicks("indicators");
    public AmountDef indicatorCount = AmountDef.of(1);
    public int indicatorSpread;
    public List<FollowDef> then = Collections.emptyList();
    public AmountDef thenCount = AmountDef.of(1);
    public int thenSpread = -1;
    public AmountDef thenDepth = AmountDef.of(0);
    public String prospectAs = "";
    private String token;
    @Nullable private IContentShape figure;
    private Set<Biome> biomeSet = Collections.emptySet();
    private Set<ResourceLocation> caveRegionKeys = Collections.emptySet();
    private IntSet dimensionSet = IntSets.EMPTY_SET;
    private List<BiomeDictionary.Type> types = Collections.emptyList();

    public WorldgenDef(ResourceLocation registryName, ResourceLocation block, int meta, List<BlockWeightDef> blocks, AmountDef size, AmountDef attempts, int minHeight, int maxHeight, List<BlockMatchDef> replaces, List<BlockMatchDef> adjacent, boolean sparse, List<Integer> dimensions, boolean dimensionsAreBlacklist, List<String> biomes, List<String> biomeTypes, boolean biomesAreBlacklist, List<String> requires, boolean retrogen, String retrogenKey, int minDistanceFromSpawn, SpreadDef spread, ShapeDef shape, float leastTemperature, float mostTemperature, float leastRainfall, float mostRainfall, boolean replacesGiven) {
        this.registryName = registryName;
        this.block = block;
        this.meta = meta;
        this.blocks = blocks;
        this.size = size;
        this.attempts = attempts;
        this.minHeight = minHeight;
        this.maxHeight = maxHeight;
        this.replaces = replaces;
        this.adjacent = adjacent;
        this.replacesGiven = replacesGiven;
        this.sparse = sparse;
        this.dimensions = dimensions;
        this.dimensionsAreBlacklist = dimensionsAreBlacklist;
        this.biomes = biomes;
        this.biomeTypes = biomeTypes;
        this.biomesAreBlacklist = biomesAreBlacklist;
        this.requires = requires;
        this.retrogen = retrogen;
        this.retrogenKey = retrogenKey;
        this.minDistanceFromSpawn = minDistanceFromSpawn;
        this.spread = spread;
        this.shape = shape;
        this.leastTemperature = leastTemperature;
        this.mostTemperature = mostTemperature;
        this.leastRainfall = leastRainfall;
        this.mostRainfall = mostRainfall;
        this.token = registryName.toString();
    }

    public void buildToken(String globalKey) { token = registryName + "#" + globalKey.trim() + retrogenKey.trim(); }

    public String getToken() { return token; }

    public void resolve(List<IBlockState> states, List<Integer> weights, Set<Block> targets, Set<IBlockState> exact, Set<Block> nearby, Set<IBlockState> nearbyExact, BlockGroup surface, @Nullable IBlockState outline, @Nullable IBlockState fill) {
        this.figure = states.isEmpty() ? null : build(new ContentPlacer(states, weights, targets, exact, nearby, nearbyExact), surface, outline, fill);
        this.biomeSet = new HashSet<>();
        for (String name : biomes) {
            Biome found = Biomes.byName(name, registryName.getNamespace());
            if (found != null) { biomeSet.add(found); }
            else { ContentLog.LOGGER.error("Worldgen {} names biome {}, which is not registered, leaving it out", registryName, name); }
        }
        List<BiomeDictionary.Type> resolved = new ArrayList<>(biomeTypes.size());
        for (String name : biomeTypes) {
            BiomeDictionary.Type type = knownType(name);
            if (type == null) { ContentLog.LOGGER.error("Worldgen {} names biome type '{}', which no biome type answers to", registryName, name); }
            else { resolved.add(type); }
        }
        if (!biomes.isEmpty() && biomeSet.isEmpty() && resolved.isEmpty() && !biomesAreBlacklist) { ContentLog.LOGGER.error("Worldgen {} lists biomes but none of them is registered, so it generates nowhere", registryName); }
        this.caveRegionKeys = caveRegions.isEmpty() ? Collections.emptySet() : new HashSet<>(caveRegions);
        this.dimensionSet = dimensions.isEmpty() ? IntSets.EMPTY_SET : new IntOpenHashSet(dimensions);
        if (!resolved.isEmpty()) { this.types = resolved; }
    }

    @Nullable public static BiomeDictionary.Type knownType(String name) {
        String wanted = name.toUpperCase(Locale.ROOT);
        for (BiomeDictionary.Type type : BiomeDictionary.Type.getAll()) {
            if (type.getName().equals(wanted)) { return type; }
        }
        return null;
    }

    @Nullable public IContentShape getShape() { return figure; }

    private IContentShape build(ContentPlacer placer, BlockGroup surface, @Nullable IBlockState outline, @Nullable IBlockState fill) {
        if (ShapeDef.PLATE.equals(shape.type)) { return new ContentPlate(placer, shape); }
        if (ShapeDef.GEODE.equals(shape.type) && outline != null) { return new ContentGeode(placer, shape, outline, fill, registryName); }
        if (ShapeDef.SPRING.equals(shape.type)) { return new ContentSpring(placer); }
        if (ShapeDef.LARGEVEIN.equals(shape.type)) { return new ContentLargeVein(placer, size, sparse, shape.slim); }
        if (ShapeDef.DECORATION.equals(shape.type)) { return new ContentDecoration(placer, size, shape, surface); }
        if (ShapeDef.TREE.equals(shape.type)) { return new ContentTree(size, shape, surface, registryName, new ContentImprint(placer, shape, registryName, replacesGiven)); }
        if (ShapeDef.VINES.equals(shape.type)) { return new ContentVines(placer, size, shape); }
        if (ShapeDef.BASIN.equals(shape.type)) { return new ContentBasin(placer, shape); }
        if (ShapeDef.SPIRE.equals(shape.type)) { return new ContentSpire(placer, shape, surface); }
        if (ShapeDef.NODULE.equals(shape.type)) { return new ContentNodule(placer, shape); }
        if (ShapeDef.VENT.equals(shape.type)) { return new ContentVent(placer, shape); }
        if (ShapeDef.IMPRINT.equals(shape.type)) { return new ContentImprint(placer, shape, registryName, replacesGiven); }
        if (ShapeDef.BELT.equals(shape.type)) { return new ContentBelt(placer, shape, minHeight, maxHeight, registryName); }
        if (ShapeDef.FIELD.equals(shape.type) && shape.field != null) { return new ContentFieldShape(placer, shape, minHeight, maxHeight, registryName); }
        if (ShapeDef.VEIN.equals(shape.type)) { return new ContentOreVein(placer, shape, size, attempts, minHeight, maxHeight, registryName); }
        return new ContentVein(placer, size, sparse);
    }

    public boolean climateAllows(float temperature, float rainfall) {
        return temperature >= leastTemperature && temperature <= mostTemperature
                && rainfall >= leastRainfall && rainfall <= mostRainfall;
    }

    public Set<Biome> namedBiomes() { return biomeSet; }

    public boolean inCaveRegion(ResourceLocation key) { return caveRegionKeys.contains(key); }

    public boolean allowsDimension(int dimension) {
        return BiomeFilter.allowsDimension(dimensionSet, dimensionsAreBlacklist, dimension);
    }

    public List<BiomeDictionary.Type> getTypes() { return types; }

    public boolean hasBiomeFilter() { return !biomes.isEmpty() || !biomeTypes.isEmpty(); }
}
