package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.entities.ContentEntityTypes;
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
import mctmods.resourcedatapackloader.common.pack.definitions.games.PickDef;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.RocketDef;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserShoots;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.common.util.IdTargets;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.messages.BossBars;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Enums;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.SharedConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.attributes.Attributes;

public final class ContentEntityParser {
    private static final Set<String> PHASE_KEYS = new LinkedHashSet<>(Lists.plus(List.of("below", "attributes", "tasks", "charges", "pounces", "gusts", "gustPower", "bossBar", "runs", "leaveRuns", "when"), ScriptRef.KEYS));
    private static final List<String> ENTITY_KEYS = List.of("entity", "attributes", "tintParts", "spawns", "sounds", "effects", "pathPriorities", "egg", "bossBar", "name", "texture", "lootTable", "profession", "career", "baby", "keepsBaseBaby", "becomes", "immuneTo", "jumpMultiplier", "fallDamage", "hitEffects", "ignoresEffects", "soundVolume", "soundPitch", "waterSlowdown", "experience", "maxFallHeight", "absorption", "creatureAttribute", "breathesUnderwater", "swims", "amphibious", "despawns", "despawnAfter", "leash", "noAI", "leftHanded", "fireproof", "invulnerable", "glowing", "invisible", "dropChance", "scale", "angryScale", "leashable", "steerable", "width", "height", "trackingRange", "trackingFrequency", "trackVelocity", "hostile", "passive", "ignoresSpawnRules", "targets", "persistent", "silent", "picksUpLoot", "hideArmor", "hideHeld", "tint", "showName", "explodes", "throws", "throwReload", "throwRetreat", "throwAmmo", "throwPower", "throwArc", "explosionPower", "explosionFuse", "explosionFire", "equipment", "biomes", "biomeTypes", "requires", "charges", "pounces", "sniffs", "sleepsByDay", "home", "fleesWhenHurt", "patrols", "swoops", "gusts", "gustPower", "threatLeast", "threatHostile", "tasks", "shoots", "attackReach", "hurtResistance", "stepHeight", "hitFire", "climbs", "teleports", "knockback", "digs", "bright", "collectsExperience", "walks", "throwReturns", "fleesLight", "followsPlayers", "teleportsWhenHit", "pulls", "pullReload", "pullPower", "pullItem", "shadowHand", "adastra", "storage", "phases", "dialog", "dimensions", "structures", "radius", "timeFrom", "timeTo", "dayAtLeast", "environments", "moonPhases", "advancement", "scoreAtLeast", "dietAtLeast", "dietCount", "team", "objective", "tag", "notTeam", "anyTeam", "scoreOf", "seasons", "data", "gate", "claim", "kind", "modelBase", "item", "model", "animations", "animationStates", "heldBone", "headBone", "babyScale", "lifespan", "damage", "gravity", "spawnPlacement", "minLight", "maxLight", "noGravity", "pushable", "collidable", "pushedByWater", "breeding", "taming", "launchers", "arrowItem", "pickup", "ai", "brain", "creatureType", "creativeTab");
    private static final Set<String> OVERRIDE_KEYS = new LinkedHashSet<>(List.of("attributes", "tasks", "brain", "spawns", "sounds", "requires", "silent", "glowing", "invisible", "fireproof", "invulnerable", "noAI", "leftHanded", "persistent", "name", "showName", "scale", "immuneTo", "ignoresEffects", "jumpMultiplier", "fallDamage", "hitFire", "teleports", "leashable", "steerable", "effects", "equipment", "absorption", "hurtResistance", "stepHeight", "knockback", "climbs", "pathPriorities", "despawns", "despawnAfter", "experience"));
    private static final List<String> SOUNDS_KEYS = List.of("ambient", "hurt", "death", "target", "explode", "targetVaries", "throw", "step", "swim", "splash", "fall", "bigFall");
    private static final List<String> EGG_KEYS = List.of("primary", "secondary");
    private static final List<String> EFFECT_KEYS = List.of("potion", "amplifier");
    private static final List<String> ADASTRA_KEYS = List.of("cargoSlots", "tier", "fuelTank", "cargo", "requiredPayload", "payload");
    private static final List<String> STORAGE_KEYS = List.of("items", "fluid", "energy", "dropsOnDeath", "runsDry", "openedBy", "nesting");
    private static final List<String> OPENED_BY = List.of(StorageDef.ANYONE, StorageDef.OWNER);
    private static final List<String> ITEMS_KEYS = List.of("filter");
    private static final List<String> FLUID_KEYS = List.of("capacity", "buckets", "use", "filter");
    private static final List<String> ENERGY_KEYS = List.of("capacity", "transfer", "use");
    private static final List<String> SHADOW_HAND_KEYS = List.of("chance", "reload", "reloadSpread", "search", "light", "minRange", "maxRange", "gravity", "inaccuracy", "inaccuracyPerDifficulty", "leash", "pull", "lift", "overlay", "overlayTicks");

    private ContentEntityParser() {}

    @Nullable public static EntityVariantDef parse(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "entity file");
        if (json == null) { return null; }
        Json.unknownKeys(json, "the top level", ENTITY_KEYS);
        ContentEntityTypes.eggTab(key, Json.getString(json, "creativeTab", "").trim());
        String named = Json.getString(json, "entity", "");
        ResourceLocation base = ContentParser.location(named);
        String kind = Json.getString(json, "kind", "");
        if (!named.isEmpty() && !kind.isEmpty()) {
            ContentLog.LOGGER.error("Entity file {} sets entity and kind, set one of them, ignoring it", key);
            return null;
        }
        if (!kind.isEmpty()) {
            EntityTypeDef type = ContentEntityTypeParser.read(key, json);
            return type == null ? null : read(key, json, type.base(), type);
        }
        if (base == null) {
            ContentLog.LOGGER.error("Entity variant {} names no entity to copy, ignoring it", key);
            return null;
        }
        ContentEntityTypeParser.warnTypeKeys(key, json);
        return read(key, json, base, null);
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
            Json.unknownKeys(spawns, "spawns", List.of("add", "remove"));
            removes.addAll(Json.strings(spawns, "remove"));
            JsonArray added = Json.getJsonArray(spawns, "add", new JsonArray());
            if (!added.isEmpty() && exact.isEmpty()) { ContentLog.LOGGER.error("Entity override {}: spawn add needs entity ids, so its entities must be exact ids with no @modid or regex; the adds are dropped", key); }
            else { spawnAdds(key, added, adds); }
            present.add("spawns");
        }
        EntityVariantDef variant = read(key, json, ResourceLocation.parse("minecraft:pig"), null);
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
            ResourceLocation id = ResourceLocation.tryParse(text);
            if (id != null) { ids.add(id); }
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
        Json.unknownKeys(tasks, "tasks", List.of("add", "remove"));
        JsonArray list = new JsonArray();
        List<String> removed = Json.strings(tasks, "remove");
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
            for (SpawnEntryDef def : spawns(key, wrapper)) { adds.add(new EntityOverrideDef.SpawnAdd(def, Json.strings(entry, "biomes"), Json.strings(entry, "biomeTypes"))); }
        }
    }

    private static EntityVariantDef read(ResourceLocation key, JsonObject json, ResourceLocation base, @Nullable EntityTypeDef type) {
        List<String> tintParts = new ArrayList<>();
        for (String part : Json.strings(json, "tintParts")) {
            String named = Settings.lower(part);
            if (EntityVariantDef.PARTS.contains(named)) { tintParts.add(named); }
            else { ContentLog.LOGGER.error("Entity variant {} tints part '{}', which is not one of {}, leaving it out", key, part, EntityVariantDef.PARTS); }
        }
        if (tintParts.isEmpty()) { tintParts.add(EntityVariantDef.BODY); }
        JsonObject sounds = Json.getJsonObject(json, "sounds", new JsonObject());
        Json.unknownKeys(sounds, "sounds", SOUNDS_KEYS);
        JsonObject egg = GsonHelper.isObjectNode(json, "egg") ? Json.getJsonObject(json, "egg") : null;
        if (egg != null) { Json.unknownKeys(egg, "egg", EGG_KEYS); }
        BossBarDef bar = BossBars.read("Entity variant " + key, json);
        boolean wantsEgg = !json.has("egg") || egg != null || Json.getBoolean(json, "egg", true);
        float scale = Math.max(0.05F, Json.getFloat(json, "scale", 1.0F));
        return new EntityVariantDef(key, base,
                Json.getString(json, "name", ""),
                Json.getBoolean(json, "showName", false),
                Json.getString(json, "texture", "").trim(),
                Json.getString(json, "lootTable", "").trim(),
                Json.getString(json, "profession", "").trim(),
                Math.max(0, Json.getInt(json, "career", 0)),
                baby(json),
                picks(key, json),
                new EntityVariantDef.Sounds(Json.getString(sounds, "ambient", "").trim(), Json.getString(sounds, "hurt", "").trim(), Json.getString(sounds, "death", "").trim(),
                        Json.getString(sounds, "target", "").trim(), Json.getString(sounds, "explode", "").trim(), Json.getString(sounds, "throw", "").trim(), Math.max(0.0F, Json.getFloat(sounds, "targetVaries", 0.0F)),
                        Math.max(0.0F, Json.getFloat(json, "soundVolume", 1.0F)), Math.max(0.1F, Json.getFloat(json, "soundPitch", 1.0F))),
                Settings.lowered(Json.strings(json, "immuneTo")),
                Settings.lowered(Json.strings(json, "ignoresEffects")),
                new EntityVariantDef.Physics(Math.max(0.1F, Json.getFloat(json, "jumpMultiplier", 1.0F)), Math.max(0.0F, Json.getFloat(json, "fallDamage", 1.0F)),
                        Math.max(-1, Json.getInt(json, "maxFallHeight", -1)), Math.max(0.0F, Json.getFloat(json, "waterSlowdown", 0.8F)),
                        Json.getBoolean(json, "breathesUnderwater", false), Json.getBoolean(json, "swims", false), Json.getBoolean(json, "amphibious", false),
                        json.has("stepHeight") ? Math.max(0.0F, Json.getFloat(json, "stepHeight", 0.0F)) : -1.0F,
                        json.has("climbs") ? Json.getBoolean(json, "climbs", false) : null, Json.getBoolean(json, "teleports", true),
                        Math.max(-1, Json.getInt(json, "hurtResistance", -1)), Json.getBoolean(json, "walks", false)),
                Math.max(-1, Json.getInt(json, "experience", -1)),
                Math.max(0.0F, Json.getFloat(json, "absorption", 0.0F)),
                Settings.lower(Json.getString(json, "creatureAttribute", "")),
                effects(key, json),
                Json.getBoolean(json, "despawns", true),
                Math.max(0, Json.getInt(json, "despawnAfter", 0)) * SharedConstants.TICKS_PER_SECOND,
                dropsLead(key, json),
                new EntityVariantDef.Flags(Json.getBoolean(json, "noAI", false), Json.getBoolean(json, "leftHanded", false), Json.getBoolean(json, "fireproof", false),
                        Json.getBoolean(json, "invulnerable", false), Json.getBoolean(json, "glowing", false), Json.getBoolean(json, "invisible", false),
                        Json.getBoolean(json, "persistent", false), Json.getBoolean(json, "silent", false), Json.getBoolean(json, "picksUpLoot", false),
                        Json.getBoolean(json, "hideArmor", false), Json.getBoolean(json, "hideHeld", false), Json.getBoolean(json, "leashable", false),
                        Json.getBoolean(json, "steerable", false), Json.getBoolean(json, "ignoresSpawnRules", false),
                        Json.getBoolean(json, "bright", false), Json.getBoolean(json, "keepsBaseBaby", false),
                        Json.getBoolean(json, "collectsExperience", false)),
                Mth.clamp(Json.getFloat(json, "dropChance", 0.0F), 0.0F, 1.0F),
                scale,
                Math.max(0.05F, Json.getFloat(json, "angryScale", scale)),
                Math.max(0.0F, Json.getFloat(json, "width", 0.0F)),
                Math.max(0.0F, Json.getFloat(json, "height", 0.0F)),
                pathPriorities(key, json),
                new EntityVariantDef.Egg(wantsEgg, egg == null || !egg.has("primary") ? -1 : ContentParser.color(Json.getString(egg, "primary", ""), key + " egg primary"),
                        egg == null || !egg.has("secondary") ? -1 : ContentParser.color(Json.getString(egg, "secondary", ""), key + " egg secondary")),
                new EntityVariantDef.Tracking(Math.max(1, Json.getInt(json, "trackingRange", 80)), Math.max(1, Json.getInt(json, "trackingFrequency", 3)), Json.getBoolean(json, "trackVelocity", true)),
                doubles(key, json, "attributes", "attribute"),
                Json.getBoolean(json, "hostile", false),
                Json.getBoolean(json, "passive", false),
                Json.strings(json, "targets"),
                json.has("tint") ? ContentParser.color(Json.getString(json, "tint", ""), key + " tint") : 0,
                tintParts,
                new EntityVariantDef.Combat(Json.getBoolean(json, "explodes", false), Math.max(0.0F, Json.getFloat(json, "explosionPower", 3.0F)),
                        Math.max(1, Json.getInt(json, "explosionFuse", 30)), Json.getBoolean(json, "explosionFire", false),
                        Json.getBoolean(json, "throws", false), Math.max(0, Json.getInt(json, "throwReload", 0)) * SharedConstants.TICKS_PER_SECOND, Math.max(0, Json.getInt(json, "throwRetreat", 0)) * SharedConstants.TICKS_PER_SECOND,
                        Math.max(0, Json.getInt(json, "throwAmmo", 0)), Math.max(0.0F, Json.getFloat(json, "throwPower", 1.0F)), Json.getFloat(json, "throwArc", 0.35F), Json.getBoolean(json, "throwReturns", false),
                        Json.getBoolean(json, "charges", false), Json.getBoolean(json, "pounces", false), Math.max(0, Json.getInt(json, "sniffs", 0)),
                        Json.getBoolean(json, "sleepsByDay", false), Math.max(0, Json.getInt(json, "home", 0)), Mth.clamp(Json.getFloat(json, "fleesWhenHurt", 0.0F), 0.0F, 1.0F),
                        Json.getBoolean(json, "patrols", false), Json.getBoolean(json, "swoops", false), Json.getBoolean(json, "gusts", false), Math.max(0.1F, Json.getFloat(json, "gustPower", 1.5F)),
                        Math.max(0.0F, Json.getFloat(json, "attackReach", 0.0F)),
                        json.has("knockback") ? Math.max(0.0F, Json.getFloat(json, "knockback", 0.4F)) : -1.0F, Json.getBoolean(json, "hitEffects", true),
                        Json.getBoolean(json, "hitFire", true), Json.getBoolean(json, "digs", false),
                        json.has("explosionPower") || json.has("explosionFuse")),
                new EntityVariantDef.Stalk(Mth.clamp(Json.getInt(json, "fleesLight", 0), 0, 15), Math.max(0, Json.getInt(json, "followsPlayers", 0)), Math.max(0, Json.getInt(json, "teleportsWhenHit", 0)),
                        Json.getBoolean(json, "pulls", false), Math.max(1, Json.getInt(json, "pullReload", 5)) * SharedConstants.TICKS_PER_SECOND, Math.max(0.1F, Json.getFloat(json, "pullPower", 1.0F)),
                        Json.getString(json, "pullItem", "minecraft:ender_pearl").trim()),
                Math.max(0, Json.getInt(json, "threatLeast", 0)),
                Math.max(0, Json.getInt(json, "threatHostile", 0)),
                equipment(key, json),
                spawns(key, json),
                Json.strings(json, "biomes"), Json.strings(json, "biomeTypes"), Json.strings(json, "requires"),
                ContentTasks.parse(key, json, ContentParserShoots.read("Entity variant " + key, json)), storage(key, json), shadowHand(key, json), rocket(key, json), SpawnGateDef.read(key, json, "Entity variant"), bar, phases(key, json, bar != null),
                Json.getString(json, "dialog", "").trim(), Json.getBoolean(json, "noGravity", false), type, ContentBehaviors.parse("Entity variant " + key, json, type));
    }

    private static List<PhaseDef> phases(ResourceLocation key, JsonObject json, boolean hasBar) {
        List<PhaseDef> phases = new ArrayList<>();
        if (!json.has("phases")) { return phases; }
        boolean hostile = Json.getBoolean(json, "hostile", false) && !Json.getBoolean(json, "passive", false);
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "phases"), "Entity variant {} has a phases entry that is not an object, ignoring it", key)) {
            for (Map.Entry<String, JsonElement> member : entry.entrySet()) {
                if (!PHASE_KEYS.contains(member.getKey())) { ContentLog.LOGGER.error("Entity variant {} has a phase key '{}', which is not one of {}, so it is ignored", key, member.getKey(), PHASE_KEYS); }
            }
            float below = Json.getFloat(entry, "below", 0.0F);
            if (below <= 0.0F || below >= 1.0F) {
                ContentLog.LOGGER.error("Entity variant {} has a phase whose below is {}, which is not above 0 and under 1, so the phase is dropped", key, below);
                continue;
            }
            if (phases.stream().anyMatch(earlier -> earlier.below() == below)) {
                ContentLog.LOGGER.error("Entity variant {} has two phases with below {}, so the later one is dropped", key, below);
                continue;
            }
            Map<String, Double> attributes = doubles(key, entry, "attributes", "phase attribute");
            attributes.keySet().removeIf(name -> {
                boolean health = (name.contains(":") ? ContentAttributes.lookup(name) : ContentAttributes.find(name, key)) == Attributes.MAX_HEALTH;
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
            phases.add(new PhaseDef(below, attributes, ContentTasks.parse(key, entry), charges, pounces, gusts, Math.max(0.1F, Json.getFloat(entry, "gustPower", 1.5F)), bar,
                    RunSpec.of(Json.getString(entry, Json.RUNS, "").trim(), script), RunSpec.of(Json.getString(entry, "leaveRuns", "").trim(), script), entry.has("when") ? CardParser.when(Json.getJsonObject(entry, "when"), key, "Entity variant") : null));
        }
        phases.sort((a, b) -> Float.compare(b.below(), a.below()));
        return phases;
    }

    private static boolean dropsLead(ResourceLocation key, JsonObject json) {
        String leash = Json.getString(json, "leash", "drop");
        if ("delete".equals(leash)) { return false; }
        if (!"drop".equals(leash)) { ContentLog.LOGGER.error("The leash '{}' in {} is not drop or delete, using drop", leash, key); }
        return true;
    }

    @Nullable private static StorageDef storage(ResourceLocation key, JsonObject json) {
        if (!json.has("storage")) { return null; }
        JsonObject storage = Json.getJsonObject(json, "storage");
        Json.unknownKeys(storage, "storage", STORAGE_KEYS);
        JsonObject items = Json.getJsonObject(storage, "items", new JsonObject());
        Json.unknownKeys(items, "items", ITEMS_KEYS);
        JsonObject fluid = Json.getJsonObject(storage, "fluid", new JsonObject());
        Json.unknownKeys(fluid, "fluid", FLUID_KEYS);
        int fluidCapacity = Math.max(0, Json.getInt(fluid, "capacity", 0));
        JsonObject energy = Json.getJsonObject(storage, "energy", new JsonObject());
        Json.unknownKeys(energy, "energy", ENERGY_KEYS);
        int energyCapacity = Math.max(0, Json.getInt(energy, "capacity", 0));
        int energyTransfer = Mth.clamp(Json.getInt(energy, "transfer", energyCapacity), 0, energyCapacity);
        boolean hasItems = storage.has("items");
        StorageDef def = new StorageDef(hasItems, new FilterDef(entries(key, items, "filter", "max", 0)), fluidCapacity, new FilterDef(entries(key, fluid, "filter", "max", 0)), energyCapacity, energyTransfer,
                Json.getBoolean(fluid, "buckets", false), Json.getBoolean(storage, "dropsOnDeath", true), Math.max(0, Json.getInt(fluid, "use", 0)),
                Math.max(0, Json.getInt(energy, "use", 0)), runsDry(key, storage),
                StorageDef.OWNER.equals(Json.choice(storage, "openedBy", StorageDef.ANYONE, "Entity variant " + key, OPENED_BY)), Json.getBoolean(storage, "nesting", true));
        if (!hasItems && def.gauges() == 0) {
            ContentLog.LOGGER.error("The storage on entity variant {} holds no items, fluid or energy, ignoring it", key);
            return null;
        }
        return def;
    }

    private static StorageDef.Dry runsDry(ResourceLocation key, JsonObject storage) {
        String named = Json.getString(storage, "runsDry", "stops");
        StorageDef.Dry dry = Enums.byName(StorageDef.Dry.class, named);
        if (dry != null) { return dry; }
        ContentLog.LOGGER.error("The storage on entity variant {} sets runsDry to '{}', which is not stops, slows or hurts, so it stops", key, named);
        return StorageDef.Dry.STOPS;
    }

    @Nullable private static RocketDef rocket(ResourceLocation key, JsonObject json) {
        if (!json.has("adastra")) { return null; }
        JsonObject rocket = Json.getJsonObject(json, "adastra");
        Json.unknownKeys(rocket, "adastra", ADASTRA_KEYS);
        if (rocket.has("cargoSlots")) { ContentLog.LOGGER.warn("Entity variant {} sets cargoSlots, which this line does not read: an Ad Astra rocket always has 8 cargo slots", key); }
        return new RocketDef(Math.max(RocketDef.BASE, Json.getInt(rocket, "tier", RocketDef.BASE)), Math.max(RocketDef.BASE, Json.getInt(rocket, "fuelTank", RocketDef.BASE)),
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
        return new ShadowHandDef(Json.ranged(hand, "chance", 0.5F, 0.0F, 1.0F, "Entity variant " + key), Json.atLeast(hand, "reload", 200, 1), Json.atLeast(hand, "reloadSpread", 32, 0),
                Json.atLeast(hand, "search", 16.0F, 1.0F), Json.clamped(hand, "light", 5, 0, 15), least, Json.atLeast(hand, "maxRange", 10.0F, least),
                Json.atLeast(hand, "gravity", 0.03F, 0.0F), Json.atLeast(hand, "inaccuracy", 14.0F, 0.0F), Json.atLeast(hand, "inaccuracyPerDifficulty", 4.0F, 0.0F),
                Json.atLeast(hand, "leash", 32.0F, 1.0F), Json.atLeast(hand, "pull", 0.31F, 0.0F), Json.atLeast(hand, "lift", 0.1F, 0.0F), overlay, Json.atLeast(hand, "overlayTicks", 60, 1));
    }

    private static List<FilterDef.Entry> entries(ResourceLocation key, JsonObject json, String list, String amount, int least) {
        List<FilterDef.Entry> entries = new ArrayList<>();
        if (!json.has(list)) { return entries; }
        for (JsonElement element : Json.getJsonArray(json, list)) {
            JsonObject entry = element.isJsonObject() ? element.getAsJsonObject() : new JsonObject();
            Json.unknownKeys(entry, list, List.of("item", "oreDict", "tag", "fluid", amount));
            if (entry.has("oreDict")) { ContentLog.LOGGER.warn("A {} entry in {} uses 'oreDict', which this line does not read. Name a tag under 'tag' instead, such as c:ingots/iron or forge:ingots/iron", list, key); }
            String item = Json.getString(entry, "item", "").trim();
            ResourceLocation tag = ContentParser.location(Json.getString(entry, "tag", "").trim());
            ResourceLocation held = ContentParser.location(Json.getString(entry, "fluid", "").trim());
            if (item.isEmpty() && tag == null && held == null) {
                ContentLog.LOGGER.error("A {} entry in {} names no item, tag or fluid, skipping it", list, key);
                continue;
            }
            entries.add(new FilterDef.Entry(key, item, tag == null ? null : TagKey.create(Registries.ITEM, tag), held, Math.max(least, Json.getInt(entry, amount, least))));
        }
        return entries;
    }

    private static float baby(JsonObject json) {
        if (!json.has("baby")) { return 0.0F; }
        JsonElement held = json.get("baby");
        if (held.isJsonPrimitive() && held.getAsJsonPrimitive().isBoolean()) { return held.getAsBoolean() ? 1.0F : 0.0F; }
        return Mth.clamp(Json.getFloat(json, "baby", 0.0F), 0.0F, 1.0F);
    }

    private static List<PickDef> picks(ResourceLocation key, JsonObject json) {
        List<PickDef> picks = new ArrayList<>();
        if (!json.has("becomes")) { return picks; }
        for (JsonElement element : Json.getJsonArray(json, "becomes")) {
            if (!element.isJsonObject() && !element.isJsonPrimitive()) {
                ContentLog.LOGGER.error("A becomes entry in {} is neither a variant name nor an object, skipping it", key);
                continue;
            }
            String name = Settings.lower(element.isJsonObject() ? Json.getString(element.getAsJsonObject(), "variant", "") : element.getAsString());
            if (name.isEmpty()) {
                ContentLog.LOGGER.error("A becomes entry in {} names no variant, skipping it", key);
                continue;
            }
            picks.add(new PickDef(name, element.isJsonObject() ? Math.max(1, Json.getInt(element.getAsJsonObject(), "weight", 1)) : 1));
        }
        return picks;
    }

    static Map<String, Integer> effects(ResourceLocation key, JsonObject json) {
        Map<String, Integer> effects = new LinkedHashMap<>();
        if (!json.has("effects")) { return effects; }
        for (JsonObject effect : Json.objectsOrSkip(Json.getJsonArray(json, "effects"), "An effect in {} is not an object, skipping it", key)) {
            Json.unknownKeys(effect, "effects", EFFECT_KEYS);
            effects.put(Json.getString(effect, "potion", "").trim(), Math.max(0, Json.getInt(effect, "amplifier", 0)));
        }
        return effects;
    }

    private static List<SpawnEntryDef> spawns(ResourceLocation key, JsonObject json) {
        List<SpawnEntryDef> spawns = new ArrayList<>();
        if (!json.has("spawns")) { return spawns; }
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "spawns"), "A spawn entry in {} is not an object, skipping it", key)) {
            int least = Math.max(1, Json.getInt(entry, "min", 1));
            spawns.add(new SpawnEntryDef(Settings.lower(Json.getString(entry, "creatureType", "creature")),
                    Math.max(1, Json.getInt(entry, "weight", 8)), least, Math.max(least, Json.getInt(entry, "max", 4)),
                    Json.strings(entry, "seasons"), CardPlace.dimensionIds(Json.strings(entry, "dimensions"))));
        }
        return spawns;
    }

    private static Map<String, Double> doubles(ResourceLocation key, JsonObject json, String member, String what) {
        Map<String, Double> found = new LinkedHashMap<>();
        if (!json.has(member)) { return found; }
        for (Map.Entry<String, JsonElement> entry : Json.getJsonObject(json, member).entrySet()) {
            if (!entry.getValue().isJsonPrimitive() || !entry.getValue().getAsJsonPrimitive().isNumber()) {
                ContentLog.LOGGER.error("Entity variant {} sets {} '{}' to something that is not a number, ignoring it", key, what, entry.getKey());
                continue;
            }
            found.put(entry.getKey(), entry.getValue().getAsDouble());
        }
        return found;
    }

    private static Map<String, Float> pathPriorities(ResourceLocation key, JsonObject json) {
        Map<String, Float> found = new LinkedHashMap<>();
        for (Map.Entry<String, Double> entry : doubles(key, json, "pathPriorities", "path priority").entrySet()) { found.put(entry.getKey(), entry.getValue().floatValue()); }
        return found;
    }

    static Map<String, String> equipment(ResourceLocation key, JsonObject json) { return equipment(json, "equipment", "Entity variant " + key); }

    public static Map<String, String> equipment(JsonObject json, String member, String owner) {
        Map<String, String> found = new LinkedHashMap<>();
        if (!json.has(member)) { return found; }
        for (Map.Entry<String, JsonElement> entry : Json.getJsonObject(json, member).entrySet()) {
            if (!entry.getValue().isJsonPrimitive()) {
                ContentLog.LOGGER.error("{} sets slot '{}' to something that is not a name, ignoring it", owner, entry.getKey());
                continue;
            }
            found.put(Settings.lower(entry.getKey()),entry.getValue().getAsString().trim());
        }
        return found;
    }
}
