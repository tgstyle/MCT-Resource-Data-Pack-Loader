package mctmods.resourcedatapackloader.core.util;

import static mctmods.resourcedatapackloader.core.util.IdNames.MINECRAFT;
import static mctmods.resourcedatapackloader.core.util.IdNames.bare;
import static mctmods.resourcedatapackloader.core.util.IdNames.namespaced;
import static mctmods.resourcedatapackloader.core.util.json.Json.isBoolean;
import static mctmods.resourcedatapackloader.core.util.json.Json.isString;
import static mctmods.resourcedatapackloader.core.util.json.Json.text;
import mctmods.resourcedatapackloader.core.util.json.JsonTree;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

public final class LineDown2641 {
    private static final int MIN_Y = -64;
    private static final int HEIGHT = 384;
    private static final int SEA_LEVEL = 63;
    private static final String TYPE = "type";
    private static final String ELEMENT_TYPE = "element_type";
    private static final String BASE_BLOCK = "base_block";
    private static final String DRIPSTONE = MINECRAFT + "dripstone_block";
    private static final List<String> COORDINATES = List.of("from_coordinate", "to_coordinate");
    private static final Set<String> POOL_ELEMENTS = Set.of("single_pool_element", "feature_pool_element", "list_pool_element");
    private static final Set<String> ANCHORS = Set.of("absolute", "above_bottom", "below_top", "relative_to_sea_level");
    private static final Map<String, String> FLOWING = Map.of(MINECRAFT + "water", MINECRAFT + "flowing_water", MINECRAFT + "lava", MINECRAFT + "flowing_lava");
    private static final Map<String, String> OPTIONS = Map.of("placement_mode", "floor_and_ceiling", "base_block_transformer", "none");

    private static final String ENTITY_TAGS = "tags/entity_type/";
    private static final String IGNORES_POISON_AND_REGEN = ENTITY_TAGS + "ignores_poison_and_regen.json";
    private static final Map<String, String> TAG_RENAMES = Map.of(ENTITY_TAGS + "immune_to_freezing.json", ENTITY_TAGS + "freeze_immune_entity_types.json", ENTITY_TAGS + "immune_to_poison.json", IGNORES_POISON_AND_REGEN, ENTITY_TAGS + "immune_to_regeneration.json", IGNORES_POISON_AND_REGEN);
    private static final Set<String> TAG_DROPS = Set.of(ENTITY_TAGS + "immune_to_weakness.json", ENTITY_TAGS + "immune_to_wither.json", ENTITY_TAGS + "does_not_break_brittle_ice.json");

    private LineDown2641() {}

    private record Pass(ILineNote note, Set<String> said) {}

    public static String path(String path) { return TAG_RENAMES.getOrDefault(path, path); }

    public static boolean lacksReader(String path) { return TAG_DROPS.contains(path); }

    public static JsonElement data(JsonElement json, String path, ILineNote note) {
        Pass pass = new Pass(note, new HashSet<>());
        JsonElement held = walk(json, pass);
        if (path.startsWith("tags/fluid/") && held.isJsonObject() && held.getAsJsonObject().get("values") instanceof JsonArray values) { held.getAsJsonObject().add("values", withFlowing(values)); }
        if (path.startsWith("tags/fluid/swimmable")) { note.accept("tags the fluids entities swim in, which 26.3 decides by the fluid type, so the tag has no effect"); }
        if (held.isJsonObject()) { filed(held.getAsJsonObject(), path, note); }
        return LineDown2641Lacking.data(held, path, note);
    }

    private static void filed(JsonObject file, String path, ILineNote note) {
        if (path.startsWith("worldgen/noise_settings/") && !file.has("default_block")) {
            JsonObject stone = new JsonObject();
            stone.addProperty("Name", MINECRAFT + "stone");
            file.add("default_block", stone);
            note.accept("sets no default block, which 26.3 requires, so stone is used");
        }
        if (path.startsWith("sulfur_cube_archetype/")) {
            JsonElement effects = file.remove("location_based_effects");
            if (effects != null && !(effects.isJsonArray() && effects.getAsJsonArray().isEmpty())) { note.accept("sets location_based_effects, which 26.3 cannot, so it is dropped"); }
            LineDown2641Sounds.archetype(file, note);
        }
        LineDown2641Sounds.variant(path, file, note);
    }

    private static JsonElement walk(JsonElement element, Pass pass) {
        if (element.isJsonArray()) { return JsonTree.map(element.getAsJsonArray(), item -> walk(item, pass)); }
        if (!element.isJsonObject()) { return element; }
        JsonObject out = JsonTree.map(element.getAsJsonObject(), (key, value) -> keyed(key, walk(value, pass), pass));
        return typed(out, pass);
    }

    @Nullable private static JsonElement keyed(String key, JsonElement value, Pass pass) {
        String name = bare(key.startsWith("!") ? key.substring(1) : key);
        switch (name) {
            case "equipment" -> {
                if (value.isJsonObject() && value.getAsJsonObject().remove("saddle") != null) { pass.note().accept("requires a saddle in an equipment predicate, which 26.3 cannot, so it is dropped"); }
            }
            case "tooltip_display" -> {
                JsonElement split = value.isJsonObject() ? value.getAsJsonObject().remove("split_lines") : null;
                if (split != null && isBoolean(split) && !split.getAsBoolean()) { pass.note().accept("turns off split_lines in a tooltip display, which 26.3 cannot, so it is dropped"); }
            }
            case "dispense_behavior" -> {
                if (pass.said().add(name)) { pass.note().accept("sets the dispense_behavior component, which 26.3 does not have, so it is dropped"); }
                return null;
            }
            case "fluids" -> { return fluids(value); }
            default -> LineDown2641Sounds.component(name, value);
        }
        return value;
    }

    private static JsonObject typed(JsonObject object, Pass pass) {
        String type = text(object, TYPE).isEmpty() ? text(object, ELEMENT_TYPE) : text(object, TYPE);
        String name = bare(namespaced(type));
        if (POOL_ELEMENTS.contains(name)) {
            if (object.remove("corner_constraint") != null) { pass.note().accept("sets corner_constraint on a " + name + ", which 26.3 cannot, so it is dropped"); }
            return object;
        }
        switch (name) {
            case "matching_fluids" -> {
                JsonElement state = object.remove("state");
                if (state != null && !(state.isJsonObject() && state.getAsJsonObject().isEmpty())) { pass.note().accept("matches fluid states in matching_fluids, which 26.3 cannot, so the state is dropped"); }
            }
            case "gradient" -> gradient(object, pass);
            case "straight_trunk_placer" -> {
                JsonElement width = object.remove("trunk_width");
                if (width != null && !(width.isJsonPrimitive() && width.getAsJsonPrimitive().isNumber() && width.getAsInt() == 1)) { pass.note().accept("sets trunk_width on a straight trunk placer, which 26.3 cannot, so the trunk is one block wide"); }
            }
            case "large_speleothem" -> {
                object.addProperty(TYPE, MINECRAFT + "large_dripstone");
                JsonElement block = object.remove(BASE_BLOCK);
                if (block != null && !DRIPSTONE.equals(namespaced(blockName(block)))) { pass.note().accept("builds a large speleothem of " + blockName(block) + ", which 26.3 cannot, so it builds dripstone"); }
            }
            case "speleothem_cluster" -> {
                JsonElement options = object.remove("placement_options");
                if (options != null && !defaulted(options)) { pass.note().accept("sets placement_options on a speleothem cluster, which 26.3 cannot, so they are dropped"); }
            }
            case "crevasse" -> {
                pass.note().accept("uses the crevasse feature, which 26.3 does not have, so it places nothing");
                JsonObject none = new JsonObject();
                none.addProperty(TYPE, MINECRAFT + "no_op");
                return none;
            }
            case "explode" -> LineDown2641Sounds.explode(object, pass.note());
            default -> { }
        }
        return object;
    }

    private static String blockName(JsonElement block) {
        if (isString(block)) { return block.getAsString(); }
        return block.isJsonObject() ? text(block.getAsJsonObject(), "Name") : "";
    }

    private static boolean defaulted(JsonElement options) {
        if (!options.isJsonObject()) { return false; }
        JsonObject held = options.getAsJsonObject();
        for (Map.Entry<String, String> option : OPTIONS.entrySet()) {
            if (held.has(option.getKey()) && !option.getValue().equals(bare(namespaced(text(held, option.getKey()))))) { return false; }
        }
        return !held.has("allow_water_placement") || held.get("allow_water_placement").equals(new JsonPrimitive(true));
    }

    private static void gradient(JsonObject function, Pass pass) {
        for (String key : COORDINATES) {
            if (!(function.get(key) instanceof JsonObject anchor) || anchor.size() != 1) { continue; }
            Map.Entry<String, JsonElement> only = anchor.entrySet().iterator().next();
            if (!ANCHORS.contains(only.getKey()) || !only.getValue().isJsonPrimitive() || !only.getValue().getAsJsonPrimitive().isNumber()) { continue; }
            int offset = only.getValue().getAsInt();
            int y = switch (only.getKey()) {
                case "above_bottom" -> MIN_Y + offset;
                case "below_top" -> MIN_Y + HEIGHT - 1 - offset;
                case "relative_to_sea_level" -> SEA_LEVEL + offset;
                default -> offset;
            };
            function.addProperty(key, y);
            pass.note().accept("sets the gradient " + key + " as the anchor " + anchor + ", which 26.3 cannot read, so it is resolved against the overworld bounds (minimum y " + MIN_Y + ", height " + HEIGHT + ", sea level " + SEA_LEVEL + ") to " + y);
        }
    }

    private static JsonElement fluids(JsonElement value) {
        if (isString(value)) {
            JsonArray both = withFlowing(single(value));
            return both.size() == 1 ? value : both;
        }
        return value.isJsonArray() ? withFlowing(value.getAsJsonArray()) : value;
    }

    private static JsonArray single(JsonElement item) {
        JsonArray out = new JsonArray();
        out.add(item);
        return out;
    }

    private static JsonArray withFlowing(JsonArray items) {
        JsonArray out = new JsonArray();
        for (JsonElement item : items) {
            out.add(item);
            JsonElement flowing = flowing(item);
            if (flowing != null && !items.contains(flowing) && !out.contains(flowing)) { out.add(flowing); }
        }
        return out;
    }

    @Nullable private static JsonElement flowing(JsonElement item) {
        if (isString(item)) {
            String named = FLOWING.get(namespaced(item.getAsString()));
            return named == null ? null : new JsonPrimitive(named);
        }
        if (!item.isJsonObject() || !isString(item.getAsJsonObject().get("id"))) { return null; }
        String named = FLOWING.get(namespaced(item.getAsJsonObject().get("id").getAsString()));
        if (named == null) { return null; }
        JsonObject out = item.getAsJsonObject().deepCopy();
        out.addProperty("id", named);
        return out;
    }
}
