package mctmods.resourcedatapackloader.common.dimension;

import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.util.PlayerValueSync;
import mctmods.resourcedatapackloader.common.environment.ContentSeasons;
import mctmods.resourcedatapackloader.common.environment.ContentSkyEvents;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.GrowSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.MobSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.RuleSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SeasonDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyLookDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.RaidSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.TradeSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserWorlds;
import mctmods.resourcedatapackloader.common.rules.ContentGameRules;
import mctmods.resourcedatapackloader.common.rules.ContentGrowSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentLootSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentMobSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentRaidSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentRuleSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentSpawnSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentTradeSwitch;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeNames;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.network.EnvironmentsMessage;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.json.JsonTree;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;

public final class ContentEnvironments {
    public static final String DEFAULT = "default";
    private static final String ENVIRONMENTS = "environments";
    private static final String BIOMES = "biomes";
    private static final String STRUCTURES = "structures";
    private static final String SPAWNING = "spawning";
    private static final String GROWTH = "growth";
    private static final String MOBS = "mobs";
    private static final String LOOT = "loot";
    private static final String TRADES = "trades";
    private static final String RULES = "rules";
    private static final String RAIDS = "raids";
    static final List<String> OWN_BLOCKS = Arrays.asList(BIOMES, STRUCTURES, SPAWNING, GROWTH, MOBS, LOOT, TRADES, RULES, RAIDS, EnvironmentLayers.LAYERED_KEY, EnvironmentLayers.FADE_KEY);
    private static final Map<DimensionDef, Map<String, DimensionDef>> SETS = new IdentityHashMap<>();
    private static final Map<DimensionDef, DimensionDef> BASES = new IdentityHashMap<>();
    private static final Map<DimensionDef, List<String>> PLACES = new IdentityHashMap<>();
    private static final Map<DimensionDef, List<String>> STRUCTS = new IdentityHashMap<>();
    private static final int HERE_TICKS = 10;
    private static final Set<String> STRUCT_NAMES = ConcurrentHashMap.newKeySet();
    private static final PlayerValueSync<List<String>> HERE = new PlayerValueSync<>(ContentEnvironments::structureHere, () -> CardWhen.anyClientWhen(CardWhen::needsStructureEnvironments), RDPLNetwork::sendStructureHere);
    private static final Map<DimensionDef, SpawnSwitchDef> SPAWNS = new IdentityHashMap<>();
    private static final Map<DimensionDef, GrowSwitchDef> GROWS = new IdentityHashMap<>();
    private static final Map<DimensionDef, List<MobSwitchDef>> MOBLINES = new IdentityHashMap<>();
    private static final Map<DimensionDef, Map<ResourceLocation, ResourceLocation>> LOOTS = new IdentityHashMap<>();
    private static final Map<DimensionDef, TradeSwitchDef> TRADELINES = new IdentityHashMap<>();
    private static final Map<DimensionDef, RuleSwitchDef> RULESETS = new IdentityHashMap<>();
    private static final Map<DimensionDef, RaidSwitchDef> RAIDLINES = new IdentityHashMap<>();
    private static final List<Runnable> LATER = new ArrayList<>();
    private static final Map<Integer, List<String>> ACTIVE = new ConcurrentHashMap<>();
    @Nullable private static Biome viewed;
    @Nullable private static DimensionDef shown;

    private ContentEnvironments() {}

    static void settle() {
        LATER.forEach(Runnable::run);
        LATER.clear();
    }

    static void parse(ResourceLocation key, String contents, DimensionDef base) {
        JsonObject json = Json.object(key, contents, "dimension");
        if (json == null) { return; }
        if (!json.has(ENVIRONMENTS)) {
            ContentSeasons.parse(key, json, base);
            return;
        }
        if (!json.get(ENVIRONMENTS).isJsonObject()) {
            ContentLog.LOGGER.error("Dimension {} gives environments that are not an object of named environments, ignoring them", key);
            ContentSeasons.parse(key, json, base);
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
            DimensionDef set = ContentParserWorlds.dimension(key, layered);
            sets.put(name, set);
            BASES.put(set, base);
            raw.put(name, environment);
            layers.put(name, JsonTree.copy(layered));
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
            SpawnSwitchDef spawning = ContentSpawnSwitch.parse(owner, environment.get(SPAWNING));
            if (spawning != null) { SPAWNS.put(set, spawning); }
            LATER.add(() -> {
                GrowSwitchDef growth = ContentGrowSwitch.parse(owner, environment.get(GROWTH));
                if (growth != null) { GROWS.put(set, growth); }
                RuleSwitchDef rules = ContentRuleSwitch.parse(owner, environment.get(RULES), overlaid || !biomes.isEmpty() || !structures.isEmpty(), set.traits.precipitation);
                if (rules != null) { RULESETS.put(set, rules); }
            });
            List<MobSwitchDef> mobs = ContentMobSwitch.parse(owner, name, environment.get(MOBS));
            if (mobs != null) { MOBLINES.put(set, mobs); }
            Map<ResourceLocation, ResourceLocation> loot = ContentLootSwitch.parse(owner, environment.get(LOOT));
            if (loot != null) { LOOTS.put(set, loot); }
            TradeSwitchDef trades = ContentTradeSwitch.parse(key, owner, base.id + "/" + name, environment.get(TRADES));
            if (trades != null) { TRADELINES.put(set, trades); }
            RaidSwitchDef raided = ContentRaidSwitch.parse(owner, environment.get(RAIDS));
            if (raided != null) { RAIDLINES.put(set, raided); }
        }
        for (Map.Entry<String, DimensionDef> over : sets.entrySet()) {
            if (!EnvironmentLayers.layered(over.getValue())) { continue; }
            for (Map.Entry<String, DimensionDef> under : sets.entrySet()) {
                if (!EnvironmentLayers.layered(under.getValue()) && !PLACES.containsKey(under.getValue()) && !STRUCTS.containsKey(under.getValue())) { combine(key, base, over.getValue(), over.getKey(), under.getKey(), raw, layers); }
            }
        }
        if (!sets.isEmpty()) { SETS.put(base, Collections.unmodifiableMap(sets)); }
        ContentSeasons.parse(key, json, base);
    }

    private static void combine(ResourceLocation key, DimensionDef base, DimensionDef set, String name, String whole, Map<String, JsonObject> environments, Map<String, JsonObject> layers) {
        String owner = "Dimension " + key + " environment '" + name + "' over '" + whole + "'";
        JsonObject merged = JsonTree.copy(layers.get(whole));
        EnvironmentLayers.layer(owner, merged, environments.get(name), true);
        DimensionDef combo = ContentParserWorlds.dimension(key, merged);
        BASES.put(combo, base);
        EnvironmentLayers.join(set, whole, combo);
        JsonElement spawning = EnvironmentLayers.merged(environments.get(whole), environments.get(name), SPAWNING);
        SpawnSwitchDef spawns = spawning == null ? null : ContentSpawnSwitch.parse(owner, spawning);
        if (spawns != null) { SPAWNS.put(combo, spawns); }
        JsonElement growing = EnvironmentLayers.merged(environments.get(whole), environments.get(name), GROWTH);
        if (growing == null) { return; }
        LATER.add(() -> {
            GrowSwitchDef growth = ContentGrowSwitch.parse(owner, growing);
            if (growth != null) { GROWS.put(combo, growth); }
        });
    }

    static DimensionDef resolve(DimensionDef base) { return resolve(base, FMLCommonHandler.instance().getEffectiveSide().isClient() ? viewed : null); }

    static DimensionDef resolve(DimensionDef base, @Nullable Biome biome) { return resolve(base, biome, null); }

    private static DimensionDef resolve(DimensionDef base, @Nullable Biome biome, @Nullable SeasonDef barred) {
        Map<String, DimensionDef> sets = SETS.get(base);
        List<String> active = sets == null ? null : ACTIVE.get(base.id);
        if (active == null) { return base; }
        for (int index = active.size() - 1; index > 0; index--) {
            DimensionDef set = sets.get(active.get(index));
            if (set == null || barred != null && barred.has(active.get(index)) || STRUCTS.containsKey(set)) { continue; }
            if (EnvironmentLayers.layered(set)) {
                if (!PLACES.containsKey(set) || biome != null && BiomeNames.matches(PLACES.get(set), biome)) { return EnvironmentLayers.over(set, active.get(0), barred != null && barred.has(active.get(0))); }
            }
            else if (biome != null && PLACES.containsKey(set) && BiomeNames.matches(PLACES.get(set), biome)) { return set; }
        }
        if (barred != null && barred.has(active.get(0))) { return base; }
        DimensionDef set = sets.get(active.get(0));
        return set == null ? base : set;
    }

    @Nullable public static DimensionDef plainLook(int dimension, Biome biome) {
        DimensionDef def = ContentDimensions.byId(dimension, biome);
        SeasonDef barred = ContentSeasons.barring(dimension, biome);
        return barred == null || def == null ? def : resolve(BASES.getOrDefault(def, def), biome, barred);
    }

    public static void place(DimensionDef base, Collection<String> names, List<String> biomes) {
        Map<String, DimensionDef> sets = SETS.get(base);
        if (sets == null) { return; }
        for (String name : names) {
            DimensionDef set = sets.get(name);
            if (set != null) { PLACES.put(set, biomes); }
        }
    }

    @Nullable private static Map<String, DimensionDef> setsOf(int dimension) {
        DimensionDef def = ContentDimensions.byId(dimension);
        return def == null ? null : SETS.get(BASES.getOrDefault(def, def));
    }

    private static <T> T chosen(World world, BlockPos pos, Map<DimensionDef, T> blocks, T none) { return chosen(world, pos, blocks, none, false, false); }

    private static <T> T ruled(World world, BlockPos pos, Map<DimensionDef, T> blocks, T none) { return chosen(world, pos, blocks, none, true, true); }

    private static <T> T chosen(World world, BlockPos pos, Map<DimensionDef, T> blocks, T none, boolean barrable, boolean rule) {
        int dimension = world.provider.getDimension();
        List<String> active = ACTIVE.get(dimension);
        Map<String, DimensionDef> sets = active == null ? null : setsOf(dimension);
        if (sets == null) { return none; }
        SeasonDef barred = barrable ? ContentSeasons.barring(dimension, world.getBiome(pos)) : null;
        if (barred != null && rule && !barred.excludeRules) { barred = null; }
        boolean wholeBarred = barred != null && barred.has(active.get(0));
        for (int index = active.size() - 1; index > 0; index--) {
            DimensionDef set = sets.get(active.get(index));
            if (set == null || barred != null && barred.has(active.get(index)) || !placed(world, pos, set)) { continue; }
            if (!EnvironmentLayers.layered(set)) { return blocks.getOrDefault(set, none); }
            T found = blocks.get(EnvironmentLayers.over(set, active.get(0), wholeBarred));
            if (found == null) { found = blocks.get(set); }
            if (found != null) { return found; }
        }
        return wholeBarred ? none : pick(blocks, whole(dimension), none);
    }

    private static boolean placed(World world, BlockPos pos, DimensionDef set) {
        List<String> biomes = PLACES.get(set);
        List<String> structures = STRUCTS.get(set);
        if (biomes == null && structures == null) { return EnvironmentLayers.layered(set); }
        if (biomes != null && !BiomeNames.matches(biomes, world.getBiome(pos))) { return false; }
        return structures == null || EnvironmentStructures.inside(world, pos, set, structures);
    }

    private static <T> T pick(Map<DimensionDef, T> map, @Nullable DimensionDef set, T none) { return set == null ? none : map.getOrDefault(set, none); }

    @Nullable private static DimensionDef whole(int dimension) {
        List<String> active = ACTIVE.get(dimension);
        Map<String, DimensionDef> sets = active == null ? null : setsOf(dimension);
        return sets == null ? null : sets.get(active.get(0));
    }

    public static RuleSwitchDef wide(int dimension) { return pick(RULESETS, whole(dimension), RuleSwitchDef.NONE); }

    public static Map<Integer, Set<String>> gameRuled() {
        Map<Integer, Set<String>> found = new LinkedHashMap<>();
        for (Map.Entry<DimensionDef, Map<String, DimensionDef>> sets : SETS.entrySet()) {
            for (DimensionDef set : sets.getValue().values()) {
                RuleSwitchDef rules = RULESETS.get(set);
                if (rules != null && !rules.gameRules.isEmpty()) { found.computeIfAbsent(sets.getKey().id, id -> new LinkedHashSet<>()).addAll(rules.gameRules.keySet()); }
            }
        }
        return found;
    }

    public static RuleSwitchDef rules(World world, BlockPos pos) { return ruled(world, pos, RULESETS, RuleSwitchDef.NONE); }

    public static SpawnSwitchDef spawning(World world, BlockPos pos) { return ruled(world, pos, SPAWNS, SpawnSwitchDef.NONE); }

    public static GrowSwitchDef growth(World world, BlockPos pos) { return chosen(world, pos, GROWS, GrowSwitchDef.NONE, true, false); }

    public static GrowSwitchDef growthOf(int dimension, String environment) {
        Map<String, DimensionDef> sets = setsOf(dimension);
        return pick(GROWS, sets == null ? null : sets.get(environment), GrowSwitchDef.NONE);
    }

    public static RaidSwitchDef raids(World world, BlockPos pos) { return ruled(world, pos, RAIDLINES, RaidSwitchDef.NONE); }

    public static MobSwitchDef mobs(World world, BlockPos pos, Entity mob) {
        for (MobSwitchDef def : chosen(world, pos, MOBLINES, Collections.emptyList())) {
            if (ContentMobSwitch.covers(def, mob)) { return def; }
        }
        return MobSwitchDef.NONE;
    }

    public static Collection<MobSwitchDef> allMobs() {
        List<MobSwitchDef> all = new ArrayList<>();
        for (List<MobSwitchDef> lines : MOBLINES.values()) { all.addAll(lines); }
        return all;
    }

    public static Map<ResourceLocation, ResourceLocation> loot(World world, BlockPos pos) { return chosen(world, pos, LOOTS, Collections.emptyMap()); }

    public static TradeSwitchDef trades(World world, BlockPos pos) { return chosen(world, pos, TRADELINES, TradeSwitchDef.NONE); }

    public static Collection<Map<ResourceLocation, ResourceLocation>> allLoot() { return LOOTS.values(); }

    public static Collection<TradeSwitchDef> allTrades() { return TRADELINES.values(); }

    public static List<SpawnSwitchDef> spawnings(int dimension) { return activeOf(dimension, SPAWNS, SpawnSwitchDef.NONE); }

    public static List<RuleSwitchDef> rulings(int dimension) { return activeOf(dimension, RULESETS, RuleSwitchDef.NONE); }

    private static <T> List<T> activeOf(int dimension, Map<DimensionDef, T> blocks, T none) {
        List<String> active = ACTIVE.get(dimension);
        Map<String, DimensionDef> sets = active == null ? null : setsOf(dimension);
        if (sets == null) { return Collections.emptyList(); }
        List<T> found = new ArrayList<>(active.size());
        for (String name : active) { found.add(pick(blocks, sets.get(name), none)); }
        return found;
    }

    public static Collection<SpawnSwitchDef> allSpawning() { return SPAWNS.values(); }

    public static Set<String> names(@Nullable DimensionDef def) {
        Map<String, DimensionDef> sets = def == null ? null : SETS.get(BASES.getOrDefault(def, def));
        return sets == null ? Collections.emptySet() : sets.keySet();
    }

    public static boolean local(@Nullable DimensionDef def, String name) {
        Map<String, DimensionDef> sets = def == null ? null : SETS.get(BASES.getOrDefault(def, def));
        DimensionDef set = sets == null ? null : sets.get(name);
        return set != null && (PLACES.containsKey(set) || STRUCTS.containsKey(set) || EnvironmentLayers.layered(set));
    }

    public static int fade(DimensionDef now, @Nullable DimensionDef was) { return EnvironmentLayers.fade(now, was); }

    @Nullable public static DimensionDef looked(World world) { return world.provider instanceof ContentWorldProvider ? ContentDimensions.of(world) : ContentDimensions.overlay(world); }

    public static List<String> active(int dimension) { return ACTIVE.getOrDefault(dimension, Collections.singletonList(DEFAULT)); }

    public static List<String> activeAt(World world, BlockPos pos) {
        int dimension = world.provider.getDimension();
        List<String> active = ACTIVE.get(dimension);
        if (active == null || active.size() < 2) { return active(dimension); }
        Map<String, DimensionDef> sets = setsOf(dimension);
        if (sets == null) { return active; }
        List<String> here = new ArrayList<>(active.size());
        here.add(active.get(0));
        for (int index = 1; index < active.size(); index++) {
            DimensionDef set = sets.get(active.get(index));
            if (set != null && placed(world, pos, set)) { here.add(active.get(index)); }
        }
        return here;
    }

    public static boolean onAt(World world, BlockPos pos, List<String> names) {
        int dimension = world.provider.getDimension();
        List<String> active = active(dimension);
        Map<String, DimensionDef> sets = setsOf(dimension);
        for (String name : names) {
            int index = active.indexOf(name);
            if (index == 0) { return true; }
            if (index < 0 || sets == null) { continue; }
            DimensionDef set = sets.get(name);
            if (set == null) { continue; }
            if (EnvironmentLayers.layered(set) && !PLACES.containsKey(set) && !STRUCTS.containsKey(set)) { return true; }
            if (PLACES.containsKey(set) && BiomeNames.matches(PLACES.get(set), world.getBiome(pos))) { return true; }
        }
        return false;
    }

    public static void set(MinecraftServer server, int dimension, String name, boolean on) {
        List<String> before = active(dimension);
        change(server, dimension, name, on);
        announce(server, dimension, before);
    }

    public static void announce(MinecraftServer server, int dimension, List<String> before) {
        List<String> entered = new ArrayList<>(active(dimension));
        entered.removeAll(before);
        List<String> left = new ArrayList<>(before);
        left.removeAll(active(dimension));
        if (entered.isEmpty() && left.isEmpty()) { return; }
        CardEvents.environmentChanged(server, dimension, entered, left);
        ScriptEventHandlers.environmentChanged(server, dimension, entered, left);
    }

    public static void change(MinecraftServer server, int dimension, String name, boolean on) {
        List<String> now = new ArrayList<>(active(dimension));
        if (local(ContentDimensions.byId(dimension), name)) {
            now.remove(name);
            if (on) { now.add(name); }
        }
        else if (on) { now.set(0, name); }
        else if (DEFAULT.equals(name) || now.get(0).equals(name)) { now.set(0, DEFAULT); }
        WorldServer world = DimensionManager.getWorld(dimension);
        if (world != null) { ContentTradeSwitch.closeTrades(world); }
        activate(dimension, now);
        ContentGameRules.environmentChanged(server, dimension);
        EnvironmentStorage storage = EnvironmentStorage.get(server);
        if (storage != null) { storage.keep(ACTIVE); }
        if (world != null) {
            refresh(world);
            ContentMobSwitch.settleAll(world);
        }
        EnvironmentsMessage message = new EnvironmentsMessage(Collections.singletonMap(dimension, active(dimension)), false);
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) { RDPLNetwork.sendTo(message, player); }
    }

    private static void activate(int dimension, List<String> names) {
        if (names.size() == 1 && DEFAULT.equals(names.get(0))) { ACTIVE.remove(dimension); }
        else { ACTIVE.put(dimension, Collections.unmodifiableList(new ArrayList<>(names))); }
    }

    public static List<SkyLookDef> looks() {
        List<SkyLookDef> found = new ArrayList<>();
        for (Map<String, DimensionDef> sets : SETS.values()) {
            for (DimensionDef set : sets.values()) {
                if (set.look != null) { found.add(set.look); }
            }
        }
        return found;
    }

    public static boolean anyLook(Predicate<SkyLookDef> test) {
        for (DimensionDef def : ContentDimensions.available().values()) {
            if (def.look != null && test.test(def.look)) { return true; }
        }
        for (SkyLookDef look : looks()) {
            if (test.test(look)) { return true; }
        }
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

    public static List<Integer> tints(int dimension) {
        DimensionDef def = ContentDimensions.byId(dimension);
        Map<String, DimensionDef> sets = def == null ? null : SETS.get(BASES.getOrDefault(def, def));
        List<Integer> found = new ArrayList<>();
        if (sets == null) { return found; }
        for (String name : active(dimension)) {
            DimensionDef set = sets.get(name);
            if (set == null || set.look == null) { continue; }
            found.add(set.look.grassTint);
            found.add(set.look.foliageTint);
            found.add(set.look.birchTint);
            found.add(set.look.tintMode);
            found.add(set.look.snowColor);
        }
        return found;
    }

    @SubscribeEvent public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) { return; }
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        ContentSeasons.tick(server);
        if (server != null && server.getTickCounter() % HERE_TICKS == 0) { HERE.pushAll(server.getPlayerList().getPlayers()); }
    }

    public static boolean structureBound(List<String> names) {
        for (String name : names) {
            if (STRUCT_NAMES.contains(name)) { return true; }
        }
        return false;
    }

    private static List<String> structureHere(EntityPlayerMP player) {
        List<String> here = new ArrayList<>(activeAt(player.world, player.getPosition()));
        here.retainAll(STRUCT_NAMES);
        return here;
    }

    public static void serverStarted(MinecraftServer server) {
        ACTIVE.clear();
        EnvironmentStructures.forget();
        ContentSeasons.forget();
        ContentRaidSwitch.check(RAIDLINES.values());
        EnvironmentStorage storage = EnvironmentStorage.get(server);
        if (storage == null) {
            ContentGameRules.serverStarted(server);
            return;
        }
        for (Map.Entry<Integer, List<String>> entry : storage.kept().entrySet()) {
            Set<String> known = names(ContentDimensions.byId(entry.getKey()));
            List<String> kept = new ArrayList<>();
            for (String name : entry.getValue()) {
                if (DEFAULT.equals(name) || known.contains(name)) { kept.add(name); }
                else {
                    ContentLog.LOGGER.error("Dimension {} was saved with the environment '{}', which no dimension file names any more, so it is dropped", entry.getKey(), name);
                    if (kept.isEmpty()) { kept.add(DEFAULT); }
                }
            }
            if (!kept.isEmpty()) { activate(entry.getKey(), kept); }
        }
        storage.keep(ACTIVE);
        ContentGameRules.serverStarted(server);
        for (WorldServer world : server.worlds) { refresh(world); }
    }

    public static void serverStopped() {
        ContentGameRules.serverStopped();
        ACTIVE.clear();
        EnvironmentStructures.forget();
        ContentSeasons.forget();
        ContentSkyEvents.forget();
    }

    public static void receive(Map<Integer, List<String>> active, boolean whole) {
        if (whole) { ACTIVE.clear(); }
        for (Map.Entry<Integer, List<String>> entry : active.entrySet()) {
            if (entry.getValue().isEmpty()) { ACTIVE.remove(entry.getKey()); }
            else { activate(entry.getKey(), entry.getValue()); }
        }
        shown = null;
    }

    public static void view(World world, Biome biome) {
        viewed = biome;
        List<String> active = ACTIVE.get(world.provider.getDimension());
        if (active == null || active.size() < 2) { return; }
        DimensionDef now = looked(world);
        if (now == shown) { return; }
        shown = now;
        refresh(world);
    }

    public static void refresh(World world) {
        if (world.provider instanceof ContentWorldProvider) {
            ((ContentWorldProvider) world.provider).refresh();
            return;
        }
        DimensionDef def = ContentDimensions.overlay(world);
        if (def != null) { ContentDimensionRules.renderers(world, world.provider, def); }
    }

    @SubscribeEvent public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.player instanceof EntityPlayerMP)) { return; }
        RDPLNetwork.sendTo(new EnvironmentsMessage(new LinkedHashMap<>(ACTIVE), true), (EntityPlayerMP) event.player);
        ContentSeasons.sendClock((EntityPlayerMP) event.player);
    }

    @SubscribeEvent public static void onDisconnect(FMLNetworkEvent.ClientDisconnectionFromServerEvent event) {
        ACTIVE.clear();
        viewed = null;
        shown = null;
    }
}
