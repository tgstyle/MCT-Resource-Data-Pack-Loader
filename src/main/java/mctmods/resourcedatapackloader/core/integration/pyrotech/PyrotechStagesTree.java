package mctmods.resourcedatapackloader.core.integration.pyrotech;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.Map;
import javax.annotation.Nullable;

public final class PyrotechStagesTree {
    public static final String STAGES = "com.codetaylor.mc.athenaeum.integration.gamestages.Stages";
    private static final String AND = "and";
    private static final String OR = "or";
    private static final String NOT = "not";

    private PyrotechStagesTree() {}

    @Nullable public static Object build(@Nullable JsonElement node, String where) throws ReflectiveOperationException {
        Class<?> stages = AdapterReflect.type(STAGES);
        if (Json.isString(node)) {
            String name = name(node, where);
            return name == null ? null : AdapterReflect.invoke(null, stages, AND, new Object[] {new Object[] {name}});
        }
        if (node == null || !node.isJsonObject() || node.getAsJsonObject().size() != 1) { return AdapterJson.fail(where, "stages must be a stage name or an object with exactly one of and, or, not"); }
        Map.Entry<String, JsonElement> only = node.getAsJsonObject().entrySet().iterator().next();
        String mode = only.getKey();
        if (NOT.equals(mode)) { return negate(stages, only.getValue(), where); }
        if (!AND.equals(mode) && !OR.equals(mode)) { return AdapterJson.fail(where, "stages key " + mode + " must be and, or or not"); }
        if (!only.getValue().isJsonArray() || only.getValue().getAsJsonArray().size() == 0) { return AdapterJson.fail(where, mode + " must be a non-empty list"); }
        JsonArray list = only.getValue().getAsJsonArray();
        Object[] parts = new Object[list.size()];
        for (int i = 0; i < parts.length; i++) {
            parts[i] = Json.isString(list.get(i)) ? name(list.get(i), where) : build(list.get(i), where);
            if (parts[i] == null) { return null; }
        }
        return AdapterReflect.invoke(null, stages, mode, new Object[] {parts});
    }

    @Nullable private static Object negate(Class<?> stages, JsonElement value, String where) throws ReflectiveOperationException {
        Object inner = Json.isString(value) ? name(value, where) : build(value, where);
        return inner == null ? null : AdapterReflect.invoke(null, stages, NOT, inner);
    }

    @Nullable private static String name(JsonElement node, String where) {
        String trimmed = node.getAsString().trim();
        return trimmed.isEmpty() ? AdapterJson.fail(where, "a stage name must not be empty") : trimmed;
    }
}
