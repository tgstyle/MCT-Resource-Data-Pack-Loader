package mctmods.resourcedatapackloader.common.enchantments;

import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.EnchantmentDef;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.EnchantmentEffectDef;
import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.StackModifiers;
import mctmods.resourcedatapackloader.common.util.ContentEffects;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.world.DayPhase;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;

public final class ContentEnchantments {
    private static final String CONDITION = "condition";
    private static final String ENTITY_TYPE = "type";
    private static final String MINECRAFT = "minecraft";
    private static final String ELEMENTS = Registries.elementsDirPath(Registries.ENCHANTMENT);
    private static final String TAGS = Registries.tagsDirPath(Registries.ENCHANTMENT);
    private static final String PROTECTION = "minecraft:damage_protection";
    private static final String DAMAGE = "minecraft:damage";
    private static final String POST_ATTACK = "minecraft:post_attack";
    private static final String DAMAGE_SOURCE = "minecraft:damage_source_properties";
    private static final String BYPASS = "bypasses_invulnerability";
    private static final int MOST = 255;
    private static final double DEFAULT_DURATION = 100.0D;
    private static final double DEFAULT_RADIUS = 4.0D;
    private static final double MOST_RADIUS = 32.0D;
    private static final String ALL = "all";
    private static final String TIME_CHECK = "minecraft:time_check";
    private static final long DAY_TICKS = 24000L;
    private static final List<String> MODES = List.of("points", "fraction");
    private static final List<String> RARITIES = List.of("common", "uncommon", "rare", "very_rare");
    private static final int[] WEIGHTS = {10, 5, 2, 1};
    private static final int[] ANVIL_COSTS = {1, 2, 4, 8};
    private static final List<String> ENCHANT_SLOTS = List.of("mainhand", "offhand", "head", "chest", "legs", "feet", StackModifiers.WORN);
    private static final List<String> ARMOR_SLOTS = List.of("head", "chest", "legs", "feet");
    private static final Map<String, List<String>> CATEGORIES = Map.ofEntries(
            Map.entry(ALL, List.of()),
            Map.entry("armor", List.of("minecraft:enchantable/armor")),
            Map.entry("armor_head", List.of("minecraft:enchantable/head_armor")),
            Map.entry("armor_chest", List.of("minecraft:enchantable/chest_armor")),
            Map.entry("armor_legs", List.of("minecraft:enchantable/leg_armor")),
            Map.entry("armor_feet", List.of("minecraft:enchantable/foot_armor")),
            Map.entry("weapon", List.of("minecraft:swords")),
            Map.entry("digger", List.of("minecraft:axes", "minecraft:pickaxes", "minecraft:shovels")),
            Map.entry("fishing_rod", List.of("minecraft:enchantable/fishing")),
            Map.entry("breakable", List.of("minecraft:enchantable/durability")),
            Map.entry("bow", List.of("minecraft:enchantable/bow")),
            Map.entry("wearable", List.of("minecraft:enchantable/equippable")));
    private static final List<String> EFFECT_TYPES = List.of("protection", "damage", "apply_effect", "attract_items");
    private static final Map<String, String> PROTECTIONS = Map.of("fire", "is_fire", "fall", "is_fall", "explosion", "is_explosion", "projectile", "is_projectile");
    private static final List<String> MOBS = List.of("any", "undead", "arthropod", "illager");
    private static final List<String> TRIGGERS = List.of("attack", "hurt");
    private static final List<String> ENCHANTMENT_KEYS = List.of("name", "category", "items", "slots", "maxLevel", "minCost", "maxCost", "rarity", "treasure", "effects", "requires", "incompatible");
    private static final List<String> EFFECT_KEYS = List.of("type", "amount", "from", "mob", "on", "potion", "duration", "amplifier", "when", "mode", "radius");
    private static final List<String> LINEAR_KEYS = List.of("base", "perLevel");
    private static final String EXCLUSIVE = "exclusive_set";
    private static final Map<ResourceLocation, EnchantmentDef> ENCHANTMENTS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, EnchantmentDef> ACTIVE = new LinkedHashMap<>();
    private static boolean loaded;

    private ContentEnchantments() {}

    public static void load() {
        if (loaded) { return; }
        loaded = true;
        if (Config.definitionsOff() || !Config.content.enchantments()) { return; }
        Json.eachFile(PackManager.ENCHANTMENTS, "enchantment file", (key, contents) -> {
            if (!ContentRegistry.reserved(key)) { read(key, contents); }
        });
        if (!ENCHANTMENTS.isEmpty()) { Summary.info("enchantments", "Loaded " + ENCHANTMENTS.size() + " enchantment(s) from packs"); }
    }

    private static void read(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "enchantment file");
        if (json == null) { return; }
        Json.unknownKeys(json, "the top level", ENCHANTMENT_KEYS);
        String category = Json.choice(json, "category", "", key, CATEGORIES.keySet());
        List<String> items = Json.strings(json, "items");
        if (category.isEmpty() && items.isEmpty()) {
            ContentLog.LOGGER.error("Enchantment {} has no usable category and no items, so it can go on nothing. Skipping it", key);
            return;
        }
        List<String> slots = new ArrayList<>();
        for (String slot : Json.strings(json, "slots")) {
            if (ENCHANT_SLOTS.contains(slot)) { slots.add(slot); }
            else { ContentLog.LOGGER.error("Enchantment {} names slot '{}', which is not one of {}, skipping that slot", key, slot, ENCHANT_SLOTS); }
        }
        if (slots.isEmpty()) {
            if (json.has("slots")) {
                ContentLog.LOGGER.error("Enchantment {} has no usable slot, skipping it", key);
                return;
            }
            slots.add("mainhand");
        }
        int maxLevel = Json.getInt(json, "maxLevel", 1);
        if (maxLevel < 1 || maxLevel > MOST) {
            ContentLog.LOGGER.error("Enchantment {} sets maxLevel to {}, which is outside 1 to 255, so it is clamped", key, maxLevel);
            maxLevel = Math.clamp(maxLevel, 1, MOST);
        }
        double[] min = linear(json, "minCost", 11, 10);
        double[] max = linear(json, "maxCost", (int) min[0] + 5, (int) min[1]);
        List<EnchantmentEffectDef> effects = new ArrayList<>();
        if (json.has("effects")) {
            for (JsonObject element : Json.objectsOrSkip(Json.getJsonArray(json, "effects"), "An effect in {} is not an object, skipping it", key)) {
                EnchantmentEffectDef effect = readEffect(key, element, slots);
                if (effect != null) { effects.add(effect); }
            }
        }
        List<String> incompatible = new ArrayList<>();
        for (String named : Json.strings(json, "incompatible")) {
            ResourceLocation id = ResourceLocation.tryParse(named);
            if (id != null) { incompatible.add(id.toString()); }
        }
        LastWins.put(ENCHANTMENTS, "Enchantment", key, new EnchantmentDef(key,
                Json.getString(json, "name", "enchantment." + key.getNamespace() + "." + key.getPath()),
                maxLevel,
                Json.choice(json, "rarity", "common", key, RARITIES),
                Collections.unmodifiableList(slots),
                category,
                items,
                (int) min[0], (int) min[1], (int) max[0], (int) max[1],
                Json.getBoolean(json, "treasure", false),
                Collections.unmodifiableList(effects),
                Json.strings(json, "requires"),
                Collections.unmodifiableList(incompatible)));
    }

    private static EnchantmentEffectDef readEffect(ResourceLocation key, JsonObject entry, List<String> slots) {
        Json.unknownKeys(entry, "effects", EFFECT_KEYS);
        String type = Json.choice(entry, "type", "", key, EFFECT_TYPES);
        if (type.isEmpty()) {
            ContentLog.LOGGER.error("An effect in {} has no usable type, skipping it", key);
            return null;
        }
        double[] amount = linear(entry, "amount", 0, 0);
        List<String> from = new ArrayList<>();
        String potion = "";
        boolean fraction = false;
        double radius = DEFAULT_RADIUS;
        double[] duration = {DEFAULT_DURATION, 0};
        if (type.equals("protection")) {
            for (String slot : slots) {
                if (!ARMOR_SLOTS.contains(slot) && !slot.equals(StackModifiers.WORN)) {
                    ContentLog.LOGGER.error("A protection effect in {} needs every slot to be head, chest, legs, feet or worn, because protection only counts on worn armor. Skipping it", key);
                    return null;
                }
            }
            for (String kind : Json.strings(entry, "from")) {
                if (kind.equals("all") || PROTECTIONS.containsKey(kind)) { from.add(kind); }
                else { ContentLog.LOGGER.error("A protection effect in {} names '{}', which is not all, fire, fall, explosion or projectile, skipping that entry", key, kind); }
            }
            if (from.isEmpty()) { from.add("all"); }
            fraction = Json.choice(entry, "mode", "points", key, MODES).equals("fraction");
            if (!fraction) { amount = new double[]{(int) amount[0], (int) amount[1]}; }
        }
        if (type.equals("apply_effect")) {
            potion = Settings.lower(Json.getString(entry, "potion", ""));
            if (potion.isEmpty()) {
                ContentLog.LOGGER.error("An apply_effect in {} names no potion, skipping it", key);
                return null;
            }
            duration = linear(entry, "duration", DEFAULT_DURATION, 0);
        }
        if (type.equals("attract_items")) { radius = Json.ranged(entry, "radius", (float) DEFAULT_RADIUS, 0.5F, (float) MOST_RADIUS, key); }
        if (!type.equals("protection") && entry.has("mode")) { ContentLog.LOGGER.error("An effect in {} sets mode, which only a protection effect reads, ignoring it", key); }
        return new EnchantmentEffectDef(type, Collections.unmodifiableList(from),
                Json.choice(entry, "mob", "any", key, MOBS),
                Json.choice(entry, "on", "attack", key, TRIGGERS),
                potion, amount[0], amount[1], duration[0], duration[1],
                Math.clamp(Json.getInt(entry, "amplifier", 0), 0, MOST),
                Json.choice(entry, "when", DayPhase.ALWAYS, key, DayPhase.NAMES),
                fraction, radius);
    }

    private static double[] linear(JsonObject json, String member, double base, double perLevel) {
        JsonObject object = Json.getJsonObject(json, member, new JsonObject());
        Json.unknownKeys(object, member, LINEAR_KEYS);
        return new double[]{Json.getFloat(object, "base", (float) base), Json.getFloat(object, "perLevel", (float) perLevel)};
    }

    @Nullable public static EnchantmentDef active(ResourceLocation key) { return ACTIVE.get(key); }

    public static Collection<EnchantmentDef> actives() { return ACTIVE.values(); }

    public static void generate() {
        Map<String, Set<String>> tags = new LinkedHashMap<>();
        int made = 0;
        ACTIVE.clear();
        for (EnchantmentDef def : ENCHANTMENTS.values()) {
            if (!ContentRegistry.available(def.requires(), def.key())) { continue; }
            ACTIVE.put(def.key(), def);
            String namespace = def.key().getNamespace();
            if (!def.incompatible().isEmpty()) { GeneratedResources.put(PackType.SERVER_DATA, namespace, TAGS + "/" + EXCLUSIVE + "/" + def.key().getPath() + PackManager.JSON_SUFFIX, exclusive(def).toString()); }
            GeneratedResources.put(PackType.SERVER_DATA, namespace, ELEMENTS + "/" + def.key().getPath() + PackManager.JSON_SUFFIX, build(def).toString());
            GeneratedResources.put(PackType.SERVER_DATA, namespace, ContentFormats.ITEM_TAGS + "/enchantable/" + def.key().getPath() + PackManager.JSON_SUFFIX, supported(def).toString());
            for (String tag : def.treasure() ? List.of("treasure", "tradeable", "on_random_loot") : List.of("non_treasure")) { tags.computeIfAbsent(tag, name -> new LinkedHashSet<>()).add(def.key().toString()); }
            made++;
        }
        for (Map.Entry<String, Set<String>> tag : tags.entrySet()) {
            JsonObject json = Json.obj("replace", false, "values", new ArrayList<>(tag.getValue()));
            GeneratedResources.put(PackType.SERVER_DATA, MINECRAFT, TAGS + "/" + tag.getKey() + PackManager.JSON_SUFFIX, json.toString());
        }
        if (made > 0) { Summary.info("enchantments.generated", "Generated " + made + " enchantment(s) from pack definitions"); }
    }

    private static JsonObject supported(EnchantmentDef def) {
        JsonArray values = new JsonArray();
        if (def.category().equals(ALL)) {
            for (ResourceLocation item : BuiltInRegistries.ITEM.keySet()) { values.add(item.toString()); }
        }
        else if (!def.category().isEmpty()) {
            for (String tag : CATEGORIES.get(def.category())) { values.add("#" + tag); }
        }
        for (String item : def.items()) { values.add(Json.obj("id", Settings.lower(item), "required", false)); }
        return Json.obj("replace", false, "values", values);
    }

    private static JsonObject exclusive(EnchantmentDef def) {
        JsonArray values = new JsonArray();
        for (String named : def.incompatible()) { values.add(Json.obj("id", named, "required", false)); }
        return Json.obj("replace", false, "values", values);
    }

    private static List<String> groups(List<String> slots) {
        List<String> groups = new ArrayList<>(slots);
        groups.remove(StackModifiers.WORN);
        return groups;
    }

    private static boolean javaOnly(EnchantmentEffectDef effect) { return effect.fraction() || effect.type().equals("attract_items"); }

    private static JsonObject whenCheck(String when) {
        boolean day = when.equals(DayPhase.DAY);
        return condition(TIME_CHECK, Json.obj("period", DAY_TICKS, "value", Json.obj("min", day ? 0 : 13000, "max", day ? 12000 : 23000)));
    }

    private static JsonObject timed(JsonObject requirement, String when) {
        if (when.equals(DayPhase.ALWAYS)) { return requirement; }
        return condition("minecraft:all_of", Json.obj("terms", List.of(requirement, whenCheck(when))));
    }

    private static JsonObject build(EnchantmentDef def) {
        int rarity = RARITIES.indexOf(def.rarity());
        JsonObject json = Json.obj("description", Json.obj("translate", def.name()),
                "weight", WEIGHTS[rarity],
                "anvil_cost", ANVIL_COSTS[rarity],
                "max_level", def.maxLevel(),
                "min_cost", cost(def.minBase(), def.minPerLevel()),
                "max_cost", cost(def.maxBase(), def.maxPerLevel()),
                "slots", groups(def.slots()),
                "supported_items", "#" + def.key().getNamespace() + ":enchantable/" + def.key().getPath());
        if (!def.incompatible().isEmpty()) { json.addProperty(EXCLUSIVE, "#" + def.key().getNamespace() + ":" + EXCLUSIVE + "/" + def.key().getPath()); }
        Map<String, JsonArray> effects = new LinkedHashMap<>();
        for (EnchantmentEffectDef effect : def.effects()) {
            if (javaOnly(effect)) { continue; }
            switch (effect.type()) {
                case "protection" -> effects.computeIfAbsent(PROTECTION, name -> new JsonArray()).add(Json.obj("effect", add(effect), "requirements", timed(protection(effect.from()), effect.when())));
                case "damage" -> effects.computeIfAbsent(DAMAGE, name -> new JsonArray()).add(Json.obj("effect", add(effect), "requirements", timed(damage(effect.mob()), effect.when())));
                default -> {
                    if (ContentEffects.find(effect.potion()) == null) {
                        ContentLog.LOGGER.error("Enchantment {} names potion '{}', which is not registered, skipping that effect", def.key(), effect.potion());
                        continue;
                    }
                    effects.computeIfAbsent(POST_ATTACK, name -> new JsonArray()).add(apply(effect));
                }
            }
        }
        if (!effects.isEmpty()) {
            JsonObject held = new JsonObject();
            effects.forEach(held::add);
            json.add("effects", held);
        }
        return json;
    }

    private static JsonObject cost(int base, int perLevel) { return Json.obj("base", base, "per_level_above_first", perLevel); }

    private static JsonObject level(double base, double perLevel) { return Json.obj("type", "minecraft:linear", "base", base, "per_level_above_first", perLevel); }

    private static JsonObject add(EnchantmentEffectDef effect) { return Json.obj("type", "minecraft:add", "value", level(effect.amountBase(), effect.amountPerLevel())); }

    private static JsonObject apply(EnchantmentEffectDef effect) {
        boolean attack = effect.on().equals("attack");
        JsonObject duration = level(effect.durationBase() / 20.0D, effect.durationPerLevel() / 20.0D);
        JsonObject json = Json.obj("enchanted", attack ? "attacker" : "victim",
                "affected", attack ? "victim" : "attacker",
                "effect", Json.obj("type", "minecraft:apply_mob_effect",
                        "to_apply", List.of(effect.potion()),
                        "min_duration", duration, "max_duration", duration,
                        "min_amplifier", effect.amplifier(), "max_amplifier", effect.amplifier()));
        if (!effect.when().equals(DayPhase.ALWAYS)) { json.add("requirements", whenCheck(effect.when())); }
        return json;
    }

    private static JsonObject condition(String type, JsonObject body) {
        JsonObject json = new JsonObject();
        json.addProperty(CONDITION, type);
        body.entrySet().forEach(entry -> json.add(entry.getKey(), entry.getValue()));
        return json;
    }

    private static JsonObject tag(boolean expected, String id) { return Json.obj("expected", expected, "id", MINECRAFT + ":" + id); }

    private static JsonObject sourceTags(String kind) {
        List<JsonObject> tags = new ArrayList<>();
        if (!kind.isEmpty()) { tags.add(tag(true, PROTECTIONS.get(kind))); }
        tags.add(tag(false, BYPASS));
        return condition(DAMAGE_SOURCE, Json.obj("predicate", Json.obj("tags", tags)));
    }

    private static JsonObject protection(List<String> from) {
        if (from.contains("all")) { return sourceTags(""); }
        if (from.size() == 1) { return sourceTags(from.getFirst()); }
        List<JsonObject> terms = new ArrayList<>();
        for (String kind : from) { terms.add(sourceTags(kind)); }
        return condition("minecraft:any_of", Json.obj("terms", terms));
    }

    private static JsonObject damage(String mob) {
        JsonObject direct = condition(DAMAGE_SOURCE, Json.obj("predicate", Json.obj("is_direct", true)));
        if (mob.equals("any")) { return direct; }
        JsonObject entity = condition("minecraft:entity_properties", Json.obj("entity", "this", "predicate", Json.obj(ENTITY_TYPE, "#minecraft:" + mob)));
        return condition("minecraft:all_of", Json.obj("terms", List.of(direct, entity)));
    }
}
