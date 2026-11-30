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
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public final class SpawnGateDef {
    public static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("dimensions", "structures", "radius", "timeFrom", "timeTo", "dayAtLeast", "advancement", "team", "objective", "scoreAtLeast", "dietAtLeast", "dietCount", "tag", "notTeam", "anyTeam", "scoreOf", "seasons", "biomes", "data", "gate", "claim", "environments", "moonPhases"));
    private static final List<String> CLAIMS = Collections.unmodifiableList(Arrays.asList("any", "inside", "outside"));
    private static final List<String> WORLD_KEYS = Collections.unmodifiableList(Arrays.asList("dimensions", "timeFrom", "timeTo", "dayAtLeast", "seasons", "data", "gate"));
    public static final SpawnGateDef NONE = new SpawnGateDef(Collections.emptyList(), Collections.emptyList(), 0, -1, -1, -1L, "", Standing.NONE, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), "", "any", Collections.emptyList(), Collections.emptyList());
    public final List<String> dimensions;
    public final List<String> structures;
    public final int radius;
    public final int timeFrom;
    public final int timeTo;
    public final long dayAtLeast;
    public final String advancement;
    public final Standing standing;
    public final List<String> seasons;
    public final List<String> biomes;
    public final List<DataCheck> data;
    public final String gate;
    public final String claim;
    public final List<String> environments;
    public final List<Integer> moonPhases;

    public SpawnGateDef(List<String> dimensions, List<String> structures, int radius, int timeFrom, int timeTo, long dayAtLeast, String advancement, Standing standing, List<String> seasons, List<String> biomes, List<DataCheck> data, String gate, String claim, List<String> environments, List<Integer> moonPhases) {
        this.claim = claim;
        this.dimensions = dimensions;
        this.structures = structures;
        this.radius = radius;
        this.timeFrom = timeFrom;
        this.timeTo = timeTo;
        this.dayAtLeast = dayAtLeast;
        this.advancement = advancement;
        this.standing = standing;
        this.seasons = seasons;
        this.biomes = biomes;
        this.data = data;
        this.gate = gate;
        this.environments = environments;
        this.moonPhases = moonPhases;
    }

    public static List<String> worldKeys(String... own) {
        List<String> all = new ArrayList<>(Arrays.asList(own));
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
        List<DataCheck> data = json.has("data") ? DataCheck.parse(json.get("data"), what, "data", key) : Collections.emptyList();
        SpawnGateDef gate = new SpawnGateDef(Json.strings(json, "dimensions"), Json.strings(json, "structures"), Math.max(1, Json.getInt(json, "radius", CardPlace.NEAR)),
                CardPlace.tickOf(json, "timeFrom"), CardPlace.tickOf(json, "timeTo"), json.has("dayAtLeast") ? Math.max(0L, Json.getInt(json, "dayAtLeast")) : -1L,
                Json.getString(json, "advancement", "").trim(), standing, Json.strings(json, "seasons"), withBiomes ? Json.strings(json, "biomes") : Collections.emptyList(), data,
                Json.getString(json, "gate", "").trim(), Json.choice(json, "claim", "any", what + " " + key, CLAIMS), lowered(Json.strings(json, "environments")), phases(key, json, what));
        return gate.any() ? gate : NONE;
    }

    private static List<String> lowered(List<String> names) {
        List<String> found = new ArrayList<>(names.size());
        for (String name : names) { found.add(Settings.lower(name)); }
        return Collections.unmodifiableList(found);
    }

    private static List<Integer> phases(ResourceLocation key, JsonObject json, String what) {
        if (!json.has("moonPhases")) { return Collections.emptyList(); }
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

    public boolean fits(World world) {
        if (!dimensions.isEmpty() && !CardPlace.inAny(dimensions, world.provider.getDimension())) { return false; }
        if (timed() && !CardPlace.within(CardPlace.timeOfDay(world), timeFrom, timeTo)) { return false; }
        if (dayAtLeast >= 0L && CardPlace.day(world) < dayAtLeast) { return false; }
        return seasons.isEmpty() || inSeason(world.provider.getDimension());
    }

    public boolean holds(World world) {
        if (!fits(world) || !DataCheck.met(data, DataReader.world(world))) { return false; }
        if (gate.isEmpty()) { return true; }
        GateDef def = ContentGates.find(gate);
        if (def == null) { return false; }
        if (GateStorage.unlockedGlobally(world, def.getKey())) { return true; }
        for (EntityPlayer player : world.playerEntities) {
            if (ContentGates.unlocked(player, def)) { return true; }
        }
        return false;
    }

    public boolean holds(EntityPlayer player) {
        if (!fits(player.world) || !advancement.isEmpty() && !Advancements.has(player, advancement)) { return false; }
        return opens(player) && DataCheck.met(data, DataReader.server(player)) && standing.met(player);
    }

    public boolean opens(EntityPlayer player) { return opens(gate, player); }

    public static boolean opens(String gate, EntityPlayer player) {
        if (gate.isEmpty()) { return true; }
        GateDef def = ContentGates.find(gate);
        return def != null && ContentGates.unlocked(player, def);
    }

    private boolean inSeason(int dimension) {
        SeasonState state = ContentSeasons.state(dimension);
        if (state == null) { return false; }
        for (String season : seasons) {
            if (season.equalsIgnoreCase(state.name())) { return true; }
        }
        return false;
    }
}
