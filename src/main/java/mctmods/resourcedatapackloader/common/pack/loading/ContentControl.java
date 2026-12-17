package mctmods.resourcedatapackloader.common.pack.loading;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.dimension.ContentWorldTemplates;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.WorldTemplateDef;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.worldgen.structure.map.ContentCityMaps;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Enums;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.util.Mth;

public final class ContentControl {
    public static final String TERRAIN = "terrain";
    public static final String CHUNKS = "chunks";
    public static final String BEDROCK = "bedrock";
    public static final String VOID = "void";
    public static final String ORES = "ores";
    public static final String GENERATORS = "generators";
    public static final String BIOMES = "biomes";
    public static final String SPAWNING = "spawning";
    public static final String STRUCTURES = "structures";
    public static final String VILLAGES = "villages";
    public static final String COMMANDS = "commands";
    public static final String RECIPES = "recipes";
    public static final String REPLACEMENTS = "replacements";
    public static final String ENTITIES = "entities";
    public static final String BLAST_PLASTER = "blastPlaster";
    public static final String SERVER = "server";
    public static final String OWNERSHIP = "ownership";
    public static final String CLAIMS = "claims";
    public static final String DEFAULT = "default";
    public static final String LAYOUT = "villageLayout";
    public static final String CITY_SPACING = "villageCitySpacing";
    public static final String PREGEN_DIMENSIONS = "pregenDimensions";
    public static final String PREGEN_ALL_DIMENSIONS = "pregenAllDimensions";
    public static final String PREGEN_DIMENSIONS_WHEN_ENTERED = "pregenDimensionsWhenEntered";
    public static final String PREGEN_TO_BORDER = "pregenToBorder";
    public static final String PREGEN_RESUME = "pregenResume";
    public static final String PREGEN_ON_NEW_WORLD = "pregenOnNewWorld";
    public static final String PREGEN_BACKUP = "pregenBackup";
    public static final String PREGEN_BACKUP_SAYS = "pregenBackupSays";
    public static final String PREGEN_SPECTATING_SAYS = "pregenSpectatingSays";
    public static final String PREGEN_RUNNING_SAYS = "pregenRunningSays";
    public static final String PREGEN_STOPPED_SAYS = "pregenStoppedSays";
    public static final String PREGEN_FINISHED_SAYS = "pregenFinishedSays";
    public static final String PREGEN_LOGO = "pregenLogo";
    public static final String WELCOME_SAYS = "welcomeSays";
    public static final String RESET_SAYS = "resetSays";
    public static final String RESET_RUNS = "resetRuns";
    public static final String PREGEN_RUNS = "pregenRuns";
    public static final String RESET_SENDS_TO = "resetSendsTo";
    public static final String RESET_CLEARS_ENTITIES = "resetClearsEntities";
    public static final String RESET_CLEARS_SCORES = "resetClearsScores";
    public static final String RESET_CLEARS_INVENTORY = "resetClearsInventory";
    public static final String RESET_CLEARS_EXPERIENCE = "resetClearsExperience";
    public static final String RESET_CLEARS_GATES = "resetClearsGates";
    public static final String RESET_CLEARS_CARDS = "resetClearsCards";
    public static final String RESET_CLEARS_DATA = "resetClearsData";
    public static final String RESET_CLEARS_CLAIMS = "resetClearsClaims";
    public static final String RESET_CLEARS_OWNERSHIP = "resetClearsOwnership";
    public static final String RESET_CLEARS_ENDER_CHEST = "resetClearsEnderChest";
    private static final String GLOBAL = "global";
    private static final String OFF = "off";
    private static final ThreadLocal<JsonObject> ROAD_KEYS = new ThreadLocal<>();
    private static final Set<String> WARNED = ConcurrentHashMap.newKeySet();
    private static final Set<String> KNOWN = Set.of(
            "ambientCap", "bedrockLayers", "biomeNames", "biomeNamesAreBlacklist", "biomeTemperatureCenterY",
            "biomeTemperatureHeightFactor", "biomeTemperatureScaleMaxY", "biomeWhitelist",
            "blockBiomeDimensions", "blockBiomeDimensionsAreBlacklist", "blockBiomes", "blockFurnaceRecipes",
            "blockOres", "blockRecipes", "blockWorldGenerators", "generatorWhitelist", "blockedGenerators", "generatorTypes",
            "generatorTypesAreBlacklist", "generatorTypeMap", "blockGeneratorDimensions", "blockGeneratorDimensionsAreBlacklist", "logBlockedGenerators",
            "blockReplacementDimensions", "blockReplacementDimensionsAreBlacklist",
            "blockReplacementKey", "blockReplacementMaxHeight", "blockReplacementMinHeight", "blockReplacements",
            "blockedFurnaceMods", "blockedRecipeMods", "creatureCap", "dragonFight", "flatBedrock", "flatBedrockBiomes",
            "flatBedrockBiomesAreBlacklist", "flatBedrockDimensions", "flatBedrockDimensionsAreBlacklist",
            "flatBedrockRoof", "flatBedrockFiller", "flatBedrockFillers", "flatBedrockBiomeTypes", "flatBedrockRetrogen", "remove_features", "lakes",
            "retrogen", "adoptExistingChunks", "furnaceWhitelist", "generatorOptions",
            "logBlockReplacements", "logBlockedBiomes", "logBlockedOres", "logBlockedRecipes", "monsterCap",
            "neverSlowed", "oreTypes", "oreTypesAreBlacklist", "blockOreDimensions",
            "blockOreDimensionsAreBlacklist", "oreWhitelist", "prospectItems", "prospectItemsAreBlacklist",
            "prospectDrops", "prospectSlow", "prospectWear", PREGEN_ALL_DIMENSIONS, PREGEN_DIMENSIONS,
            PREGEN_DIMENSIONS_WHEN_ENTERED, PREGEN_ON_NEW_WORLD, PREGEN_FINISHED_SAYS, PREGEN_RESUME,
            PREGEN_RUNNING_SAYS, PREGEN_SPECTATING_SAYS, PREGEN_STOPPED_SAYS, PREGEN_TO_BORDER, WELCOME_SAYS,
            "saysCard", "saysIcon", "saysColor", "saysImage", "saysBackground", "saysFont", "toasts", "hiddenToasts", "recipeMatch", "recipeWhitelist", "slowDistance",
            "slowDistantEntities", "slowRate", "slowRecheck", "slowedKinds", "spawnChunkRadii", "spawnChunkRadius", "structureBiomes",
            "structureBiomesAreBlacklist", "structureMinDistanceFromSpawn", "structureSeparation",
            "structureSpacing", "structureSpawners", "structureAdaptation", "terrainAdaptation", "gotoLevel",
            "gotoNextLevel", "gotoBackLevel", "gotoPlaceLevels", "locateLevel", "gameLevels", "commandLevels", "structureSpawns", "surfaceDayMonsterRate",
            "monsterSpawnLight", "threatItems", "threatLevels", "threatMost", "threatSpawnRate", "threatNotice",
            "threatSays", "deepStone", "noiseCaves", "skyStone", "skyShape", "skyIslands", "skyThickness", "skyHeights", "skyAnimals", "caveRegionCells", "caveRegionCellsY", "caveRegionPlainWeight",
            "surfaceNightMonsterRate", "undergroundDayMonsterRate", "undergroundNightMonsterRate", "villageBlocks",
            "villageSubwayLines", "villageSubwayDepth", "villageSubwaySpacing", "villageSubwayDirection", "villageSubwayWidth", "villageSubwayBlock", "villageSubwayTrackSeat", "villageSubwayBedBlock", "villageSubwayTieBlock", "villageSubwayTieRun", "villageSubwayTracks", "villageSubwayTrackGap", "villageSubwayShoulderBlock", "villageSubwayShoulderWidth", "villageSubwayPowerBlock", "villageSubwayPowerBase", "villageSubwayPowerRun", "villageSubwayTunnelBlock", "villageSubwayTunnelLightBlock", "villageSubwayTunnelLightRun", "villageSubwayClimb", "villageSubwayTail", "villageSubwayStationLength", "villageSubwayStationRun", "villageSubwayPlatformWidth", "villageSubwayPlatformBlock", "villageSubwayRailingBlock", "villageSubwayBenchBlock", "villageSubwayBenchEndBlock", "villageSubwayBenchLength", "villageSubwaySurfaces", "villageSubwayStation", "villageSubwayStationFoot", "villageSubwayStationRepeat",
            "villageSewerBlock", "villageSewerDepth", "villageSewerHeight", "villageSewerWidth", "villageSewerWaterBlock", "villageSewerWalkBlock", "villageSewerLightBlock", "villageSewerLightRun", "villageSewerLadderBlock", "villageSewerCoverBlock", "villageSewerMossBlock", "villageSewerMossChance", "villageSewerVineBlock", "villageSewerVineChance", "villageSewerWellEntrance",
            "villageDecor", "villageDecorSpacing", "villagePieces", "villagePiecesAreBlacklist", "villagePathBlock",
            "villagePathSupportBlock", "villagePathBridgeBlock", "villagePathExtraWidth", "villagePathCenterBlock",
            "villagePathCenterDash", "villagePathLineBlock", "villagePathSidewalkBlock", "villagePathSidewalkWidth",
            "villagePathAlleyBlock", "villagePathAlleyChance", "villagePathMinimumWidth", "villagePathIntersects",
            "villagePathFlatRun", "villagePathBridgeSidewalkBlock", "villagePathBridgeBarrierBlock",
            "villagePathBridgeDrop", "villagePathBridgeBarrierHeight", "villagePathVergeBlock", "villagePathVergeWaterBlock", "villagePathTunnelBlock",
            "villagePathTunnelDepth", "villagePathTunnelLightBlock", "villagePathTunnelLightRun", "villagePathPiers",
            "villagePathBridgeFrameBlock", "villagePathBridgeFrameTopBlock", "villagePathBridgeFrameHeight",
            "villagePathBridgeFrameRun", "villagePathBridgeFrameLeast", "villagePathDeadEnds",
            "villagePathLampBlock", "villagePathLampHeight", "villagePathLampTopBlock", "villagePathLampSideBlock",
            "villagePathLampStructure", "villageWellStructure", "villagePathPierCargo", "villagePathPierLoot",
            "villagePlotsLeast", "villageRailLines", "villageRailSpacing", "villageRailDirection",
            "villageRailWidth", "villageRailBlock", "villageRailTrackSeat", "villageRailBedBlock",
            "villageRailTieBlock", "villageRailTieRun", "villageRailTracks", "villageRailTrackGap",
            "villageRailShoulderBlock", "villageRailShoulderWidth", "villageRailPowerBlock", "villageRailPowerBase",
            "villageRailPowerRun", "villageRailClimb", "villageRailTail", "villageRailSupportBlock",
            "villageRailDeckBlock", "villageRailBarrierBlock", "villageRailBridgeFrameBlock",
            "villageRailBridgeFrameTopBlock", "villageRailBridgeFrameHeight", "villageRailBridgeFrameRun",
            "villageRailBridgeFrameLeast", "villageRailTunnelBlock", "villageRailTunnelDepth",
            "villageRailTunnelLightBlock", "villageRailTunnelLightRun", "villageRailLinks", "villageRailLinkLeast",
            "villageRailLinkMost", "villageRailLinkBridgeMost", "villageRailLinkTunnelMost", "villageRailLinkStation",
            "villageRailLinkStationLength", "villageRailLinkPlatformWidth", "villageRailLinkPlatformBlock",
            "villagePlotsMost", "villagePlotsBackRow", "villageTieStreets", "villageBlockSizes",
            CITY_SPACING, LAYOUT, "voidPlatformBlock", "voidPlatformHeight", "voidPlatformSize",
            "voidWorld", "voidWorldDimensions", "voidWorldDimensionsAreBlacklist", "waterCreatureCap", "weatherCeiling", "cloudHeight",
            "structureAt", "structureMost", "pregenChunksInFlight", PREGEN_LOGO, PREGEN_BACKUP, PREGEN_BACKUP_SAYS, RESET_SAYS, RESET_SENDS_TO, RESET_RUNS, PREGEN_RUNS, RESET_CLEARS_ENTITIES, RESET_CLEARS_SCORES, RESET_CLEARS_INVENTORY, RESET_CLEARS_EXPERIENCE, RESET_CLEARS_GATES, RESET_CLEARS_CARDS, RESET_CLEARS_DATA, RESET_CLEARS_CLAIMS, RESET_CLEARS_OWNERSHIP, RESET_CLEARS_ENDER_CHEST, "biomes", "worldBorder", "worldBelow",
            "worldAbove", "worldSeamEntities", "worldSeamBedrock", "worldDifficulty", "worldFallDamage",
            "worldGameMode", "worldLanCommands", "worldForceGameMode", "worldPvp", "worldFlight", "worldSpawnProtection", "worldNether",
            "worldCommandBlocks", "worldIdleTimeout", "worldMotd", "worldMaxSize", "worldStructures", "worldSpawnMonsters", "worldSpawnAnimals",
            "worldSpawnNpcs", "worldViewDistance", "worldSimulationDistance", "worldGravity", "worldJumpStrength", "worldTerminalVelocity", "worldMaxHeight",
            "terrainOffset", "worldMinHeight", "worldName", "worldSeed", "worldSpawn", "worldTime", "worldType",
            "worldTypeExceptions", "blocks", "who", "onJoinTeam", "onDissolve", "removeAs", "dissolvePerTick", "checkTicks",
            "teamSource", "onFtbTeamDeleted", "ftbPolicy",
            "methods", "claimWho", "commandRadius", "commandLevel", "opLevel", "item", "itemConsume", "block", "blockRadius", "blockOverlap", "claimCheckTicks",
            "limitMode", "limit", "limitPerMember", "limitScore", "mustTouch", "minDistance", "spawnRadius", "dimensions", "dimensionsAreBlacklist", "orphanAccess", "fakePlayers",
            "ftbAllies", "ftbClaimsOnRdpl", "dissolveOnFtbLand", "fakePlayerBlocks",
            "denyMessage", "protectBreak", "protectPlace", "protectUse", "protectExplosions", "protectMobGriefing", "protectFluids", "protectPistons", "protectFire", "protectPvp",
            "protectStorageMobs", "mobGriefingAt", "mobGriefingOwners", "protectGrowth", "protectMobSpawning", "gateSpawners",
            "useBlocks", "useExceptions", "message", "messageWilderness", "claimOnDissolve", "restore", "regenerate", "restorePerTick", "movePlayers", "entities");
    private static final Map<String, String[]> MODES = new ConcurrentHashMap<>();
    private static final Map<String, JsonElement> SETTINGS = new ConcurrentHashMap<>();
    @Nullable private static WorldTemplateDef settingsFrom;
    private static final Map<String, JsonElement> BIOME_KEYS = new ConcurrentHashMap<>();
    private static final ThreadLocal<String> BUILDING = new ThreadLocal<>();
    @Nullable private static JsonObject biomeSettings;
    @Nullable private static WorldTemplateDef biomesFrom;

    private ContentControl() {}

    @Nullable private static synchronized JsonObject biomeSections() {
        WorldTemplateDef template = ContentWorldTemplates.active();
        if (template != biomesFrom) {
            biomesFrom = template;
            BIOME_KEYS.clear();
            JsonObject settings = template == null ? null : template.settings();
            JsonElement held = settings == null || !settings.has(BIOMES) ? null : settings.get(BIOMES);
            if (held != null && !held.isJsonObject()) {
                ContentLog.LOGGER.errorOnce(WARNED, BIOMES, "The world template's '{}' setting is not a set of biome names holding settings of their own, so no biome takes settings of its own", BIOMES);
                held = null;
            }
            biomeSettings = held == null ? null : held.getAsJsonObject();
            if (biomeSettings != null) {
                List<String> named = new ArrayList<>();
                for (Map.Entry<String, JsonElement> section : biomeSettings.entrySet()) {
                    named.add(section.getKey());
                    if (!section.getValue().isJsonObject()) { continue; }
                    for (String key : section.getValue().getAsJsonObject().keySet()) {
                        if (!KNOWN.contains(key)) { ContentLog.LOGGER.errorOnce(WARNED, BIOMES + "." + section.getKey() + "." + key, "World template {} sets '{}' under biomes.{}, which is not a setting anything reads, so it does nothing", template.key(), key, section.getKey()); }
                    }
                }
                ContentLog.LOGGER.info("Village settings of their own for {} biome(s): {}", named.size(), named);
            }
        }
        return biomeSettings;
    }

    public static boolean hasBiomeSettings() { return biomeSections() != null; }

    @Nullable public static Object biomeSettingsMark() { return biomeSections(); }

    public static boolean hasBiomeSection(String named) {
        JsonObject sections = biomeSections();
        return sections != null && sections.has(named) && sections.get(named).isJsonObject();
    }

    public static List<String> biomeSectionNames() {
        JsonObject sections = biomeSections();
        if (sections == null) { return List.of(); }
        List<String> named = new ArrayList<>();
        for (Map.Entry<String, JsonElement> section : sections.entrySet()) {
            if (section.getValue().isJsonObject()) { named.add(section.getKey()); }
        }
        return named;
    }

    public static void enterSection(@Nullable String section) {
        if (section == null) { BUILDING.remove(); }
        else { BUILDING.set(section); }
    }

    public static void leaveSection() { BUILDING.remove(); }

    @Nullable public static String buildingSection() { return BUILDING.get(); }

    @Nullable private static JsonElement biomeSetting(String group, String key) {
        String section = BUILDING.get();
        if (section == null || !packDecides(group)) { return null; }
        String at = section + "/" + key;
        JsonElement held = BIOME_KEYS.get(at);
        if (held == null) {
            JsonObject sections = biomeSections();
            JsonObject inside = sections != null && sections.has(section) && sections.get(section).isJsonObject() ? sections.getAsJsonObject(section) : null;
            held = inside != null && inside.has(key) ? inside.get(key) : JsonNull.INSTANCE;
            BIOME_KEYS.put(at, held);
        }
        return held.isJsonNull() ? null : held;
    }

    public static void check(@Nullable WorldTemplateDef template) {
        if (template == null || template.settings() == null) { return; }
        if (template.settings().has("toasts")) { VanillaClients.clientDrawn("World template " + template.key(), "toasts"); }
        for (Map.Entry<String, JsonElement> entry : template.settings().entrySet()) {
            if (KNOWN.contains(entry.getKey())) { continue; }
            unknownSetting("World template " + template.key(), entry.getKey(), "", ". Check the spelling against the list of settings in HOWTO.md");
        }
    }

    public static void unknownSetting(String owner, String key, String on, String hint) {
        ContentLog.LOGGER.error("{} sets '{}'{}, which is not a setting anything reads, so it does nothing{}", owner, key, on, hint);
    }

    public static boolean ignores(String key) { return !KNOWN.contains(key); }

    public static <T> T onRoad(@Nullable JsonObject keys, Supplier<T> reading) {
        JsonObject was = ROAD_KEYS.get();
        road(keys);
        try { return reading.get(); }
        finally { road(was); }
    }

    public static void layOnRoad(@Nullable JsonObject keys, Runnable laying) {
        onRoad(keys, () -> {
            laying.run();
            return null;
        });
    }

    private static void road(@Nullable JsonObject keys) {
        if (keys == null) { ROAD_KEYS.remove(); }
        else { ROAD_KEYS.set(keys); }
    }

    @Nullable private static JsonElement roadSetting(String group, String key) {
        JsonObject road = VILLAGES.equals(group) && packDecides(group) ? ROAD_KEYS.get() : null;
        return road != null && road.has(key) ? road.get(key) : null;
    }

    public static boolean off(String group) {
        boolean off = OFF.equals(mode(group));
        if (off) { voided(group); }
        return off;
    }

    private static void voided(String group) {
        WorldTemplateDef template = ContentWorldTemplates.active();
        if (template == null || template.settings() == null || template.settings().size() == 0) { return; }
        Summary.info("control." + group, "control." + group + " is " + mode(group) + ", so the settings of world template " + template.key() + " are not read for " + group);
    }

    public static boolean packDecides(String group) { return DEFAULT.equals(mode(group)); }

    public static boolean flag(String group, String key, boolean fallback) {
        return typed(setting(group, key), key, "true or false", fallback, JsonElement::isJsonPrimitive, JsonElement::getAsBoolean);
    }

    public static int number(String group, String key, int fallback) {
        return typed(setting(group, key), key, "a number", fallback, ContentControl::isNumber, JsonElement::getAsInt);
    }

    private static boolean isNumber(JsonElement value) { return value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber(); }

    private static <T> T typed(@Nullable JsonElement value, String key, String wanted, T fallback, Predicate<JsonElement> shape, Function<JsonElement, T> read) {
        if (value == null) { return fallback; }
        if (!shape.test(value)) { return rejected(key, wanted, fallback); }
        return read.apply(value);
    }

    public static int ranged(String group, String key, int configured, int least, int most) {
        return Mth.clamp(number(group, key, configured), least, most);
    }

    public static <E extends Enum<E>> E choice(String group, String key, String configured, E fallback) {
        String value = text(group, key, configured);
        E found = Enums.byName(fallback.getDeclaringClass(), value);
        if (found != null) { return found; }
        ContentLog.LOGGER.error("{} {} is '{}', which is not a known value, using {}", group, key, value, fallback.name().toLowerCase(Locale.ROOT));
        return fallback;
    }

    public static float decimal(String group, String key, float fallback) {
        return typed(setting(group, key), key, "a number", fallback, ContentControl::isNumber, JsonElement::getAsFloat);
    }

    public static String text(String group, String key, String fallback) {
        JsonElement value = roadSetting(group, key);
        if (value == null) { value = biomeSetting(group, key); }
        if (value == null) { value = setting(group, key); }
        return typed(value, key, "a text value", fallback, JsonElement::isJsonPrimitive, JsonElement::getAsString);
    }

    public static RunSpec runSpec(String file, String key, String fallback) {
        JsonElement value = setting(file, key);
        if (value == null) { return RunSpec.of(fallback, null); }
        if (!Json.isString(value) && !value.isJsonObject()) { return rejected(key, "a function name or an object", RunSpec.of(fallback, null)); }
        JsonObject held = new JsonObject();
        held.add(key, value);
        WorldTemplateDef template = ContentWorldTemplates.active();
        return RunSpec.read(held, key, template == null ? ResourceDataPackLoader.MOD_ID + ":" + file : template.key().toString());
    }

    public static List<String> list(String group, String key, List<String> fallback) {
        JsonElement value = setting(group, key);
        if (value == null) { return fallback; }
        return texts(value, key, "a list of text values", fallback, false);
    }

    public static List<String> biomeList(String group, String key, List<String> fallback) {
        JsonElement value = setting(group, key);
        if (value == null) { return fallback; }
        return texts(value, key, "a list of biome names", fallback, true);
    }

    public static String sourceName() {
        WorldTemplateDef template = ContentWorldTemplates.active();
        return template == null || template.settings() == null ? "The built-in default" : "World template " + template.key();
    }

    public static Map<String, JsonObject> biomeEntries() {
        Map<String, JsonObject> found = new LinkedHashMap<>();
        JsonObject sections = packDecides(BIOMES) ? biomeSections() : null;
        if (sections == null) { return found; }
        for (Map.Entry<String, JsonElement> section : sections.entrySet()) {
            if (section.getValue().isJsonObject()) { found.put(section.getKey(), section.getValue().getAsJsonObject()); }
        }
        return found;
    }

    public static int[] numbers(String group, String key, int[] fallback) {
        JsonElement value = setting(group, key);
        if (value == null) { return fallback; }
        if (!value.isJsonArray()) { return rejected(key, "a list of numbers", fallback); }
        JsonArray array = value.getAsJsonArray();
        int[] found = new int[array.size()];
        for (int i = 0; i < found.length; i++) {
            JsonElement entry = array.get(i);
            if (!entry.isJsonPrimitive() || !entry.getAsJsonPrimitive().isNumber()) { return rejected(key, "a list of numbers", fallback); }
            found[i] = entry.getAsInt();
        }
        return found;
    }

    public static boolean notArray(String group, String key) { return !(setting(group, key) instanceof JsonArray); }

    public static List<String> lines(String group, String key, List<String> fallback) {
        JsonElement value = setting(group, key);
        if (value == null) { return fallback; }
        if (value.isJsonPrimitive()) { return List.of(value.getAsString()); }
        return texts(value, key, "a text value or a list of them", fallback, false);
    }

    private static List<String> texts(JsonElement value, String key, String wanted, List<String> fallback, boolean objects) {
        if (!value.isJsonArray()) { return rejected(key, wanted, fallback); }
        List<String> found = new ArrayList<>();
        for (JsonElement entry : value.getAsJsonArray()) {
            if (objects && entry.isJsonObject()) { found.add(entry.toString()); }
            else if (!entry.isJsonPrimitive()) { return rejected(key, wanted, fallback); }
            else { found.add(entry.getAsString()); }
        }
        return found;
    }

    @Nullable public static JsonObject object(String group, String key, String fallback) {
        JsonElement value = setting(group, key);
        if (value != null && value.isJsonObject()) { return value.getAsJsonObject(); }
        if (value != null && !value.isJsonPrimitive()) { return rejected(key, "an object or the text of one", null); }
        String text = value == null ? fallback : value.getAsString();
        if (text.trim().isEmpty()) { return null; }
        try {
            JsonElement parsed = JsonParser.parseString(text);
            if (parsed.isJsonObject()) { return parsed.getAsJsonObject(); }
        }
        catch (JsonParseException ignored) {}
        ContentLog.LOGGER.errorOnce(WARNED, key, "'{}' is not written as a JSON object, so it does nothing: {}", key, text);
        return null;
    }

    private static <T> T rejected(String key, String wanted, T fallback) {
        ContentLog.LOGGER.errorOnce(WARNED, key, "The active world template sets '{}' to something that is not {}, using the default instead", key, wanted);
        return fallback;
    }

    @Nullable private static JsonElement setting(String group, String key) {
        if (!packDecides(group)) {
            voided(group);
            return null;
        }
        JsonElement road = roadSetting(group, key);
        if (road != null) { return road; }
        if (VILLAGES.equals(group) && !LAYOUT.equals(key) && !CITY_SPACING.equals(key)) {
            JsonElement drawn = ContentCityMaps.setting(key);
            if (drawn != null) { return drawn; }
        }
        WorldTemplateDef template = ContentWorldTemplates.active();
        if (template == null || template.settings() == null) { return null; }
        synchronized (SETTINGS) {
            if (template != settingsFrom) {
                SETTINGS.clear();
                settingsFrom = template;
            }
        }
        JsonElement held = SETTINGS.get(key);
        if (held == null) {
            JsonObject settings = template.settings();
            held = settings.has(key) ? settings.get(key) : JsonNull.INSTANCE;
            SETTINGS.put(key, held);
        }
        return held.isJsonNull() ? null : held;
    }

    private static String mode(String group) {
        String held = raw(group);
        String[] known = MODES.get(group);
        if (known != null && known[0].equals(held)) { return known[1]; }
        String value = Settings.lower(held);
        if (!DEFAULT.equals(value) && !GLOBAL.equals(value) && !OFF.equals(value)) {
            ContentLog.LOGGER.error("control.{} is '{}', which is not default, global or off, using default", group, value);
            value = DEFAULT;
        }
        MODES.put(group, new String[] { held, value });
        return value;
    }

    private static String raw(String group) {
        if (TERRAIN.equals(group)) { return Config.control.terrain(); }
        if (CHUNKS.equals(group)) { return Config.control.chunks(); }
        if (BEDROCK.equals(group)) { return Config.control.bedrock(); }
        if (VOID.equals(group)) { return Config.control.voidWorld(); }
        if (ORES.equals(group)) { return Config.control.ores(); }
        if (GENERATORS.equals(group)) { return Config.control.generators(); }
        if (BIOMES.equals(group)) { return Config.control.biomes(); }
        if (SPAWNING.equals(group)) { return Config.control.spawning(); }
        if (STRUCTURES.equals(group)) { return Config.control.structures(); }
        if (VILLAGES.equals(group)) { return Config.control.villages(); }
        if (COMMANDS.equals(group)) { return Config.control.commands(); }
        if (RECIPES.equals(group)) { return Config.control.recipes(); }
        if (REPLACEMENTS.equals(group)) { return Config.control.replacements(); }
        if (ENTITIES.equals(group)) { return Config.control.entities(); }
        if (BLAST_PLASTER.equals(group)) { return Config.control.blastPlaster(); }
        if (SERVER.equals(group)) { return Config.control.server(); }
        if (OWNERSHIP.equals(group)) { return Config.control.ownership(); }
        if (CLAIMS.equals(group)) { return Config.control.claims(); }
        return DEFAULT;
    }
}
