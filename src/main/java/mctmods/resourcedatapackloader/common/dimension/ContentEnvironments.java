package mctmods.resourcedatapackloader.common.dimension;

import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.util.PlayerValueSync;
import mctmods.resourcedatapackloader.common.environment.ContentSeasonSnow;
import mctmods.resourcedatapackloader.common.environment.ContentSeasons;
import mctmods.resourcedatapackloader.common.environment.ContentSkyEvents;
import mctmods.resourcedatapackloader.common.environment.ContentWeather;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.GrowSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.MobSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.RuleSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SeasonDef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyLookDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SnowRuleDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.RaidSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.TradeSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentDimensionParser;
import mctmods.resourcedatapackloader.common.rules.ContentGameRules;
import mctmods.resourcedatapackloader.common.rules.ContentGrowSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentLootSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentMobSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentRaidSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentRuleSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentSpawnSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentTradeSwitch;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeNames;
import mctmods.resourcedatapackloader.common.worldgen.structure.map.ContentStructureMaps;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.network.EnvironmentsMessage;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.fml.util.thread.EffectiveSide;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public final class ContentEnvironments {
    public static final String DEFAULT = "default";
    private static final String ENVIRONMENTS = "environments";
    public static final List<String> FIXED = List.of("hasSkyLight", "surfaceWorld", "respawn", "respawnDimension", "spawning", "nether", "beds", "waterVaporizes", "groundLevel", "movementFactor", "fixedTime", "ambientLight");
    private static final String BIOMES = "biomes";
    private static final String STRUCTURES = "structures";
    private static final String SPAWNING = "spawning";
    private static final String GROWTH = "growth";
    private static final String MOBS = "mobs";
    private static final String LOOT = "loot";
    private static final String TRADES = "trades";
    private static final String RULES = "rules";
    private static final String RAIDS = "raids";
    static final List<String> OWN_BLOCKS = List.of(BIOMES, STRUCTURES, SPAWNING, GROWTH, MOBS, LOOT, TRADES, RULES, RAIDS, EnvironmentLayers.LAYERED_KEY, EnvironmentLayers.FADE_KEY);
    private static final Map<ResourceLocation, Map<String, DimensionDef>> SETS = new HashMap<>();
    private static final Map<DimensionDef, List<String>> PLACES = new IdentityHashMap<>();
    private static final Map<DimensionDef, List<String>> STRUCTS = new IdentityHashMap<>();
    private static final int HERE_TICKS = 10;
    private static final Set<String> STRUCT_NAMES = ConcurrentHashMap.newKeySet();
    private static final PlayerValueSync<List<String>> HERE = new PlayerValueSync<>(ContentEnvironments::structureHere, () -> CardWhen.anyClientWhen(CardWhen::needsStructureEnvironments), RDPLNetwork::sendStructureHere);
    private static final Map<DimensionDef, SpawnSwitchDef> SPAWNS = new IdentityHashMap<>();
    private static final Map<DimensionDef, GrowSwitchDef> GROWS = new IdentityHashMap<>();
    private static final Map<DimensionDef, List<MobSwitchDef>> MOBLINES = new IdentityHashMap<>();
    private static final Map<DimensionDef, RaidSwitchDef> RAIDLINES = new IdentityHashMap<>();
    private static final Map<DimensionDef, Map<ResourceLocation, ResourceLocation>> LOOTS = new IdentityHashMap<>();
    private static final Map<DimensionDef, TradeSwitchDef> TRADELINES = new IdentityHashMap<>();
    private static final Map<DimensionDef, RuleSwitchDef> RULESETS = new IdentityHashMap<>();
    private static final List<Runnable> LATER = new ArrayList<>();
    private static final Map<ResourceLocation, List<String>> ACTIVE = new ConcurrentHashMap<>();
    @Nullable private static volatile Holder<Biome> viewed;

    private ContentEnvironments() {}

    public static void settle() {
        LATER.forEach(Runnable::run);
        LATER.clear();
    }

    static void parse(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "dimension");
        if (json == null) { return; }
        if (!json.has(ENVIRONMENTS)) {
            ContentSeasons.parse(key, json);
            return;
        }
        if (!json.get(ENVIRONMENTS).isJsonObject()) {
            ContentLog.LOGGER.error("Dimension {} gives environments that are not an object of named environments, ignoring them", key);
            ContentSeasons.parse(key, json);
            return;
        }
        Map<String, DimensionDef> sets = new LinkedHashMap<>();
        Map<String, JsonObject> raw = new LinkedHashMap<>();
        Map<String, JsonObject> layers = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : json.getAsJsonObject(ENVIRONMENTS).entrySet()) {
            String name = Settings.lower(entry.getKey());
            String owner = "Dimension " + key + " environment '" + entry.getKey() + "'";
            if (name.isEmpty() || DEFAULT.equals(name) || name.contains(" ")) {
                ContentLog.LOGGER.error("{} needs a name of one word other than '{}', ignoring it", owner, DEFAULT);
                continue;
            }
            if (!entry.getValue().isJsonObject()) {
                ContentLog.LOGGER.error("{} is not an object of sky, ambience, spawning, growth, mobs, loot, trades, rules and raids keys, ignoring it", owner);
                continue;
            }
            JsonObject layered = Json.object(key, contents, "dimension");
            if (layered == null) { continue; }
            layered.remove(ENVIRONMENTS);
            JsonObject environment = entry.getValue().getAsJsonObject();
            EnvironmentLayers.layer(owner, layered, environment, false);
            DimensionDef set = ContentDimensionParser.parse(key, layered);
            sets.put(name, set);
            raw.put(name, environment);
            layers.put(name, layered.deepCopy());
            boolean overlaid = environment.has(EnvironmentLayers.LAYERED_KEY) && Json.flag(owner, EnvironmentLayers.LAYERED_KEY, environment.get(EnvironmentLayers.LAYERED_KEY), false);
            if (overlaid) { EnvironmentLayers.mark(set); }
            if (environment.has(EnvironmentLayers.FADE_KEY)) {
                Float ticks = Json.within(owner, EnvironmentLayers.FADE_KEY, environment.get(EnvironmentLayers.FADE_KEY), true, 0.0F, EnvironmentLayers.MAX_FADE);
                if (ticks != null && ticks > 0.0F) { EnvironmentLayers.fade(set, ticks.intValue()); }
            }
            List<String> biomes = Json.strings(environment, BIOMES);
            if (!biomes.isEmpty()) { PLACES.put(set, biomes); }
            List<String> structures = Json.strings(environment, STRUCTURES);
            if (!structures.isEmpty()) {
                STRUCTS.put(set, structures);
                STRUCT_NAMES.add(name);
            }
            JsonElement spawning = environment.get(SPAWNING);
            SpawnSwitchDef switched = spawning == null ? null : ContentSpawnSwitch.parse(owner, spawning);
            if (switched != null) { SPAWNS.put(set, switched); }
            LATER.add(() -> {
                GrowSwitchDef grown = ContentGrowSwitch.parse(owner, environment.get(GROWTH));
                if (grown != null) { GROWS.put(set, grown); }
            });
            List<MobSwitchDef> mobs = ContentMobSwitch.parse(owner, name, environment.get(MOBS));
            if (mobs != null) { MOBLINES.put(set, mobs); }
            RaidSwitchDef raided = ContentRaidSwitch.parse(owner, environment.get(RAIDS));
            if (raided != null) { RAIDLINES.put(set, raided); }
            Map<ResourceLocation, ResourceLocation> swaps = ContentLootSwitch.parse(owner, environment.get(LOOT));
            if (swaps != null) { LOOTS.put(set, swaps); }
            TradeSwitchDef offered = ContentTradeSwitch.parse(key, owner, key + "/" + name, environment.get(TRADES));
            if (offered != null) { TRADELINES.put(set, offered); }
            RuleSwitchDef ruled = ContentRuleSwitch.parse(owner, environment.get(RULES), overlaid || !biomes.isEmpty() || !structures.isEmpty(), set.traits().precipitation());
            if (ruled != null) { RULESETS.put(set, ruled); }
        }
        for (Map.Entry<String, DimensionDef> over : sets.entrySet()) {
            if (!EnvironmentLayers.layered(over.getValue())) { continue; }
            for (Map.Entry<String, DimensionDef> under : sets.entrySet()) {
                if (!EnvironmentLayers.layered(under.getValue()) && !PLACES.containsKey(under.getValue()) && !STRUCTS.containsKey(under.getValue())) { combine(key, over.getValue(), over.getKey(), under.getKey(), raw, layers); }
            }
        }
        if (!sets.isEmpty()) { SETS.put(key, Collections.unmodifiableMap(sets)); }
        ContentSeasons.parse(key, json);
    }

    private static void combine(ResourceLocation key, DimensionDef set, String name, String whole, Map<String, JsonObject> environments, Map<String, JsonObject> layers) {
        String owner = "Dimension " + key + " environment '" + name + "' over '" + whole + "'";
        JsonObject merged = layers.get(whole).deepCopy();
        EnvironmentLayers.layer(owner, merged, environments.get(name), true);
        DimensionDef combo = ContentDimensionParser.parse(key, merged);
        EnvironmentLayers.join(set, whole, combo);
        JsonElement spawning = EnvironmentLayers.merged(environments.get(whole), environments.get(name), SPAWNING);
        SpawnSwitchDef spawns = spawning == null ? null : ContentSpawnSwitch.parse(owner, spawning);
        if (spawns != null) { SPAWNS.put(combo, spawns); }
        JsonElement growing = EnvironmentLayers.merged(environments.get(whole), environments.get(name), GROWTH);
        if (growing == null) { return; }
        LATER.add(() -> {
            GrowSwitchDef grown = ContentGrowSwitch.parse(owner, growing);
            if (grown != null) { GROWS.put(combo, grown); }
        });
    }

    @Nullable static DimensionDef resolve(ResourceLocation dimension, @Nullable DimensionDef base) { return resolve(dimension, base, viewed != null && EffectiveSide.get().isClient() ? viewed : null); }

    @Nullable static DimensionDef resolve(ResourceLocation dimension, @Nullable DimensionDef base, @Nullable Holder<Biome> biome) { return resolve(dimension, base, biome, null); }

    @Nullable private static DimensionDef resolve(ResourceLocation dimension, @Nullable DimensionDef base, @Nullable Holder<Biome> biome, @Nullable SeasonDef barred) {
        List<String> active = base == null ? null : ACTIVE.get(dimension);
        Map<String, DimensionDef> sets = active == null ? null : SETS.get(dimension);
        if (sets == null) { return base; }
        for (int index = active.size() - 1; index > 0; index--) {
            DimensionDef set = sets.get(active.get(index));
            if (set == null || barred != null && barred.has(active.get(index)) || STRUCTS.containsKey(set)) { continue; }
            if (EnvironmentLayers.layered(set)) {
                if (!PLACES.containsKey(set) || biome != null && BiomeNames.matches(PLACES.get(set), biome)) { return EnvironmentLayers.over(set, active.getFirst(), barred != null && barred.has(active.getFirst())); }
            }
            else if (biome != null && PLACES.containsKey(set) && BiomeNames.matches(PLACES.get(set), biome)) { return set; }
        }
        if (barred != null && barred.has(active.getFirst())) { return base; }
        DimensionDef set = sets.get(active.getFirst());
        return set == null ? base : set;
    }

    @Nullable public static DimensionDef plainLook(ResourceLocation dimension, Holder<Biome> biome) {
        SeasonDef barred = ContentSeasons.barring(dimension, biome);
        DimensionDef def = ContentDimensions.def(dimension, biome);
        return barred == null || def == null ? def : resolve(dimension, ContentDimensions.base(dimension), biome, barred);
    }

    public static void place(ResourceLocation dimension, Collection<String> names, List<String> biomes) {
        Map<String, DimensionDef> sets = SETS.get(dimension);
        if (sets == null) { return; }
        for (String name : names) {
            DimensionDef set = sets.get(name);
            if (set != null) { PLACES.put(set, biomes); }
        }
    }

    private static <T> T chosen(Level level, BlockPos pos, Map<DimensionDef, T> blocks, T none) { return chosen(level, pos, blocks, none, false); }

    private static <T> T chosen(Level level, BlockPos pos, Map<DimensionDef, T> blocks, T none, boolean barrable) { return chosen(level.dimension().location(), level, pos, blocks, none, barrable, false); }

    private static <T> T ruled(Level level, BlockPos pos, Map<DimensionDef, T> blocks, T none) { return chosen(level.dimension().location(), level, pos, blocks, none, true, true); }

    private static <T> T chosen(ResourceLocation dimension, LevelReader reader, BlockPos pos, Map<DimensionDef, T> blocks, T none, boolean barrable, boolean rule) {
        List<String> active = ACTIVE.get(dimension);
        Map<String, DimensionDef> sets = active == null ? null : SETS.get(dimension);
        if (sets == null) { return none; }
        SeasonDef barred = barrable ? ContentSeasons.barring(dimension, reader.getBiome(pos)) : null;
        if (barred != null && rule && !barred.excludeRules()) { barred = null; }
        boolean wholeBarred = barred != null && barred.has(active.getFirst());
        for (int index = active.size() - 1; index > 0; index--) {
            DimensionDef set = sets.get(active.get(index));
            if (set == null || barred != null && barred.has(active.get(index)) || !placed(reader, pos, set)) { continue; }
            if (!EnvironmentLayers.layered(set)) { return blocks.getOrDefault(set, none); }
            T found = blocks.get(EnvironmentLayers.over(set, active.getFirst(), wholeBarred));
            if (found == null) { found = blocks.get(set); }
            if (found != null) { return found; }
        }
        return wholeBarred ? none : pick(blocks, whole(dimension), none);
    }

    private static boolean placed(LevelReader reader, BlockPos pos, DimensionDef set) {
        List<String> biomes = PLACES.get(set);
        List<String> structures = STRUCTS.get(set);
        if (biomes == null && structures == null) { return EnvironmentLayers.layered(set); }
        if (biomes != null && !BiomeNames.matches(biomes, reader.getBiome(pos))) { return false; }
        return structures == null || reader instanceof ServerLevel level && EnvironmentStructures.inside(level, pos, set, structures);
    }

    private static <T> T pick(Map<DimensionDef, T> map, @Nullable DimensionDef set, T none) {
        T held = set == null ? null : map.get(set);
        return held == null ? none : held;
    }

    @Nullable private static DimensionDef whole(ResourceLocation dimension) {
        List<String> active = ACTIVE.get(dimension);
        Map<String, DimensionDef> sets = active == null ? null : SETS.get(dimension);
        return sets == null ? null : sets.get(active.getFirst());
    }

    public static RuleSwitchDef wide(ResourceLocation dimension) { return pick(RULESETS, whole(dimension), RuleSwitchDef.NONE); }

    public static Map<ResourceLocation, Set<String>> gameRuled() {
        Map<ResourceLocation, Set<String>> found = new LinkedHashMap<>();
        for (Map.Entry<ResourceLocation, Map<String, DimensionDef>> sets : SETS.entrySet()) {
            for (DimensionDef set : sets.getValue().values()) {
                RuleSwitchDef rules = RULESETS.get(set);
                if (rules != null && !rules.gameRules().isEmpty()) { found.computeIfAbsent(sets.getKey(), id -> new LinkedHashSet<>()).addAll(rules.gameRules().keySet()); }
            }
        }
        return found;
    }

    public static RuleSwitchDef rules(ServerLevel level, BlockPos pos) { return ruled(level, pos, RULESETS, RuleSwitchDef.NONE); }

    public static int rain(Level level, BlockPos pos) { return ruled(level, pos, RULESETS, RuleSwitchDef.NONE).rain(); }

    public static SnowRuleDef snow(LevelReader reader, BlockPos pos) { return snowIn(ContentWeather.level(reader), reader, pos); }

    private static SnowRuleDef snowIn(@Nullable Level level, LevelReader reader, BlockPos pos) {
        return level == null ? SnowRuleDef.NONE : chosen(level.dimension().location(), reader, pos, RULESETS, RuleSwitchDef.NONE, true, true).snow();
    }

    public static SpawnSwitchDef spawning(ServerLevel level, BlockPos pos) { return ruled(level, pos, SPAWNS, SpawnSwitchDef.NONE); }

    public static GrowSwitchDef growth(Level level, BlockPos pos) { return chosen(level, pos, GROWS, GrowSwitchDef.NONE, true); }

    public static GrowSwitchDef growthOf(ResourceLocation dimension, String environment) {
        return pick(GROWS, SETS.getOrDefault(dimension, Map.of()).get(environment), GrowSwitchDef.NONE);
    }

    public static MobSwitchDef mobs(ServerLevel level, BlockPos pos, Entity mob) {
        for (MobSwitchDef def : chosen(level, pos, MOBLINES, List.of())) {
            if (ContentMobSwitch.covers(def, mob)) { return def; }
        }
        return MobSwitchDef.NONE;
    }

    public static RaidSwitchDef raids(ServerLevel level, BlockPos pos) { return ruled(level, pos, RAIDLINES, RaidSwitchDef.NONE); }

    public static Map<ResourceLocation, ResourceLocation> loot(ServerLevel level, BlockPos pos) { return chosen(level, pos, LOOTS, Map.of()); }

    public static TradeSwitchDef trades(ServerLevel level, BlockPos pos) { return chosen(level, pos, TRADELINES, TradeSwitchDef.NONE); }

    static Collection<MobSwitchDef> mobDefs() {
        List<MobSwitchDef> all = new ArrayList<>();
        for (List<MobSwitchDef> lines : MOBLINES.values()) { all.addAll(lines); }
        return all;
    }

    public static List<SpawnSwitchDef> spawnings(ResourceLocation dimension) { return activeOf(dimension, SPAWNS, SpawnSwitchDef.NONE); }

    public static List<RuleSwitchDef> rulings(ResourceLocation dimension) { return activeOf(dimension, RULESETS, RuleSwitchDef.NONE); }

    private static <T> List<T> activeOf(ResourceLocation dimension, Map<DimensionDef, T> blocks, T none) {
        List<String> active = ACTIVE.get(dimension);
        Map<String, DimensionDef> sets = active == null ? null : SETS.get(dimension);
        if (sets == null) { return List.of(); }
        List<T> regions = new ArrayList<>();
        for (String name : active) { regions.add(pick(blocks, sets.get(name), none)); }
        return regions;
    }

    public static Collection<SpawnSwitchDef> spawnDefs() { return SPAWNS.values(); }

    public static Set<ResourceLocation> dimensions() { return Collections.unmodifiableSet(SETS.keySet()); }

    public static Set<String> names(ResourceLocation dimension) { return SETS.getOrDefault(dimension, Map.of()).keySet(); }

    public static boolean local(ResourceLocation dimension, String name) {
        DimensionDef set = SETS.getOrDefault(dimension, Map.of()).get(name);
        return set != null && (PLACES.containsKey(set) || STRUCTS.containsKey(set) || EnvironmentLayers.layered(set));
    }

    public static int fade(DimensionDef now, @Nullable DimensionDef was) { return EnvironmentLayers.fade(now, was); }

    public static boolean hasEffects(ResourceLocation dimension, DimensionDef base) { return anyOf(dimension, base, DimensionDef::hasEffects); }

    public static boolean givesSky(ResourceLocation dimension, DimensionDef base) { return anyOf(dimension, base, DimensionDef::givesSky); }

    private static boolean anyOf(ResourceLocation dimension, DimensionDef base, Predicate<DimensionDef> test) {
        if (test.test(base)) { return true; }
        for (DimensionDef set : SETS.getOrDefault(dimension, Map.of()).values()) { if (test.test(set)) { return true; } }
        return false;
    }

    public static boolean anySet(Predicate<DimensionDef> test) {
        for (Map<String, DimensionDef> sets : SETS.values()) {
            for (DimensionDef set : sets.values()) {
                if (test.test(set)) { return true; }
            }
        }
        return false;
    }

    public static List<String> active(ResourceLocation dimension) { return ACTIVE.getOrDefault(dimension, List.of(DEFAULT)); }

    public static List<String> activeAt(Level level, BlockPos pos) {
        ResourceLocation dimension = level.dimension().location();
        List<String> active = ACTIVE.get(dimension);
        if (active == null || active.size() < 2) { return active(dimension); }
        Map<String, DimensionDef> sets = SETS.get(dimension);
        if (sets == null) { return active; }
        List<String> here = new ArrayList<>(active.size());
        here.add(active.getFirst());
        for (int index = 1; index < active.size(); index++) {
            DimensionDef set = sets.get(active.get(index));
            if (set != null && placed(level, pos, set)) { here.add(active.get(index)); }
        }
        return here;
    }

    public static void set(MinecraftServer server, ResourceLocation dimension, String name, boolean on) {
        List<String> before = active(dimension);
        change(server, dimension, name, on);
        announce(server, dimension, before);
    }

    public static void announce(MinecraftServer server, ResourceLocation dimension, List<String> before) {
        List<String> entered = new ArrayList<>(active(dimension));
        entered.removeAll(before);
        List<String> left = new ArrayList<>(before);
        left.removeAll(active(dimension));
        if (entered.isEmpty() && left.isEmpty()) { return; }
        CardEvents.environmentChanged(server, dimension, entered, left);
        ServerLevel level = server.getLevel(ResourceKey.create(Registries.DIMENSION, dimension));
        if (level != null) { ScriptEventHandlers.environmentChanged(level, entered, left); }
    }

    public static void change(MinecraftServer server, ResourceLocation dimension, String name, boolean on) {
        List<String> now = new ArrayList<>(active(dimension));
        if (local(dimension, name)) {
            now.remove(name);
            if (on) { now.add(name); }
        }
        else if (on) { now.set(0, name); }
        else if (DEFAULT.equals(name) || now.getFirst().equals(name)) { now.set(0, DEFAULT); }
        ServerLevel level = server.getLevel(ResourceKey.create(Registries.DIMENSION, dimension));
        if (level != null) { ContentTradeSwitch.closeTrades(level); }
        put(dimension, now);
        ContentGameRules.environmentChanged(server, dimension);
        EnvironmentStorage.of(server).keep(ACTIVE);
        if (level != null) {
            ContentMobSwitch.settleAll(level);
            ContentRuleSwitch.settle(level);
        }
        EnvironmentsMessage message = new EnvironmentsMessage(Map.of(dimension, active(dimension)), false);
        for (ServerPlayer player : server.getPlayerList().getPlayers()) { RDPLNetwork.sendEnvironments(player, message); }
    }

    private static void put(ResourceLocation dimension, List<String> names) {
        if (names.isEmpty() || names.size() == 1 && DEFAULT.equals(names.getFirst())) { ACTIVE.remove(dimension); }
        else { ACTIVE.put(dimension, List.copyOf(names)); }
    }

    public static void onServerStarted(ServerStartedEvent event) {
        ACTIVE.clear();
        EnvironmentStructures.forget();
        ContentSeasons.forget();
        ContentRaidSwitch.check(RAIDLINES.values());
        ContentSeasonSnow.check(RULESETS.values());
        EnvironmentStorage storage = EnvironmentStorage.of(event.getServer());
        for (Map.Entry<ResourceLocation, List<String>> entry : storage.kept().entrySet()) {
            List<String> kept = new ArrayList<>();
            for (String name : entry.getValue()) {
                if (DEFAULT.equals(name) || names(entry.getKey()).contains(name)) { kept.add(name); }
                else {
                    ContentLog.LOGGER.error("Dimension {} was saved with the environment '{}', which no dimension file names any more, so it is dropped", entry.getKey(), name);
                    if (kept.isEmpty()) { kept.add(DEFAULT); }
                }
            }
            put(entry.getKey(), kept);
        }
        storage.keep(ACTIVE);
        ContentGameRules.serverStarted(event.getServer());
        ContentMobSwitch.start(event.getServer(), mobDefs());
        ContentLootSwitch.start(event.getServer(), LOOTS.values());
        ContentLootSwitch.startMaps(event.getServer(), ContentStructureMaps.defs());
        ContentTradeSwitch.start(TRADELINES.values());
        for (ServerLevel level : event.getServer().getAllLevels()) { ContentRuleSwitch.settle(level); }
    }

    public static void stopped() {
        clear();
        EnvironmentStructures.forget();
        ContentSeasons.forget();
        ContentSkyEvents.forget();
    }

    public static void clear() {
        ACTIVE.clear();
        viewed = null;
        ContentSpawnSwitch.forget();
        ContentGrowSwitch.forget();
        ContentMobSwitch.forget();
    }

    public static void view(Holder<Biome> biome) { viewed = biome; }

    public static boolean anyLook(Predicate<SkyLookDef> test) {
        for (DimensionDef def : ContentDimensions.available()) {
            if (def.look() != null && test.test(def.look())) { return true; }
        }
        for (SkyLookDef look : looks()) {
            if (test.test(look)) { return true; }
        }
        return false;
    }

    public static List<SkyLookDef> looks() {
        List<SkyLookDef> found = new ArrayList<>();
        for (Map<String, DimensionDef> sets : SETS.values()) {
            for (DimensionDef set : sets.values()) {
                if (set.look() != null) { found.add(set.look()); }
            }
        }
        return found;
    }

    public static List<Integer> tints(ResourceLocation dimension) {
        Map<String, DimensionDef> sets = SETS.getOrDefault(dimension, Map.of());
        List<Integer> found = new ArrayList<>();
        for (String name : active(dimension)) {
            DimensionDef set = sets.get(name);
            SkyLookDef look = set == null ? null : set.look();
            if (look == null) { continue; }
            found.add(look.grassTint());
            found.add(look.foliageTint());
            found.add(look.birchTint());
            found.add(look.tintMode());
            found.add(look.snowColor());
        }
        return found;
    }

    public static void receive(Map<ResourceLocation, List<String>> active, boolean whole) {
        if (whole) { ACTIVE.clear(); }
        for (Map.Entry<ResourceLocation, List<String>> entry : active.entrySet()) { put(entry.getKey(), entry.getValue()); }
    }

    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        RDPLNetwork.sendEnvironments(player, new EnvironmentsMessage(new LinkedHashMap<>(ACTIVE), true));
        ContentSeasons.sendClock(player);
    }

    public static void onServerTick(ServerTickEvent.Post event) {
        if (event.getServer().getTickCount() % HERE_TICKS == 0) { HERE.pushAll(event.getServer().getPlayerList().getPlayers()); }
    }

    public static boolean structureBound(List<String> names) {
        for (String name : names) {
            if (STRUCT_NAMES.contains(name)) { return true; }
        }
        return false;
    }

    private static List<String> structureHere(ServerPlayer player) {
        List<String> here = new ArrayList<>(activeAt(player.level(), player.blockPosition()));
        here.retainAll(STRUCT_NAMES);
        return here;
    }
}
