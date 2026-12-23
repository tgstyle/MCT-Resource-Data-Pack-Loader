package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.hardness.ContentHardness;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockWeightDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.ShapeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.FollowDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.PickDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.SpreadDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.WorldgenDef;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;
import net.minecraft.util.GsonHelper;

public final class ContentWorldgenParser {
    private static final Set<String> KNOWN_SHAPES = Set.of(ShapeDef.CLUSTER, ShapeDef.PLATE, ShapeDef.GEODE, ShapeDef.LARGEVEIN, ShapeDef.DECORATION,
            ShapeDef.TREE, ShapeDef.VINES, ShapeDef.BASIN, ShapeDef.SPIRE, ShapeDef.NODULE, ShapeDef.VENT, ShapeDef.IMPRINT, ShapeDef.BELT, ShapeDef.FIELD, ShapeDef.VEIN, ShapeDef.SPRING);
    private static final Set<String> KNOWN_SPREADS = Set.of(SpreadDef.EVEN, SpreadDef.CENTERED, SpreadDef.SPRAWL, SpreadDef.TERRAIN, SpreadDef.CAVERN, SpreadDef.SUBMERGED);
    private static final List<String> SHAPE_ONLY_KEYS = List.of("rarity", "rarityIsPerChunk", "pattern", "threshold", "density", "taper", "rich", "poor");
    private static final List<String> WORLDGEN_KEYS = List.of("block", "meta", "blocks", "size", "attempts", "minHeight", "maxHeight", "replace", "adjacent", "sparse", "dimensions", "dimensionsAreBlacklist", "biomes", "biomeTypes", "biomesAreBlacklist", "requires", "retrogen", "retrogenKey", "minDistanceFromSpawn", "spread", "shape", "minTemperature", "maxTemperature", "minRainfall", "maxRainfall", "caveRegions", "indicators", "indicatorCount", "indicatorSpread", "then", "thenCount", "thenSpread", "thenDepth", "prospectAs", "snap", "snapDepth");
    private static final List<String> SPREAD_KEYS = List.of("type", "center", "range", "smoothness", "veinHeight", "veinDiameter", "verticalDensity", "horizontalDensity", "offsetMin", "offsetMax", "ceiling");
    private static final List<String> SHAPE_KEYS = List.of("type", "plane", "radius", "height", "width", "slim", "outline", "fill", "surface", "stackHeight", "seeSky", "checkStay", "scatterX", "scatterY", "scatterZ", "log", "leaves", "hanging", "structure", "structures", "turns", "mirrors", "taper", "integrity", "rarity", "rarityIsPerChunk", "field", "threshold", "lootTable", "respawn", "locateAs", "fade", "pattern", "density", "rich", "poor", "richAt", "poorAt", "middle", "budding", "buddingChance", "crystal", "crystalChance", "crack", "vines", "whole", "at");
    private static final List<String> FIELD_KEYS = List.of("type", "spread", "chances", "cell", "seeds", "reach", "arms", "armReach");
    private static final List<String> THEN_KEYS = List.of("name", "weight", "spread", "depth");

    private ContentWorldgenParser() {}

    @Nullable public static WorldgenDef parse(Identifier key, String contents) {
        JsonObject json = Json.object(key, contents, "worldgen definition");
        if (json == null) { return null; }
        Json.unknownKeys(json, "the top level", WORLDGEN_KEYS);
        Identifier block = ContentParser.location(Json.getString(json, "block", ""));
        if (block == null) {
            ContentLog.LOGGER.error("Worldgen definition {} names no block, ignoring it", key);
            return null;
        }
        if (json.has("meta")) { ContentLog.LOGGER.warn("Worldgen {} sets 'meta', which this line does not read. Name the state under 'properties' in the 'blocks' list instead", key); }
        int minHeight = Json.getInt(json, "minHeight", 0);
        int maxHeight = Json.getInt(json, "maxHeight", 64);
        if (maxHeight < minHeight) {
            ContentLog.LOGGER.error("Worldgen definition {} has maxHeight below minHeight, swapping them", key);
            int swap = minHeight;
            minHeight = maxHeight;
            maxHeight = swap;
        }
        List<Identifier> regions = new ArrayList<>();
        for (String name : Json.strings(json, "caveRegions")) {
            Identifier region = name.indexOf(':') >= 0 ? Identifier.tryParse(name) : Identifier.tryBuild(key.getNamespace(), name);
            if (region != null) { regions.add(region); }
            else { ContentLog.LOGGER.error("Worldgen {} names cave region '{}', which is not a valid id, leaving it out", key, name); }
        }
        String snap = Settings.lower(Json.getString(json, "snap", ""));
        if (!snap.isEmpty() && !WorldgenDef.FLOOR.equals(snap) && !WorldgenDef.CEILING.equals(snap)) {
            ContentLog.LOGGER.error("Worldgen {} asks for snap '{}', which is not floor or ceiling, so it does not snap", key, snap);
            snap = "";
        }
        int depth = Json.getInt(json, "snapDepth", 0);
        if (depth < 0) {
            ContentLog.LOGGER.error("Worldgen {} asks for snapDepth {}, which is below zero, so it stays at the surface", key, depth);
            depth = 0;
        }
        for (String misplaced : SHAPE_ONLY_KEYS) {
            if (json.has(misplaced)) { ContentLog.LOGGER.error("Worldgen {} writes '{}' outside its shape object, where it is ignored", key, misplaced); }
        }
        List<BlockWeightDef> blocks = weights(key, json);
        if (blocks.isEmpty() && namesBlock(json)) {
            ContentLog.LOGGER.error("Worldgen {} names no valid block id in its blocks list, skipping it", key);
            return null;
        }
        return new WorldgenDef(key, block, blocks,
                ContentParser.amount(json, "size", 8, 1),
                ContentParser.amount(json, "attempts", 8, 0),
                minHeight, maxHeight,
                matches(key, json, "replace"), matches(key, json, "adjacent"),
                json.has("replace"), given(json, "adjacent"),
                Json.getBoolean(json, "sparse", false),
                Json.strings(json, "dimensions"),
                Json.getBoolean(json, "dimensionsAreBlacklist", false),
                Json.strings(json, "biomes"), Json.strings(json, "biomeTypes"),
                Json.getBoolean(json, "biomesAreBlacklist", false),
                Json.getFloat(json, "minTemperature", -WorldgenDef.NO_LIMIT),
                Json.getFloat(json, "maxTemperature", WorldgenDef.NO_LIMIT),
                Json.getFloat(json, "minRainfall", -WorldgenDef.NO_LIMIT),
                Json.getFloat(json, "maxRainfall", WorldgenDef.NO_LIMIT),
                Math.max(0, Json.getInt(json, "minDistanceFromSpawn", 0)),
                Json.strings(json, "requires"),
                Json.getBoolean(json, "retrogen", false),
                Json.getString(json, "retrogenKey", "").trim(),
                List.copyOf(regions), !Json.strings(json, "caveRegions").isEmpty(), snap, snap.isEmpty() ? 0 : depth,
                spread(key, json, minHeight, maxHeight), shape(key, json),
                indicators(key, json), ContentParser.amount(json, "indicatorCount", 1, 0), Math.max(0, Json.getInt(json, "indicatorSpread", 0)),
                followers(key, json), ContentParser.amount(json, "thenCount", 1, 0),
                json.has("thenSpread") ? Math.max(0, Json.getInt(json, "thenSpread", 0)) : -1,
                ContentParser.amount(json, "thenDepth", 0, Integer.MIN_VALUE),
                Json.getString(json, "prospectAs", "").trim());
    }

    private static List<PickDef> indicators(Identifier key, JsonObject json) {
        List<PickDef> picked = new ArrayList<>();
        for (String entry : Json.strings(json, "indicators")) {
            int at = entry.indexOf('=', Math.max(0, entry.indexOf(']')));
            String name = at < 0 ? "" : Settings.lower(entry.substring(0, at));
            String said = at < 0 ? "" : entry.substring(at + 1).trim();
            int comma = said.indexOf(',');
            if (comma >= 0) { said = said.substring(0, comma).trim(); }
            if (name.isEmpty() || said.isEmpty()) {
                ContentLog.LOGGER.error("Worldgen definition {} has an indicators entry '{}', which is not written as name=weight, ignoring it", key, entry);
                continue;
            }
            int weight;
            try { weight = Integer.parseInt(said); }
            catch (NumberFormatException bad) {
                ContentLog.LOGGER.error("Worldgen definition {} has an indicators entry '{}' giving a weight of '{}', which is not a whole number, ignoring the entry", key, entry, said);
                continue;
            }
            if (weight < 1) {
                ContentLog.LOGGER.error("Worldgen definition {} has an indicators entry '{}' asking for a weight of {}, which is below 1, ignoring the entry", key, entry, weight);
                continue;
            }
            picked.add(new PickDef(name, weight));
        }
        return List.copyOf(picked);
    }

    private static List<FollowDef> followers(Identifier key, JsonObject json) {
        if (!GsonHelper.isArrayNode(json, "then")) { return List.of(); }
        List<FollowDef> followers = new ArrayList<>();
        for (JsonElement element : json.getAsJsonArray("then")) {
            String name;
            int weight;
            int spread = -1;
            AmountDef depth = null;
            if (element.isJsonObject()) {
                JsonObject follow = element.getAsJsonObject();
                Json.unknownKeys(follow, "then", THEN_KEYS);
                name = Json.getString(follow, "name", "");
                weight = Json.getInt(follow, "weight", 1);
                spread = follow.has("spread") ? Math.max(0, Json.getInt(follow, "spread", 0)) : -1;
                depth = follow.has("depth") ? ContentParser.amount(follow, "depth", 0, Integer.MIN_VALUE) : null;
            }
            else if (element.isJsonPrimitive()) {
                String entry = element.getAsString();
                Settings.Weighted split = Settings.weighted(entry, 1);
                name = split.name();
                weight = split.weight();
                if (split.unreadable()) { ContentLog.LOGGER.error("Worldgen definition {} has a then entry '{}' whose weight is not a number, reading it as 1", key, entry); }
            }
            else {
                ContentLog.LOGGER.error("Worldgen definition {} has a then entry that is neither a name nor an object, ignoring it", key);
                continue;
            }
            name = name.trim();
            if (name.isEmpty()) {
                ContentLog.LOGGER.error("Worldgen definition {} has a then entry with no name, ignoring it", key);
                continue;
            }
            if (!FollowDef.EMPTY.equals(name) && name.indexOf(':') < 0) { name = key.getNamespace() + ":" + name; }
            followers.add(new FollowDef(name, weight, spread, depth));
        }
        return List.copyOf(followers);
    }

    private static List<BlockWeightDef> weights(Identifier key, JsonObject json) { return weights(key, json, "blocks"); }

    public static List<BlockWeightDef> weights(Identifier key, JsonObject json, String member) {
        if (!json.has(member)) { return List.of(); }
        List<BlockWeightDef> values = new ArrayList<>();
        for (JsonElement element : Json.getJsonArray(json, member)) {
            if (!element.isJsonObject()) {
                ContentLog.LOGGER.error("A {} entry in {} is not an object, skipping it", member, key);
                continue;
            }
            JsonObject entry = element.getAsJsonObject();
            if (entry.has("meta")) { ContentLog.LOGGER.warn("A {} entry in {} sets 'meta', which this line does not read. Name the state under 'properties' instead", member, key); }
            Identifier block = ContentParser.location(Json.getString(entry, "block", ""));
            if (block == null) {
                ContentLog.LOGGER.error("A {} entry in {} names no block, skipping it", member, key);
                continue;
            }
            values.add(new BlockWeightDef(block, Math.max(1, Json.getInt(entry, "weight", 1)), Json.map(entry, "properties")));
        }
        return List.copyOf(values);
    }

    private static List<BlockMatchDef> matches(Identifier key, JsonObject json, String member) {
        boolean replacing = "replace".equals(member);
        if (!json.has(member)) { return replacing ? stone(key) : List.of(); }
        JsonElement element = json.get(member);
        List<BlockMatchDef> values = new ArrayList<>();
        if (!element.isJsonArray()) {
            BlockMatchDef one = ContentParser.match(key, element);
            if (one != null) { values.add(one); }
        }
        else {
            for (JsonElement name : element.getAsJsonArray()) {
                BlockMatchDef match = ContentParser.match(key, name);
                if (match != null) { values.add(match); }
            }
        }
        if (values.isEmpty() && replacing && !given(json, member)) { return stone(key); }
        return List.copyOf(values);
    }

    private static boolean given(JsonObject json, String member) {
        JsonElement element = json.get(member);
        if (element == null) { return false; }
        return element.isJsonPrimitive() || element.isJsonObject() || element.isJsonArray() && !element.getAsJsonArray().isEmpty();
    }

    private static boolean namesBlock(JsonObject json) {
        if (!json.has("blocks")) { return false; }
        for (JsonElement element : Json.getJsonArray(json, "blocks")) {
            if (element.isJsonObject() && !Json.getString(element.getAsJsonObject(), "block", "").isEmpty()) { return true; }
        }
        return false;
    }

    private static List<BlockMatchDef> stone(Identifier key) {
        BlockMatchDef match = ContentParser.match(key, new JsonPrimitive("minecraft:stone"));
        return match == null ? List.of() : List.of(match);
    }

    private static SpreadDef spread(Identifier key, JsonObject json, int minHeight, int maxHeight) {
        if (!json.has("spread")) { return SpreadDef.even(); }
        JsonObject entry = Json.getJsonObject(json, "spread");
        Json.unknownKeys(entry, "spread", SPREAD_KEYS);
        String type = choice(key, entry, "type", "spread type", SpreadDef.EVEN, KNOWN_SPREADS);
        int offsetMin = Json.getInt(entry, "offsetMin", 0);
        return new SpreadDef(type,
                Json.getInt(entry, "center", (minHeight + maxHeight) / 2),
                Math.max(1, Json.getInt(entry, "range", Math.max(2, (maxHeight - minHeight) / 2))),
                Math.clamp(Json.getInt(entry, "smoothness", 2), 1, 8),
                Math.max(1, Json.getInt(entry, "veinHeight", Math.max(1, maxHeight - minHeight))),
                Math.max(1, Json.getInt(entry, "veinDiameter", 12)),
                Math.clamp(Json.getInt(entry, "verticalDensity", 16), 1, 100),
                Math.clamp(Json.getInt(entry, "horizontalDensity", 32), 1, 100),
                offsetMin, Math.max(offsetMin, Json.getInt(entry, "offsetMax", offsetMin)),
                Json.getBoolean(entry, "ceiling", false));
    }

    private static ShapeDef shape(Identifier key, JsonObject json) {
        if (!json.has("shape")) { return ShapeDef.cluster(); }
        JsonObject entry = Json.getJsonObject(json, "shape");
        Json.unknownKeys(entry, "shape", SHAPE_KEYS);
        String type = choice(key, entry, "type", "shape", ShapeDef.CLUSTER, KNOWN_SHAPES);
        String plane = choice(key, entry, "plane", "plane", ShapeDef.CIRCLE, List.of(ShapeDef.CIRCLE, ShapeDef.SQUARE));
        float richAt = Math.clamp(Json.getFloat(entry, "richAt", 0.88F), 0.0F, 1.0F);
        AmountDef radius = ContentParser.amount(entry, "radius", ShapeDef.BELT.equals(type) ? 32 : 6, 0);
        int limit = ShapeDef.radiusLimit(type);
        if (limit > 0 && radius.most() > limit) { ContentLog.LOGGER.warn("Worldgen {} sets a radius of {}, over the most a {} takes, {}, so it is cut to {}", key, radius.most(), type, limit, limit); }
        return new ShapeDef(type,
                radius,
                ContentParser.amount(entry, "height", ShapeDef.GEODE.equals(type) ? 8 : ShapeDef.TREE.equals(type) ? 5 : 1, 0),
                ContentParser.amount(entry, "width", 12, 3),
                plane,
                Json.getBoolean(entry, "slim", false),
                Json.getString(entry, "outline", "").trim(),
                Json.getString(entry, "fill", "").trim(),
                surface(key, entry),
                given(entry, "surface"),
                ContentParser.amount(entry, "stackHeight", 1, 1),
                Json.getBoolean(entry, "seeSky", true),
                Json.getBoolean(entry, "checkStay", true),
                Json.getInt(entry, "scatterX", 8),
                Json.getInt(entry, "scatterY", 4),
                Json.getInt(entry, "scatterZ", 8),
                Json.getString(entry, "log", "").trim(),
                Json.getString(entry, "leaves", "").trim(),
                Json.getBoolean(entry, "hanging", false),
                Json.getString(entry, "structure", "").trim(),
                picks(entry, "structures", "structure"), picks(entry, "turns", "turn"), picks(entry, "mirrors", "mirror"),
                choice(key, entry, "taper", "taper", ShapeDef.STRAIGHT, List.of(ShapeDef.STRAIGHT, ShapeDef.BELL, ShapeDef.NEEDLE)),
                Math.clamp(Json.getInt(entry, "integrity", ShapeDef.FULL_INTEGRITY), 1, ShapeDef.FULL_INTEGRITY),
                Math.max(0, Json.getInt(entry, "rarity", 0)),
                Json.getBoolean(entry, "rarityIsPerChunk", false),
                ShapeDef.FIELD.equals(type) ? ContentHardness.fieldFrom(field(entry)) : null,
                Json.getFloat(entry, "threshold", ShapeDef.VEIN.equals(type) ? 0.4F : 0.5F),
                Math.max(0, Json.getInt(entry, "fade", 0)),
                Json.getString(entry, "lootTable", "").trim(),
                Json.getString(entry, "locateAs", "").trim(),
                pinned(key, entry, type),
                choice(key, entry, "pattern", "vein pattern", ShapeDef.DEFAULT, List.of(ShapeDef.DEFAULT, ShapeDef.BANDED, ShapeDef.TUBE)),
                Math.clamp(Json.getFloat(entry, "density", 1.0F), 0.0F, 1.0F),
                Json.getString(entry, "rich", "").trim(),
                Json.getString(entry, "poor", "").trim(),
                richAt,
                Math.clamp(Json.getFloat(entry, "poorAt", 0.4F), 0.0F, richAt),
                Json.getString(entry, "middle", "").trim(),
                Json.getString(entry, "budding", "").trim(),
                Math.clamp(Json.getFloat(entry, "buddingChance", 0.083F), 0.0F, 1.0F),
                Json.getString(entry, "crystal", "").trim(),
                Math.clamp(Json.getFloat(entry, "crystalChance", 0.35F), 0.0F, 1.0F),
                Math.clamp(Json.getFloat(entry, "crack", 0.0F), 0.0F, 1.0F),
                Json.getBoolean(entry, "vines", false),
                Json.getBoolean(entry, "whole", false),
                ContentParserRespawn.parse(key, entry));
    }

    private static JsonObject field(JsonObject entry) {
        JsonObject field = Json.getJsonObject(entry, "field", new JsonObject());
        Json.unknownKeys(field, "field", FIELD_KEYS);
        return field;
    }

    private static String choice(Identifier key, JsonObject entry, String member, String what, String fallback, Collection<String> allowed) {
        String named = Settings.lower(Json.getString(entry, member, fallback));
        if (allowed.contains(named)) { return named; }
        ContentLog.LOGGER.error("Worldgen {} asks for {} '{}', which is not one of {}, using {}", key, what, named, allowed, fallback);
        return fallback;
    }

    @Nullable private static int[] pinned(Identifier key, JsonObject entry, String type) {
        if (!entry.has("at")) { return null; }
        JsonArray at = Json.getJsonArray(entry, "at");
        if (at.size() == 2) { return ShapeDef.IMPRINT.equals(type) ? new int[] { Json.asInt(at.get(0), "at", 0), Json.asInt(at.get(1), "at", 0) } : null; }
        ContentLog.LOGGER.error("Worldgen {} pins its imprint with 'at', which needs exactly [x, z], so it places by chance instead", key);
        return null;
    }

    private static List<BlockMatchDef> surface(Identifier key, JsonObject entry) {
        if (!entry.has("surface")) { return List.of(); }
        JsonElement element = entry.get("surface");
        if (!element.isJsonPrimitive() && !element.isJsonArray() && !element.isJsonObject()) { return List.of(); }
        return List.copyOf(ContentParser.matches(key, entry, "surface"));
    }

    public static List<PickDef> picks(JsonObject entry, String listKey, String nameKey) { return picks(entry, listKey, nameKey, 1); }

    public static List<PickDef> picks(JsonObject entry, String listKey, String nameKey, int weight) { return picks(entry, listKey, nameKey, weight, (name, picked, _) -> new PickDef(name, picked)); }

    public static <T> List<T> picks(JsonObject entry, String listKey, String nameKey, PickMaker<T> maker) { return picks(entry, listKey, nameKey, 1, maker); }

    public static <T> List<T> picks(JsonObject entry, String listKey, String nameKey, int weight, PickMaker<T> maker) {
        if (!entry.has(listKey)) { return List.of(); }
        List<T> picked = new ArrayList<>();
        for (JsonElement element : Json.getJsonArray(entry, listKey)) {
            if (element.isJsonPrimitive()) { picked.add(maker.make(Settings.lower(element.getAsString()), weight, null)); }
            else if (element.isJsonObject()) {
                JsonObject held = element.getAsJsonObject();
                picked.add(maker.make(Settings.lower(Json.getString(held, nameKey, "")), Math.max(1, Json.getInt(held, "weight", weight)), held));
            }
        }
        return List.copyOf(picked);
    }

    public interface PickMaker<T> { T make(String name, int weight, @Nullable JsonObject held); }
}
