package mctmods.resourcedatapackloader.common.syncdata;

import mctmods.resourcedatapackloader.common.util.entity.Scores;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.storage.DimensionDataStorage;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class SyncData extends SavedData {
    public static final int MAX_VALUES = 64;
    public static final int MAX_TEXT = 256;
    static final String WORLD_KEY = "w:";
    static final String PLAYER_KEY = "p:";
    static final Map<UUID, Set<String>> QUEUE = new HashMap<>();
    private static final String NAME = "rdpl_synced_data";
    private static final String WORLD = "world";
    private static final String PLAYERS = "players";
    private static final String TEAMS = "teams";
    private static final String THE_WORLD = "the world";
    private static final Pattern VALID = Pattern.compile("[a-z0-9_.:/-]{1,64}");
    private static final Factory<SyncData> FACTORY = new Factory<>(SyncData::new, (tag, lookup) -> read(tag));
    @Nullable private static SyncData loaded;
    private final Map<String, SyncValue> world = new LinkedHashMap<>();
    private final Map<UUID, Map<String, SyncValue>> players = new HashMap<>();
    private final Map<String, Map<String, SyncValue>> teams = new HashMap<>();

    public static boolean valid(String name) { return VALID.matcher(name).matches(); }

    @Nullable public static SyncData get(Level level) {
        DimensionDataStorage storage = storage(level);
        if (storage == null) { return null; }
        loaded = storage.computeIfAbsent(FACTORY, NAME);
        return loaded;
    }

    @Nullable public static SyncData peek(Level level) {
        if (loaded != null) { return loaded; }
        DimensionDataStorage storage = storage(level);
        loaded = storage == null ? null : storage.get(FACTORY, NAME);
        return loaded;
    }

    @Nullable private static DimensionDataStorage storage(Level level) {
        if (!(level instanceof ServerLevel served)) { return null; }
        return served.getServer().overworld().getDataStorage();
    }

    public static boolean set(Level level, @Nullable Player player, String name, Object value, String asking) { return set(level, player, null, name, value, asking); }

    public static boolean setTeam(Level level, String team, String name, Object value, String asking) { return set(level, null, team, name, value, asking); }

    private static boolean set(Level level, @Nullable Player player, @Nullable String team, String name, Object value, String asking) {
        if (!valid(name)) {
            ContentLog.LOGGER.error("{} sets the synced value {}, which is not a valid name, so nothing is set", asking, name);
            return false;
        }
        if (team != null && Scores.team(level.getScoreboard(), team) == null) {
            ContentLog.LOGGER.error("{} sets the synced value {} for the team {}, which does not exist, so nothing is set", asking, name, team);
            return false;
        }
        SyncValue given = SyncValue.of(value);
        if (given == null) {
            ContentLog.LOGGER.error("{} sets the synced value {} to a {}; synced data holds text, numbers and true/false only, so nothing is set", asking, name, value.getClass().getSimpleName());
            return false;
        }
        SyncDataRules.Declaration declared = SyncDataRules.declared(name);
        if (declared != null && declared.kind != given.kind) {
            ContentLog.LOGGER.error("{} sets the synced value {} to a {}, but it is declared {}, so nothing is set", asking, name, SyncValue.kindName(given.kind), SyncValue.kindName(declared.kind));
            return false;
        }
        int max = SyncDataRules.max(name);
        if (given.kind == SyncValue.TEXT && given.text.length() > max) {
            ContentLog.LOGGER.error("{} sets the synced value {} to text longer than {} characters, so nothing is set", asking, name, max);
            return false;
        }
        SyncData data = get(level);
        return data != null && data.store(player, team, name, given, asking);
    }

    public static boolean remove(Level level, @Nullable Player player, String name) { return remove(level, player, null, name); }

    public static boolean removeTeam(Level level, String team, String name) { return remove(level, null, team, name); }

    private static boolean remove(Level level, @Nullable Player player, @Nullable String team, String name) {
        SyncData data = peek(level);
        Map<String, SyncValue> scope = data == null ? null : data.held(player, team);
        if (scope == null || scope.remove(name) == null) { return false; }
        data.setDirty();
        queue(player == null ? null : player.getUUID(), team, name);
        return true;
    }

    @Nullable public static SyncValue read(Player player, String name) {
        SyncData data = peek(player.level());
        if (data != null) {
            SyncValue own = data.playerValue(player.getUUID(), name);
            if (own != null) { return own; }
            SyncValue team = data.teamValue(Standing.teamOf(player), name);
            if (team != null) { return team; }
            SyncValue shared = data.world.get(name);
            if (shared != null) { return shared; }
        }
        return SyncDataRules.defaultOf(name);
    }

    @Nullable public static SyncValue readWorld(Level level, String name) {
        SyncData data = peek(level);
        SyncValue shared = data == null ? null : data.world.get(name);
        return shared != null ? shared : SyncDataRules.defaultOf(name);
    }

    public static void revalidate(Level level) {
        SyncData data = peek(level);
        if (data == null) { return; }
        data.trim(data.world, THE_WORLD);
        for (Map.Entry<UUID, Map<String, SyncValue>> held : data.players.entrySet()) { data.trim(held.getValue(), held.getKey().toString()); }
        for (Map.Entry<String, Map<String, SyncValue>> held : data.teams.entrySet()) { data.trim(held.getValue(), "team " + held.getKey()); }
    }

    public static void logout(UUID id) {
        QUEUE.remove(id);
        SyncData data = loaded;
        Map<String, SyncValue> own = data == null ? null : data.players.get(id);
        if (own == null) { return; }
        own.keySet().removeIf(name -> !SyncDataRules.persists(name));
        if (own.isEmpty()) { data.players.remove(id); }
    }

    public static void stopped() {
        QUEUE.clear();
        loaded = null;
    }

    public Map<String, SyncValue> worldValues() { return Collections.unmodifiableMap(world); }

    public Map<String, SyncValue> playerValues(UUID id) { return players.containsKey(id) ? Collections.unmodifiableMap(players.get(id)) : Collections.emptyMap(); }

    public Map<String, SyncValue> teamValues(String team) { return teams.containsKey(team) ? Collections.unmodifiableMap(teams.get(team)) : Collections.emptyMap(); }

    Map<String, SyncValue> visibleTo(Player player) {
        Map<String, SyncValue> seen = new LinkedHashMap<>(teamValues(Standing.teamOf(player)));
        seen.putAll(playerValues(player.getUUID()));
        return seen;
    }

    @Nullable SyncValue ownFor(Player player, String name) {
        SyncValue own = playerValue(player.getUUID(), name);
        return own != null ? own : teamValue(Standing.teamOf(player), name);
    }

    @Nullable SyncValue teamValue(String team, String name) {
        Map<String, SyncValue> held = team.isEmpty() ? null : teams.get(team);
        return held == null ? null : held.get(name);
    }

    @Nullable private Map<String, SyncValue> held(@Nullable Player player, @Nullable String team) {
        if (team != null) { return teams.get(team); }
        return player == null ? world : players.get(player.getUUID());
    }

    private Map<String, SyncValue> made(@Nullable Player player, @Nullable String team) {
        if (team != null) { return teams.computeIfAbsent(team, key -> new LinkedHashMap<>()); }
        return player == null ? world : players.computeIfAbsent(player.getUUID(), id -> new LinkedHashMap<>());
    }

    @Nullable SyncValue worldValue(String name) { return world.get(name); }

    @Nullable SyncValue playerValue(UUID id, String name) {
        Map<String, SyncValue> own = players.get(id);
        return own == null ? null : own.get(name);
    }

    private boolean store(@Nullable Player player, @Nullable String team, String name, SyncValue value, String asking) {
        String label = team != null ? "team " + team : player == null ? THE_WORLD : player.getName().getString();
        Map<String, SyncValue> scope = made(player, team);
        SyncValue old = scope.get(name);
        if (old != null && old.matches(value.raw())) { return true; }
        if (old == null && scope.size() >= MAX_VALUES) {
            ContentLog.LOGGER.error("{} sets the synced value {} for {}, which already holds {}, so nothing is set", asking, name, label, MAX_VALUES);
            return false;
        }
        scope.put(name, value);
        setDirty();
        queue(player == null ? null : player.getUUID(), team, name);
        ContentLog.LOGGER.debug("Synced value {} set to {} for {}", name, value.display, label);
        return true;
    }

    private static void queue(@Nullable UUID id, @Nullable String team, String name) {
        if (id != null) {
            QUEUE.computeIfAbsent(id, key -> new HashSet<>()).add(PLAYER_KEY + name);
            return;
        }
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) { return; }
        for (ServerPlayer online : server.getPlayerList().getPlayers()) {
            if (team == null) { QUEUE.computeIfAbsent(online.getUUID(), key -> new HashSet<>()).add(WORLD_KEY + name); }
            else if (team.equals(Standing.teamOf(online))) { QUEUE.computeIfAbsent(online.getUUID(), key -> new HashSet<>()).add(PLAYER_KEY + name); }
        }
    }

    private void trim(Map<String, SyncValue> scope, String label) {
        for (Map.Entry<String, SyncValue> held : new LinkedHashMap<>(scope).entrySet()) {
            SyncDataRules.Declaration declared = SyncDataRules.declared(held.getKey());
            SyncValue value = held.getValue();
            if (declared == null || declared.kind == value.kind && (value.kind != SyncValue.TEXT || value.text.length() <= declared.max)) { continue; }
            ContentLog.LOGGER.error("The synced value {} for {} no longer matches its declaration in {} after a reload, removing it", held.getKey(), label, declared.file);
            scope.remove(held.getKey());
            setDirty();
        }
    }

    private static SyncData read(CompoundTag tag) {
        SyncData data = new SyncData();
        load(tag.getCompound(WORLD), data.world);
        CompoundTag held = tag.getCompound(PLAYERS);
        for (String key : held.getAllKeys()) {
            try { load(held.getCompound(key), data.players.computeIfAbsent(UUID.fromString(key), id -> new LinkedHashMap<>())); }
            catch (IllegalArgumentException ex) { ContentLog.LOGGER.error("The synced data store holds the player key {}, which is not an id, skipping it", key); }
        }
        CompoundTag kept = tag.getCompound(TEAMS);
        for (String key : kept.getAllKeys()) { load(kept.getCompound(key), data.teams.computeIfAbsent(key, made -> new LinkedHashMap<>())); }
        return data;
    }

    private static void load(CompoundTag tag, Map<String, SyncValue> into) {
        for (String key : tag.getAllKeys()) {
            SyncValue value = SyncValue.fromNbt(tag, key);
            if (value != null) { into.put(key, value); }
        }
    }

    @Override @Nonnull public CompoundTag save(@Nonnull CompoundTag tag, @Nonnull HolderLookup.Provider lookup) {
        tag.put(WORLD, save(world));
        CompoundTag held = new CompoundTag();
        for (Map.Entry<UUID, Map<String, SyncValue>> own : players.entrySet()) {
            CompoundTag values = save(own.getValue());
            if (!values.isEmpty()) { held.put(own.getKey().toString(), values); }
        }
        tag.put(PLAYERS, held);
        CompoundTag kept = new CompoundTag();
        for (Map.Entry<String, Map<String, SyncValue>> own : teams.entrySet()) {
            CompoundTag values = save(own.getValue());
            if (!values.isEmpty()) { kept.put(own.getKey(), values); }
        }
        if (!kept.isEmpty()) { tag.put(TEAMS, kept); }
        return tag;
    }

    private static CompoundTag save(Map<String, SyncValue> values) {
        CompoundTag tag = new CompoundTag();
        for (Map.Entry<String, SyncValue> entry : values.entrySet()) {
            if (SyncDataRules.persists(entry.getKey())) { entry.getValue().toNbt(tag, entry.getKey()); }
        }
        return tag;
    }
}
