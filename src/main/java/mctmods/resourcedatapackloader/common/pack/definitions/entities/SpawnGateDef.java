package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.environment.ContentSeasons;
import mctmods.resourcedatapackloader.common.environment.SeasonState;
import mctmods.resourcedatapackloader.common.gates.ContentGates;
import mctmods.resourcedatapackloader.common.gates.GateStorage;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;
import mctmods.resourcedatapackloader.common.syncdata.DataCheck;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public record SpawnGateDef(List<String> dimensions, List<String> structures, int radius, int timeFrom, int timeTo, long dayAtLeast, String advancement, Standing standing, List<String> seasons, List<String> biomes, List<DataCheck> data, String gate, String claim, List<String> environments, List<Integer> moonPhases) {
    public static final List<String> KEYS = List.of("dimensions", "structures", "radius", "timeFrom", "timeTo", "dayAtLeast", "advancement", "team", "objective", "scoreAtLeast", "dietAtLeast", "dietCount", "tag", "notTeam", "anyTeam", "scoreOf", "seasons", "biomes", "data", "gate", "claim", "environments", "moonPhases");
    private static final List<String> CLAIMS = List.of("any", "inside", "outside");
    private static final List<String> WORLD_KEYS = List.of("dimensions", "timeFrom", "timeTo", "dayAtLeast", "seasons", "data", "gate");
    public static final SpawnGateDef NONE = new SpawnGateDef(List.of(), List.of(), 0, -1, -1, -1L, "", Standing.NONE, List.of(), List.of(), List.of(), "", "any", List.of(), List.of());

    public static List<String> worldKeys(String... own) {
        List<String> all = new ArrayList<>(List.of(own));
        all.addAll(WORLD_KEYS);
        return Collections.unmodifiableList(all);
    }

    public static SpawnGateDef read(ResourceLocation key, JsonObject json, String what) { return read(key, json, what, false); }

    public static SpawnGateDef read(ResourceLocation key, JsonObject json, String what, boolean withBiomes) {
        Standing standing = Standing.parse(json);
        if (standing.halfScore()) {
            ContentLog.LOGGER.error("{} {} sets only one of objective and scoreAtLeast, so it leaves the score condition out", what, key);
            standing = standing.withoutScore();
        }
        List<String> dimensions = CardPlace.dimensionIds(Json.strings(json, "dimensions"));
        List<DataCheck> data = json.has("data") ? DataCheck.parse(json.get("data"), what, "data", key) : List.of();
        SpawnGateDef gate = new SpawnGateDef(dimensions, Json.strings(json, "structures"), Math.max(1, Json.getInt(json, "radius", CardPlace.NEAR)),
                CardPlace.tickOf(json, "timeFrom"), CardPlace.tickOf(json, "timeTo"), json.has("dayAtLeast") ? Math.max(0L, Json.getInt(json, "dayAtLeast")) : -1L,
                Json.getString(json, "advancement", "").trim(), standing, Json.strings(json, "seasons"), withBiomes ? Json.strings(json, "biomes") : List.of(), data,
                Json.getString(json, "gate", "").trim(), Json.choice(json, "claim", "any", what + " " + key, CLAIMS), lowered(Json.strings(json, "environments")), phases(key, json, what));
        return gate.any() ? gate : NONE;
    }

    private static List<String> lowered(List<String> names) {
        List<String> found = new ArrayList<>(names.size());
        for (String name : names) { found.add(Settings.lower(name)); }
        return Collections.unmodifiableList(found);
    }

    private static List<Integer> phases(ResourceLocation key, JsonObject json, String what) {
        if (!json.has("moonPhases")) { return List.of(); }
        List<Integer> found = new ArrayList<>();
        for (int phase : Json.ints(Json.getJsonArray(json, "moonPhases", new JsonArray()), "moonPhases")) {
            if (phase < 0 || phase > 7) { ContentLog.LOGGER.error("{} {} lists moon phase {}, which is outside 0-7, leaving it out", what, key, phase); }
            else if (!found.contains(phase)) { found.add(phase); }
        }
        return Collections.unmodifiableList(found);
    }

    public boolean timed() { return timeFrom >= 0 && timeTo >= 0; }

    public boolean needsPlayer() { return !advancement.isEmpty() || standing.any() || !gate.isEmpty(); }

    public boolean any() { return !dimensions.isEmpty() || !structures.isEmpty() || timed() || dayAtLeast >= 0L || needsPlayer() || !seasons.isEmpty() || !biomes.isEmpty() || !data.isEmpty() || claimBound() || !environments.isEmpty() || !moonPhases.isEmpty(); }

    public boolean claimBound() { return !"any".equals(claim); }

    public boolean claimWanted() { return "inside".equals(claim); }

    public boolean fits(Level level) {
        if (!dimensions.isEmpty() && !CardPlace.inAny(dimensions, level)) { return false; }
        if (timed() && !CardPlace.within(CardPlace.timeOfDay(level), timeFrom, timeTo)) { return false; }
        if (dayAtLeast >= 0L && CardPlace.day(level) < dayAtLeast) { return false; }
        return seasons.isEmpty() || inSeason(level.dimension().location());
    }

    public boolean holds(Level level) {
        if (!fits(level) || !DataCheck.met(data, DataReader.world(level))) { return false; }
        if (gate.isEmpty()) { return true; }
        GateDef def = ContentGates.find(gate);
        MinecraftServer server = level.getServer();
        if (def == null || server == null) { return false; }
        if (GateStorage.unlockedGlobally(server, def.id())) { return true; }
        for (Player player : level.players()) {
            if (player instanceof ServerPlayer served && ContentGates.unlocked(served, def)) { return true; }
        }
        return false;
    }

    public boolean holds(ServerPlayer player) {
        if (!fits(player.level()) || !advancement.isEmpty() && !Advancements.has(player, advancement)) { return false; }
        return opens(player) && DataCheck.met(data, DataReader.server(player)) && standing.met(player);
    }

    public boolean opens(ServerPlayer player) { return opens(gate, player); }

    public static boolean opens(String gate, ServerPlayer player) {
        if (gate.isEmpty()) { return true; }
        GateDef def = ContentGates.find(gate);
        return def != null && ContentGates.unlocked(player, def);
    }

    private boolean inSeason(ResourceLocation dimension) {
        SeasonState state = ContentSeasons.state(dimension);
        return state != null && state.isOneOf(seasons);
    }
}
