package mctmods.resourcedatapackloader.common.util.dimension;

import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class PlaceScope {
    public static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("dimensions", "environments"));
    public static final PlaceScope ANYWHERE = new PlaceScope(Collections.emptyList(), Collections.emptyList());
    public final List<String> dimensions;
    public final List<String> environments;

    private PlaceScope(List<String> dimensions, List<String> environments) {
        this.dimensions = dimensions;
        this.environments = environments;
    }

    public static PlaceScope parse(JsonObject json) {
        List<String> dimensions = Collections.unmodifiableList(Json.names(json, "dimensions"));
        List<String> environments = Collections.unmodifiableList(Json.names(json, "environments"));
        return dimensions.isEmpty() && environments.isEmpty() ? ANYWHERE : new PlaceScope(dimensions, environments);
    }

    public boolean anywhere() { return dimensions.isEmpty() && environments.isEmpty(); }

    public boolean met(@Nullable World world, @Nullable BlockPos pos) {
        if (world == null || anywhere()) { return true; }
        if (!dimensions.isEmpty() && !WorldWhere.inDimensions(world, dimensions)) { return false; }
        if (environments.isEmpty()) { return true; }
        if (pos != null) { return !WorldWhere.outsideEnvironments(world, pos, environments); }
        return !Collections.disjoint(environments, ContentEnvironments.active(world.provider.getDimension()));
    }
}
