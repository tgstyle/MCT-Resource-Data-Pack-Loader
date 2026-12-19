package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import javax.annotation.Nullable;

public final class ArgSpec {
    private static final List<String> KINDS = Collections.unmodifiableList(Arrays.asList("stack", "ingredient", "fluid", "blockstate", "block", "crafting", "int", "long", "float", "string", "boolean", "enum", "entity", "entity_predicate", "predicate", "pattern", "each", "stages", "null"));
    private static final List<String> NUMBERS = Collections.unmodifiableList(Arrays.asList("int", "long", "float"));
    private static final String NULL = "null";
    private static final String FIELD = "field";
    private static final String DEFAULT = "?=";
    private static final List<String> OBJECT_KEYS = Collections.unmodifiableList(Arrays.asList("name", "kind", "class", "args", "optional"));
    private static final String EACH = "each";
    private static final String LIST = "list:";
    private static final String MAP = "map:";
    private static final String LOOKUP = "lookup";
    private static final String REGISTRY = "registry";
    private final String name;
    private final String kind;
    @Nullable private final ArgSpec element;
    @Nullable private final ArgSpec key;
    @Nullable private final CallSpec object;
    @Nullable private final String lookup;
    private final boolean optional;
    @Nullable private final JsonElement fallback;
    @Nullable private final NumberRange range;

    private ArgSpec(String name, String kind, @Nullable ArgSpec element, @Nullable CallSpec object, @Nullable String lookup, boolean optional) { this(name, kind, element, null, object, lookup, optional); }

    private ArgSpec(String name, String kind, @Nullable ArgSpec element, @Nullable ArgSpec key, @Nullable CallSpec object, @Nullable String lookup, boolean optional) { this(name, kind, element, key, object, lookup, optional, null); }

    private ArgSpec(String name, String kind, @Nullable ArgSpec element, @Nullable ArgSpec key, @Nullable CallSpec object, @Nullable String lookup, boolean optional, @Nullable JsonElement fallback) { this(name, kind, element, key, object, lookup, optional, fallback, null); }

    private ArgSpec(String name, String kind, @Nullable ArgSpec element, @Nullable ArgSpec key, @Nullable CallSpec object, @Nullable String lookup, boolean optional, @Nullable JsonElement fallback, @Nullable NumberRange range) {
        this.range = range;
        this.fallback = fallback;
        this.optional = optional;
        this.key = key;
        this.name = name;
        this.kind = kind;
        this.element = element;
        this.object = object;
        this.lookup = lookup;
    }

    @Nullable public static ArgSpec read(String owner, String part, int index, JsonElement element) {
        ArgSpec spec = parse(element);
        if (spec != null) { return spec; }
        String text = element.isJsonPrimitive() ? element.getAsString() : element.toString();
        ContentLog.LOGGER.error("{}: argument {} '{}' is not name:kind, ignoring the bridge's {}", owner, index, text, part);
        return null;
    }

    @Nullable static ArgSpec parse(JsonElement element) {
        if (Json.isString(element)) { return fromText(element.getAsString().trim()); }
        if (element.isJsonObject()) { return fromObject(element.getAsJsonObject()); }
        return null;
    }

    @Nullable private static ArgSpec fromText(String text) {
        Matcher found = NumberRange.SUFFIX.matcher(text);
        if (!found.find()) { return unranged(text); }
        NumberRange range = NumberRange.of(found);
        ArgSpec spec = range == null ? null : unranged(text.substring(0, found.start()).trim());
        return spec == null ? null : spec.ranged(range);
    }

    @Nullable private ArgSpec ranged(NumberRange limit) {
        if (!NUMBERS.contains(kind) || element != null) { return null; }
        if (fallback != null && !fallback.isJsonNull() && !(fallback.getAsJsonPrimitive().isNumber() && limit.contains(fallback.getAsDouble()))) { return null; }
        return new ArgSpec(name, kind, null, null, null, lookup, optional, fallback, limit);
    }

    @Nullable private static ArgSpec unranged(String text) {
        int fallbackAt = text.indexOf(DEFAULT);
        if (fallbackAt >= 0) { return withFallback(text.substring(0, fallbackAt), text.substring(fallbackAt + DEFAULT.length()).trim()); }
        boolean optional = text.endsWith("?");
        String body = optional ? text.substring(0, text.length() - 1) : text;
        int colon = body.indexOf(':');
        if (colon <= 0 || body.indexOf('?') >= 0) { return null; }
        String name = body.substring(0, colon).trim();
        String kind = body.substring(colon + 1).trim();
        return NULL.equals(kind) ? withFallback(name + ":" + kind, NULL) : ofKind(name, kind, optional);
    }

    @Nullable private static ArgSpec withFallback(String head, String literal) {
        int colon = head.indexOf(':');
        if (colon <= 0 || head.indexOf('?') >= 0) { return null; }
        ArgSpec plain = ofKind(head.substring(0, colon).trim(), head.substring(colon + 1).trim(), true);
        if (plain == null || plain.key != null || plain.object != null) { return null; }
        JsonElement value;
        try { value = new JsonParser().parse(literal); }
        catch (JsonParseException ex) { return null; }
        boolean fits = plain.element != null ? value.isJsonArray() : value.isJsonNull() || value.isJsonPrimitive();
        if (!fits || NULL.equals(plain.kind) && !value.isJsonNull()) { return null; }
        return new ArgSpec(plain.name, plain.kind, plain.element, null, null, plain.lookup, true, value);
    }

    @Nullable private static ArgSpec ofKind(String name, String kind, boolean optional) {
        if (KINDS.contains(kind)) { return new ArgSpec(name, kind, null, null, null, optional); }
        if (kind.startsWith(EACH + ".")) {
            String path = kind.substring(EACH.length() + 1).trim();
            return path.isEmpty() ? null : new ArgSpec(name, EACH, null, null, path, optional);
        }
        if (kind.startsWith(LIST)) {
            ArgSpec inner = ofKind(name, kind.substring(LIST.length()), false);
            return inner == null ? null : new ArgSpec(name, "list", inner, null, null, optional);
        }
        if (kind.startsWith(MAP)) { return mapOf(name, kind.substring(MAP.length()), optional); }
        if (kind.startsWith(LOOKUP + ":")) {
            String target = kind.substring(LOOKUP.length() + 1);
            int dot = target.lastIndexOf('.');
            return dot > 0 && dot < target.length() - 1 ? new ArgSpec(name, LOOKUP, null, null, target, optional) : null;
        }
        if (kind.startsWith(REGISTRY + ":")) {
            String target = kind.substring(REGISTRY.length() + 1);
            return target.indexOf('.') > 0 ? new ArgSpec(name, REGISTRY, null, null, target, optional) : null;
        }
        if (kind.startsWith(FIELD + ":")) {
            String target = kind.substring(FIELD.length() + 1);
            return target.indexOf('.') > 0 ? new ArgSpec(name, FIELD, null, null, target, optional) : null;
        }
        return null;
    }

    @Nullable private static ArgSpec mapOf(String name, String rest, boolean optional) {
        int colon = rest.indexOf(':');
        if (colon <= 0) { return null; }
        ArgSpec keySpec = ofKind(name, rest.substring(0, colon), false);
        String valueText = rest.substring(colon + 1);
        int equals = valueText.indexOf('=');
        ArgSpec valueSpec = equals < 0 ? ofKind(name, valueText, false) : withFallback(name + ":" + valueText.substring(0, equals), valueText.substring(equals + 1).trim());
        if (keySpec == null || valueSpec == null || keySpec.element != null || keySpec.lookup != null) { return null; }
        return new ArgSpec(name, "map", valueSpec, keySpec, null, null, optional);
    }

    @Nullable private static ArgSpec fromObject(JsonObject json) {
        String name = Json.text(json.get("name"));
        String kind = Json.text(json.get("kind"));
        String target = Json.text(json.get("class"));
        boolean many = "objects".equals(kind);
        if (name == null || name.trim().isEmpty() || !many && !"object".equals(kind) || target == null || target.trim().isEmpty()) { return null; }
        List<ArgSpec> args = new ArrayList<>();
        if (json.has("args")) {
            if (!json.get("args").isJsonArray()) { return null; }
            JsonArray array = json.getAsJsonArray("args");
            for (JsonElement entry : array) {
                ArgSpec arg = parse(entry);
                if (arg == null) { return null; }
                args.add(arg);
            }
        }
        Json.unknownKeys(json, "argument", OBJECT_KEYS);
        boolean optional = Json.getBoolean(json, "optional", false);
        ArgSpec one = new ArgSpec(name.trim(), "object", null, CallSpec.constructing(target.trim(), args), null, !many && optional);
        return many ? new ArgSpec(name.trim(), "list", one, null, null, optional) : one;
    }

    public boolean optional() { return optional; }

    @Nullable public JsonElement fallback() { return fallback; }

    @Nullable NumberRange range() { return range; }

    public String name() { return name; }

    public String kind() { return kind; }

    @Nullable public ArgSpec element() { return element; }

    @Nullable public ArgSpec key() { return key; }

    @Nullable public CallSpec object() { return object; }

    @Nullable public String lookup() { return lookup; }
}
