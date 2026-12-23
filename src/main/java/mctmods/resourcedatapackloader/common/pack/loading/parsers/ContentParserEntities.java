package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.entities.behavior.ContentTasks;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.FilterDef;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.StorageDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.BossBarDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityOverrideDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityTypeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.PhaseDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ShadowHandDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnEntryDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnGateDef;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.RocketDef;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.tabs.ContentTabs;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.common.util.IdTargets;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.messages.BossBars;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Enums;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.math.MathUtil;
import static mctmods.resourcedatapackloader.core.util.json.Json.strings;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.ResourceLocation;

public final class ContentParserEntities {
    private static final List<String> ENTITY_KEYS = Collections.unmodifiableList(Arrays.asList("entity", "attributes", "tintParts", "spawns", "sounds", "effects", "pathPriorities", "egg", "bossBar", "name", "texture", "lootTable", "profession", "career", "baby", "keepsBaseBaby", "becomes", "immuneTo", "jumpMultiplier", "fallDamage", "hitEffects", "ignoresEffects", "soundVolume", "soundPitch", "waterSlowdown", "experience", "maxFallHeight", "absorption", "creatureAttribute", "breathesUnderwater", "swims", "amphibious", "despawns", "despawnAfter", "leash", "noAI", "leftHanded", "fireproof", "invulnerable", "glowing", "invisible", "dropChance", "scale", "angryScale", "leashable", "steerable", "width", "height", "trackingRange", "trackingFrequency", "trackVelocity", "hostile", "passive", "ignoresSpawnRules", "targets", "persistent", "silent", "picksUpLoot", "hideArmor", "hideHeld", "tint", "showName", "explodes", "throws", "throwReload", "throwRetreat", "throwAmmo", "throwPower", "throwArc", "explosionPower", "explosionFuse", "explosionFire", "equipment", "biomes", "biomeTypes", "requires", "charges", "pounces", "sniffs", "sleepsByDay", "home", "fleesWhenHurt", "patrols", "swoops", "gusts", "gustPower", "threatLeast", "threatHostile", "tasks", "shoots", "attackReach", "hurtResistance", "stepHeight", "hitFire", "climbs", "teleports", "knockback", "digs", "bright", "collectsExperience", "walks", "throwReturns", "fleesLight", "followsPlayers", "teleportsWhenHit", "pulls", "pullReload", "pullPower", "pullItem", "shadowHand", "galacticraft", "storage", "phases", "dialog", "dimensions", "structures", "radius", "timeFrom", "timeTo", "dayAtLeast", "environments", "moonPhases", "advancement", "scoreAtLeast", "dietAtLeast", "dietCount", "team", "objective", "seasons", "data", "gate", "claim", "kind", "modelBase", "item", "model", "animations", "heldBone", "headBone", "babyScale", "lifespan", "damage", "gravity", "spawnPlacement", "minLight", "maxLight", "noGravity", "pushable", "collidable", "pushedByWater", "breeding", "taming", "launchers", "arrowItem", "pickup", "animationStates", "creatureType", "creativeTab"));
    private static final Set<String> OVERRIDE_KEYS = Collections.unmodifiableSet(new LinkedHashSet<>(Arrays.asList("attributes", "tasks", "spawns", "sounds", "requires", "silent", "glowing", "invisible", "fireproof", "invulnerable", "noAI", "leftHanded", "persistent", "name", "showName", "scale", "immuneTo", "ignoresEffects", "jumpMultiplier", "fallDamage", "hitFire", "teleports", "leashable", "steerable", "effects", "equipment", "absorption", "hurtResistance", "stepHeight", "knockback", "climbs", "pathPriorities", "despawns", "despawnAfter", "experience")));
    private static final List<String> SOUNDS_KEYS = Collections.unmodifiableList(Arrays.asList("ambient", "hurt", "death", "target", "explode", "targetVaries", "throw", "step", "swim", "splash", "fall", "bigFall"));
    private static final List<String> EGG_KEYS = Collections.unmodifiableList(Arrays.asList("primary", "secondary"));
    private static final List<String> EFFECT_KEYS = Collections.unmodifiableList(Arrays.asList("potion", "amplifier"));
    private static final List<String> GALACTICRAFT_KEYS = Collections.unmodifiableList(Arrays.asList("cargoSlots", "tier", "fuelTank", "cargo", "requiredPayload", "payload"));
    private static final List<String> STORAGE_KEYS = Collections.unmodifiableList(Arrays.asList("items", "fluid", "energy", "dropsOnDeath", "runsDry", "openedBy", "nesting"));
    private static final List<String> OPENED_BY = Collections.unmodifiableList(Arrays.asList(StorageDef.ANYONE, StorageDef.OWNER));
    private static final List<String> ITEMS_KEYS = Collections.singletonList("filter");
    private static final List<String> FLUID_KEYS = Collections.unmodifiableList(Arrays.asList("capacity", "buckets", "use", "filter"));
    private static final List<String> ENERGY_KEYS = Collections.unmodifiableList(Arrays.asList("capacity", "transfer", "use"));
    private static final Set<String> PHASE_KEYS = Collections.unmodifiableSet(new LinkedHashSet<>(Lists.plus(Arrays.asList("below", "attributes", "tasks", "charges", "pounces", "gusts", "gustPower", "bossBar", "runs", "leaveRuns", "when"), ScriptRef.KEYS)));
    private static final List<String> SHADOW_HAND_KEYS = Collections.unmodifiableList(Arrays.asList("chance", "reload", "reloadSpread", "search", "light", "minRange", "maxRange", "gravity", "inaccuracy", "inaccuracyPerDifficulty", "leash", "pull", "lift", "overlay", "overlayTicks"));

    private ContentParserEntities() {}

    public static Map<String, Integer> effects(ResourceLocation key, JsonObject json) {
        Map<String, Integer> effects = new LinkedHashMap<>();
        if (json.has("effects")) {
            for (JsonObject effect : Json.objectsOrSkip(Json.getJsonArray(json, "effects"), "An effect in {} is not an object, skipping it", key)) {
                Json.unknownKeys(effect, "effects", EFFECT_KEYS);
                effects.put(Json.getString(effect, "potion", ""), Json.atLeast(effect, "amplifier", 0, 0));
            }
        }
        return effects;
    }

    public static Map<String, String> equipment(ResourceLocation key, JsonObject json) { return equipment(json, "equipment", "Entity variant " + key); }

    public static Map<String, String> equipment(JsonObject json, String member, String owner) {
        Map<String, String> equipment = new LinkedHashMap<>();
        if (json.has(member)) {
            for (Map.Entry<String, JsonElement> entry : Json.getJsonObject(json, member).entrySet()) {
                if (!entry.getValue().isJsonPrimitive()) {
                    ContentLog.LOGGER.error("{} sets slot '{}' to something that is not an item name, ignoring it", owner, entry.getKey());
                    continue;
                }
                equipment.put(entry.getKey(), entry.getValue().getAsString());
            }
        }
        return equipment;
    }

    @Nullable public static EntityVariantDef entityVariant(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "entity file");
        if (json == null) { return null; }
        Json.unknownKeys(json, "the top level", ENTITY_KEYS);
        String base = Json.getString(json, "entity", "");
        String kind = Json.getString(json, "kind", "");
        if (!base.isEmpty() && !kind.isEmpty()) {
            ContentLog.LOGGER.error("Entity file {} sets entity and kind, set one of them, ignoring it", key);
            return null;
        }
        if (!kind.isEmpty()) {
            EntityTypeDef type = ContentParserEntityTypes.read(key, json);
            return type == null ? null : read(key, json, type.base(), type);
        }
        if (base.isEmpty()) {
            ContentLog.LOGGER.error("Entity variant {} names no entity to copy, ignoring it", key);
            return null;
        }
        ContentParserEntityTypes.warnTypeKeys(key, json);
        return read(key, json, new ResourceLocation(base), null);
    }

    @Nullable public static EntityOverrideDef entityOverride(ResourceLocation key, JsonObject contents) {
        IdTargets targets = IdTargets.read(selectors(key, contents.get("entities")), key, "Entity override");
        if (targets == null) {
            ContentLog.LOGGER.error("Entity override {} names no entity it can match under entities, ignoring it", key);
            return null;
        }
        JsonObject json = new JsonObject();
        Set<String> present = new LinkedHashSet<>();
        for (Map.Entry<String, JsonElement> entry : contents.entrySet()) {
            String member = entry.getKey();
            if ("entities".equals(member) || "includesPackTypes".equals(member)) { continue; }
            if (ENTITY_KEYS.contains(member) && !OVERRIDE_KEYS.contains(member)) { ContentLog.LOGGER.error("Entity override {} sets '{}', which an override cannot change, ignoring it", key, member); }
            else if (!ENTITY_KEYS.contains(member)) { ContentLog.LOGGER.warn("Entity override {} has an unknown key '{}', ignoring it", key, member); }
            else if (!"tasks".equals(member) && !"spawns".equals(member)) {
                json.add(member, entry.getValue());
                present.add(member);
            }
        }
        JsonObject tasks = overrideObject(key, contents, "tasks");
        if (tasks != null) {
            json.add("tasks", taskList(key, tasks));
            present.add("tasks");
        }
        List<EntityOverrideDef.SpawnAdd> adds = new ArrayList<>();
        List<String> removes = new ArrayList<>();
        List<ResourceLocation> exact = exactIds(selectors(key, contents.get("entities")));
        JsonObject spawns = overrideObject(key, contents, "spawns");
        if (spawns != null) {
            Json.unknownKeys(spawns, "spawns", Arrays.asList("add", "remove"));
            removes.addAll(strings(spawns, "remove"));
            JsonArray added = Json.getJsonArray(spawns, "add", new JsonArray());
            if (added.size() > 0 && exact.isEmpty()) { ContentLog.LOGGER.error("Entity override {}: spawn add needs entity ids, so its entities must be exact ids with no @modid or regex; the adds are dropped", key); }
            else { spawnAdds(key, added, adds); }
            present.add("spawns");
        }
        EntityVariantDef variant = read(key, json, new ResourceLocation("minecraft:pig"), null);
        return new EntityOverrideDef(key, targets, variant, present, adds, removes, exact, Json.getBoolean(contents, "includesPackTypes", false));
    }

    @Nullable private static JsonElement selectors(ResourceLocation key, @Nullable JsonElement element) {
        if (element == null) { return null; }
        JsonArray kept = new JsonArray();
        List<JsonElement> words = new ArrayList<>();
        if (element.isJsonArray()) { for (JsonElement each : element.getAsJsonArray()) { words.add(each); } }
        else { words.add(element); }
        for (JsonElement word : words) {
            String text = word.isJsonPrimitive() ? word.getAsString().trim() : "";
            if (text.startsWith("#") || text.startsWith("team:") || text.startsWith("tag:")) { ContentLog.LOGGER.error("Entity override {} lists '{}', but an override takes entity ids, @modid and /regex/ only, skipping it", key, text); }
            else { kept.add(word); }
        }
        return kept;
    }

    private static List<ResourceLocation> exactIds(@Nullable JsonElement selected) {
        List<ResourceLocation> ids = new ArrayList<>();
        if (selected == null) { return ids; }
        for (JsonElement word : selected.getAsJsonArray()) {
            String text = word.isJsonPrimitive() ? word.getAsString().trim() : "";
            if (text.isEmpty() || text.startsWith("@") || text.startsWith("/") && text.endsWith("/") && text.length() > 1) { return new ArrayList<>(); }
            ids.add(new ResourceLocation(text));
        }
        return ids;
    }

    @Nullable private static JsonObject overrideObject(ResourceLocation key, JsonObject contents, String member) {
        if (!contents.has(member)) { return null; }
        JsonObject found = Json.objectOrNull(contents, member);
        if (found == null) { ContentLog.LOGGER.error("Entity override {} sets {} to something that is not an object, ignoring it", key, member); }
        return found;
    }

    private static JsonArray taskList(ResourceLocation key, JsonObject tasks) {
        Json.unknownKeys(tasks, "tasks", Arrays.asList("add", "remove"));
        JsonArray list = new JsonArray();
        List<String> removed = strings(tasks, "remove");
        if (removed.contains("*")) { list.add("-*"); }
        for (String name : removed) { if (!"*".equals(name)) { list.add("-" + name); } }
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(tasks, "add", new JsonArray()), "A tasks add entry in {} is not an object, skipping it", key)) { list.add(entry); }
        return list;
    }

    private static void spawnAdds(ResourceLocation key, JsonArray added, List<EntityOverrideDef.SpawnAdd> adds) {
        for (JsonObject entry : Json.objectsOrSkip(added, "A spawn add entry in {} is not an object, skipping it", key)) {
            JsonObject wrapper = new JsonObject();
            JsonArray single = new JsonArray();
            single.add(entry);
            wrapper.add("spawns", single);
            List<String> biomes = new ArrayList<>();
            for (String biome : strings(entry, "biomes")) {
                if (biome.startsWith("#")) { ContentLog.LOGGER.error("Entity override {} lists the biome tag '{}', but 1.12.2 has no biome tags, so use biomeTypes; skipping it", key, biome); }
                else { biomes.add(biome); }
            }
            for (SpawnEntryDef def : ContentParser.spawns(key, wrapper, "creatureType", false)) { adds.add(new EntityOverrideDef.SpawnAdd(def, biomes, strings(entry, "biomeTypes"))); }
        }
    }

    private static EntityVariantDef read(ResourceLocation key, JsonObject json, ResourceLocation base, @Nullable EntityTypeDef type) {
        Map<String, Double> attributes = numbers(key, json, "attributes", "attribute", JsonElement::getAsDouble);
        List<String> tintParts = new ArrayList<>();
        for (String part : strings(json, "tintParts")) { tintParts.add(Settings.lower(part)); }
        if (tintParts.isEmpty()) { tintParts.add(EntityVariantDef.BODY); }
        List<SpawnEntryDef> spawns = ContentParser.spawns(key, json, "creatureType", false);
        JsonObject sounds = Json.getJsonObject(json, "sounds", new JsonObject());
        Json.unknownKeys(sounds, "sounds", SOUNDS_KEYS);
        Map<String, Integer> effects = effects(key, json);
        Map<String, Float> priorities = numbers(key, json, "pathPriorities", "path priority", JsonElement::getAsFloat);
        JsonObject egg = Json.objectOrNull(json, "egg");
        if (egg != null) { Json.unknownKeys(egg, "egg", EGG_KEYS); }
        BossBarDef bar = BossBars.read("Entity variant " + key, json);
        boolean wantsEgg = !json.has("egg") || egg != null || Json.getBoolean(json, "egg", true);
        ContentTabs.eggTab(key, Json.getString(json, "creativeTab", "").trim());
        return new EntityVariantDef(key, base,
                Json.getString(json, "name", ""),
                Json.getString(json, "texture", ""),
                Json.getString(json, "lootTable", ""),
                Json.getString(json, "profession", ""),
                Json.atLeast(json, "career", 0, 0),
                baby(json),
                Json.getBoolean(json, "keepsBaseBaby", false),
                ContentParser.picks(json, "becomes", "variant"),
                Json.getString(sounds, "ambient", ""),
                Json.getString(sounds, "hurt", ""),
                Json.getString(sounds, "death", ""),
                strings(json, "immuneTo"),
                Json.atLeast(json, "jumpMultiplier", 1.0F, 0.1F),
                Json.atLeast(json, "fallDamage", 1.0F, 0.0F),
                Json.getBoolean(json, "hitEffects", true),
                strings(json, "ignoresEffects"),
                Json.atLeast(json, "soundVolume", 1.0F, 0.0F),
                Json.atLeast(json, "soundPitch", 1.0F, 0.1F),
                Json.atLeast(json, "waterSlowdown", 0.8F, 0.0F),
                Json.atLeast(json, "experience", -1, -1),
                Json.atLeast(json, "maxFallHeight", -1, -1),
                Json.atLeast(json, "absorption", 0.0F, 0.0F),
                Json.getString(json, "creatureAttribute", ""),
                Json.getBoolean(json, "breathesUnderwater", false),
                Json.getBoolean(json, "swims", false),
                Json.getBoolean(json, "amphibious", false),
                Json.getBoolean(json, "despawns", true),
                Json.atLeast(json, "despawnAfter", 0, 0) * MathUtil.TICKS_PER_SECOND,
                dropsLead(key, json),
                Json.getBoolean(json, "noAI", false),
                Json.getBoolean(json, "leftHanded", false),
                Json.getBoolean(json, "fireproof", false),
                Json.getBoolean(json, "invulnerable", false),
                Json.getBoolean(json, "glowing", false),
                Json.getBoolean(json, "invisible", false),
                Json.chance(json, "dropChance", 0.0F),
                Json.atLeast(json, "scale", 1.0F, 0.05F),
                Json.atLeast(json, "angryScale", Json.getFloat(json, "scale", 1.0F), 0.05F),
                Json.getBoolean(json, "leashable", false),
                Json.getBoolean(json, "steerable", false),
                Json.atLeast(json, "width", 0.0F, 0.0F),
                Json.atLeast(json, "height", 0.0F, 0.0F),
                effects, priorities,
                wantsEgg,
                egg == null || !egg.has("primary") ? -1 : ContentTypes.color(Json.getString(egg, "primary", ""), key + " egg primary"),
                egg == null || !egg.has("secondary") ? -1 : ContentTypes.color(Json.getString(egg, "secondary", ""), key + " egg secondary"),
                Json.atLeast(json, "trackingRange", 80, 1),
                Json.atLeast(json, "trackingFrequency", 3, 1),
                Json.getBoolean(json, "trackVelocity", true),
                attributes,
                Json.getBoolean(json, "hostile", false),
                Json.getBoolean(json, "passive", false),
                Json.getBoolean(json, "ignoresSpawnRules", false),
                strings(json, "targets"),
                Json.getBoolean(json, "persistent", false),
                Json.getBoolean(json, "silent", false),
                Json.getBoolean(json, "picksUpLoot", false),
                Json.getBoolean(json, "hideArmor", false),
                Json.getBoolean(json, "hideHeld", false),
                json.has("tint") ? ContentTypes.color(Json.getString(json, "tint", ""), key + " tint") : 0,
                tintParts,
                Json.getBoolean(json, "showName", false),
                Json.getBoolean(json, "explodes", false),
                Json.getBoolean(json, "throws", false),
                Json.atLeast(json, "throwReload", 0, 0) * MathUtil.TICKS_PER_SECOND,
                Json.atLeast(json, "throwRetreat", 0, 0) * MathUtil.TICKS_PER_SECOND,
                Json.atLeast(json, "throwAmmo", 0, 0),
                Json.atLeast(json, "throwPower", 1.0F, 0.0F),
                Json.getFloat(json, "throwArc", 0.35F),
                Json.atLeast(json, "explosionPower", 3.0F, 0.0F),
                Json.atLeast(json, "explosionFuse", 30, 1),
                Json.getBoolean(json, "explosionFire", false),
                equipment(key, json), spawns,
                strings(json, "biomes"), strings(json, "biomeTypes"), strings(json, "requires"),
                Json.getBoolean(json, "charges", false),
                Json.getBoolean(json, "pounces", false),
                Json.atLeast(json, "sniffs", 0, 0),
                Json.getBoolean(json, "sleepsByDay", false),
                Json.atLeast(json, "home", 0, 0),
                Json.chance(json, "fleesWhenHurt", 0.0F),
                Json.getBoolean(json, "patrols", false),
                Json.getBoolean(json, "swoops", false),
                Json.getBoolean(json, "gusts", false),
                Json.atLeast(json, "gustPower", 1.5F, 0.1F),
                Json.atLeast(json, "threatLeast", 0, 0),
                Json.atLeast(json, "threatHostile", 0, 0),
                ContentTasks.parse(key, json, ContentParserShoots.read("Entity variant " + key, json)),
                Json.atLeast(json, "attackReach", 0.0F, 0.0F),
                Json.atLeast(json, "hurtResistance", -1, -1),
                json.has("stepHeight") ? Json.atLeast(json, "stepHeight", 0.0F, 0.0F) : -1.0F,
                Json.getBoolean(json, "hitFire", true),
                Json.flagOrNull(json, "climbs", false),
                Json.getBoolean(json, "teleports", true),
                json.has("knockback") ? Json.atLeast(json, "knockback", 0.4F, 0.0F) : -1.0F,
                json.has("explosionPower") || json.has("explosionFuse"),
                Json.getBoolean(json, "digs", false),
                Json.getString(sounds, "target", ""),
                Json.getString(sounds, "explode", ""),
                Json.atLeast(sounds, "targetVaries", 0.0F, 0.0F),
                Json.getBoolean(json, "bright", false),
                Json.getBoolean(json, "collectsExperience", false),
                Json.getBoolean(json, "walks", false),
                Json.getBoolean(json, "throwReturns", false),
                Json.getString(sounds, "throw", ""),
                Json.clamped(json, "fleesLight", 0, 0, 15),
                Json.atLeast(json, "followsPlayers", 0, 0),
                Json.atLeast(json, "teleportsWhenHit", 0, 0),
                Json.getBoolean(json, "pulls", false),
                Json.atLeast(json, "pullReload", 5, 1) * MathUtil.TICKS_PER_SECOND,
                Json.atLeast(json, "pullPower", 1.0F, 0.1F),
                Json.getString(json, "pullItem", "minecraft:ender_pearl").trim(), shadowHand(key, json),
                rocket(key, json), storage(key, json), SpawnGateDef.read(key, json, "Entity variant"), bar, phases(key, json, bar != null),
                Json.getString(json, "dialog", "").trim(), Json.getBoolean(json, "noGravity", false), type);
    }

    private static List<PhaseDef> phases(ResourceLocation key, JsonObject json, boolean hasBar) {
        List<PhaseDef> phases = new ArrayList<>();
        boolean hostile = Json.getBoolean(json, "hostile", false) && !Json.getBoolean(json, "passive", false);
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "phases", new JsonArray()), "Entity variant {} has a phases entry that is not an object, ignoring it", key)) {
            for (Map.Entry<String, JsonElement> member : entry.entrySet()) {
                if (!PHASE_KEYS.contains(member.getKey())) { ContentLog.LOGGER.error("Entity variant {} has a phase key '{}', which is not one of {}, so it is ignored", key, member.getKey(), PHASE_KEYS); }
            }
            float below = Json.getFloat(entry, "below", 0.0F);
            if (below <= 0.0F || below >= 1.0F) {
                ContentLog.LOGGER.error("Entity variant {} has a phase whose below is {}, which is not above 0 and under 1, so the phase is dropped", key, below);
                continue;
            }
            boolean repeated = false;
            for (PhaseDef earlier : phases) { repeated |= earlier.below == below; }
            if (repeated) {
                ContentLog.LOGGER.error("Entity variant {} has two phases with below {}, so the later one is dropped", key, below);
                continue;
            }
            Map<String, Double> attributes = numbers(key, entry, "attributes", "phase attribute", JsonElement::getAsDouble);
            attributes.keySet().removeIf(name -> {
                boolean health = ContentAttributes.lookup(name) == SharedMonsterAttributes.MAX_HEALTH;
                if (health) { ContentLog.LOGGER.error("Entity variant {} sets maxHealth in the phase below {}, which would move the threshold itself, so it is ignored", key, below); }
                return health;
            });
            BossBarDef bar = BossBars.read("Entity variant " + key + " phase below " + below, entry);
            if (bar != null && !hasBar) {
                ContentLog.LOGGER.error("Entity variant {} sets a bossBar in the phase below {}, but the variant has no bossBar of its own, so the phase's is dropped", key, below);
                bar = null;
            }
            boolean charges = Json.getBoolean(entry, "charges", false);
            boolean pounces = Json.getBoolean(entry, "pounces", false);
            boolean gusts = Json.getBoolean(entry, "gusts", false);
            if (!hostile && (charges || pounces || gusts)) {
                ContentLog.LOGGER.error("Entity variant {} asks for attack behaviors in the phase below {}, but is not hostile, so they are ignored", key, below);
                charges = false;
                pounces = false;
                gusts = false;
            }
            ScriptRef script = ScriptRef.read(key, entry);
            phases.add(new PhaseDef(below, attributes, ContentTasks.parse(key, entry), charges, pounces, gusts, Json.atLeast(entry, "gustPower", 1.5F, 0.1F), bar,
                    RunSpec.of(Json.getString(entry, Json.RUNS, "").trim(), script), RunSpec.of(Json.getString(entry, "leaveRuns", "").trim(), script), entry.has("when") ? CardParser.when(Json.getJsonObject(entry, "when"), key, "Entity variant") : null));
        }
        phases.sort((a, b) -> Float.compare(b.below, a.below));
        return phases;
    }

    private static <T> Map<String, T> numbers(ResourceLocation key, JsonObject json, String member, String what, Function<JsonElement, T> read) {
        Map<String, T> found = new LinkedHashMap<>();
        if (!json.has(member)) { return found; }
        for (Map.Entry<String, JsonElement> entry : Json.getJsonObject(json, member).entrySet()) {
            if (!entry.getValue().isJsonPrimitive() || !entry.getValue().getAsJsonPrimitive().isNumber()) {
                ContentLog.LOGGER.error("Entity variant {} sets {} '{}' to something that is not a number, ignoring it", key, what, entry.getKey());
                continue;
            }
            found.put(entry.getKey(), read.apply(entry.getValue()));
        }
        return found;
    }

    @Nullable private static RocketDef rocket(ResourceLocation key, JsonObject json) {
        if (!json.has("galacticraft")) { return null; }
        JsonObject rocket = Json.getJsonObject(json, "galacticraft");
        Json.unknownKeys(rocket, "galacticraft", GALACTICRAFT_KEYS);
        int slots = Json.getInt(rocket, "cargoSlots", 0);
        if (slots != 0 && slots != 27 && slots != 36 && slots != 54) {
            ContentLog.LOGGER.error("Entity variant {} sets cargoSlots to {}, which is not one of 0, 27, 36 or 54, using 0", key, slots);
            slots = 0;
        }
        return new RocketDef(Json.atLeast(rocket, "tier", -1, -1), Json.atLeast(rocket, "fuelTank", -1, -1), slots,
                new FilterDef(entries(key, rocket, "cargo", "max", 0)), entries(key, rocket, "requiredPayload", "count", 1), entries(key, rocket, "payload", "count", 1));
    }

    @Nullable private static ShadowHandDef shadowHand(ResourceLocation key, JsonObject json) {
        if (!json.has("shadowHand")) { return null; }
        JsonObject hand = Json.objectOrNull(json, "shadowHand");
        if (hand == null) {
            ContentLog.LOGGER.error("Entity variant {} sets shadowHand to something that is not an object, so it throws no shadow hand", key);
            return null;
        }
        Json.unknownKeys(hand, "shadowHand", SHADOW_HAND_KEYS);
        float least = Json.atLeast(hand, "minRange", 3.0F, 0.0F);
        String overlay = Json.getString(hand, "overlay", "").trim();
        if (!overlay.isEmpty()) { VanillaClients.clientDrawn(key, "shadowHand.overlay"); }
        return new ShadowHandDef(Json.chance(hand, "chance", 0.5F), Json.atLeast(hand, "reload", 200, 1), Json.atLeast(hand, "reloadSpread", 32, 0),
                Json.atLeast(hand, "search", 16.0F, 1.0F), Json.clamped(hand, "light", 5, 0, 15), least, Json.atLeast(hand, "maxRange", 10.0F, least),
                Json.atLeast(hand, "gravity", 0.03F, 0.0F), Json.atLeast(hand, "inaccuracy", 14.0F, 0.0F), Json.atLeast(hand, "inaccuracyPerDifficulty", 4.0F, 0.0F),
                Json.atLeast(hand, "leash", 32.0F, 1.0F), Json.atLeast(hand, "pull", 0.31F, 0.0F), Json.atLeast(hand, "lift", 0.1F, 0.0F), overlay, Json.atLeast(hand, "overlayTicks", 60, 1));
    }

    @Nullable private static StorageDef storage(ResourceLocation key, JsonObject json) {
        if (!json.has("storage")) { return null; }
        JsonObject storage = Json.getJsonObject(json, "storage");
        Json.unknownKeys(storage, "storage", STORAGE_KEYS);
        JsonObject items = Json.getJsonObject(storage, "items", new JsonObject());
        Json.unknownKeys(items, "items", ITEMS_KEYS);
        JsonObject fluid = Json.getJsonObject(storage, "fluid", new JsonObject());
        Json.unknownKeys(fluid, "fluid", FLUID_KEYS);
        int fluidCapacity = Json.atLeast(fluid, "capacity", 0, 0);
        JsonObject energy = Json.getJsonObject(storage, "energy", new JsonObject());
        Json.unknownKeys(energy, "energy", ENERGY_KEYS);
        int energyCapacity = Json.atLeast(energy, "capacity", 0, 0);
        int energyTransfer = Json.clamped(energy, "transfer", energyCapacity, 0, energyCapacity);
        int gauges = (fluidCapacity > 0 ? 1 : 0) + (energyCapacity > 0 ? 1 : 0);
        boolean hasItems = storage.has("items");
        if (!hasItems && gauges == 0) {
            ContentLog.LOGGER.error("The storage on entity variant {} holds no items, fluid or energy, ignoring it", key);
            return null;
        }
        return new StorageDef(hasItems, new FilterDef(entries(key, items, "filter", "max", 0)), fluidCapacity, new FilterDef(entries(key, fluid, "filter", "max", 0)), energyCapacity, energyTransfer,
                Json.getBoolean(fluid, "buckets", false), Json.getBoolean(storage, "dropsOnDeath", true), Json.atLeast(fluid, "use", 0, 0),
                Json.atLeast(energy, "use", 0, 0), runsDry(key, storage),
                StorageDef.OWNER.equals(Json.choice(storage, "openedBy", StorageDef.ANYONE, "Entity variant " + key, OPENED_BY)), Json.getBoolean(storage, "nesting", true));
    }

    private static StorageDef.Dry runsDry(ResourceLocation key, JsonObject storage) {
        String named = Json.getString(storage, "runsDry", "stops");
        StorageDef.Dry dry = Enums.byName(StorageDef.Dry.class, named);
        if (dry != null) { return dry; }
        ContentLog.LOGGER.error("The storage on entity variant {} sets runsDry to '{}', which is not stops, slows or hurts, so it stops", key, named);
        return StorageDef.Dry.STOPS;
    }

    private static List<FilterDef.Entry> entries(ResourceLocation key, JsonObject json, String list, String amount, int least) {
        List<FilterDef.Entry> entries = new ArrayList<>();
        if (!json.has(list)) { return entries; }
        for (JsonElement element : Json.getJsonArray(json, list)) {
            JsonObject entry = element.isJsonObject() ? element.getAsJsonObject() : new JsonObject();
            Json.unknownKeys(entry, list, Arrays.asList("item", "oreDict", "fluid", amount));
            String item = Json.getString(entry, "item", "");
            String oreDict = Json.getString(entry, "oreDict", "");
            String fluid = Json.getString(entry, "fluid", "");
            if (item.isEmpty() && oreDict.isEmpty() && fluid.isEmpty()) {
                ContentLog.LOGGER.error("A {} entry in {} names no item, oreDict or fluid, skipping it", list, key);
                continue;
            }
            entries.add(new FilterDef.Entry(key, item, oreDict, fluid, Json.atLeast(entry, amount, least, least)));
        }
        return entries;
    }

    private static boolean dropsLead(ResourceLocation key, JsonObject json) {
        String leash = Json.getString(json, "leash", "drop");
        if ("delete".equals(leash)) { return false; }
        if (!"drop".equals(leash)) { ContentLog.LOGGER.error("The leash '{}' in {} is not drop or delete, using drop", leash, key); }
        return true;
    }

    private static float baby(JsonObject json) {
        if (!json.has("baby")) { return 0.0F; }
        JsonElement held = json.get("baby");
        if (held.isJsonPrimitive() && held.getAsJsonPrimitive().isBoolean()) { return held.getAsBoolean() ? 1.0F : 0.0F; }
        return Json.chance(json, "baby", 0.0F);
    }
}
