package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankBehaviorDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankRandomDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankScalingDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnGateDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class ContentParserRanks {
    private static final List<String> KEYS = Collections.unmodifiableList(Stream.concat(Stream.of("entities", "weight", "name", "health", "damage", "effects", "loot", "dimensions", "equipment", "dropChance", "picksUpLoot", "digs", "digItem", "breaksDoors", "random", "steals", "scaling", "gate", "speed", "attributes", "except", "layer"), ContentParserRankBehavior.KEYS.stream()).collect(Collectors.toList()));
    public static final List<String> ATTRIBUTE_KEYS = Arrays.asList("armor", "followRange", "knockbackResistance", "speed");
    private static final List<String> RANDOM_KEYS = Arrays.asList("armor", "armorPiece", "weapon", "offhand", "enchant", "enchantLevel", "treasure", "exclude");
    private static final List<String> SCALING_KEYS = Arrays.asList("difficulty", "daysPerStep", "distancePerStep", "health", "damage", "armor", "weapon", "enchant");
    private static final String FRACTION = "a number from 0 to 1";
    private static final String STEP = "a number of 0 or more";
    private static final String MULTIPLIER = "a multiplier of 0 or more";

    private ContentParserRanks() {}

    @Nullable public static RankDef parse(ResourceLocation key, JsonObject json) {
        String owner = "Rank " + key;
        if (stray(owner, json, KEYS)) { return null; }
        List<String> entities = Collections.singletonList(MobStats.MONSTER);
        if (json.has("entities")) {
            entities = MobStats.entities(owner, "entities", json.get("entities"));
            if (entities == null || entities.size() != json.get("entities").getAsJsonArray().size()) {
                ContentLog.LOGGER.error("{} gives entities that are not all entity ids and kinds, ignoring the rank", owner);
                return null;
            }
        }
        List<String> except = Collections.emptyList();
        if (json.has("except")) {
            except = MobStats.entities(owner, "except", json.get("except"));
            if (except == null || except.size() != json.get("except").getAsJsonArray().size()) {
                ContentLog.LOGGER.error("{} gives except entries that are not all entity ids and kinds, ignoring the rank", owner);
                return null;
            }
        }
        Boolean layer = flag(owner, json, "layer");
        if (layer == null) { return null; }
        if (layer && json.has("weight")) {
            ContentLog.LOGGER.error("{} is a layer and gives a weight, which a layer does not use, ignoring the rank", owner);
            return null;
        }
        Float weight = number(owner, json, "weight", 1.0F, 1.0F, Float.POSITIVE_INFINITY, true, "a whole number of 1 or more");
        Float health = number(owner, json, "health", 1.0F, Float.MIN_VALUE, Float.POSITIVE_INFINITY, false, "a number above 0");
        Float damage = number(owner, json, "damage", 1.0F, 0.0F, Float.POSITIVE_INFINITY, false, "a number of 0 or more");
        Float loot = number(owner, json, "loot", 1.0F, 1.0F, Float.POSITIVE_INFINITY, false, "a number of 1 or more");
        Float dropChance = number(owner, json, "dropChance", 0.0F, 0.0F, 1.0F, false, FRACTION);
        String label = text(owner, json, "name");
        String digItem = text(owner, json, "digItem");
        Boolean digs = flag(owner, json, "digs");
        Boolean breaksDoors = flag(owner, json, "breaksDoors");
        Boolean steals = flag(owner, json, "steals");
        Boolean picksUpLoot = json.has("picksUpLoot") ? flag(owner, json, "picksUpLoot") : null;
        if (json.has("picksUpLoot") && picksUpLoot == null) { return null; }
        if (weight == null || health == null || damage == null || loot == null || dropChance == null) { return null; }
        if (label == null || digItem == null || digs == null || breaksDoors == null || steals == null) { return null; }
        if (json.has("equipment") && Json.objectOrNull(json, "equipment") == null) {
            ContentLog.LOGGER.error("{} gives equipment as {}, which is not an object of slot and item, ignoring the rank", owner, json.get("equipment"));
            return null;
        }
        Map<String, Integer> effects = ContentParserEntities.effects(key, json);
        if (json.has("effects") && effects.size() != json.get("effects").getAsJsonArray().size()) {
            ContentLog.LOGGER.error("{} gives effects that are not all objects with a different potion each, ignoring the rank", owner);
            return null;
        }
        RankRandomDef random = random(owner, json);
        RankScalingDef scaling = json.has("scaling") ? scaling(owner, json) : null;
        RankBehaviorDef behavior = ContentParserRankBehavior.parse(owner, json);
        if (random == null || json.has("scaling") && scaling == null || behavior == null) { return null; }
        SpawnGateDef gate = SpawnGateDef.NONE;
        if (json.has("gate")) {
            JsonObject section = section(owner, json, "gate");
            if (section == null || stray(owner, section, SpawnGateDef.KEYS)) { return null; }
            gate = SpawnGateDef.read(key, section, "Rank", true);
        }
        Map<String, Float> attributes = attributes(owner, json);
        if (attributes == null) { return null; }
        return new RankDef(key, entities, weight.intValue(), label, health, damage, effects, loot, Json.strings(json, "dimensions"), ContentParserEntities.equipment(key, json), dropChance, picksUpLoot, digs, digItem, breaksDoors, steals, random, scaling, gate, attributes, except, layer, behavior);
    }

    @Nullable private static Map<String, Float> attributes(String owner, JsonObject json) {
        Map<String, Float> found = new LinkedHashMap<>();
        Float speed = number(owner, json, "speed", 1.0F, 0.0F, Float.POSITIVE_INFINITY, false, MULTIPLIER);
        if (speed == null) { return null; }
        if (json.has("attributes")) {
            JsonObject section = section(owner, json, "attributes");
            if (section == null || stray(owner, section, ATTRIBUTE_KEYS)) { return null; }
            for (String name : ATTRIBUTE_KEYS) {
                Float value = number(owner, section, name, 1.0F, 0.0F, Float.POSITIVE_INFINITY, false, MULTIPLIER);
                if (value == null) { return null; }
                if (value != 1.0F) { found.put(name, value); }
            }
        }
        if (speed != 1.0F) { found.merge("speed", speed, (own, top) -> own * top); }
        return found;
    }

    @Nullable private static RankRandomDef random(String owner, JsonObject json) {
        if (!json.has("random")) { return RankRandomDef.NONE; }
        JsonObject random = section(owner, json, "random");
        if (random == null || stray(owner, random, RANDOM_KEYS)) { return null; }
        Float armor = number(owner, random, "armor", 0.0F, 0.0F, 1.0F, false, FRACTION);
        Float armorPiece = number(owner, random, "armorPiece", 0.0F, 0.0F, 1.0F, false, FRACTION);
        Float weapon = number(owner, random, "weapon", 0.0F, 0.0F, 1.0F, false, FRACTION);
        Float offhand = number(owner, random, "offhand", 0.0F, 0.0F, 1.0F, false, FRACTION);
        Float enchant = number(owner, random, "enchant", 0.0F, 0.0F, 1.0F, false, FRACTION);
        if (random.has("exclude") && !random.get("exclude").isJsonArray()) {
            ContentLog.LOGGER.error("{} gives exclude as {}, which is not a list of item ids or mod ids, ignoring the rank", owner, random.get("exclude"));
            return null;
        }
        int[] levels = levels(owner, random);
        Boolean treasure = random.has("treasure") ? flag(owner, random, "treasure") : Boolean.TRUE;
        if (armor == null || armorPiece == null || weapon == null || offhand == null || enchant == null || levels == null || treasure == null) { return null; }
        return new RankRandomDef(armor, armorPiece, weapon, offhand, enchant, levels[0], levels[1], treasure, Json.strings(random, "exclude"));
    }

    @Nullable private static int[] levels(String owner, JsonObject random) {
        if (!random.has("enchantLevel")) { return new int[] { 5, 29 }; }
        JsonElement value = random.get("enchantLevel");
        if (value.isJsonArray() && value.getAsJsonArray().size() == 2) {
            Float low = level(value.getAsJsonArray().get(0));
            Float high = level(value.getAsJsonArray().get(1));
            if (low != null && high != null && low <= high) { return new int[] { low.intValue(), high.intValue() }; }
        }
        else {
            Float single = level(value);
            if (single != null) { return new int[] { single.intValue(), single.intValue() }; }
        }
        ContentLog.LOGGER.error("{} gives enchantLevel as {}, which is not a whole number from 1 to 100 or a list of two such numbers, smaller first, ignoring the rank", owner, value);
        return null;
    }

    @Nullable private static Float level(JsonElement value) {
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) { return null; }
        float number = value.getAsFloat();
        return number >= 1.0F && number <= 100.0F && number == Math.floor(number) ? number : null;
    }

    @Nullable private static RankScalingDef scaling(String owner, JsonObject json) {
        JsonObject scaling = section(owner, json, "scaling");
        if (scaling == null || stray(owner, scaling, SCALING_KEYS)) { return null; }
        Float difficulty = number(owner, scaling, "difficulty", 0.0F, 0.0F, Float.POSITIVE_INFINITY, false, STEP);
        Float days = number(owner, scaling, "daysPerStep", 0.0F, 0.0F, Float.POSITIVE_INFINITY, false, STEP);
        Float distance = number(owner, scaling, "distancePerStep", 0.0F, 0.0F, Float.POSITIVE_INFINITY, false, STEP);
        Float health = number(owner, scaling, "health", 0.0F, 0.0F, Float.POSITIVE_INFINITY, false, STEP);
        Float damage = number(owner, scaling, "damage", 0.0F, 0.0F, Float.POSITIVE_INFINITY, false, STEP);
        Float armor = number(owner, scaling, "armor", 0.0F, 0.0F, Float.POSITIVE_INFINITY, false, STEP);
        Float weapon = number(owner, scaling, "weapon", 0.0F, 0.0F, Float.POSITIVE_INFINITY, false, STEP);
        Float enchant = number(owner, scaling, "enchant", 0.0F, 0.0F, Float.POSITIVE_INFINITY, false, STEP);
        if (difficulty == null || days == null || distance == null || health == null || damage == null || armor == null || weapon == null || enchant == null) { return null; }
        return new RankScalingDef(difficulty, days, distance, health, damage, armor, weapon, enchant);
    }

    @Nullable private static JsonObject section(String owner, JsonObject json, String key) {
        JsonObject held = Json.objectOrNull(json, key);
        if (held == null) { ContentLog.LOGGER.error("{} gives {} as {}, which is not an object, ignoring the rank", owner, key, json.get(key)); }
        return held;
    }

    private static boolean stray(String owner, JsonObject json, List<String> keys) {
        List<String> unknown = Json.unknownKeys(json, keys);
        if (unknown.isEmpty()) { return false; }
        ContentLog.LOGGER.error("{} gives {}, which is not a rank key, ignoring the rank", owner, unknown.get(0));
        return true;
    }

    @Nullable private static String text(String owner, JsonObject json, String key) {
        if (!json.has(key)) { return ""; }
        JsonElement value = json.get(key);
        if (Json.isString(value)) { return value.getAsString(); }
        ContentLog.LOGGER.error("{} gives {} as {}, which is not text, ignoring the rank", owner, key, value);
        return null;
    }

    @Nullable static Boolean flag(String owner, JsonObject json, String key) {
        if (!json.has(key)) { return false; }
        JsonElement value = json.get(key);
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isBoolean()) { return value.getAsBoolean(); }
        ContentLog.LOGGER.error("{} gives {} as {}, which is not true or false, ignoring the rank", owner, key, value);
        return null;
    }

    @Nullable static Float number(String owner, JsonObject json, String key, float fallback, float low, float high, boolean whole, String need) {
        if (!json.has(key)) { return fallback; }
        JsonElement value = json.get(key);
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber()) {
            float number = value.getAsFloat();
            if (number >= low && number <= high && number < Float.POSITIVE_INFINITY && (!whole || number == Math.floor(number))) { return number; }
        }
        ContentLog.LOGGER.error("{} gives {} as {}, which is not {}, ignoring the rank", owner, key, value, need);
        return null;
    }
}
