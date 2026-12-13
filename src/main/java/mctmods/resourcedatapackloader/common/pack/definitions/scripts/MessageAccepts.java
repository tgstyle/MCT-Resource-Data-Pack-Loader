package mctmods.resourcedatapackloader.common.pack.definitions.scripts;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class MessageAccepts {
    private static final String LENGTH = "length";
    private static final List<String> RANGE_KEYS = Arrays.asList("min", "max");
    private final Map<String, Rule> rules = new LinkedHashMap<>();

    private MessageAccepts() {}

    @Nullable public static MessageAccepts read(ResourceLocation owner, JsonElement element) {
        if (!element.isJsonObject()) {
            ContentLog.LOGGER.error("{}: accepts must be an object of value name to rule, ignoring the entry", owner);
            return null;
        }
        MessageAccepts accepts = new MessageAccepts();
        for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) {
            Rule rule = rule(owner, entry.getKey(), entry.getValue());
            if (rule == null) { return null; }
            accepts.rules.put(entry.getKey(), rule);
        }
        return accepts;
    }

    public boolean check(Map<String, Object> values) {
        if (values.size() != rules.size()) { return false; }
        for (Map.Entry<String, Rule> entry : rules.entrySet()) {
            Object value = values.get(entry.getKey());
            if (value == null || !entry.getValue().accepts(value)) { return false; }
        }
        return true;
    }

    @Nullable private static Rule rule(ResourceLocation owner, String name, JsonElement element) {
        if (element.isJsonArray()) { return listed(owner, name, element.getAsJsonArray()); }
        if (!element.isJsonObject()) {
            ContentLog.LOGGER.error("{}: accepts '{}' must be a list or an object with min and max or length, ignoring the entry", owner, name);
            return null;
        }
        JsonObject object = element.getAsJsonObject();
        if (object.has(LENGTH)) { return length(owner, name, object); }
        return range(owner, name, object);
    }

    @Nullable private static Rule listed(ResourceLocation owner, String name, JsonArray array) {
        List<Object> allowed = new ArrayList<>();
        for (JsonElement item : array) {
            Object value = item.isJsonPrimitive() ? plain(item.getAsJsonPrimitive()) : null;
            if (!(value instanceof String) && !(value instanceof Double)) {
                ContentLog.LOGGER.error("{}: accepts '{}' lists only texts and numbers, ignoring the entry", owner, name);
                return null;
            }
            allowed.add(value);
        }
        if (allowed.isEmpty()) {
            ContentLog.LOGGER.error("{}: accepts '{}' lists nothing, ignoring the entry", owner, name);
            return null;
        }
        return new Rule(allowed, 0.0D, 0.0D, -1);
    }

    @Nullable private static Rule length(ResourceLocation owner, String name, JsonObject object) {
        Json.unknownKeys(object, "accepts " + name, Collections.singletonList(LENGTH));
        JsonElement value = object.get(LENGTH);
        Object number = value.isJsonPrimitive() ? plain(value.getAsJsonPrimitive()) : null;
        if (!(number instanceof Double) || (Double) number < 1.0D || (Double) number != Math.floor((Double) number) || (Double) number > Integer.MAX_VALUE) {
            ContentLog.LOGGER.error("{}: accepts '{}' needs a length that is a whole number of 1 or more, ignoring the entry", owner, name);
            return null;
        }
        return new Rule(null, 0.0D, 0.0D, ((Double) number).intValue());
    }

    @Nullable private static Rule range(ResourceLocation owner, String name, JsonObject object) {
        Json.unknownKeys(object, "accepts " + name, RANGE_KEYS);
        Object min = object.has("min") && object.get("min").isJsonPrimitive() ? plain(object.get("min").getAsJsonPrimitive()) : null;
        Object max = object.has("max") && object.get("max").isJsonPrimitive() ? plain(object.get("max").getAsJsonPrimitive()) : null;
        if (!(min instanceof Double) || !(max instanceof Double) || (Double) min > (Double) max) {
            ContentLog.LOGGER.error("{}: accepts '{}' needs a min and a max that are numbers with min at most max, or a length, ignoring the entry", owner, name);
            return null;
        }
        return new Rule(null, (Double) min, (Double) max, -1);
    }

    @Nullable public static Object plain(JsonPrimitive primitive) {
        if (primitive.isString()) { return primitive.getAsString(); }
        if (primitive.isBoolean()) { return primitive.getAsBoolean(); }
        double number = primitive.getAsDouble();
        return Double.isNaN(number) || Double.isInfinite(number) ? null : number;
    }

    private static final class Rule {
        @Nullable private final List<Object> allowed;
        private final double min;
        private final double max;
        private final int length;

        private Rule(@Nullable List<Object> allowed, double min, double max, int length) {
            this.allowed = allowed;
            this.min = min;
            this.max = max;
            this.length = length;
        }

        private boolean accepts(Object value) {
            if (allowed != null) { return allowed.contains(value); }
            if (length >= 0) { return value instanceof String && ((String) value).length() <= length; }
            return value instanceof Double && (Double) value >= min && (Double) value <= max;
        }
    }
}
