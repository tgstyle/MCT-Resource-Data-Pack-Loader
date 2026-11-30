package mctmods.resourcedatapackloader.common.pack.definitions.zones;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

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
        this.dimensions = Json.strings(where, "dimensions");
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

    public boolean inDimension(int dimension) { return dimensions.isEmpty() || CardPlace.inAny(dimensions, dimension); }

    public boolean covers(World world, BlockPos pos) {
        if (!environments.isEmpty() && WorldWhere.outsideEnvironments(world, pos, environments)) { return false; }
        if (!seasons.isEmpty() && WorldWhere.outsideSeasons(world, "", seasons)) { return false; }
        if (!biomes.isEmpty() && WorldWhere.outsideBiomes(world, pos, biomes)) { return false; }
        return structures.isEmpty() || WorldWhere.inStructures(world, pos, structures, CardPlace.NEAR);
    }

    public boolean leavesAlone(EntityPlayer player) {
        if (!teams.isEmpty() && !teams.contains(Standing.teamOf(player))) { return true; }
        if (!exceptTeams.isEmpty() && exceptTeams.contains(Standing.teamOf(player))) { return true; }
        return exceptStanding.any() && exceptStanding.met(player);
    }

    public boolean teamed() { return !teams.isEmpty(); }
}
