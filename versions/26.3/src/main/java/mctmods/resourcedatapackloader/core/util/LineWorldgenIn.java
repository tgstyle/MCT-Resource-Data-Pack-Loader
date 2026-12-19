package mctmods.resourcedatapackloader.core.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;

public final class LineWorldgenIn {
    private LineWorldgenIn() {}

    @Nullable public static JsonObject worldgenIn(String path) { return worldgenIn(Identifier.withDefaultNamespace(path)); }

    @Nullable public static JsonObject worldgenIn(Identifier at) {
        JsonObject json = GameData.json(at);
        if (json == null || !at.getPath().startsWith(LineCompat.NOISE_SETTINGS)) { return json; }
        JsonElement rule = json.remove("material_rule");
        if (rule != null) { json.add("surface_rule", inlineRule(rule)); }
        JsonElement router = json.get("noise_router");
        if (router != null && router.isJsonObject() && router.getAsJsonObject().has("final_density")) { router.getAsJsonObject().add("final_density", inlined(router.getAsJsonObject().get("final_density"), "worldgen/density_function/")); }
        return json;
    }

    private static JsonElement inlineRule(JsonElement element) {
        JsonElement rule = inlined(element, "worldgen/material_rule/");
        if (!rule.isJsonObject()) { return rule; }
        JsonObject object = rule.getAsJsonObject();
        if (object.has("sequence") && object.get("sequence").isJsonArray()) {
            JsonArray steps = object.getAsJsonArray("sequence");
            for (int index = 0; index < steps.size(); index++) { steps.set(index, inlineRule(steps.get(index))); }
        }
        if (object.has("if_true")) { object.add("if_true", inlineCondition(object.get("if_true"))); }
        if (object.has("then_run")) { object.add("then_run", inlineRule(object.get("then_run"))); }
        return object;
    }

    private static JsonElement inlineCondition(JsonElement element) {
        JsonElement condition = inlined(element, "worldgen/material_condition/");
        if (condition.isJsonObject() && condition.getAsJsonObject().has("invert")) { condition.getAsJsonObject().add("invert", inlineCondition(condition.getAsJsonObject().get("invert"))); }
        return condition;
    }

    private static JsonElement inlined(JsonElement element, String folder) {
        if (!element.isJsonPrimitive() || !element.getAsJsonPrimitive().isString()) { return element; }
        Identifier id = Identifier.tryParse(element.getAsString());
        if (id == null) { return element; }
        JsonObject found = GameData.json(Identifier.fromNamespaceAndPath(id.getNamespace(), folder + id.getPath() + ".json"));
        return found == null ? element : found;
    }
}
