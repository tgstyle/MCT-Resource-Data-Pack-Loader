package mctmods.resourcedatapackloader.common.worldgen.placement;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.locate.ContentOreSigns;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockWeightDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.ShapeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.FollowDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.CaveRegionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.WorldgenDef;
import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentWorldgenParser;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeFilter;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeNames;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.common.worldgen.biome.ContentBiomes;
import mctmods.resourcedatapackloader.common.worldgen.carver.ContentCaveRegions;
import mctmods.resourcedatapackloader.common.worldgen.feature.IContentChunkShape;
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
import mctmods.resourcedatapackloader.common.worldgen.feature.ContentOreControl;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentVein;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentVent;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentVines;
import mctmods.resourcedatapackloader.common.worldgen.feature.tree.ContentTree;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.ContentPalette;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.UnaryOperator;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.registries.ForgeRegistries;

public final class ContentWorldgen {
    public static final String SHAPE_FEATURE = "shape";
    public static final String SPREAD_PLACEMENT = "spread";
    public static final String RINGS_PLACEMENT = "rings";
    public static final String RETROGEN_TOKENS = "retrogen";
    private static final String UNDERGROUND = "underground_ores";
    private static final String VEGETAL = "vegetal_decoration";
    private static final Map<ResourceLocation, WorldgenDef> DEFS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, Entry> ENTRIES = new LinkedHashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static boolean loaded;
    private static final Set<String> CHAIN_WARNED = ConcurrentHashMap.newKeySet();
    private static final int EDGE_REACH = 16;

    private ContentWorldgen() {}

    public static List<WorldgenDef> defs() { return List.copyOf(DEFS.values()); }

    @Nullable public static WorldgenDef def(ResourceLocation key) { return DEFS.get(key); }

    public static void load() {
        if (loaded) { return; }
        loaded = true;
        GENERATION.stale();
        read();
    }

    public static void reload() {
        if (!GENERATION.stale()) { return; }
        DEFS.clear();
        read();
        resolveAll(false);
        ContentRetrogen.setup(ENTRIES.values());
    }

    private static void read() {
        if (Config.worldgen.loadOff()) { return; }
        Json.eachFile(PackManager.WORLDGEN, "worldgen definition", (key, contents) -> {
            if (ContentRegistry.reserved(key)) { return; }
            if (key.getPath().indexOf('/') >= 0) {
                if (namesBlock(contents)) { ContentLog.LOGGER.error("Worldgen definition {} sits in a subfolder of worldgen, which is not read. Move it to {}:worldgen/{}.json, with a name of its own", key, key.getNamespace(), key.getPath().substring(key.getPath().lastIndexOf('/') + 1)); }
                return;
            }
            WorldgenDef def = ContentWorldgenParser.parse(key, contents);
            if (def != null) { DEFS.put(key, def); }
        });
    }

    private static boolean namesBlock(String contents) {
        try {
            JsonElement parsed = JsonParser.parseString(contents);
            return parsed.isJsonObject() && (parsed.getAsJsonObject().has("block") || parsed.getAsJsonObject().has("blocks"));
        }
        catch (RuntimeException ex) { return false; }
    }

    private static void resolveAll(boolean generated) {
        ENTRIES.clear();
        CHAIN_WARNED.clear();
        ContentImprint.forget();
        for (WorldgenDef def : DEFS.values()) {
            Entry entry = resolve(def);
            if (entry == null) { continue; }
            ENTRIES.put(def.key(), entry);
            if (generated) { write(entry); }
        }
    }

    public static void generate() {
        resolveAll(true);
        if (!ENTRIES.isEmpty()) { Summary.info("worldgen", "Generating " + ENTRIES.size() + " vein type(s) from packs"); }
        if (ContentOreControl.blockOres() && ENTRIES.isEmpty()) { ContentLog.LOGGER.warn("blockOres is on and no pack vein survived, so nothing will generate ore at all. Check the skipped entries above"); }
        ContentRetrogen.setup(ENTRIES.values());
    }

    public static void onServerStarted(ServerStartedEvent event) {
        Registry<Biome> registry = event.getServer().registryAccess().registryOrThrow(Registries.BIOME);
        for (Entry entry : ENTRIES.values()) {
            int registered = 0;
            for (ResourceLocation id : entry.biomes()) {
                if (registry.containsKey(id)) { registered++; }
                else { ContentLog.LOGGER.error("Worldgen {} names biome {}, which is not registered, leaving it out", entry.def().key(), id); }
            }
            if (!entry.biomes().isEmpty() && registered == 0 && entry.biomeTags().isEmpty() && !entry.def().biomesAreBlacklist()) { ContentLog.LOGGER.error("Worldgen {} lists biomes but none of them is registered, so it generates nowhere", entry.def().key()); }
        }
    }

    @Nullable public static Entry entry(ResourceLocation key) { return ENTRIES.get(key); }

    @Nullable public static Entry byName(String name) {
        ResourceLocation key = ResourceLocation.tryParse(name);
        if (key != null && ENTRIES.containsKey(key)) { return ENTRIES.get(key); }
        if (name.indexOf(':') >= 0) { return null; }
        for (Map.Entry<ResourceLocation, Entry> held : ENTRIES.entrySet()) {
            if (held.getKey().getPath().equals(name)) { return held.getValue(); }
        }
        return null;
    }

    public static List<String> veinNames() {
        List<String> names = new ArrayList<>();
        for (Map.Entry<ResourceLocation, Entry> held : ENTRIES.entrySet()) {
            if (held.getValue().shape() instanceof ContentOreVein) { names.add(held.getKey().toString()); }
        }
        Collections.sort(names);
        return names;
    }

    public static void after(Entry entry, ContentPlacer placer, RandomSource random, BlockPos origin, List<WorldgenDef> chain) {
        WorldgenDef def = entry.def();
        ContentOreSigns.place(placer, def, random, origin);
        if (def.then().isEmpty()) { return; }
        chain.add(def);
        int rolls = def.thenCount().pick(random);
        List<FollowDef> left = new ArrayList<>(def.then());
        for (int roll = 0; roll < rolls && !left.isEmpty(); roll++) {
            FollowDef chosen = FollowDef.pick(left, random);
            if (chosen == null) { break; }
            left.remove(chosen);
            if (FollowDef.EMPTY.equals(chosen.name())) { continue; }
            Entry next = byName(chosen.name());
            if (next == null) {
                ContentLog.LOGGER.error("Worldgen entry {} queues {}, which no pack registers as worldgen, so nothing follows it", def.key(), chosen.name());
                continue;
            }
            if (chain.contains(next.def())) {
                ContentLog.LOGGER.errorOnce(CHAIN_WARNED, def.key() + ">" + chosen.name(), "Worldgen entry {} queues {}, which already generated earlier in this chain, so the chain stops here rather than running forever", def.key(), chosen.name());
                continue;
            }
            if (next.shape() instanceof IContentChunkShape) {
                ContentLog.LOGGER.error("Worldgen entry {} queues {}, whose shape cannot follow another entry, so nothing follows it", def.key(), chosen.name());
                continue;
            }
            int spread = chosen.spreadOr(def.thenSpread() >= 0 ? def.thenSpread() : Math.max(0, def.shape().radius().most()));
            int dx = random.nextInt(2 * spread + 1) - spread;
            int dz = random.nextInt(2 * spread + 1) - spread;
            int dy = chosen.depthOr(def.thenDepth(), random);
            if (dx == 0 && dy == 0 && dz == 0) { dy = -1; }
            BlockPos pos = edgeOf(placer, entry, origin, dx, dy, dz);
            if (pos.getY() < placer.floorY() || pos.getY() >= placer.ceilingY() || !ContentPlacer.loaded(placer.level(), pos)) { continue; }
            ContentLog.LOGGER.debug("The {} at {}, {}, {} queues {} at {}, {}, {}, off its edge", def.key(), origin.getX(), origin.getY(), origin.getZ(), chosen.name(), pos.getX(), pos.getY(), pos.getZ());
            ContentPlacer follower = placer.rebound(next.palette());
            if (next.shape().generate(follower, random, pos)) { after(next, follower, random, pos, chain); }
        }
        chain.remove(chain.size() - 1);
    }

    private static BlockPos edgeOf(ContentPlacer placer, Entry entry, BlockPos origin, int dx, int dy, int dz) {
        double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
        double ux = dx / length;
        double uy = dy / length;
        double uz = dz / length;
        int edge = 0;
        BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
        for (int step = 1; step <= EDGE_REACH; step++) {
            at.set(origin.getX() + (int) Math.round(ux * step), origin.getY() + (int) Math.round(uy * step), origin.getZ() + (int) Math.round(uz * step));
            if (ContentPlacer.loaded(placer.level(), at) && entry.palette().places(placer.level().getBlockState(at))) { edge = step; }
        }
        int out = edge + 1;
        return new BlockPos(Mth.clamp(origin.getX() + (int) Math.round(ux * out), placer.lowX(), placer.highX()), origin.getY() + (int) Math.round(uy * out), Mth.clamp(origin.getZ() + (int) Math.round(uz * out), placer.lowZ(), placer.highZ()));
    }

    public static boolean dimensionAllows(Entry entry, WorldGenLevel level) {
        return BiomeFilter.allowsDimension(entry.dimensions(), entry.def().dimensionsAreBlacklist(), level.getLevel().dimension().location());
    }

    public static boolean allows(Entry entry, WorldGenLevel level, BlockPos pos) {
        if (entry.def().worksAnywhere()) { return true; }
        if (!ContentPlacer.loaded(level, pos)) { return false; }
        Holder<Biome> biome = level.getBiome(pos);
        if (entry.def().hasBiomeFilter() && BiomeFilter.blocked(entry.biomes(), entry.biomeTags(), entry.def().biomesAreBlacklist(), biome)) { return false; }
        return entry.def().climateAllows(biome.value().getBaseTemperature(), biome.value().getModifiedClimateSettings().downfall());
    }

    public static boolean outsideRegion(Entry entry, WorldGenLevel level, BlockPos pos) {
        if (entry.def().caveRegions().isEmpty()) { return false; }
        if (!ContentPlacer.loaded(level, pos)) { return true; }
        for (ResourceLocation region : entry.def().caveRegions()) {
            CaveRegionDef def = ContentCaveRegions.def(region);
            if (def != null && ContentCaveRegions.holds(level, def, pos)) { return false; }
        }
        return true;
    }

    @Nullable private static Entry resolve(WorldgenDef def) {
        ResourceLocation key = def.key();
        if (!ContentRegistry.available(def.requires(), key)) { return null; }
        Set<Block> targets = new LinkedHashSet<>();
        Set<BlockState> exact = new LinkedHashSet<>();
        bind(def, def.replaces(), "replace", targets, exact);
        if (targets.isEmpty() && exact.isEmpty()) {
            ContentLog.LOGGER.error("Worldgen {} has no registered block to replace, skipping it", key);
            return null;
        }
        Set<Block> nearby = new LinkedHashSet<>();
        Set<BlockState> nearbyExact = new LinkedHashSet<>();
        bind(def, def.adjacent(), "adjacent", nearby, nearbyExact);
        if (!def.adjacent().isEmpty() && nearby.isEmpty() && nearbyExact.isEmpty()) {
            ContentLog.LOGGER.error("Worldgen {} has no registered adjacent block, skipping it so it does not generate everywhere", key);
            return null;
        }
        Set<Block> surface = new LinkedHashSet<>();
        if (ShapeDef.DECORATION.equals(def.shape().type()) || ShapeDef.TREE.equals(def.shape().type()) || ShapeDef.SPIRE.equals(def.shape().type())) {
            List<String> unknown = new ArrayList<>();
            for (String name : def.shape().surface()) {
                Block found = Registered.block(name);
                if (found == null) { unknown.add(name); }
                else { surface.add(found); }
            }
            if (!unknown.isEmpty() && !surface.isEmpty()) { ContentLog.LOGGER.error("Worldgen {} names surface block(s) {}, which are not registered, leaving them out", key, unknown); }
            else if (!unknown.isEmpty()) {
                ContentLog.LOGGER.error("Worldgen {} has no registered surface block, skipping it", key);
                return null;
            }
        }
        List<BlockState> states = new ArrayList<>();
        List<Integer> weights = new ArrayList<>();
        if (def.blocks().isEmpty()) {
            BlockState state = state(def.block(), Map.of(), key);
            if (state == null) {
                ContentLog.LOGGER.error("Worldgen {} names block {}, which is not registered, skipping it", key, def.block());
                return null;
            }
            states.add(state);
            weights.add(1);
        }
        else {
            List<String> missing = new ArrayList<>();
            for (BlockWeightDef weighted : def.blocks()) {
                BlockState state = state(weighted.block(), weighted.properties(), key);
                if (state == null) { missing.add(weighted.block().toString()); }
                else {
                    states.add(state);
                    weights.add(weighted.weight());
                }
            }
            if (!missing.isEmpty() && !states.isEmpty()) { ContentLog.LOGGER.error("Worldgen {} names {} in its blocks list, which are not registered, leaving them out", key, missing); }
            else if (!missing.isEmpty()) {
                ContentLog.LOGGER.error("Worldgen {} names only {} in its blocks list, none of which are registered, skipping it. Add \"requires\" naming the mod so this is expected rather than an error", key, missing);
                return null;
            }
        }
        ContentPalette palette = new ContentPalette(states, weights, targets, exact, nearby, nearbyExact, surface);
        IContentShape shape = build(def, extra(def.shape().outline(), key), extra(def.shape().fill(), key), extra(def.shape().log(), key), extra(def.shape().leaves(), key));
        return new Entry(def, palette, shape, ids(def, def.biomes(), name -> biomeName(def, name), "biome"), biomeTags(def), ids(def, def.dimensions(), ContentFormats::dimensionId, "dimension"));
    }

    private static IContentShape build(WorldgenDef def, @Nullable BlockState outline, @Nullable BlockState fill, @Nullable BlockState log, @Nullable BlockState leaves) {
        ShapeDef shape = def.shape();
        switch (shape.type()) {
            case ShapeDef.PLATE: return new ContentPlate(shape);
            case ShapeDef.LARGEVEIN: return new ContentLargeVein(def.size(), def.sparse(), shape.slim());
            case ShapeDef.DECORATION: return new ContentDecoration(def.size(), shape);
            case ShapeDef.TREE: return new ContentTree(def.size(), shape, log, leaves, def.key(), new ContentImprint(shape, def.key(), def.replacesGiven()));
            case ShapeDef.VINES: return new ContentVines(def.size(), shape);
            case ShapeDef.BASIN: return new ContentBasin(shape);
            case ShapeDef.SPIRE: return new ContentSpire(shape);
            case ShapeDef.NODULE: return new ContentNodule(shape);
            case ShapeDef.VENT: return new ContentVent(shape);
            case ShapeDef.IMPRINT: return new ContentImprint(shape, def.key(), def.replacesGiven());
            case ShapeDef.BELT: return new ContentBelt(shape, def.minHeight(), def.maxHeight(), def.key());
            case ShapeDef.SPRING: return new ContentSpring();
            case ShapeDef.VEIN: return new ContentOreVein(shape, def.size(), def.attempts(), def.minHeight(), def.maxHeight(), def.key(), tier(def, shape.rich(), "rich"), tier(def, shape.poor(), "poor"));
            case ShapeDef.GEODE:
                if (outline != null) { return new ContentGeode(shape, outline, fill, layer(def, shape.middle(), "middle"), layer(def, shape.budding(), "budding"), layer(def, shape.crystal(), "crystal")); }
                ContentLog.LOGGER.error("Worldgen {} makes a geode but names no registered outline block, so it generates as a cluster", def.key());
                return new ContentVein(def.size(), def.sparse());
            case ShapeDef.FIELD:
                if (shape.field() != null) { return new ContentFieldShape(shape.field(), shape, def.minHeight(), def.maxHeight(), def.key()); }
                ContentLog.LOGGER.error("Worldgen {} asks for a field but describes none, so it generates as a cluster", def.key());
                return new ContentVein(def.size(), def.sparse());
            default: return new ContentVein(def.size(), def.sparse());
        }
    }

    @Nullable private static BlockState extra(String named, ResourceLocation key) { return namedState(key, named, "Worldgen {} names block {} in its shape, which is not registered, leaving it out"); }

    @Nullable private static BlockState layer(WorldgenDef def, String named, String which) { return namedState(def.key(), named, "Worldgen {} names block {} as its geode " + which + ", which is not registered, leaving that layer out"); }

    @Nullable private static BlockState tier(WorldgenDef def, String named, String which) { return namedState(def.key(), named, "Worldgen {} names {} as its " + which + " block, which is not a registered block, so that tier places the normal block"); }

    @Nullable private static BlockState namedState(ResourceLocation key, String named, String message) {
        BlockState state = state(named, key);
        if (state == null && !named.isEmpty()) { ContentLog.LOGGER.error(message, key, named); }
        return state;
    }

    private static void bind(WorldgenDef def, List<BlockMatchDef> names, String where, Set<Block> whole, Set<BlockState> exact) {
        for (BlockMatchDef name : names) {
            Block block = Registered.find(ForgeRegistries.BLOCKS, name.block());
            if (block == null) {
                ContentLog.LOGGER.error("Worldgen {} names {} block {}, which is not registered, leaving it out", def.key(), where, name.block());
                continue;
            }
            if (name.properties().isEmpty()) { whole.add(block); }
            else { exact.addAll(ContentStates.matching(block, name.properties(), def.key() + " " + where)); }
        }
    }

    @Nullable private static BlockState state(ResourceLocation name, Map<String, String> properties, ResourceLocation key) {
        Block block = Registered.find(ForgeRegistries.BLOCKS, name);
        if (block == null) { return null; }
        if (properties.isEmpty()) { return block.defaultBlockState(); }
        List<BlockState> found = ContentStates.matching(block, properties, key);
        return found.isEmpty() ? block.defaultBlockState() : found.get(0);
    }

    @Nullable private static BlockState state(String name, ResourceLocation key) { return name.isEmpty() ? null : state(ResourceLocation.tryParse(name), Map.of(), key); }

    private static String biomeName(WorldgenDef def, String entry) {
        String name = entry.trim();
        if (name.indexOf(':') >= 0) { return name; }
        String own = def.key().getNamespace() + ":" + name;
        ResourceLocation id = ResourceLocation.tryParse(own);
        return id != null && ContentBiomes.def(id) != null ? own : name;
    }

    private static Set<ResourceLocation> ids(WorldgenDef def, List<String> entries, UnaryOperator<String> normalizer, String what) {
        Set<ResourceLocation> named = new LinkedHashSet<>();
        for (String entry : entries) {
            ResourceLocation id = ResourceLocation.tryParse(normalizer.apply(entry));
            if (id == null) { ContentLog.LOGGER.error("Worldgen {} names {} '{}', which is not a valid id, leaving it out", def.key(), what, entry); }
            else { named.add(id); }
        }
        return Set.copyOf(named);
    }

    private static List<TagKey<Biome>> biomeTags(WorldgenDef def) {
        List<TagKey<Biome>> tags = new ArrayList<>();
        for (String type : def.biomeTypes()) {
            TagKey<Biome> tag = BiomeNames.tag(type);
            if (tag == null) {
                ContentLog.LOGGER.error("Worldgen {} names biome type '{}', which no biome tag on this line answers to", def.key(), type);
                continue;
            }
            tags.add(tag);
        }
        return List.copyOf(tags);
    }

    private static void write(Entry entry) {
        ResourceLocation key = entry.def().key();
        String namespace = key.getNamespace();
        JsonObject config = new JsonObject();
        config.addProperty("entry", key.toString());
        JsonObject configured = new JsonObject();
        configured.addProperty("type", ResourceDataPackLoader.MOD_ID + ":" + SHAPE_FEATURE);
        configured.add("config", config);
        GeneratedResources.put(PackType.SERVER_DATA, namespace, ContentFormats.CONFIGURED_FEATURES + "/" + key.getPath() + PackManager.JSON_SUFFIX, configured.toString());
        JsonObject spread = new JsonObject();
        spread.addProperty("type", ResourceDataPackLoader.MOD_ID + ":" + SPREAD_PLACEMENT);
        spread.addProperty("entry", key.toString());
        JsonArray placement = new JsonArray();
        placement.add(spread);
        JsonObject placed = new JsonObject();
        placed.addProperty("feature", key.toString());
        placed.add("placement", placement);
        GeneratedResources.put(PackType.SERVER_DATA, namespace, ContentFormats.PLACED_FEATURES + "/" + key.getPath() + PackManager.JSON_SUFFIX, placed.toString());
        JsonObject modifier = new JsonObject();
        modifier.addProperty("type", ContentFormats.ADD_FEATURES);
        modifier.add("biomes", ContentFormats.anyBiomes());
        modifier.addProperty("features", key.toString());
        modifier.addProperty("step", step(entry.def().shape()));
        GeneratedResources.put(PackType.SERVER_DATA, namespace, ContentFormats.BIOME_MODIFIERS + "/" + key.getPath() + "_features.json", modifier.toString());
        ContentLog.LOGGER.debug("Worldgen {} generates as a {} shape on the {} step", key, entry.def().shape().type(), step(entry.def().shape()));
    }

    private static String step(ShapeDef shape) {
        return switch (shape.type()) {
            case ShapeDef.DECORATION, ShapeDef.TREE, ShapeDef.VINES, ShapeDef.IMPRINT -> VEGETAL;
            default -> UNDERGROUND;
        };
    }

    public record Entry(WorldgenDef def, ContentPalette palette, IContentShape shape, Set<ResourceLocation> biomes, List<TagKey<Biome>> biomeTags, Set<ResourceLocation> dimensions) {}
}
