package mctmods.resourcedatapackloader.common.util.dimension;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public final class PlaceScope {
    public static final List<String> KEYS = List.of("dimensions", "environments");
    public static final PlaceScope ANYWHERE = new PlaceScope(List.of(), List.of());
    public final List<String> dimensions;
    public final List<String> environments;

    private PlaceScope(List<String> dimensions, List<String> environments) {
        this.dimensions = dimensions;
        this.environments = environments;
    }

    public static PlaceScope parse(JsonObject json) {
        List<String> dimensions = CardPlace.dimensionIds(Json.names(json, "dimensions"));
        List<String> environments = Collections.unmodifiableList(Json.names(json, "environments"));
        return dimensions.isEmpty() && environments.isEmpty() ? ANYWHERE : new PlaceScope(dimensions, environments);
    }

    public boolean anywhere() { return dimensions.isEmpty() && environments.isEmpty(); }

    public boolean met(@Nullable Level level, @Nullable BlockPos pos) {
        if (level == null || anywhere()) { return true; }
        if (!dimensions.isEmpty() && WorldWhere.outsideDimensions(level, dimensions)) { return false; }
        if (environments.isEmpty()) { return true; }
        if (pos != null) { return !WorldWhere.outsideEnvironments(level, pos, environments); }
        return !Collections.disjoint(environments, ContentEnvironments.active(level.dimension().identifier()));
    }
}
