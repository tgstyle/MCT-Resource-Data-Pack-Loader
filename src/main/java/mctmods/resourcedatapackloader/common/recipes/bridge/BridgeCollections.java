package mctmods.resourcedatapackloader.common.recipes.bridge;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

final class BridgeCollections {
    private static final ArgSpec INGREDIENT = ArgSpec.parse(new JsonPrimitive("key:ingredient"));

    private BridgeCollections() {}

    @Nullable static Object pattern(ArgSpec spec, JsonElement value, String where) {
        if (!value.isJsonObject() || INGREDIENT == null) { return BridgeArgs.bad(where, spec, value, "pattern", null); }
        JsonObject json = value.getAsJsonObject();
        JsonElement rows = json.get("rows");
        JsonElement key = json.get("key");
        if (rows == null || !rows.isJsonArray() || rows.getAsJsonArray().size() == 0 || key == null || !key.isJsonObject()) { return BridgeArgs.bad(where, spec, value, "pattern", null); }
        List<Object> built = new ArrayList<>();
        for (JsonElement row : rows.getAsJsonArray()) {
            if (!row.isJsonPrimitive() || !row.getAsJsonPrimitive().isString()) { return BridgeArgs.bad(where, spec, value, "pattern", null); }
            built.add(row.getAsString());
        }
        for (Map.Entry<String, JsonElement> entry : key.getAsJsonObject().entrySet()) {
            if (entry.getKey().length() != 1) { return BridgeArgs.bad(where, spec, value, "pattern", null); }
            Object ingredient = BridgeArgs.build(INGREDIENT, entry.getValue(), Object.class, where);
            if (ingredient == null) { return null; }
            built.add(entry.getKey().charAt(0));
            built.add(ingredient);
        }
        return built.toArray();
    }

    @Nullable static Object map(ArgSpec spec, JsonElement value, String where) {
        ArgSpec keySpec = spec.key();
        ArgSpec valueSpec = spec.element();
        if (keySpec == null || valueSpec == null) { return BridgeArgs.bad(where, spec, value, "map", null); }
        Map<Object, Object> built = new LinkedHashMap<>();
        if (value.isJsonObject()) {
            for (Map.Entry<String, JsonElement> entry : value.getAsJsonObject().entrySet()) {
                if (rejects(built, keySpec, new JsonPrimitive(entry.getKey()), valueSpec, orDefault(valueSpec, entry.getValue()), where)) { return null; }
            }
            return built;
        }
        if (!value.isJsonArray()) { return BridgeArgs.bad(where, spec, value, BridgeArgs.kindText(spec), null); }
        JsonArray pairs = value.getAsJsonArray();
        for (JsonElement pair : pairs) {
            int size = pair.isJsonArray() ? pair.getAsJsonArray().size() : 0;
            if (size != 2 && !(size == 1 && valueSpec.fallback() != null)) { return BridgeArgs.bad(where, spec, value, BridgeArgs.kindText(spec), null); }
            JsonArray two = pair.getAsJsonArray();
            if (rejects(built, keySpec, two.get(0), valueSpec, size == 2 ? orDefault(valueSpec, two.get(1)) : valueSpec.fallback(), where)) { return null; }
        }
        return built;
    }

    private static JsonElement orDefault(ArgSpec valueSpec, JsonElement given) {
        JsonElement fallback = valueSpec.fallback();
        return given.isJsonNull() && fallback != null ? fallback : given;
    }

    private static boolean rejects(Map<Object, Object> into, ArgSpec keySpec, JsonElement key, ArgSpec valueSpec, JsonElement value, String where) {
        Object builtKey = BridgeArgs.build(keySpec, key, Object.class, where);
        Object builtValue = builtKey == null ? null : BridgeArgs.build(valueSpec, value, Object.class, where);
        if (builtValue == null) { return true; }
        into.put(builtKey, builtValue);
        return false;
    }
}
