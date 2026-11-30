package mctmods.resourcedatapackloader.core.util.json;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class JsonDimensions {
    private JsonDimensions() {}

    public static List<Integer> ids(JsonArray array, String key) {
        List<Integer> values = new ArrayList<>(array.size());
        for (JsonElement entry : array) {
            Integer id = id(entry, key);
            if (id != null) { values.add(id); }
        }
        return values;
    }

    public static Set<Integer> set(JsonObject json, String key) {
        Set<Integer> values = new LinkedHashSet<>();
        for (String named : Json.strings(json, key)) {
            Integer id = id(named, key);
            if (id != null) { values.add(id); }
        }
        return values;
    }

    @Nullable public static Integer id(JsonElement entry, String key) {
        if (!entry.isJsonPrimitive()) {
            ContentLog.LOGGER.error("{}: key '{}' lists {}, which is not a dimension id or name, so it is ignored", Json.where(), key, entry);
            return null;
        }
        if (entry.getAsJsonPrimitive().isNumber()) { return entry.getAsInt(); }
        return id(entry.getAsString(), key);
    }

    @Nullable public static Integer id(String text, String key) {
        String named = text.trim();
        try { return Integer.parseInt(named); }
        catch (NumberFormatException notNumber) {
            DimensionDef def = ContentDimensions.all().get(new ResourceLocation(named));
            if (def != null) { return def.id; }
            ContentLog.LOGGER.error("{}: key '{}' lists '{}', which is neither a dimension id nor the name of a dimension file, so it is ignored", Json.where(), key, text);
            return null;
        }
    }
}
