package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SeasonDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;
import mctmods.resourcedatapackloader.common.scripts.ScriptTriggers;
import mctmods.resourcedatapackloader.common.util.worldgen.BiomeNames;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.fml.common.FMLCommonHandler;

public final class ContentSeasons {
    private static final String SEASONS = "seasons";
    private static final String TRACKS = "tracks";
    private static final String EXCLUDE = "exclude";
    private static final String EXCLUDE_RULES = "excludeRules";
    private static final List<String> SEASON_KEYS = Collections.unmodifiableList(Arrays.asList("days", "start", "clock", "order", TRACKS, EXCLUDE, EXCLUDE_RULES));
    private static final List<String> TRACK_KEYS = Collections.unmodifiableList(Arrays.asList("biomes", "days", "order"));
    private static final int INTERVAL = 20;
    private static final int CLOCK_INTERVAL = 200;
    private static final Map<DimensionDef, SeasonDef> BY_DIMENSION = new IdentityHashMap<>();
    private static final Map<DimensionDef, List<Integer>> APPLIED = new IdentityHashMap<>();
    private static final Set<SeasonDef> CHECKED = ConcurrentHashMap.newKeySet();
    private static int ticks;
    private static long lastDay = Long.MIN_VALUE;
    private static long lastTime = Long.MIN_VALUE;

    private ContentSeasons() {}

    public static void parse(ResourceLocation key, JsonObject json, DimensionDef base) {
        if (!json.has(SEASONS)) { return; }
        String owner = "Dimension " + key + " seasons";
        if (ContentEnvironments.names(base).isEmpty()) {
            ContentLog.LOGGER.error("{} needs environments in the same dimension file, ignoring it", owner);
            return;
        }
        if (!json.get(SEASONS).isJsonObject()) {
            ContentLog.LOGGER.error("{} is not an object of days and order, ignoring it", owner);
            return;
        }
        JsonObject seasons = json.getAsJsonObject(SEASONS);
        Json.unknownKeys(seasons, SEASONS, SEASON_KEYS);
        int days = Json.getInt(seasons, "days", 0);
        if (days <= 0) {
            ContentLog.LOGGER.error("{} gives days {}, which is not a whole number above 0, ignoring it", owner, days);
            return;
        }
        SeasonDef.Clock clock = clock(owner, seasons);
        if (clock == null) { return; }
        if (!seasons.has("order") || !seasons.get("order").isJsonArray() || seasons.getAsJsonArray("order").size() == 0) {
            ContentLog.LOGGER.error("{} needs order, a list of environment names or lists of names, ignoring it", owner);
            return;
        }
        List<List<String>> order = new ArrayList<>();
        JsonArray entries = seasons.getAsJsonArray("order");
        for (JsonElement entry : entries) {
            List<String> group = group(owner, entry, base, false);
            if (group == null) { return; }
            order.add(Collections.unmodifiableList(group));
        }
        List<SeasonDef> tracks = tracks(owner, seasons, base, days, order);
        BY_DIMENSION.put(base, new SeasonDef(days, Json.getInt(seasons, "start", 0), clock, Collections.unmodifiableList(order), tracks, Json.strings(seasons, EXCLUDE), Json.getBoolean(seasons, EXCLUDE_RULES, false)));
    }

    @Nullable private static SeasonDef.Clock clock(String owner, JsonObject seasons) {
        String name = Json.getString(seasons, "clock", "worldTime");
        switch (Settings.lower(name)) {
            case "worldtime": return SeasonDef.Clock.WORLD_TIME;
            case "totaltime": return SeasonDef.Clock.TOTAL_TIME;
            case "ownday": return SeasonDef.Clock.OWN_DAY;
            default:
                ContentLog.LOGGER.error("{} gives clock '{}', which is not worldTime, totalTime or ownDay, ignoring it", owner, name);
                return null;
        }
    }

    private static List<SeasonDef> tracks(String owner, JsonObject seasons, DimensionDef base, int days, List<List<String>> order) {
        if (!seasons.has(TRACKS)) { return Collections.emptyList(); }
        if (!seasons.get(TRACKS).isJsonArray()) {
            ContentLog.LOGGER.error("{} tracks is not a list of tracks, ignoring it", owner);
            return Collections.emptyList();
        }
        Set<String> used = new HashSet<>();
        for (List<String> entry : order) { used.addAll(entry); }
        List<SeasonDef> found = new ArrayList<>();
        int number = 0;
        for (JsonElement element : seasons.getAsJsonArray(TRACKS)) {
            number++;
            SeasonDef track = track(owner + " track " + number, element, base, days, used);
            if (track != null) { found.add(track); }
        }
        return Collections.unmodifiableList(found);
    }

    @Nullable private static SeasonDef track(String owner, JsonElement element, DimensionDef base, int days, Set<String> used) {
        if (!element.isJsonObject()) {
            ContentLog.LOGGER.error("{} is not an object of biomes, days and order, ignoring it", owner);
            return null;
        }
        JsonObject json = element.getAsJsonObject();
        Json.unknownKeys(json, owner, TRACK_KEYS);
        List<String> biomes = Json.strings(json, "biomes");
        int length = Json.getInt(json, "days", days);
        if (biomes.isEmpty() || length <= 0) {
            ContentLog.LOGGER.error("{} needs biomes, a list of biome names, and days above 0, ignoring it", owner);
            return null;
        }
        if (!json.has("order") || !json.get("order").isJsonArray() || json.getAsJsonArray("order").size() == 0) {
            ContentLog.LOGGER.error("{} needs order, a list of environment names or lists of names, ignoring it", owner);
            return null;
        }
        List<List<String>> order = new ArrayList<>();
        for (JsonElement entry : json.getAsJsonArray("order")) {
            List<String> group = group(owner, entry, base, true);
            if (group == null) { return null; }
            order.add(Collections.unmodifiableList(group));
        }
        SeasonDef track = new SeasonDef(length, 0, SeasonDef.Clock.WORLD_TIME, Collections.unmodifiableList(order), Collections.emptyList(), Collections.emptyList());
        for (String name : track.seasonal) {
            if (used.contains(name)) {
                ContentLog.LOGGER.error("{} order names '{}', which another order or track already uses, ignoring it", owner, name);
                return null;
            }
        }
        used.addAll(track.seasonal);
        ContentEnvironments.place(base, track.seasonal, biomes);
        return track;
    }

    @Nullable private static List<String> group(String owner, JsonElement entry, DimensionDef base, boolean track) {
        List<String> names = new ArrayList<>();
        if (entry.isJsonArray()) {
            for (JsonElement element : entry.getAsJsonArray()) {
                if (!Json.isString(element)) {
                    ContentLog.LOGGER.error("{} order has an entry that is not an environment name, ignoring seasons", owner);
                    return null;
                }
                names.add(Settings.lower(element.getAsString()));
            }
        }
        else if (Json.isString(entry)) { names.add(Settings.lower(entry.getAsString())); }
        else {
            ContentLog.LOGGER.error("{} order has an entry that is not an environment name or a list of names, ignoring seasons", owner);
            return null;
        }
        if (names.isEmpty()) {
            ContentLog.LOGGER.error("{} order has an empty list, ignoring seasons", owner);
            return null;
        }
        int whole = 0;
        for (String name : names) {
            if (!ContentEnvironments.names(base).contains(name)) {
                ContentLog.LOGGER.error("{} order names '{}', which is not an environment of the dimension, ignoring seasons", owner, name);
                return null;
            }
            if (track && ContentEnvironments.local(base, name)) {
                ContentLog.LOGGER.error("{} order names '{}', which has biomes of its own or is in another track, and a track gives the biomes, ignoring seasons", owner, name);
                return null;
            }
            if (!track && !ContentEnvironments.local(base, name)) { whole++; }
        }
        if (whole > 1) {
            ContentLog.LOGGER.error("{} order has an entry with {} whole environments, and at most one may lack biomes, ignoring seasons", owner, whole);
            return null;
        }
        return names;
    }

    private static List<DimensionDef> ownDayDimensions() {
        List<DimensionDef> found = new ArrayList<>();
        for (Map.Entry<DimensionDef, SeasonDef> entry : BY_DIMENSION.entrySet()) {
            if (entry.getValue().clock == SeasonDef.Clock.OWN_DAY) { found.add(entry.getKey()); }
        }
        return found;
    }

    private static void countDays(MinecraftServer server) {
        List<DimensionDef> own = ownDayDimensions();
        if (own.isEmpty()) { return; }
        WorldServer overworld = DimensionManager.getWorld(0);
        if (overworld == null) { return; }
        SeasonDayStorage storage = SeasonDayStorage.get(server);
        if (storage == null) { return; }
        long t = overworld.getWorldTime();
        for (DimensionDef base : own) {
            if (storage.get(base.id) == null) { storage.put(base.id, CardPlace.day(t)); }
        }
        if (lastTime != Long.MIN_VALUE && CardPlace.day(t) == lastDay + 1 && Math.floorMod(t, DimensionTraitsDef.VANILLA_DAY) <= 1 && t - lastTime < 12000L) {
            for (DimensionDef base : own) { storage.put(base.id, SeasonClock.ownDays(server, base.id) + 1); }
            sendClock(server);
        }
        lastDay = CardPlace.day(t);
        lastTime = t;
    }

    public static void tick(MinecraftServer server) {
        if (BY_DIMENSION.isEmpty()) { return; }
        countDays(server);
        ticks++;
        if (ticks % CLOCK_INTERVAL == 0) { sendClock(server); }
        if (ticks % INTERVAL != 0) { return; }
        WorldServer overworld = DimensionManager.getWorld(0);
        if (overworld == null) { return; }
        for (Map.Entry<DimensionDef, SeasonDef> entry : BY_DIMENSION.entrySet()) {
            DimensionDef base = entry.getKey();
            long day = SeasonClock.ticks(server, entry.getValue(), base.id) / DimensionTraitsDef.VANILLA_DAY;
            List<Integer> indexes = entry.getValue().indexes(day);
            if (indexes.equals(APPLIED.get(base)) || ContentDimensions.byId(base.id) == null) { continue; }
            List<Integer> was = APPLIED.put(base, indexes);
            enter(server, base, entry.getValue(), indexes, day);
            if (was != null) { ScriptTriggers.seasonChanged(base.id, entry.getValue().order.get(was.get(0)).get(0), entry.getValue().order.get(indexes.get(0)).get(0)); }
            sendClock(server);
        }
    }

    @Nullable public static SeasonDef def(int dimension) {
        if (ContentDimensions.byId(dimension) == null) { return null; }
        for (Map.Entry<DimensionDef, SeasonDef> entry : BY_DIMENSION.entrySet()) {
            if (entry.getKey().id == dimension) { return entry.getValue(); }
        }
        return null;
    }

    @Nullable public static SeasonDef barring(int dimension, Biome biome) {
        if (BY_DIMENSION.isEmpty()) { return null; }
        SeasonDef def = def(dimension);
        if (def == null || def.exclude.isEmpty()) { return null; }
        warnUnknown(def);
        return def.excludes(biome) ? def : null;
    }

    private static void warnUnknown(SeasonDef def) {
        if (!CHECKED.add(def)) { return; }
        for (String name : def.exclude) {
            if (!IdNames.isTag(name) && !BiomeNames.known(name)) { ContentLog.LOGGER.error("Seasons exclude names biome {}, which is not registered, so it is ignored", name); }
        }
    }

    @Nullable public static SeasonState state(int dimension) {
        SeasonDef def = def(dimension);
        if (def == null) { return null; }
        long ticks = SeasonClock.ticks(FMLCommonHandler.instance().getMinecraftServerInstance(), def, dimension);
        return new SeasonState(def, def.index(ticks / DimensionTraitsDef.VANILLA_DAY), ticks);
    }

    @Nullable public static SeasonState state(@Nullable ResourceLocation dimension, int own) {
        if (dimension == null) { return state(own); }
        DimensionDef named = ContentDimensions.all().get(dimension);
        return named == null ? null : state(named.id);
    }

    public static boolean set(MinecraftServer server, int dimension, int index) {
        SeasonDef def = def(dimension);
        WorldServer overworld = DimensionManager.getWorld(0);
        if (def == null || overworld == null || def.clock == SeasonDef.Clock.TOTAL_TIME) { return false; }
        long day = def.dayFor(index, SeasonClock.ticks(server, def, dimension) / DimensionTraitsDef.VANILLA_DAY);
        if (def.clock == SeasonDef.Clock.OWN_DAY) {
            SeasonDayStorage storage = SeasonDayStorage.get(server);
            if (storage == null) { return false; }
            storage.put(dimension, day);
        }
        else { overworld.setWorldTime(day * DimensionTraitsDef.VANILLA_DAY + Math.floorMod(overworld.getWorldTime(), DimensionTraitsDef.VANILLA_DAY)); }
        sendClock(server);
        return true;
    }

    public static void sendClock(EntityPlayerMP player) {
        if (BY_DIMENSION.isEmpty()) { return; }
        MinecraftServer server = player.getServer();
        RDPLNetwork.sendSeasonClock(player, SeasonClock.worldTicks(server), SeasonClock.totalTicks(server), ownDayMap(server));
    }

    private static Map<Integer, Long> ownDayMap(MinecraftServer server) {
        Map<Integer, Long> days = new LinkedHashMap<>();
        for (DimensionDef base : ownDayDimensions()) { days.put(base.id, SeasonClock.ownDays(server, base.id)); }
        return days;
    }

    private static void sendClock(MinecraftServer server) {
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) { sendClock(player); }
    }

    private static void enter(MinecraftServer server, DimensionDef base, SeasonDef seasons, List<Integer> indexes, long day) {
        List<String> target = seasons.order.get(indexes.get(0));
        List<String> before = ContentEnvironments.active(base.id);
        for (String name : before.subList(1, before.size())) {
            if (seasons.seasonal.contains(name) && !target.contains(name)) { ContentEnvironments.change(server, base.id, name, false); }
        }
        String whole = null;
        for (String name : target) {
            if (!ContentEnvironments.local(base, name)) { whole = name; }
        }
        String current = before.get(0);
        if (whole != null && !whole.equals(current)) { ContentEnvironments.change(server, base.id, whole, true); }
        else if (whole == null && seasons.seasonal.contains(current)) { ContentEnvironments.change(server, base.id, ContentEnvironments.DEFAULT, true); }
        for (String name : target) {
            if (ContentEnvironments.local(base, name) && !ContentEnvironments.active(base.id).contains(name)) { ContentEnvironments.change(server, base.id, name, true); }
        }
        enterTracks(server, base, seasons, indexes);
        if (!before.equals(ContentEnvironments.active(base.id))) {
            ContentEnvironments.announce(server, base.id, before);
            ContentLog.LOGGER.info("Dimension {} enters the season '{}' on day {}", base.registryName, target.get(0), day);
        }
    }

    private static void enterTracks(MinecraftServer server, DimensionDef base, SeasonDef seasons, List<Integer> indexes) {
        for (int number = 0; number < seasons.tracks.size(); number++) {
            SeasonDef track = seasons.tracks.get(number);
            List<String> target = track.order.get(indexes.get(number + 1));
            for (String name : track.seasonal) {
                if (!target.contains(name) && ContentEnvironments.active(base.id).contains(name)) { ContentEnvironments.change(server, base.id, name, false); }
            }
            for (String name : target) {
                if (!ContentEnvironments.active(base.id).contains(name)) { ContentEnvironments.change(server, base.id, name, true); }
            }
        }
    }

    public static void forget() {
        APPLIED.clear();
        ticks = 0;
        lastDay = Long.MIN_VALUE;
        lastTime = Long.MIN_VALUE;
    }
}
