package mctmods.resourcedatapackloader.core.util.json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

public final class Placeholders {
    private Placeholders() {}

    public static final class Fields extends LinkedHashMap<String, String> {
        private final Map<String, JsonPrimitive> typed = new HashMap<>();

        public void put(String name, JsonPrimitive value) {
            put(name, value.getAsString());
            if (!value.isString()) { typed.put(name, value); }
        }

        @Nullable JsonPrimitive typed(String name) { return typed.get(name); }
    }

    @Nullable public static JsonElement fill(JsonElement template, Map<String, String> fields, String prefix) {
        List<String> unknown = new ArrayList<>();
        JsonElement filled = copy(template, pattern(prefix), fields, unknown);
        return unknown.isEmpty() ? filled : null;
    }

    @Nullable public static String fill(String text, Map<String, String> fields, String prefix) {
        List<String> unknown = new ArrayList<>();
        String filled = replace(text, pattern(prefix), fields, unknown);
        return unknown.isEmpty() ? filled : null;
    }

    public static List<String> unknown(JsonElement template, Map<String, String> fields, String prefix) {
        List<String> unknown = new ArrayList<>();
        copy(template, pattern(prefix), fields, unknown);
        return unknown;
    }

    private static Pattern pattern(String prefix) { return Pattern.compile("\\{" + Pattern.quote(prefix) + "\\.([A-Za-z0-9_.\\-]+)}"); }

    @Nullable private static JsonPrimitive typedValue(String text, Pattern pattern, Map<String, String> fields) {
        if (!(fields instanceof Fields)) { return null; }
        Matcher matcher = pattern.matcher(text);
        return matcher.matches() ? ((Fields) fields).typed(matcher.group(1)) : null;
    }

    private static String replace(String text, Pattern pattern, Map<String, String> fields, List<String> unknown) {
        Matcher matcher = pattern.matcher(text);
        StringBuffer out = new StringBuffer();
        while (matcher.find()) {
            String value = fields.get(matcher.group(1));
            if (value == null) { unknown.add(matcher.group(1)); }
            matcher.appendReplacement(out, Matcher.quoteReplacement(value == null ? matcher.group() : value));
        }
        matcher.appendTail(out);
        return out.toString();
    }

    private static JsonElement copy(JsonElement template, Pattern pattern, Map<String, String> fields, List<String> unknown) {
        if (template.isJsonObject()) {
            JsonObject out = new JsonObject();
            for (Map.Entry<String, JsonElement> entry : template.getAsJsonObject().entrySet()) { out.add(replace(entry.getKey(), pattern, fields, unknown), copy(entry.getValue(), pattern, fields, unknown)); }
            return out;
        }
        if (template.isJsonArray()) {
            JsonArray out = new JsonArray();
            for (JsonElement entry : template.getAsJsonArray()) { out.add(copy(entry, pattern, fields, unknown)); }
            return out;
        }
        if (template.isJsonPrimitive() && template.getAsJsonPrimitive().isString()) {
            JsonPrimitive typed = typedValue(template.getAsString(), pattern, fields);
            return typed != null ? typed : new JsonPrimitive(replace(template.getAsString(), pattern, fields, unknown));
        }
        return template.isJsonNull() ? JsonNull.INSTANCE : template;
    }
}
