package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.core.rhino.NativeObject;
import mctmods.resourcedatapackloader.core.rhino.ScriptableObject;
import mctmods.resourcedatapackloader.core.rhino.Undefined;
import mctmods.resourcedatapackloader.core.rhino.Wrapper;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

final class GeneratorScript {
    private static final String MATCH = "match";
    private static final Object FAILED = new Object();

    private GeneratorScript() {}

    static Map<String, JsonElement> produce(GeneratorFile file, Map<String, String> match) {
        if (file.script() == null) { return Collections.emptyMap(); }
        ScriptEngine.prepare();
        NativeObject bound = new NativeObject();
        for (Map.Entry<String, String> entry : match.entrySet()) { ScriptableObject.putProperty(bound, entry.getKey(), entry.getValue()); }
        Map<String, Object> bindings = new HashMap<>();
        bindings.put(MATCH, bound);
        Object result = unwrapped(ScriptEngine.result(file.script(), bindings, FAILED));
        if (result == FAILED || result == null || Undefined.isUndefined(result)) { return Collections.emptyMap(); }
        if (!(result instanceof Map)) {
            ContentLog.LOGGER.error("Generator {} script returned something other than an object of path to json, writing nothing", file.id());
            return Collections.emptyMap();
        }
        Map<String, JsonElement> found = new LinkedHashMap<>();
        for (Map.Entry<?, ?> entry : ((Map<?, ?>) result).entrySet()) {
            String path = String.valueOf(entry.getKey());
            JsonElement json = json(entry.getValue());
            if (json == null || GeneratorFile.unwritable(path, json, file.layout() != null)) {
                ContentLog.LOGGER.error("Generator {} script wrote '{}', which is not assets/<namespace>/<folder>/<name>.json or data/<namespace>/<folder>/<name>.json with a json value, or a text value in a folder that takes text, writing nothing", file.id(), path);
                return Collections.emptyMap();
            }
            if (!file.readsFolderOf(path)) {
                ContentLog.LOGGER.error("Generator {} script wrote '{}', which the {} pass of this generator does not read, refusing the path", file.id(), path, file.pass());
                continue;
            }
            found.put(path, json);
        }
        return found;
    }

    @Nullable private static Object unwrapped(@Nullable Object value) { return value instanceof Wrapper wrapper ? wrapper.unwrap() : value; }

    @Nullable private static JsonElement json(@Nullable Object raw) {
        Object value = unwrapped(raw);
        return switch (value) {
            case null -> JsonNull.INSTANCE;
            case Boolean flag -> new JsonPrimitive(flag);
            case CharSequence text -> new JsonPrimitive(text.toString());
            case Number number -> number(number.doubleValue());
            case List<?> items -> array(items);
            case Map<?, ?> entries -> object(entries);
            default -> Undefined.isUndefined(value) ? JsonNull.INSTANCE : null;
        };
    }

    @Nullable private static JsonElement array(List<?> items) {
        JsonArray array = new JsonArray();
        for (Object item : items) {
            JsonElement element = json(item);
            if (element == null) { return null; }
            array.add(element);
        }
        return array;
    }

    @Nullable private static JsonElement object(Map<?, ?> entries) {
        JsonObject object = new JsonObject();
        for (Map.Entry<?, ?> entry : entries.entrySet()) {
            JsonElement element = json(entry.getValue());
            if (element == null) { return null; }
            object.add(String.valueOf(entry.getKey()), element);
        }
        return object;
    }

    private static JsonPrimitive number(double value) { return value == Math.rint(value) && Math.abs(value) < Long.MAX_VALUE ? new JsonPrimitive((long) value) : new JsonPrimitive(value); }
}
