package mctmods.resourcedatapackloader.common.util.dimension;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public final class WhereRule {
    public static final List<String> KEYS = List.of("dimensions", "environments", "seasons", "biomes", "structures");
    public static final WhereRule ANYWHERE = new WhereRule(new JsonObject());
    private final JsonObject source;
    private final List<String> dimensions;
    private final List<String> environments;
    private final List<String> seasons;
    private final List<String> biomes;
    private final List<String> structures;

    private WhereRule(JsonObject json) {
        this.source = json;
        this.dimensions = CardPlace.dimensionIds(Json.strings(json, "dimensions"));
        this.environments = Json.strings(json, "environments");
        this.seasons = Json.strings(json, "seasons");
        this.biomes = Json.strings(json, "biomes");
        this.structures = Json.strings(json, "structures");
    }

    public static WhereRule parse(JsonObject json) { return new WhereRule(json); }

    public static WhereRule parseMember(JsonObject json, String member) {
        JsonObject where = Json.optionalObject(json, member);
        if (where == null) { return ANYWHERE; }
        Json.unknownKeys(where, member, KEYS);
        return new WhereRule(where);
    }

    public JsonObject source() { return source; }

    public boolean anywhere() { return source.size() == 0; }

    public boolean met(Level level, @Nullable BlockPos pos) {
        if (!dimensions.isEmpty() && WorldWhere.outsideDimensions(level, dimensions)) { return false; }
        if (!seasons.isEmpty() && WorldWhere.outsideSeasons(level, "", seasons)) { return false; }
        if (environments.isEmpty() && biomes.isEmpty() && structures.isEmpty()) { return true; }
        if (pos == null) { return false; }
        if (!environments.isEmpty() && WorldWhere.outsideEnvironments(level, pos, environments)) { return false; }
        if (!biomes.isEmpty() && WorldWhere.outsideBiomes(level, pos, biomes)) { return false; }
        return structures.isEmpty() || WorldWhere.inStructures(level, pos, structures, CardPlace.NEAR);
    }
}
