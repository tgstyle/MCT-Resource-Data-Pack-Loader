package mctmods.resourcedatapackloader.common.worldgen.biome;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnEntryDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyStone;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.BiomeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.CraterDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentInherits;
import mctmods.resourcedatapackloader.common.pack.loading.ContentOwners;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentCraters;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.BiomeManager;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.event.terraingen.BiomeEvent;
import net.minecraftforge.event.terraingen.ChunkGeneratorEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;

public final class ContentBiomes {
    private static final List<String> RATE_KEYS = Collections.unmodifiableList(Arrays.asList(
            "surfaceDay", "surfaceNight", "undergroundDay", "undergroundNight"));
    private static final List<String> BIOME_KEYS = Collections.unmodifiableList(Arrays.asList(
            "name", "id", "temperature", "rainfall", "baseHeight", "heightVariation", "snow", "rain", "waterColor", "baseBiome", "topBlock", "fillerBlock", "stoneBlock", "types",
            "placement", "villageType", "decoration", "spawnChance", "spawnRates", "grassColor", "foliageColor", "snowColor", "minHeight", "maxHeight", "replaces",
            "keepDefaultSpawns", "spawns", "requires", "skyStone", "skyIslands", "skyThickness", "craters", "inherits"));
    private static final List<String> PLACEMENT_KEYS = Collections.unmodifiableList(Arrays.asList("climate", "weight", "playerSpawn", "villages", "villageSpawn", "strongholds"));
    private static final List<String> SPAWN_KEYS = Collections.unmodifiableList(Arrays.asList("entity", "type", "weight", "min", "max"));
    private static final String VANILLA = "minecraft";
    private static final List<String> EDIT_KEYS = Collections.unmodifiableList(Arrays.asList("id", "spawns", "decoration", "requires", "inherits"));
    private static final Map<ResourceLocation, BiomeDef> DEFS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, List<String>> NEW_FORM_KEYS = new LinkedHashMap<>();
    private static final List<BiomeDef> EDITS = new ArrayList<>();
    private static final List<ContentBiome> REGISTERED = new ArrayList<>();
    private static boolean loaded;

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onCreateDecorator(BiomeEvent.CreateDecorator event) {
        if (!(event.getBiome() instanceof ContentBiome)) { return; }
        ((ContentBiome) event.getBiome()).applyDecoration(event.getNewBiomeDecorator());
    }

    @SubscribeEvent public static void onSurface(ChunkGeneratorEvent.ReplaceBiomeBlocks event) { ContentCraters.carve(event.getWorld(), event.getGen(), event.getX(), event.getZ(), event.getPrimer()); }

    public static void replaceStone(ChunkPrimer primer, Biome[] biomes) {
        if (biomes == null) { return; }
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                Biome biome = biomes[z * 16 + x];
                if (!(biome instanceof ContentBiome)) { continue; }
                IBlockState stone = ((ContentBiome) biome).getStoneState();
                if (stone == null) { continue; }
                for (int y = 0; y < 256; y++) {
                    if (primer.getBlockState(x, y, z).getBlock() == Blocks.STONE) { primer.setBlockState(x, y, z, stone); }
                }
            }
        }
    }

    public static Collection<BiomeDef> defs() { return DEFS.values(); }

    public static double lowestSkyIslands(double fallback) {
        double lowest = fallback;
        for (BiomeDef def : DEFS.values()) {
            if (!Float.isNaN(def.sky.islands)) { lowest = Math.min(lowest, def.sky.islands); }
        }
        return lowest;
    }

    public static int widestCrater() {
        int widest = 0;
        for (BiomeDef def : DEFS.values()) {
            if (def.craters != null) { widest = Math.max(widest, def.craters.maxRadius); }
        }
        return widest;
    }

    private ContentBiomes() {}

    public static boolean load() {
        if (loaded) { return !DEFS.isEmpty(); }
        loaded = true;
        if (!Config.loads(Config.content.biomes)) { return false; }
        Json.eachInheritedFile(PackManager.BIOMES, "biome file", ContentInherits.BIOME_IDENTITY, (key, contents) -> {
            if (ContentOwners.reserved(key)) { return; }
            read(key, contents);
        });
        Summary.loaded("biomes", DEFS.size(), "biome definition(s) from packs");
        return !DEFS.isEmpty();
    }

    private static void read(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "biome file");
        if (json == null) { return; }
        Json.unknownKeys(json, "the top level", BIOME_KEYS);
        List<String> newFormKeys = new ArrayList<>();
        for (Map.Entry<String, JsonElement> written : json.entrySet()) {
            if (BIOME_KEYS.contains(written.getKey()) && !EDIT_KEYS.contains(written.getKey())) { newFormKeys.add(written.getKey()); }
        }
        NEW_FORM_KEYS.put(key, newFormKeys);
        List<SpawnEntryDef> spawns = new ArrayList<>();
        if (json.has("spawns")) {
            for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "spawns"), "A spawn entry in {} is not an object, skipping it", key)) {
                Json.unknownKeys(entry, "spawns", SPAWN_KEYS);
                String entity = Json.getString(entry, "entity", "");
                if (entity.isEmpty()) {
                    ContentLog.LOGGER.error("A spawn entry in {} names no entity, skipping it", key);
                    continue;
                }
                int min = Math.max(1, Json.getInt(entry, "min", 1));
                spawns.add(new SpawnEntryDef(Json.getString(entry, "type", "creature"), entity,
                        Math.max(1, Json.getInt(entry, "weight", 10)), min, Math.max(min, Json.getInt(entry, "max", min))));
            }
        }
        Map<String, Integer> decoration = new LinkedHashMap<>();
        JsonObject decorationJson = Json.getJsonObject(json, "decoration", new JsonObject());
        for (Map.Entry<String, JsonElement> entry : decorationJson.entrySet()) {
            if (!entry.getValue().isJsonPrimitive()) { continue; }
            decoration.put(entry.getKey(), Json.asInt(entry.getValue(), entry.getKey(), 0));
        }
        JsonObject rates = Json.getJsonObject(json, "spawnRates", new JsonObject());
        for (Map.Entry<String, JsonElement> entry : rates.entrySet()) {
            if (RATE_KEYS.contains(entry.getKey())) { continue; }
            ContentLog.LOGGER.error("Biome {} sets the spawn rate '{}', which is not one of {}, so it does nothing. These are how often hostile mobs spawn, not creature types", key, entry.getKey(), RATE_KEYS);
        }
        JsonObject placement = Json.getJsonObject(json, "placement", new JsonObject());
        Json.unknownKeys(placement, "placement", PLACEMENT_KEYS);
        DEFS.put(key, new BiomeDef(key,
                Json.getString(json, "name", key.getPath()),
                Json.getInt(json, "id", BiomeDef.AUTO_ID),
                Json.getFloat(json, "temperature", 0.5F),
                Json.getFloat(json, "rainfall", 0.5F),
                Json.getFloat(json, "baseHeight", 0.1F),
                Json.getFloat(json, "heightVariation", 0.2F),
                Json.getBoolean(json, "snow", false),
                Json.getBoolean(json, "rain", true),
                ContentTypes.color(Json.getString(json, "waterColor", "FFFFFF"), key.toString()),
                Json.getString(json, "baseBiome", ""),
                Json.getString(json, "topBlock", ""),
                Json.getString(json, "fillerBlock", ""),
                Json.getString(json, "stoneBlock", ""),
                Json.strings(json, "types"),
                Json.getString(placement, "climate", ""),
                Math.max(0, Json.getInt(placement, "weight", 10)),
                Json.getBoolean(placement, "playerSpawn", false),
                Json.getBoolean(placement, "villages", false),
                Json.getBoolean(placement, "villageSpawn", true),
                villageKind(Json.getString(json, "villageType", ""), key),
                Json.getBoolean(placement, "strongholds", false),
                Collections.unmodifiableMap(decoration),
                spawnChance(key, Json.getFloat(json, "spawnChance", 0.1F)),
                rate(rates, RATE_KEYS.get(0)),
                rate(rates, RATE_KEYS.get(1)),
                rate(rates, RATE_KEYS.get(2)),
                rate(rates, RATE_KEYS.get(3)),
                color(json, "grassColor", key),
                color(json, "foliageColor", key),
                color(json, "snowColor", key),
                json.has("minHeight") || json.has("maxHeight"),
                Json.getInt(json, "minHeight", Integer.MIN_VALUE),
                Json.getInt(json, "maxHeight", Integer.MAX_VALUE),
                Json.strings(json, "replaces"),
                Json.getBoolean(json, "keepDefaultSpawns", false),
                Collections.unmodifiableList(spawns),
                Json.strings(json, "requires"),
                SkyStone.read(json, key),
                CraterDef.read(json, key)));
    }

    private static int villageKind(String written, ResourceLocation key) {
        if (written.isEmpty()) { return -1; }
        if ("oak".equalsIgnoreCase(written)) { return 0; }
        if ("sandstone".equalsIgnoreCase(written)) { return 1; }
        if ("acacia".equalsIgnoreCase(written)) { return 2; }
        if ("spruce".equalsIgnoreCase(written)) { return 3; }
        ContentLog.LOGGER.error("Biome {} sets villageType '{}', which is not oak, sandstone, acacia or spruce, so villages here build with oak as they would without it", key, written);
        return -1;
    }

    private static float spawnChance(ResourceLocation key, float wanted) {
        if (wanted < 0.99F) { return Math.max(0.0F, wanted); }
        ContentLog.LOGGER.error("Biome {} asks for a spawnChance of {}. The game keeps starting another herd for as long as that roll succeeds, so at 1 it never stops and the world fills until it runs out of room. Using 0.99 instead", key, wanted);
        return 0.99F;
    }

    private static float rate(JsonObject rates, String name) {
        return rates.has(name) ? Math.max(0.0F, Json.getFloat(rates, name)) : -1.0F;
    }

    private static int color(JsonObject json, String name, ResourceLocation key) {
        if (!json.has(name)) { return ContentTypes.NO_COLOR; }
        return ContentTypes.color(Json.getString(json, name, "FFFFFF"), key.toString());
    }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void registerBiomes(RegistryEvent.Register<Biome> event) {
        for (BiomeDef def : DEFS.values()) {
            if (!ContentRegistry.available(def.requires, def.registryName)) { continue; }
            if (ForgeRegistries.BIOMES.containsKey(def.registryName)) {
                EDITS.add(def);
                continue;
            }
            if (VANILLA.equals(def.registryName.getNamespace()) || Loader.isModLoaded(def.registryName.getNamespace())) {
                ContentLog.LOGGER.error("Biome file {} names the biome {}, which is not registered, so the file is ignored", def.registryName, def.registryName);
                continue;
            }
            ModContainer previous = Loader.instance().activeModContainer();
            try {
                Loader.instance().setActiveModContainer(ContentOwners.of(def.registryName.getNamespace()));
                ContentBiome biome = ContentBiome.create(def);
                if (def.isAutoId() || !pin(event.getRegistry(), biome, def.id)) { event.getRegistry().register(biome); }
                REGISTERED.add(biome);
            }
            finally { Loader.instance().setActiveModContainer(previous); }
        }
        for (ContentBiome biome : REGISTERED) { ContentLog.LOGGER.debug("Biome {} registered with id {}{}", biome.getRegistryName(), Biome.getIdForBiome(biome), biome.getDef().isAutoId() ? "" : " (pinned by the pack)"); }
        if (!REGISTERED.isEmpty()) { Summary.info("content_biomes", "Registered " + REGISTERED.size() + " biome(s) from packs"); }
    }

    @Nullable private static Method adder(IForgeRegistry<Biome> registry, ContentBiome biome) {
        for (Class<?> held = registry.getClass(); held != null; held = held.getSuperclass()) {
            for (Method one : held.getDeclaredMethods()) {
                if (!"add".equals(one.getName()) || one.getParameterCount() != 2) { continue; }
                if (one.getParameterTypes()[0] != int.class || !one.getParameterTypes()[1].isInstance(biome)) { continue; }
                return one;
            }
        }
        return null;
    }

    private static boolean pin(IForgeRegistry<Biome> registry, ContentBiome biome, int id) {
        try {
            Method add = adder(registry, biome);
            if (add == null) { throw new NoSuchMethodException("add(int, entry)"); }
            add.setAccessible(true);
            int given = (int) add.invoke(registry, id, biome);
            if (given != id) { ContentLog.LOGGER.error("Biome {} asks for id {}, which was already taken, so it has id {} instead", biome.getRegistryName(), id, given); }
            return true;
        }
        catch (ReflectiveOperationException | RuntimeException refused) {
            ContentLog.LOGGER.error("Biome {} asks for id {}, which this Forge build will not let a pack pin, so a free id is chosen instead", biome.getRegistryName(), id, refused);
            return false;
        }
    }

    public static void resolveSpawns() {
        for (ContentBiome biome : REGISTERED) { biome.resolveSpawns(); }
        for (BiomeDef def : EDITS) {
            Biome biome = ForgeRegistries.BIOMES.getValue(def.registryName);
            if (biome == null) { continue; }
            for (String ignored : NEW_FORM_KEYS.getOrDefault(def.registryName, Collections.emptyList())) {
                ContentLog.LOGGER.error("Biome file {} edits the existing biome {}, so its key '{}' (which belongs to a new biome) is ignored. Only spawns and decoration apply", def.registryName, def.registryName, ignored);
            }
            ContentBiome.edit(biome, def);
            ContentLog.LOGGER.debug("Biome {} edited by a pack: {} spawn(s), {} decoration setting(s)", def.registryName, def.spawns.size(), def.decoration.size());
        }
    }

    public static void applyPlacement() {
        int placed = 0;
        for (ContentBiome biome : REGISTERED) {
            BiomeDef def = biome.getDef();
            types(biome, def);
            if (def.spawnBiome) { BiomeManager.addSpawnBiome(biome); }
            if (def.villageBiome) { BiomeManager.addVillageBiome(biome, def.villageSpawn); }
            if (def.strongholdBiome) { BiomeManager.addStrongholdBiome(biome); }
            if (def.climate.isEmpty() || def.weight <= 0) { continue; }
            BiomeManager.BiomeType climate = BiomeManager.BiomeType.getType(def.climate);
            BiomeManager.addBiome(climate, new BiomeManager.BiomeEntry(biome, def.weight));
            placed++;
        }
        if (placed > 0) { Summary.info("content_biome_placement", "Placed " + placed + " biome(s) into world generation"); }
    }

    private static void types(ContentBiome biome, BiomeDef def) {
        if (def.types.isEmpty()) {
            BiomeDictionary.makeBestGuess(biome);
            ContentLog.LOGGER.debug("Biome {} lists no types, guessing them from its properties", def.registryName);
            return;
        }
        List<BiomeDictionary.Type> types = new ArrayList<>();
        for (String name : def.types) { types.add(BiomeDictionary.Type.getType(name)); }
        BiomeDictionary.addTypes(biome, types.toArray(new BiomeDictionary.Type[0]));
    }
}
