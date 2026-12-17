package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

final class AstralConstellationBuilder {
    static final String PREFIX = "astralsorcery.constellation.";
    static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("type", "name", "color", "stars", "connections", "phases", "signature"));
    private static final String PHASE = "hellfirepvp.astralsorcery.common.constellation.MoonPhase";
    private static final List<String> TYPES = Collections.unmodifiableList(Arrays.asList("major", "weak", "minor"));
    private static final List<String> OWNERS = Collections.unmodifiableList(Arrays.asList(AstralConstellationLists.BASE + "$Major", AstralConstellationLists.BASE + "$Weak", AstralConstellationLists.BASE + "$Minor"));
    private static final int[] COLORS = {0x2843CC, 0x432CB0, 0x5D197F};
    private static final int MINOR = 2;
    private static final int SIDE = 30;
    private static final Pattern NAME = Pattern.compile("[a-z0-9_]+");

    private AstralConstellationBuilder() {}

    @Nullable static Object build(JsonObject entry, String where) throws ReflectiveOperationException {
        int type = TYPES.indexOf(Json.text(entry, "type", ""));
        String name = Json.text(entry, "name", "");
        if (type < 0) { return AdapterJson.fail(where, "type must be one of " + TYPES); }
        if (!NAME.matcher(name).matches()) { return AdapterJson.fail(where, "name must be lowercase letters, digits and underscores"); }
        if (AstralConstellationLists.byName(PREFIX + name) != null) { return AdapterJson.fail(where, "constellation " + PREFIX + name + " already exists"); }
        Integer rgb = color(entry, where, COLORS[type]);
        Object phases = phases(entry, where, type);
        List<int[]> stars = points(entry, "stars", 2, where);
        List<int[]> links = points(entry, "connections", 4, where);
        if (rgb == null || phases == null || stars == null || links == null) { return null; }
        if (links.isEmpty()) { return AdapterJson.fail(where, "connections must not be empty"); }
        for (int[] link : links) {
            if (link[0] == link[2] && link[1] == link[3]) { return AdapterJson.fail(where, "a connection joins two different stars"); }
        }
        Class<?> owner = AdapterReflect.type(OWNERS.get(type));
        Object made = type == MINOR ? AdapterReflect.create(owner, name, new Color(rgb), phases) : AdapterReflect.create(owner, name, new Color(rgb));
        AdapterReflect.access(AdapterReflect.type(AstralConstellationLists.BASE), "name").set(made, PREFIX + name);
        Map<Integer, Object> placed = new HashMap<>();
        for (int[] star : stars) { star(made, placed, star[0], star[1]); }
        for (int[] link : links) { AdapterReflect.call(made, "addConnection", star(made, placed, link[0], link[1]), star(made, placed, link[2], link[3])); }
        return made;
    }

    @Nullable static List<Object> signature(JsonObject entry, String where) throws ReflectiveOperationException {
        List<Object> handles = new ArrayList<>();
        if (!entry.has("signature")) { return handles; }
        JsonElement held = entry.get("signature");
        if (!held.isJsonArray()) { return AdapterJson.fail(where, "signature must be a list of ingredient texts"); }
        for (JsonElement each : held.getAsJsonArray()) {
            Object handle = Json.isString(each) ? AstralAltarBuilder.handle(each.getAsString(), where) : AdapterJson.fail(where, "a signature entry must be ingredient text");
            if (handle == null) { return null; }
            handles.add(handle);
        }
        return handles;
    }

    private static Object star(Object made, Map<Integer, Object> placed, int x, int y) throws ReflectiveOperationException {
        Object held = placed.get(x * SIDE + y);
        if (held == null) {
            held = AdapterReflect.call(made, "addStar", x, y);
            placed.put(x * SIDE + y, held);
        }
        return held;
    }

    @Nullable private static Integer color(JsonObject entry, String where, int fallback) {
        if (!entry.has("color")) { return fallback; }
        String text = Json.text(entry.get("color"));
        if (text == null) { return AdapterJson.whole(entry, "color", where, 0, 0xFFFFFF); }
        try {
            int value = Integer.decode(text.trim());
            return value >= 0 && value <= 0xFFFFFF ? Integer.valueOf(value) : AdapterJson.<Integer>fail(where, "color must be from 0 to 0xFFFFFF");
        }
        catch (NumberFormatException ex) { return AdapterJson.fail(where, "color must be a whole number or text like 0xE01903"); }
    }

    @Nullable private static Object phases(JsonObject entry, String where, int type) throws ReflectiveOperationException {
        Class<?> phase = AdapterReflect.type(PHASE);
        List<Object> found = new ArrayList<>();
        if (entry.has("phases")) {
            JsonElement held = entry.get("phases");
            if (type != MINOR || !held.isJsonArray()) { return AdapterJson.fail(where, "phases is a list for minor constellations only"); }
            for (JsonElement each : held.getAsJsonArray()) {
                Object one = named(phase, Json.text(each));
                if (one == null) { return AdapterJson.fail(where, "phase " + each + " is unknown, use " + Arrays.toString(phase.getEnumConstants())); }
                found.add(one);
            }
        }
        if (type == MINOR && found.isEmpty()) { return AdapterJson.fail(where, "a minor constellation needs at least one phase"); }
        Object out = Array.newInstance(phase, found.size());
        for (int i = 0; i < found.size(); i++) { Array.set(out, i, found.get(i)); }
        return out;
    }

    @Nullable private static Object named(Class<?> type, @Nullable String name) {
        for (Object each : type.getEnumConstants()) {
            if (each.toString().equalsIgnoreCase(name == null ? "" : name.trim())) { return each; }
        }
        return null;
    }

    @Nullable private static List<int[]> points(JsonObject entry, String member, int width, String where) {
        List<int[]> out = new ArrayList<>();
        if (!entry.has(member)) { return out; }
        JsonElement held = entry.get(member);
        if (!held.isJsonArray()) { return AdapterJson.fail(where, member + " must be a list"); }
        for (JsonElement each : held.getAsJsonArray()) {
            int[] row = row(each, width);
            if (row == null) { return AdapterJson.fail(where, member + " entries must be lists of " + width + " whole numbers from 0 to " + (SIDE - 1)); }
            out.add(row);
        }
        return out;
    }

    @Nullable private static int[] row(JsonElement each, int width) {
        if (!each.isJsonArray() || each.getAsJsonArray().size() != width) { return null; }
        int[] row = new int[width];
        for (int i = 0; i < width; i++) {
            Integer value = Json.whole(each.getAsJsonArray().get(i), 0, SIDE - 1);
            if (value == null) { return null; }
            row[i] = value;
        }
        return row;
    }
}
