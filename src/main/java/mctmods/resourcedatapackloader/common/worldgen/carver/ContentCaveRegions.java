package mctmods.resourcedatapackloader.common.worldgen.carver;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.blocks.BlockGroup;
import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.PickDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyStoneDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.BiomeSpawnDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.CaveRegionDef;
import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.WorldgenFiles;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentBiomeParser;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserRespawn;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.dimension.DimensionValues;
import mctmods.resourcedatapackloader.common.util.worldgen.WorldgenJson;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentCover;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.ContentPalette;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.GameData;
import mctmods.resourcedatapackloader.core.util.LineCompat;
import mctmods.resourcedatapackloader.core.util.Maps;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.math.Hashes;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.packs.PackType;
import net.minecraft.util.random.Weighted;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.level.LevelEvent;

public final class ContentCaveRegions {
    public static final String COVER_FEATURE = "cover";
    public static final String STRUCTURE_FEATURE = "cave_structures";
    public static final String SKY_FEATURE = "sky_stone";
    private static final Identifier DRIPSTONE = Identifier.withDefaultNamespace("dripstone_caves");
    private static final float UNREACHABLE = 2.0F;
    private static final int MEMO_LIMIT = 4096;
    private static final Object NONE = new Object();
    private static final Map<BiomeSource, Bound> BOUND = Collections.synchronizedMap(new WeakHashMap<>());
    private static final Map<Identifier, CaveRegionDef> DEFS = new LinkedHashMap<>();
    private static final Map<Identifier, Made> MADE = new LinkedHashMap<>();
    private static final Map<Identifier, Map<String, List<Weighted<MobSpawnSettings.SpawnerData>>>> SPAWNERS = new LinkedHashMap<>();
    private static boolean loaded;
    private static boolean ambient;

    private record Bound(long seed, List<CaveRegionDef> regions, Map<Identifier, Holder<Biome>> biomes, ThreadLocal<Map<Long, Object>> memo) {}

    private ContentCaveRegions() {}

    public static List<CaveRegionDef> defs() { return List.copyOf(DEFS.values()); }

    public static void load() {
        if (loaded) { return; }
        loaded = true;
        if (Config.definitionsOff()) { return; }
        Json.eachFile(PackManager.CAVEREGIONS, "cave region", (key, contents) -> {
            if (ContentRegistry.reserved(key)) { return; }
            CaveRegionDef def = parse(key, contents);
            if (def != null) { LastWins.put(DEFS, "Cave region definition", key, def); }
        });
        for (CaveRegionDef def : DEFS.values()) { ambient |= def.weight() > 0 && def.hasAmbience(); }
        if (!DEFS.isEmpty()) { Summary.info("caveregions", "Loaded " + DEFS.size() + " cave region(s) from packs"); }
    }

    public static void generate() {
        MADE.clear();
        SPAWNERS.clear();
        List<CaveRegionDef> active = new ArrayList<>();
        for (CaveRegionDef def : DEFS.values()) {
            if (def.weight() <= 0 || !ContentRegistry.available(def.requires(), def.key())) { continue; }
            if (def.biome() != null) {
                JsonObject biome = build(def);
                if (biome == null) { continue; }
                GeneratedResources.put(PackType.SERVER_DATA, def.key().getNamespace(), WorldgenFiles.file(WorldgenFiles.BIOME, def.key().getPath()), biome.toString());
            }
            active.add(def);
        }
        int plain = plainWeight();
        int total = plain;
        for (CaveRegionDef def : active) { total += def.weight(); }
        int structured = 0;
        for (CaveRegionDef def : active) {
            JsonObject point = unreachable();
            Set<Block> replace = new LinkedHashSet<>();
            for (BlockMatchDef match : def.coverReplace()) {
                Block block = Registered.find(BuiltInRegistries.BLOCK, match.block());
                if (block == null) { ContentLog.LOGGER.error("Cave region {} names coverReplace block {}, which is not registered, leaving it out", def.key(), match.block()); }
                else { replace.add(block); }
            }
            BlockState floor = state(def, def.floorCover(), "floorCover");
            BlockState ceiling = state(def, def.ceilingCover(), "ceilingCover");
            boolean unnamed = !def.coverReplace().isEmpty() && replace.isEmpty() && (floor != null || ceiling != null);
            if (unnamed) { ContentLog.LOGGER.error("Cave region {} names only coverReplace blocks that are not registered, so it takes no cover", def.key()); }
            ContentCover cover = unnamed || floor == null && ceiling == null ? null : new ContentCover(floor, def.floorChance(), ceiling, def.ceilingChance(), replace, def.minHeight(), def.maxHeight());
            List<BlockState> states = new ArrayList<>();
            if (floor != null) { states.add(floor); }
            if (ceiling != null) { states.add(ceiling); }
            ContentPalette palette = states.isEmpty() ? null : new ContentPalette(states, List.of(1, 1), Set.of(), Set.of(), Set.of(), Set.of(), new BlockGroup());
            MADE.put(def.key(), new Made(def, point, cover, palette));
            if (cover != null) { writeFeature(def, COVER_FEATURE, "_cover", "local_modifications"); }
            if (!def.sky().stone().isEmpty()) { writeFeature(def, SKY_FEATURE, "_sky", "top_layer_modification"); }
            if (def.hasStructures()) {
                writeFeature(def, STRUCTURE_FEATURE, "_structures", "underground_structures");
                structured++;
            }
            ContentLog.LOGGER.debug("Cave region {} is rolled in cells from y {} to {} at weight {} against the plain weight {}", def.key(), def.minHeight() == CaveRegionDef.WORLD_FLOOR ? "the floor" : def.minHeight(), def.maxHeight(), def.weight(), plain);
        }
        if (!MADE.isEmpty()) { Summary.info("caveregions.generated", "Generated " + MADE.size() + " cave biome(s) from cave regions, " + plain + " parts in " + total + " of each height band left plain" + (structured > 0 ? ", " + structured + " placing structures" : "")); }
    }

    public static Set<Identifier> made() {
        Set<Identifier> out = new LinkedHashSet<>();
        for (Made made : MADE.values()) {
            if (made.def().biome() != null) { out.add(made.def().key()); }
        }
        return out;
    }

    @Nullable public static CaveRegionDef def(Identifier region) {
        Made made = MADE.get(region);
        return made == null ? null : made.def();
    }

    @Nullable public static ContentCover cover(Identifier region) {
        Made made = MADE.get(region);
        return made == null ? null : made.cover();
    }

    public static ContentPalette palette(Identifier region) {
        Made made = MADE.get(region);
        return made == null || made.palette() == null ? new ContentPalette(List.of(Blocks.AIR.defaultBlockState()), List.of(1), Set.of(), Set.of(), Set.of(), Set.of(), new BlockGroup()) : made.palette();
    }

    public static void points(String dimension, JsonArray out) {
        for (Made made : MADE.values()) {
            if (made.def().biome() == null || !appliesTo(made.def(), dimension)) { continue; }
            JsonObject entry = new JsonObject();
            entry.addProperty("biome", made.def().key().toString());
            entry.add("parameters", made.point().deepCopy());
            out.add(entry);
        }
    }

    public static boolean placesIn(String dimension) {
        for (Made made : MADE.values()) {
            if (made.def().biome() != null && appliesTo(made.def(), dimension)) { return true; }
        }
        return false;
    }

    private static boolean appliesTo(CaveRegionDef def, String dimension) { return DimensionValues.listed(dimension, def.dimensions(), false); }

    @Nullable private static JsonObject build(CaveRegionDef def) {
        Identifier base = def.biome();
        if (base == null) { return null; }
        JsonObject held = GameData.json(WorldgenFiles.id(WorldgenFiles.BIOME, base));
        if (held == null) {
            ContentLog.LOGGER.error("Cave region {} is built on biome {}, which is not one the game or a mod ships, so it is skipped", def.key(), base);
            return null;
        }
        JsonObject biome = held.deepCopy();
        JsonObject spawners = Json.getJsonObject(biome, "spawners", new JsonObject()).deepCopy();
        if (!def.keepDefaultSpawns() && !def.spawns().isEmpty()) {
            for (String category : new ArrayList<>(spawners.keySet())) { spawners.add(category, new JsonArray()); }
        }
        for (BiomeSpawnDef spawn : def.spawns()) {
            if (!BuiltInRegistries.ENTITY_TYPE.containsKey(spawn.entity()) && ContentEntities.undefined(spawn.entity())) {
                ContentLog.LOGGER.error("Cave region {} spawns '{}', which is not a registered entity, leaving it out", def.key(), spawn.entity());
                continue;
            }
            JsonArray list = spawners.has(spawn.category()) ? Json.getJsonArray(spawners, spawn.category()) : new JsonArray();
            JsonObject entry = new JsonObject();
            entry.addProperty("type", spawn.entity().toString());
            entry.addProperty("weight", spawn.weight());
            entry.addProperty("minCount", spawn.min());
            entry.addProperty("maxCount", spawn.max());
            list.add(entry);
            spawners.add(spawn.category(), list);
        }
        biome.add("spawners", spawners);
        return biome;
    }

    public static void onLevelLoad(LevelEvent.Load event) {
        if (MADE.isEmpty() || !(event.getLevel() instanceof ServerLevel level)) { return; }
        String dimension = level.dimension().identifier().toString();
        Registry<Biome> registry = level.registryAccess().lookupOrThrow(Registries.BIOME);
        List<CaveRegionDef> regions = new ArrayList<>();
        Map<Identifier, Holder<Biome>> biomes = new HashMap<>();
        for (Made made : MADE.values()) {
            if (!appliesTo(made.def(), dimension)) { continue; }
            if (made.def().biome() == null) {
                regions.add(made.def());
                continue;
            }
            Holder<Biome> held = registry.get(ResourceKey.create(Registries.BIOME, made.def().key())).orElse(null);
            if (held == null) { continue; }
            regions.add(made.def());
            biomes.put(made.def().key(), held);
        }
        if (regions.isEmpty()) { return; }
        BOUND.put(level.getChunkSource().getGenerator().getBiomeSource(), new Bound(level.getSeed(), List.copyOf(regions), Map.copyOf(biomes), ThreadLocal.withInitial(HashMap::new)));
    }

    @Nullable public static Holder<Biome> biomeAt(BiomeSource source, int quartX, int quartY, int quartZ) {
        if (BOUND.isEmpty()) { return null; }
        Bound bound = BOUND.get(source);
        if (bound == null) { return null; }
        CaveRegionDef def = regionAt(bound, quartX, quartY, quartZ);
        return def == null || def.biome() == null ? null : bound.biomes().get(def.key());
    }

    public static boolean ambient() { return ambient; }

    @Nullable public static CaveRegionDef regionAt(ServerLevel level, BlockPos pos) {
        Bound bound = BOUND.get(level.getChunkSource().getGenerator().getBiomeSource());
        return bound == null ? null : regionAt(bound, QuartPos.fromBlock(pos.getX()), QuartPos.fromBlock(pos.getY()), QuartPos.fromBlock(pos.getZ()));
    }

    @Nullable public static CaveRegionDef regionAt(BiomeSource source, int quartX, int quartY, int quartZ) {
        Bound bound = BOUND.get(source);
        return bound == null ? null : regionAt(bound, quartX, quartY, quartZ);
    }

    public static boolean shapesSky() {
        for (Made made : MADE.values()) {
            if (made.def().sky().shapes()) { return true; }
        }
        return false;
    }

    public static boolean pinsWater(BiomeSource source) {
        Bound bound = BOUND.get(source);
        return bound != null && bound.regions().stream().anyMatch(CaveRegionDef::hasWater);
    }

    public static int waterLevel(BiomeSource source, int x, int y, int z) {
        Bound bound = BOUND.get(source);
        CaveRegionDef def = bound == null ? null : regionAt(bound, QuartPos.fromBlock(x), QuartPos.fromBlock(y), QuartPos.fromBlock(z));
        return def == null ? CaveRegionDef.NO_WATER : def.waterLevel();
    }

    public static boolean holds(WorldGenLevel level, CaveRegionDef def, BlockPos pos) {
        if (def.biome() != null) { return level.getBiome(pos).is(def.key()); }
        Bound bound = BOUND.get(level.getLevel().getChunkSource().getGenerator().getBiomeSource());
        return bound != null && regionAt(bound, QuartPos.fromBlock(pos.getX()), QuartPos.fromBlock(pos.getY()), QuartPos.fromBlock(pos.getZ())) == def;
    }

    public static void onPotentialSpawns(LevelEvent.PotentialSpawns event) {
        if (MADE.isEmpty() || !(event.getLevel() instanceof ServerLevel level) || level.canSeeSky(event.getPos())) { return; }
        Bound bound = BOUND.get(level.getChunkSource().getGenerator().getBiomeSource());
        if (bound == null) { return; }
        BlockPos pos = event.getPos();
        CaveRegionDef def = regionAt(bound, QuartPos.fromBlock(pos.getX()), QuartPos.fromBlock(pos.getY()), QuartPos.fromBlock(pos.getZ()));
        if (def == null || def.biome() != null || def.spawns().isEmpty()) { return; }
        if (!def.keepDefaultSpawns()) {
            for (Weighted<MobSpawnSettings.SpawnerData> held : new ArrayList<>(event.getSpawnerDataList())) { event.removeSpawnerData(held); }
        }
        for (Weighted<MobSpawnSettings.SpawnerData> spawn : spawnersFor(def, event.getMobCategory().getName())) { event.addSpawnerData(spawn); }
    }

    private static List<Weighted<MobSpawnSettings.SpawnerData>> spawnersFor(CaveRegionDef def, String category) {
        Map<String, List<Weighted<MobSpawnSettings.SpawnerData>>> made = SPAWNERS.get(def.key());
        if (made == null) {
            made = new LinkedHashMap<>();
            for (BiomeSpawnDef spawn : def.spawns()) {
                EntityType<?> type = Registered.find(BuiltInRegistries.ENTITY_TYPE, spawn.entity());
                if (type == null) { continue; }
                made.computeIfAbsent(spawn.category(), _ -> new ArrayList<>()).add(new Weighted<>(LineCompat.spawner(type, spawn.min(), spawn.max()), spawn.weight()));
            }
            SPAWNERS.put(def.key(), made);
        }
        return made.getOrDefault(category, List.of());
    }

    @Nullable private static CaveRegionDef regionAt(Bound bound, int qx, int qy, int qz) {
        long memoKey = ((long) (qx & 0xFFFFFF) << 40) | ((long) (qz & 0xFFFFFF) << 16) | (qy & 0xFFFF);
        Map<Long, Object> memo = bound.memo().get();
        Object held = memo.get(memoKey);
        if (held != null) { return clampBand(held == NONE ? null : (CaveRegionDef) held, qy << 2); }
        CaveRegionDef found = resolve(bound.seed(), bound.regions(), qx, qy, qz, spanXZ(), spanY());
        Maps.bound(memo, MEMO_LIMIT);
        memo.put(memoKey, found == null ? NONE : found);
        return clampBand(found, qy << 2);
    }

    @Nullable private static CaveRegionDef clampBand(@Nullable CaveRegionDef def, int y) {
        if (def == null || y < def.minHeight() || y > def.maxHeight()) { return null; }
        return def;
    }

    public static long center(long cellHash, int shift, int cell, int span) { return cell * (long) span + Math.floorMod(cellHash >>> shift, span); }

    @Nullable private static CaveRegionDef resolve(long seed, List<CaveRegionDef> defs, int qx, int qy, int qz, int spanXZ, int spanY) {
        int cellX = Math.floorDiv(qx, spanXZ);
        int cellY = Math.floorDiv(qy, spanY);
        int cellZ = Math.floorDiv(qz, spanXZ);
        long bestDistance = Long.MAX_VALUE;
        long bestHash = 0;
        int bestCenterY = 0;
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                for (int dz = -1; dz <= 1; dz++) {
                    int cx = cellX + dx;
                    int cy = cellY + dy;
                    int cz = cellZ + dz;
                    long cellHash = Hashes.mix(seed, cx, cy, cz);
                    long jx = center(cellHash, 0, cx, spanXZ);
                    long jy = center(cellHash, 20, cy, spanY);
                    long jz = center(cellHash, 40, cz, spanXZ);
                    long offX = jx - qx;
                    long offY = (jy - qy) * spanXZ / Math.max(1, spanY);
                    long offZ = jz - qz;
                    long distance = offX * offX + offY * offY + offZ * offZ;
                    if (distance < bestDistance) {
                        bestDistance = distance;
                        bestHash = cellHash;
                        bestCenterY = (int) (jy << 2);
                    }
                }
            }
        }
        return regionForCell(bestHash, bestCenterY, defs);
    }

    public static int spanXZ() { return Math.max(16, ContentControl.number(ContentControl.TERRAIN, "caveRegionCells", 128)) >> 2; }

    public static int spanY() { return Math.max(16, ContentControl.number(ContentControl.TERRAIN, "caveRegionCellsY", 64)) >> 2; }

    private static int plainWeight() { return Math.max(0, ContentControl.number(ContentControl.TERRAIN, "caveRegionPlainWeight", 4)); }

    @Nullable private static CaveRegionDef regionForCell(long cellHash, int centerY, List<CaveRegionDef> defs) {
        int plain = plainWeight();
        int total = plain;
        for (CaveRegionDef def : defs) {
            if (centerY >= def.minHeight() && centerY <= def.maxHeight()) { total += def.weight(); }
        }
        if (total <= 0) { return null; }
        long roll = Math.floorMod(cellHash >>> 13, total);
        if (roll < plain) { return null; }
        roll -= plain;
        for (CaveRegionDef def : defs) {
            if (centerY < def.minHeight() || centerY > def.maxHeight()) { continue; }
            if (roll < def.weight()) { return def; }
            roll -= def.weight();
        }
        return null;
    }

    public static JsonObject unreachable() {
        JsonObject point = new JsonObject();
        for (String parameter : new String[] {"temperature", "humidity", "continentalness", "erosion", "depth", "weirdness"}) { point.add(parameter, WorldgenJson.range(UNREACHABLE, UNREACHABLE)); }
        point.addProperty("offset", 1.0F);
        return point;
    }

    private static void writeFeature(CaveRegionDef def, String feature, String suffix, String step) {
        String namespace = def.key().getNamespace();
        String path = def.key().getPath() + suffix;
        JsonObject config = new JsonObject();
        config.addProperty("region", def.key().toString());
        JsonObject configured = new JsonObject();
        configured.addProperty("type", ResourceDataPackLoader.MOD_ID + ":" + feature);
        configured.add("config", config);
        String featurePath = ContentFormats.CONFIGURED_FEATURES + "/" + path + PackManager.JSON_SUFFIX;
        GeneratedResources.put(PackType.SERVER_DATA, namespace, featurePath, LineCompat.worldgenOut(featurePath, configured).toString());
        JsonObject placed = new JsonObject();
        placed.addProperty("feature", namespace + ":" + path);
        placed.add("placement", new JsonArray());
        GeneratedResources.put(PackType.SERVER_DATA, namespace, ContentFormats.PLACED_FEATURES + "/" + path + PackManager.JSON_SUFFIX, placed.toString());
        JsonObject modifier = new JsonObject();
        modifier.addProperty("type", ContentFormats.ADD_FEATURES);
        if (def.biome() == null) { modifier.add("biomes", ContentFormats.anyBiomes()); }
        else { modifier.addProperty("biomes", def.key().toString()); }
        modifier.addProperty("features", namespace + ":" + path);
        modifier.addProperty("step", step);
        GeneratedResources.put(PackType.SERVER_DATA, namespace, ContentFormats.BIOME_MODIFIERS + "/" + path + PackManager.JSON_SUFFIX, modifier.toString());
    }

    @Nullable private static BlockState state(CaveRegionDef def, @Nullable BlockMatchDef cover, String key) {
        if (cover == null) { return null; }
        Block block = Registered.find(BuiltInRegistries.BLOCK, cover.block());
        if (block == null) {
            ContentLog.LOGGER.error("Cave region {} names {} '{}', which is not a registered block, so that cover is left out", def.key(), key, cover.block());
            return null;
        }
        return ContentStates.state(block, cover.properties(), "cave region " + def.key() + " " + key);
    }

    @Nullable private static BlockMatchDef cover(Identifier key, JsonObject json, String name) { return json.has(name) ? ContentParser.match(key, json.get(name)) : null; }

    @Nullable private static CaveRegionDef parse(Identifier key, String contents) {
        JsonObject json = Json.object(key, contents, "cave region");
        if (json == null) { return null; }
        int minHeight = json.has("minHeight") ? Json.getInt(json, "minHeight") : CaveRegionDef.WORLD_FLOOR;
        int maxHeight = Json.getInt(json, "maxHeight", 48);
        if (maxHeight < minHeight) {
            ContentLog.LOGGER.error("Cave region {} has maxHeight below minHeight, swapping them", key);
            int swap = minHeight;
            minHeight = maxHeight;
            maxHeight = swap;
        }
        List<BlockMatchDef> replace = new ArrayList<>();
        for (JsonElement element : Json.getJsonArray(json, "coverReplace", new JsonArray())) {
            BlockMatchDef match = ContentParser.match(key, element);
            if (match != null) { replace.add(match); }
        }
        List<PickDef> structures = new ArrayList<>();
        for (JsonElement element : Json.getJsonArray(json, "structures", new JsonArray())) {
            if (element.isJsonPrimitive()) { structures.add(new PickDef(Settings.lower(element.getAsString()), 1)); }
            else if (element.isJsonObject()) { structures.add(new PickDef(Settings.lower(Json.getString(element.getAsJsonObject(), "structure", "")),Math.max(1, Json.getInt(element.getAsJsonObject(), "weight", 1)))); }
        }
        return new CaveRegionDef(key, Math.max(0, Json.getInt(json, "weight", 1)), minHeight, maxHeight, Json.strings(json, "dimensions"),
                cover(key, json, "floorCover"), Math.clamp(Json.getFloat(json, "floorChance", 1.0F), 0.0F, 1.0F),
                cover(key, json, "ceilingCover"), Math.clamp(Json.getFloat(json, "ceilingChance", 1.0F), 0.0F, 1.0F),
                List.copyOf(replace), ContentBiomeParser.spawns(key, json, 8, 4), Json.getBoolean(json, "keepDefaultSpawns", false),
                List.copyOf(structures), Math.clamp(Json.getFloat(json, "structureChance", 1.0F), 0.0F, 1.0F),
                Json.getString(json, "structureLoot", "").trim(), json.has("biome") ? biome(key, Json.getString(json, "biome", "")) : null, Json.strings(json, "requires"),
                Json.getString(json, "ambientSound", "").trim(), Math.clamp(Json.getFloat(json, "soundChance", 0.0111F), 0.0F, 1.0F),
                Json.getString(json, "particle", "").trim(), Math.clamp(Json.getFloat(json, "particleChance", 0.00625F), 0.0F, 1.0F),
                json.has("waterLevel") ? Json.getInt(json, "waterLevel") : CaveRegionDef.NO_WATER, SkyStoneDef.read(json, key), ContentParserRespawn.parse(key, json));
    }

    @Nullable private static Identifier biome(Identifier key, String written) {
        if (written.trim().isEmpty()) { return null; }
        Identifier named = ContentParser.location(written);
        if (named != null) { return named; }
        ContentLog.LOGGER.error("Cave region {} names biome '{}', which is not a biome id, so it is built on {}", key, written, DRIPSTONE);
        return DRIPSTONE;
    }

    private record Made(CaveRegionDef def, JsonObject point, @Nullable ContentCover cover, @Nullable ContentPalette palette) {}
}
