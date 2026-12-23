package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockStates;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityTypeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.LauncherDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnEntryDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.math.MathUtil;
import static mctmods.resourcedatapackloader.core.util.json.Json.strings;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class ContentParserEntityTypes {
    private static final List<String> UNSUPPORTED = Collections.unmodifiableList(Arrays.asList("boat", "trident"));
    private static final List<String> BREEDING_KEYS = Collections.unmodifiableList(Arrays.asList("items", "child"));
    private static final List<String> TAMING_KEYS = Collections.unmodifiableList(Arrays.asList("items", "chance"));
    private static final List<String> LAUNCHER_KEYS = Collections.unmodifiableList(Arrays.asList("item", "velocity", "inaccuracy", "cooldown", "consume", "sound"));
    private static final List<String> SOUND_SLOTS = Collections.unmodifiableList(Arrays.asList("step", "swim", "splash", "fall", "bigFall"));
    private static final List<String> TYPE_ONLY = Collections.unmodifiableList(Arrays.asList("modelBase", "item", "model", "animations", "animationStates", "heldBone", "headBone", "babyScale", "lifespan", "damage", "gravity", "spawnPlacement", "minLight", "maxLight", "pushable", "collidable", "pushedByWater", "breeding", "taming", "launchers", "arrowItem", "pickup", "creatureType"));

    private ContentParserEntityTypes() {}

    @Nullable public static EntityTypeDef read(ResourceLocation key, JsonObject json) {
        String kind = Json.getLowerString(json, "kind", "");
        if (UNSUPPORTED.contains(kind)) {
            ContentLog.LOGGER.error("Entity type {} has kind '{}', which entity types do not support, ignoring it", key, kind);
            return null;
        }
        if (!EntityTypeDef.KINDS.contains(kind)) {
            ContentLog.LOGGER.error("Entity type {} has kind '{}', which is not one of {}, ignoring it", key, kind, EntityTypeDef.KINDS);
            return null;
        }
        EntityTypeDef def = new EntityTypeDef(kind);
        def.modelBase = Json.location(json, "modelBase");
        def.item = Json.getString(json, "item", "").trim();
        def.lifespan = Json.atLeast(json, "lifespan", 0, 0) * MathUtil.TICKS_PER_SECOND;
        def.damage = Json.atLeast(json, "damage", 2.0F, 0.0F);
        def.gravity = json.has("gravity") ? Json.atLeast(json, "gravity", 0.03F, 0.0F) : -1.0F;
        def.spawnPlacement = Json.choice(json, "spawnPlacement", "", key, EntityTypeDef.PLACEMENTS);
        def.minLight = json.has("minLight") ? Json.clamped(json, "minLight", 0, 0, 15) : -1;
        def.maxLight = json.has("maxLight") ? Json.clamped(json, "maxLight", 15, 0, 15) : -1;
        def.pushable = Json.getBoolean(json, "pushable", true);
        def.collidable = Json.getBoolean(json, "collidable", true);
        def.pushedByWater = Json.getBoolean(json, "pushedByWater", true);
        def.arrowItem = Json.getString(json, "arrowItem", "").trim();
        def.pickup = Json.getBoolean(json, "pickup", false);
        creatureType(key, json, def);
        sounds(def, Json.object(json, "sounds"));
        breeding(json, def);
        taming(json, def);
        launchers(key, json, def);
        looks(key, json, def);
        misplaced(key, json, def);
        return def;
    }

    public static void warnTypeKeys(ResourceLocation key, JsonObject json) {
        for (String name : Json.present(json, TYPE_ONLY)) { ContentLog.LOGGER.warn("Entity variant {} sets {}, which is a type key, ignored on a variant", key, name); }
        for (String name : Json.present(Json.object(json, "sounds"), SOUND_SLOTS)) { ContentLog.LOGGER.warn("Entity variant {} sets sounds.{}, which is a type key, ignored on a variant", key, name); }
    }

    private static void creatureType(ResourceLocation key, JsonObject json, EntityTypeDef def) {
        String name = Json.getString(json, "creatureType", "").trim();
        if (name.isEmpty()) { return; }
        def.creatureType = SpawnEntryDef.creatureType(name);
        if (def.creatureType == null) { ContentLog.LOGGER.error("Entity type {} has creatureType '{}', which is not one of monster, creature, ambient or water, so its class decides", key, name); }
        else if (!def.living()) { ContentLog.LOGGER.warn("Entity type {} sets creatureType, which only the living, mob and animal kinds use, so it does nothing", key); }
    }

    private static void sounds(EntityTypeDef def, JsonObject sounds) {
        def.stepSound = Json.getString(sounds, "step", "").trim();
        def.swimSound = Json.getString(sounds, "swim", "").trim();
        def.splashSound = Json.getString(sounds, "splash", "").trim();
        def.fallSound = Json.getString(sounds, "fall", "").trim();
        def.bigFallSound = Json.getString(sounds, "bigFall", "").trim();
    }

    private static void breeding(JsonObject json, EntityTypeDef def) {
        JsonObject breeding = Json.objectOrNull(json, "breeding");
        if (breeding == null) { return; }
        Json.unknownKeys(breeding, "breeding", BREEDING_KEYS);
        def.breedingItems = strings(breeding, "items");
        def.breedingChild = Json.getString(breeding, "child", "").trim();
    }

    private static void taming(JsonObject json, EntityTypeDef def) {
        JsonObject taming = Json.objectOrNull(json, "taming");
        if (taming == null) { return; }
        Json.unknownKeys(taming, "taming", TAMING_KEYS);
        def.tamingItems = strings(taming, "items");
        def.tamingChance = Json.chance(taming, "chance", 0.33F);
    }

    private static void launchers(ResourceLocation key, JsonObject json, EntityTypeDef def) {
        if (!json.has("launchers")) { return; }
        boolean shoots = EntityTypeDef.PROJECTILE.equals(def.kind) || EntityTypeDef.ARROW.equals(def.kind);
        if (!shoots) {
            ContentLog.LOGGER.error("Entity type {} sets launchers, which only the projectile and arrow kinds use, ignoring them", key);
            return;
        }
        List<LauncherDef> launchers = new ArrayList<>();
        for (JsonObject entry : Json.objectsOrSkip(Json.array(json, "launchers"), "Entity type {} has a launchers entry that is not an object, ignoring it", key)) {
            Json.unknownKeys(entry, "launchers", LAUNCHER_KEYS);
            String item = Json.getString(entry, "item", "").trim();
            if (item.isEmpty()) {
                ContentLog.LOGGER.error("Entity type {} has a launchers entry with no item, ignoring it", key);
                continue;
            }
            launchers.add(new LauncherDef(item, Json.atLeast(entry, "velocity", 1.5F, 0.1F), Json.atLeast(entry, "inaccuracy", 1.0F, 0.0F), Math.round(Json.atLeast(entry, "cooldown", 0.5F, 0.0F) * MathUtil.TICKS_PER_SECOND), Json.getBoolean(entry, "consume", false), Json.getString(entry, "sound", "").trim()));
        }
        def.launchers = Collections.unmodifiableList(launchers);
    }

    private static void misplaced(ResourceLocation key, JsonObject json, EntityTypeDef def) {
        if (json.has("gravity") && !EntityTypeDef.PROJECTILE.equals(def.kind)) { ContentLog.LOGGER.warn("Entity type {} sets gravity, which only the projectile kind reads, so it does nothing", key); }
        if ((json.has("breeding") || json.has("taming")) && !EntityTypeDef.ANIMAL.equals(def.kind)) { ContentLog.LOGGER.warn("Entity type {} sets breeding or taming, which only the animal kind reads, so they do nothing", key); }
    }

    private static void looks(ResourceLocation key, JsonObject json, EntityTypeDef def) {
        if (json.has("model")) {
            if (def.living()) { def.model = Json.location(json, "model"); }
            else { ContentLog.LOGGER.error("Entity type {} sets model, which only the living, mob and animal kinds use, ignoring it", key); }
        }
        def.heldBone = Json.getString(json, "heldBone", "").trim();
        def.headBone = Json.getString(json, "headBone", "").trim();
        def.babyScale = Json.atLeast(json, "babyScale", 1.0F, 0.05F);
        if ((json.has("heldBone") || json.has("headBone") || json.has("babyScale")) && def.model == null) { ContentLog.LOGGER.warn("Entity type {} sets heldBone, headBone or babyScale without a usable model, so they do nothing", key); }
        if (def.model != null && def.modelBase != null) { ContentLog.LOGGER.warn("Entity type {} sets both model and modelBase, so modelBase is ignored", key); }
        if (json.has("animations")) {
            if (def.model != null) { def.animations = Json.location(json, "animations"); }
            else { ContentLog.LOGGER.error("Entity type {} sets animations without a usable model, ignoring them", key); }
        }
        if (!json.has("animationStates")) { return; }
        if (def.animations == null) {
            ContentLog.LOGGER.error("Entity type {} sets animationStates without usable animations, ignoring them", key);
            return;
        }
        Map<String, String> states = new LinkedHashMap<>();
        for (Map.Entry<String, String> entry : Json.map(json, "animationStates").entrySet()) {
            if (BedrockStates.NAMES.contains(entry.getKey())) { states.put(entry.getKey(), entry.getValue().trim()); }
            else { ContentLog.LOGGER.warn("Entity type {} sets animationStates.{}, which is not one of {}, ignoring it", key, entry.getKey(), BedrockStates.NAMES); }
        }
        def.animationStates = Collections.unmodifiableMap(states);
    }
}
