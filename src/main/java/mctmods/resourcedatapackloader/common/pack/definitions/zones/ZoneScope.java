package mctmods.resourcedatapackloader.common.pack.definitions.zones;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public final class ZoneScope {
    private final List<String> dimensions;
    private final List<String> environments;
    private final List<String> seasons;
    private final List<String> biomes;
    private final List<String> structures;
    private final List<String> teams;
    private final List<String> exceptTeams;
    private final Standing exceptStanding;

    private ZoneScope(JsonObject where, JsonObject except) {
        this.dimensions = CardPlace.dimensionIds(Json.strings(where, "dimensions"));
        this.environments = Json.strings(where, "environments");
        this.seasons = Json.strings(where, "seasons");
        this.biomes = Json.strings(where, "biomes");
        this.structures = Json.strings(where, "structures");
        this.teams = Json.strings(where, "team");
        this.exceptTeams = Json.strings(except, "team");
        JsonObject standing = Json.optionalObject(except, "standing");
        this.exceptStanding = standing == null ? Standing.NONE : Standing.parse(standing);
    }

    public static ZoneScope read(JsonObject where, JsonObject except) { return new ZoneScope(where, except); }

    public boolean inDimension(Level level) { return dimensions.isEmpty() || CardPlace.inAny(dimensions, level); }

    public boolean covers(Level level, BlockPos pos) {
        if (!environments.isEmpty() && WorldWhere.outsideEnvironments(level, pos, environments)) { return false; }
        if (!seasons.isEmpty() && WorldWhere.outsideSeasons(level, "", seasons)) { return false; }
        if (!biomes.isEmpty() && WorldWhere.outsideBiomes(level, pos, biomes)) { return false; }
        return structures.isEmpty() || WorldWhere.inStructures(level, pos, structures, CardPlace.NEAR);
    }

    public boolean leavesAlone(Player player) {
        String team = player instanceof ServerPlayer served ? Standing.teamOf(served) : "";
        if (!teams.isEmpty() && !teams.contains(team)) { return true; }
        if (!exceptTeams.isEmpty() && exceptTeams.contains(team)) { return true; }
        return player instanceof ServerPlayer served && exceptStanding.any() && exceptStanding.met(served);
    }

    public boolean teamed() { return !teams.isEmpty(); }
}
