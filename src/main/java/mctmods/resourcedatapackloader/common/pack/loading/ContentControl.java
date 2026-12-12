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
import mctmods.resourcedatapackloader.core.util.json.JsonDimensions;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.util.math.MathHelper;

public final class ContentControl {
    public static final String ORES = "ores";
    public static final String BIOMES = "biomes";
    public static final String GENERATORS = "generators";
    public static final String STRUCTURES = "structures";
    public static final String SPAWNING = "spawning";
    public static final String BEDROCK = "bedrock";
    public static final String VOID = "void";
    public static final String RECIPES = "recipes";
    public static final String TERRAIN = "terrain";
    public static final String REPLACEMENTS = "replacements";
    public static final String VILLAGES = "villages";
    public static final String LAYOUT = "villageLayout";
    public static final String CITY_SPACING = "villageCitySpacing";
    private static final ThreadLocal<JsonObject> ROAD_KEYS = new ThreadLocal<>();
    public static final String ENTITIES = "entities";
    public static final String CHUNKS = "chunks";
    public static final String BLAST_PLASTER = "blastPlaster";
    public static final String OWNERSHIP = "ownership";
    public static final String CLAIMS = "claims";
    public static final String COMMANDS = "commands";
    public static final String SERVER = "server";
    public static final String DEFAULT = "default";
    public static final String HURRY_WRITES_ABOVE = "hurryWritesAbove";
    public static final String PREGEN_DIMENSIONS = "pregenDimensions";
    public static final String PREGEN_ALL_DIMENSIONS = "pregenAllDimensions";
    public static final String PREGEN_DIMENSIONS_WHEN_ENTERED = "pregenDimensionsWhenEntered";
    public static final String PREGEN_TO_BORDER = "pregenToBorder";
    public static final String PREGEN_BORDER_LIMIT = "pregenBorderLimit";
    public static final String PREGEN_RESUME = "pregenResume";
    public static final String PREGEN_ON_NEW_WORLD = "pregenOnNewWorld";
    public static final String PREGEN_KEEP_LOADED = "pregenKeepLoaded";
    public static final String PREGEN_PAUSE_ABOVE = "pregenPauseAbove";
    public static final String PREGEN_MILLIS_PER_ROUND = "pregenMillisPerRound";
    public static final String PREGEN_BACKUP = "pregenBackup";
    public static final String PREGEN_BACKUP_SAYS = "pregenBackupSays";
    public static final String PREGEN_SPECTATING_SAYS = "pregenSpectatingSays";
    public static final String PREGEN_RELIGHT_SAYS = "pregenRelightSays";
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
    private static final Set<String> WARNED = new LinkedHashSet<>();
    private static final Set<String> KNOWN = new LinkedHashSet<>(Arrays.asList(
            "remove_features", "lakes", "ambientCap", "bedrockLayers", "biomeNames", "biomeNamesAreBlacklist", "biomeWhitelist",
            "biomeTemperatureCenterY", "biomeTemperatureHeightFactor", "biomeTemperatureScaleMaxY",
            "blockBiomeDimensions", "blockBiomeDimensionsAreBlacklist", "blockBiomes", "blockFurnaceRecipes",
            "blockGeneratorDimensions", "blockGeneratorDimensionsAreBlacklist", "blockOres", "blockRecipes",
            "blockReplacementDimensions", "blockReplacementDimensionsAreBlacklist", "blockReplacementKey",
            "blockReplacementMaxHeight", "blockReplacementMinHeight", "blockReplacements", "blockWorldGenerators",
            "blockedFurnaceMods", "blockedGenerators", "blockedRecipeMods", "creatureCap", "dragonFight", "flatBedrock",
            "flatBedrockBiomeTypes", "flatBedrockBiomes", "flatBedrockBiomesAreBlacklist", "flatBedrockDimensions",
            "flatBedrockDimensionsAreBlacklist", "flatBedrockFiller", "flatBedrockFillers", "flatBedrockRoof", "flatBedrockRetrogen", "retrogen", "adoptExistingChunks",
            "furnaceWhitelist", "generatorOptions", "generatorTypeMap", "generatorTypes", "generatorTypesAreBlacklist",
            "generatorWhitelist", HURRY_WRITES_ABOVE, "logBlockReplacements", "logBlockedBiomes", "logBlockedGenerators", "logBlockedOres",
            "logBlockedRecipes", "monsterCap", "neverSlowed", "oreTypes", "oreTypesAreBlacklist", "prospectItems", "prospectItemsAreBlacklist", "prospectWear", "prospectSlow", "prospectDrops", "blockOreDimensions", "blockOreDimensionsAreBlacklist", "oreWhitelist",
            PREGEN_ALL_DIMENSIONS, PREGEN_DIMENSIONS, PREGEN_DIMENSIONS_WHEN_ENTERED, PREGEN_KEEP_LOADED, PREGEN_MILLIS_PER_ROUND, PREGEN_ON_NEW_WORLD, PREGEN_PAUSE_ABOVE,
            PREGEN_FINISHED_SAYS, PREGEN_RELIGHT_SAYS, PREGEN_RESUME, PREGEN_RUNNING_SAYS, PREGEN_SPECTATING_SAYS, PREGEN_LOGO, PREGEN_BACKUP, PREGEN_BACKUP_SAYS, RESET_SAYS, RESET_SENDS_TO, RESET_RUNS, PREGEN_RUNS, RESET_CLEARS_ENTITIES, RESET_CLEARS_SCORES, RESET_CLEARS_INVENTORY, RESET_CLEARS_EXPERIENCE, RESET_CLEARS_GATES, RESET_CLEARS_CARDS, RESET_CLEARS_DATA, RESET_CLEARS_CLAIMS, RESET_CLEARS_OWNERSHIP, RESET_CLEARS_ENDER_CHEST, PREGEN_STOPPED_SAYS, PREGEN_TO_BORDER, WELCOME_SAYS, "saysCard", "saysIcon", "saysColor", "saysImage", "saysBackground", "saysFont", "toasts",
            "recipeMatch", "recipeWhitelist", "slowDistance", "slowDistantEntities", "slowRate", "slowRecheck",
            "slowedKinds", "spawnChunkRadii", "spawnChunkRadius", "structureBiomes", "structureBiomesAreBlacklist",
            "structureMinDistanceFromSpawn", "structureSeparation", "structureSpacing", "structureSpawners", "structureAdaptation", "terrainAdaptation",
            "gotoLevel", "gotoNextLevel", "gotoBackLevel", "gotoPlaceLevels", "locateLevel", "gameLevels", "commandLevels",
            "structureSpawns", "surfaceDayMonsterRate", "monsterSpawnLight", "skyAnimals", "threatItems", "threatLevels", "threatMost", "threatSpawnRate", "threatNotice", "threatSays", "deepStone", "skyStone", "skyShape", "skyIslands", "skyThickness", "skyHeights", "noiseCaves", "deepRavines", "oreVeins",
            "caveRegionCells", "caveRegionCellsY", "caveRegionPlainWeight",
            "verticalCubeLoadDistance", "cubesSentPerTick", "cubeGenMillisPerRound", "cubeGCInterval",
            "surfaceNightMonsterRate", "terrainWorldTypes", "terrainWorldTypesAreBlacklist", "undergroundDayMonsterRate",
            "undergroundNightMonsterRate", "villageBlocks", "villageDecor", "villageDecorSpacing", "villagePieces", "villagePiecesAreBlacklist",
            "villagePathBlock", "villagePathSupportBlock", "villagePathBridgeBlock", "villagePathExtraWidth",
            "villagePathCenterBlock", "villagePathCenterDash", "villagePathLineBlock", "villagePathSidewalkBlock",
            "villagePathSidewalkWidth", "villagePathAlleyBlock", "villagePathAlleyChance",
            "villagePathMinimumWidth", "villagePathIntersects", "villagePathFlatRun",
            "villagePathBridgeSidewalkBlock", "villagePathBridgeBarrierBlock", "villagePathBridgeDrop", "villagePathBridgeBarrierHeight", "villagePathVergeBlock", "villagePathVergeWaterBlock", "villagePathTunnelBlock", "villagePathTunnelDepth", "villagePathTunnelLightBlock", "villagePathTunnelLightRun", "villageSewerBlock", "villageSewerDepth", "villageSewerHeight", "villageSewerWidth", "villageSewerWaterBlock", "villageSewerWalkBlock", "villageSewerLightBlock", "villageSewerLightRun", "villageSewerLadderBlock", "villageSewerCoverBlock", "villageSewerMossBlock", "villageSewerMossChance", "villageSewerVineBlock", "villageSewerVineChance", "villageSewerWellEntrance", "villagePathPiers", "villagePathBridgeFrameBlock", "villagePathBridgeFrameTopBlock", "villagePathBridgeFrameHeight", "villagePathBridgeFrameRun", "villagePathBridgeFrameLeast", "villagePathDeadEnds", "villagePathLampBlock", "villagePathLampHeight", "villagePathLampTopBlock", "villagePathLampSideBlock", "villagePathLampStructure", "villageWellStructure", "villagePathPierCargo", "villagePathPierLoot", "villageRailLines", "villageRailSpacing", "villageRailDirection", "villageRailWidth", "villageRailBlock", "villageRailTrackSeat", "villageRailBedBlock", "villageRailTieBlock", "villageRailTieRun", "villageRailPowerRun", "villageRailTracks", "villageRailTrackGap", "villageRailShoulderBlock", "villageRailShoulderWidth", "villageRailPowerBlock", "villageRailPowerBase", "villageRailTunnelLightBlock", "villageRailTunnelLightRun", "villageRailSupportBlock", "villageRailDeckBlock", "villageRailBarrierBlock", "villageRailBridgeFrameBlock", "villageRailBridgeFrameTopBlock", "villageRailBridgeFrameHeight", "villageRailBridgeFrameRun", "villageRailBridgeFrameLeast", "villageRailTunnelBlock", "villageRailTunnelDepth", "villageRailClimb", "villageRailTail", "villageRailLinks", "villageRailLinkLeast", "villageRailLinkMost", "villageRailLinkBridgeMost", "villageRailLinkTunnelMost", "villageRailLinkStation", "villageRailLinkStationLength", "villageRailLinkPlatformWidth", "villageRailLinkPlatformBlock", "villageSubwayLines", "villageSubwayDepth", "villageSubwaySpacing", "villageSubwayDirection", "villageSubwayWidth", "villageSubwayBlock", "villageSubwayTrackSeat", "villageSubwayBedBlock", "villageSubwayTieBlock", "villageSubwayTieRun", "villageSubwayTracks", "villageSubwayTrackGap", "villageSubwayShoulderBlock", "villageSubwayShoulderWidth", "villageSubwayPowerBlock", "villageSubwayPowerBase", "villageSubwayPowerRun", "villageSubwayTunnelBlock", "villageSubwayTunnelLightBlock", "villageSubwayTunnelLightRun", "villageSubwayClimb", "villageSubwayTail", "villageSubwayStationLength", "villageSubwayStationRun", "villageSubwayPlatformWidth", "villageSubwayPlatformBlock", "villageSubwayStation", "villageSubwayStationFoot", "villageSubwayStationRepeat", "villageSubwayRailingBlock", "villageSubwayBenchBlock", "villageSubwayBenchEndBlock", "villageSubwayBenchLength", "villageSubwaySurfaces", "villagePlotsLeast",
            "villagePlotsMost", "villagePlotsBackRow", "villageTieStreets", "villageCitySpacing", "villageBlockSizes", LAYOUT, "biomes", "voidPlatformBlock",
            "blocks", "who", "onJoinTeam", "onDissolve", "removeAs", "dissolvePerTick", "checkTicks", "teamSource", "onFtbTeamDeleted", "ftbPolicy",
            "methods", "claimWho", "commandRadius", "commandLevel", "opLevel", "item", "itemConsume", "block", "blockRadius", "blockOverlap", "claimCheckTicks",
            "limitMode", "limit", "limitPerMember", "limitScore", "mustTouch", "minDistance", "spawnRadius", "dimensions", "dimensionsAreBlacklist", "orphanAccess", "fakePlayers", "ftbAllies", "ftbClaimsOnRdpl", "dissolveOnFtbLand", "fakePlayerBlocks", "forcedColumnCubeRange",
            "denyMessage", "protectBreak", "protectPlace", "protectUse", "protectExplosions", "protectMobGriefing", "protectFluids", "protectPistons", "protectFire", "protectPvp",
            "protectStorageMobs", "mobGriefingAt", "mobGriefingOwners", "protectGrowth", "protectMobSpawning", "gateSpawners",
            "useBlocks", "useExceptions", "message", "messageWilderness", "claimOnDissolve", "restore", "regenerate", "restorePerTick", "movePlayers", "entities",
            "voidPlatformHeight", "voidPlatformSize", "voidWorld", "voidWorldDimensions",
            "voidWorldDimensionsAreBlacklist", "waterCreatureCap", "weatherCeiling", "cloudHeight", "structureAt", "structureMost", "rubicWorld", "rubicWorldDimensions", "rubicWorldDimensionsAreBlacklist", "terrainOffset", "worldBorder", "worldBelow", "worldAbove", "worldSeamEntities", "worldSeamBedrock", "worldDifficulty", "worldFallDamage", "worldGameMode", "worldLanCommands", "worldForceGameMode", "worldPvp", "worldFlight", "worldSpawnProtection", "worldNether", "worldCommandBlocks", "worldIdleTimeout", "worldMotd", "worldMaxSize", "worldStructures", "worldSpawnMonsters", "worldSpawnAnimals", "worldSpawnNpcs", "worldViewDistance", "worldBuildHeight", "worldGravity", "worldJumpStrength", "worldTerminalVelocity", "worldMaxHeight", "worldMinHeight", "worldName", "worldSeed", "worldSpawn", "worldTime", "worldType", "worldTypeExceptions"));

    private ContentControl() {}

    public static void check(@Nullable WorldTemplateDef template) {
        if (template == null || template.settings == null) { return; }
        warnUnknown("World template " + template.getKey(), template.settings);
        if (template.settings.has("toasts")) { VanillaClients.clientDrawn("World template " + template.getKey(), "toasts"); }
        JsonElement sections = template.settings.get(BIOMES);
        if (sections == null || !sections.isJsonObject()) { return; }
        for (Map.Entry<String, JsonElement> section : sections.getAsJsonObject().entrySet()) {
            if (section.getValue().isJsonObject()) { warnUnknown("World template " + template.getKey() + " biome " + section.getKey(), section.getValue().getAsJsonObject()); }
        }
    }

    public static void warnUnknown(String owner, JsonObject settings) {
        for (Map.Entry<String, JsonElement> entry : settings.entrySet()) {
            if (!KNOWN.contains(entry.getKey())) { unknownSetting(owner, entry.getKey(), "", ". Check the spelling against the list of settings in HOWTO.md"); }
        }
    }

    public static void unknownSetting(String owner, String key, String on, String hint) {
        ContentLog.LOGGER.error("{} sets '{}'{}, which is not a setting anything reads, so it does nothing{}", owner, key, on, hint);
    }

    @Nullable public static JsonObject roadKeys() { return ROAD_KEYS.get(); }

    @Nullable public static JsonObject roadKeys(@Nullable JsonObject keys) {
        JsonObject was = ROAD_KEYS.get();
        ROAD_KEYS.set(keys);
        return was;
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
        if (template == null || template.settings == null || template.settings.size() == 0) { return; }
        Summary.info("control." + group, "control." + group + " is " + mode(group) + ", so the settings of world template " + template.getKey() + " are not read for " + group);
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
        return MathHelper.clamp(number(group, key, configured), least, most);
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

    private static final Map<String, JsonElement> BIOME_KEYS = new ConcurrentHashMap<>();
    private static final Set<String> BIOME_WARNED = new LinkedHashSet<>();
    @Nullable private static JsonObject biomeSettings;
    @Nullable private static WorldTemplateDef biomesFrom;

    @Nullable private static synchronized JsonObject biomeSections() {
        WorldTemplateDef template = ContentWorldTemplates.active();
        if (template != biomesFrom) {
            biomesFrom = template;
            BIOME_KEYS.clear();
            JsonObject settings = template == null ? null : template.settings;
            JsonElement held = settings == null || !settings.has(BIOMES) ? null : settings.get(BIOMES);
            if (held != null && !held.isJsonObject()) {
                ContentLog.LOGGER.errorOnce(BIOME_WARNED, BIOMES, "The world template's '{}' setting is not a set of biome names holding settings of their own, so no biome takes settings of its own", BIOMES);
                held = null;
            }
            biomeSettings = held == null ? null : held.getAsJsonObject();
            if (biomeSettings != null) {
                List<String> named = new ArrayList<>();
                for (Map.Entry<String, JsonElement> entry : biomeSettings.entrySet()) { named.add(entry.getKey()); }
                ContentLog.LOGGER.info("Village settings of their own for {} biome(s): {}", named.size(), named);
            }
        }
        return biomeSettings;
    }

    public static boolean hasBiomeSettings() { return biomeSections() != null; }

    public static Object biomeSettingsMark() { return biomeSections(); }

    public static boolean hasBiomeSection(String named) {
        JsonObject sections = biomeSections();
        return sections != null && sections.has(named) && sections.get(named).isJsonObject();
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

    @Nullable private static JsonElement biomeSetting(String group, String key, @Nullable String section) {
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

    public static String text(String group, String key, String fallback, @Nullable String section) {
        JsonElement value = roadSetting(group, key);
        if (value == null) { value = biomeSetting(group, key, section); }
        if (value == null) { return text(group, key, fallback); }
        return typed(value, key, "a text value", fallback, JsonElement::isJsonPrimitive, JsonElement::getAsString);
    }

    public static String text(String group, String key, String fallback) {
        return typed(setting(group, key), key, "a text value", fallback, JsonElement::isJsonPrimitive, JsonElement::getAsString);
    }

    public static RunSpec runSpec(String file, String key, String fallback) {
        JsonElement value = setting(file, key);
        if (value == null) { return RunSpec.of(fallback, null); }
        if (!Json.isString(value) && !value.isJsonObject()) { return rejected(key, "a function name or an object", RunSpec.of(fallback, null)); }
        JsonObject held = new JsonObject();
        held.add(key, value);
        WorldTemplateDef template = ContentWorldTemplates.active();
        return RunSpec.read(held, key, template == null ? ResourceDataPackLoader.MOD_ID + ":" + file : template.getKey());
    }

    public static String[] list(String group, String key, String[] fallback) {
        JsonElement value = setting(group, key);
        if (value == null) { return fallback; }
        if (!value.isJsonArray()) { return rejected(key, "a list of text values", fallback); }
        return textArray(value.getAsJsonArray(), key, "a list of text values", fallback, false);
    }

    public static String[] biomeList(String group, String key, String[] fallback) {
        JsonElement value = setting(group, key);
        if (value == null) { return fallback; }
        if (!value.isJsonArray()) { return rejected(key, "a list of biome names and regex, and or or objects", fallback); }
        return textArray(value.getAsJsonArray(), key, "a list of biome names and regex, and or or objects", fallback, true);
    }

    public static String sourceName() {
        WorldTemplateDef template = ContentWorldTemplates.active();
        return template == null || template.settings == null ? "The config" : "World template " + template.getKey();
    }

    private static String[] textArray(JsonArray array, String key, String expected, String[] fallback, boolean objects) {
        List<String> found = new ArrayList<>();
        for (JsonElement entry : array) {
            if (objects && entry.isJsonObject()) { found.add(entry.toString()); }
            else if (entry.isJsonPrimitive()) { found.add(entry.getAsString()); }
            else { return rejected(key, expected, fallback); }
        }
        return found.toArray(new String[0]);
    }

    public static boolean notArray(String group, String key) { return !(setting(group, key) instanceof JsonArray); }

    public static String[] lines(String group, String key, String[] fallback) {
        JsonElement value = setting(group, key);
        if (value == null) { return fallback; }
        if (value.isJsonPrimitive()) { return new String[] {value.getAsString()}; }
        if (!value.isJsonArray()) { return rejected(key, "a text value or a list of them", fallback); }
        return textArray(value.getAsJsonArray(), key, "a text value or a list of them", fallback, false);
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

    public static int[] dimensions(String group, String key, int[] fallback) {
        JsonElement value = setting(group, key);
        if (value == null) { return fallback; }
        if (!value.isJsonArray()) { return rejected(key, "a list of dimension ids or names", fallback); }
        return JsonDimensions.ids(value.getAsJsonArray(), key).stream().mapToInt(Integer::intValue).toArray();
    }

    public static Set<Integer> numberSet(String group, String key, int[] fallback) {
        Set<Integer> found = new HashSet<>();
        for (int number : numbers(group, key, fallback)) { found.add(number); }
        return found;
    }

    private static <T> T rejected(String key, String wanted, T fallback) {
        ContentLog.LOGGER.errorOnce(WARNED, key, "The active world template sets '{}' to something that is not {}, using the global value instead", key, wanted);
        return fallback;
    }

    private static WorldTemplateDef settingsFrom;
    private static final Map<String, JsonElement> SETTINGS = new HashMap<>();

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
        if (template == null || template.settings == null) { return null; }
        if (template != settingsFrom) {
            SETTINGS.clear();
            settingsFrom = template;
        }
        JsonElement held = SETTINGS.get(key);
        if (held == null) {
            JsonObject settings = template.settings;
            held = settings.has(key) ? settings.get(key) : JsonNull.INSTANCE;
            SETTINGS.put(key, held);
        }
        return held.isJsonNull() ? null : held;
    }

    private static String mode(String group) {
        String held = raw(group);
        String[] known = MODES.get(group);
        if (known != null && Objects.equals(known[0], held)) { return known[1]; }
        String value = Settings.lower(held);
        if (!DEFAULT.equals(value) && !GLOBAL.equals(value) && !OFF.equals(value)) {
            ContentLog.LOGGER.error("control.{} is '{}', which is not default, global or off, using default", group, value);
            value = DEFAULT;
        }
        MODES.put(group, new String[] {held, value});
        return value;
    }

    private static final Map<String, String[]> MODES = new ConcurrentHashMap<>();

    private static final Map<String, Supplier<String>> GROUPS = new HashMap<>();

    static {
        GROUPS.put(ORES, () -> Config.control.ores);
        GROUPS.put(BIOMES, () -> Config.control.biomes);
        GROUPS.put(GENERATORS, () -> Config.control.generators);
        GROUPS.put(STRUCTURES, () -> Config.control.structures);
        GROUPS.put(SPAWNING, () -> Config.control.spawning);
        GROUPS.put(BEDROCK, () -> Config.control.bedrock);
        GROUPS.put(VOID, () -> Config.control.voidWorld);
        GROUPS.put(RECIPES, () -> Config.control.recipes);
        GROUPS.put(TERRAIN, () -> Config.control.terrain);
        GROUPS.put(REPLACEMENTS, () -> Config.control.replacements);
        GROUPS.put(VILLAGES, () -> Config.control.villages);
        GROUPS.put(ENTITIES, () -> Config.control.entities);
        GROUPS.put(CHUNKS, () -> Config.control.chunks);
        GROUPS.put(BLAST_PLASTER, () -> Config.control.blastPlaster);
        GROUPS.put(OWNERSHIP, () -> Config.control.ownership);
        GROUPS.put(CLAIMS, () -> Config.control.claims);
        GROUPS.put(COMMANDS, () -> Config.control.commands);
        GROUPS.put(SERVER, () -> Config.control.server);
    }

    private static String raw(String group) { return GROUPS.getOrDefault(group, () -> DEFAULT).get(); }
}
