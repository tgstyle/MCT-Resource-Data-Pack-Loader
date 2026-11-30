package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionEffectDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.WeaponDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.annotation.Nullable;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class ContentParserWeapons {
    private static final int DEFAULT_WINDOW = 30;
    private static final List<String> FINISHER_KEYS = List.of("targets", "push", "health", "damage", "damageType");
    private static final List<String> PUSH_KEYS = List.of("horizontal", "vertical");
    private static final List<String> SWEEP_KEYS = List.of("shape", "reach", "angle", "width", "damage");
    private static final List<String> COMBO_KEYS = List.of("window", "steps");
    private static final List<String> STEP_KEYS = List.of("damage", "sweep");
    private static final List<String> ON_HIT_KEYS = List.of("potion", "duration", "amplifier", "chance", "radius", "extraDamage", "swept", "particles", "sound");
    private static final List<String> LEAP_KEYS = List.of("minTicks", "maxTicks", "upward", "forward", "cooldown", "onGround");
    private static final List<String> SLAM_KEYS = List.of("radius", "damage", "minAirTicks", "fullAirTicks", "potion", "duration", "amplifier", "knockback", "lift", "particles", "sound");
    private static final float MAX_LEAP = 8.0F;
    private static final float MAX_SLAM_RADIUS = 32.0F;
    private static final float MAX_SLAM_DAMAGE = 1000.0F;
    private static final float MAX_SLAM_PUSH = 16.0F;
    private static final float MAX_SLAM_LIFT = 4.0F;
    private static final int DEFAULT_EFFECT_TICKS = 100;
    private static final float MAX_RADIUS = 16.0F;
    private static final float MAX_EXTRA_DAMAGE = 100.0F;

    private ContentParserWeapons() {}

    @Nullable static WeaponDef weapon(Identifier key, JsonObject json) {
        float reach = Float.NaN;
        if (json.has("attackReach")) {
            float asked = Json.getFloat(json, "attackReach", Float.NaN);
            if (asked > 0.0F && asked <= WeaponDef.MOST_REACH) { reach = asked; }
            else { ContentLog.LOGGER.error("The item {} sets attackReach to {}, which is not above 0 and at most {}, so the key is ignored", key, asked, WeaponDef.MOST_REACH); }
        }
        WeaponDef.Sweep sweep = sweep(key, json);
        WeaponDef.Combo combo = combo(key, json);
        int fire = json.has("fireSeconds") ? Json.getInt(json, "fireSeconds", 0) : 0;
        if (fire < 0) {
            ContentLog.LOGGER.error("The item {} sets fireSeconds to {}, which is below 0, so the key is ignored", key, fire);
            fire = 0;
        }
        List<String> skips = json.has("fireSkips") ? MobStats.entities("The item " + key, "fireSkips", json.get("fireSkips")) : null;
        if (skips != null && !skips.isEmpty() && fire == 0) { ContentLog.LOGGER.error("The item {} sets fireSkips but no fireSeconds, so the key does nothing", key); }
        WeaponDef.Finisher finisher = finisher(key, json);
        List<WeaponDef.OnHit> hits = hits(key, json);
        boolean unbreakable = Json.getBoolean(json, "unbreakable", false);
        boolean noBlockBreak = Json.getBoolean(json, "noBlockBreak", false);
        WeaponDef.Leap leap = leap(key, json);
        WeaponDef.Slam slam = slam(key, json);
        if (Float.isNaN(reach) && sweep == null && combo == null && fire == 0 && finisher == null && hits.isEmpty() && !unbreakable && !noBlockBreak && leap == null && slam == null) { return null; }
        return new WeaponDef(reach, sweep, combo, fire, skips == null ? Collections.emptyList() : Collections.unmodifiableList(skips), finisher, hits, unbreakable, noBlockBreak, leap, slam);
    }

    @Nullable private static Identifier sound(JsonObject json) {
        String named = Json.getString(json, "sound", "").trim();
        return named.isEmpty() ? null : Identifier.tryParse(named);
    }

    @Nullable private static ParticleOptions particles(String owner, JsonObject json) {
        String named = Json.getString(json, "particles", "").trim();
        if (named.isEmpty()) { return null; }
        if (Registered.find(BuiltInRegistries.PARTICLE_TYPE, Identifier.tryParse(named)) instanceof SimpleParticleType type) { return type; }
        ContentLog.LOGGER.error("{} names the unknown particles '{}', so they are ignored", owner, named);
        return null;
    }

    private static List<WeaponDef.OnHit> hits(Identifier key, JsonObject parent) {
        if (!parent.has("onHit")) { return Collections.emptyList(); }
        List<WeaponDef.OnHit> hits = new ArrayList<>();
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(parent, "onHit", new JsonArray()), "An onHit entry on {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, "onHit", ON_HIT_KEYS);
            String owner = "An onHit entry on " + key;
            String potion = Json.getString(entry, "potion", "").trim();
            float extra = Json.ranged(entry, "extraDamage", 0.0F, 0.0F, MAX_EXTRA_DAMAGE, owner);
            if (potion.isEmpty() && extra <= 0.0F) {
                ContentLog.LOGGER.error("An onHit entry on {} names no potion and no extraDamage, so it is skipped", key);
                continue;
            }
            PotionEffectDef effect = potion.isEmpty() ? null : new PotionEffectDef(potion, Json.atLeast(entry, "duration", DEFAULT_EFFECT_TICKS, 1), Json.atLeast(entry, "amplifier", 0, 0), false, true);
            hits.add(new WeaponDef.OnHit(effect,
                    Json.ranged(entry, "chance", 1.0F, 0.0F, 1.0F, owner),
                    Json.ranged(entry, "radius", 0.0F, 0.0F, MAX_RADIUS, owner),
                    extra, Json.getBoolean(entry, "swept", false), particles(owner, entry), sound(entry)));
        }
        return Collections.unmodifiableList(hits);
    }

    @Nullable private static WeaponDef.Leap leap(Identifier key, JsonObject parent) {
        if (!parent.has("chargeLeap")) { return null; }
        JsonObject json = Json.objectOrNull(parent, "chargeLeap");
        if (json == null) {
            notObject(key, "chargeLeap");
            return null;
        }
        Json.unknownKeys(json, "chargeLeap", LEAP_KEYS);
        String owner = "The chargeLeap on " + key;
        int min = Json.atLeast(json, "minTicks", 10, 0);
        int max = Json.atLeast(json, "maxTicks", 40, 1);
        if (max < min) {
            ContentLog.LOGGER.error("The chargeLeap on {} sets maxTicks {} below minTicks {}, so {} is used instead", key, max, min, min);
            max = min;
        }
        return new WeaponDef.Leap(min, max,
                Json.ranged(json, "upward", 1.25F, 0.0F, MAX_LEAP, owner),
                Json.ranged(json, "forward", 1.0F, 0.0F, MAX_LEAP, owner),
                Json.atLeast(json, "cooldown", 0, 0),
                Json.getBoolean(json, "onGround", true));
    }

    @Nullable private static WeaponDef.Slam slam(Identifier key, JsonObject parent) {
        if (!parent.has("landingSlam")) { return null; }
        JsonObject json = Json.objectOrNull(parent, "landingSlam");
        if (json == null) {
            notObject(key, "landingSlam");
            return null;
        }
        Json.unknownKeys(json, "landingSlam", SLAM_KEYS);
        String owner = "The landingSlam on " + key;
        int minAir = Json.atLeast(json, "minAirTicks", 5, 1);
        int fullAir = Json.atLeast(json, "fullAirTicks", 35, 1);
        if (fullAir < minAir) {
            ContentLog.LOGGER.error("The landingSlam on {} sets fullAirTicks {} below minAirTicks {}, so {} is used instead", key, fullAir, minAir, minAir);
            fullAir = minAir;
        }
        String potion = Json.getString(json, "potion", "").trim();
        PotionEffectDef effect = potion.isEmpty() ? null : new PotionEffectDef(potion, Json.atLeast(json, "duration", 100, 1), Json.atLeast(json, "amplifier", 0, 0), false, true);
        return new WeaponDef.Slam(
                Json.ranged(json, "radius", 6.0F, 0.5F, MAX_SLAM_RADIUS, owner),
                Json.ranged(json, "damage", 0.0F, 0.0F, MAX_SLAM_DAMAGE, owner),
                minAir, fullAir, effect,
                Json.ranged(json, "knockback", 0.0F, 0.0F, MAX_SLAM_PUSH, owner),
                Json.ranged(json, "lift", 0.0F, 0.0F, MAX_SLAM_LIFT, owner),
                particles(owner, json), sound(json));
    }

    private static void notObject(Identifier key, String noun) { ContentLog.LOGGER.error("The {} on {} is not an object, so the key is ignored", noun, key); }

    @Nullable private static WeaponDef.Finisher finisher(Identifier key, JsonObject parent) {
        if (!parent.has("finisher")) { return null; }
        if (!parent.get("finisher").isJsonObject()) {
            ContentLog.LOGGER.error("The finisher on {} is not an object, so the key is ignored", key);
            return null;
        }
        JsonObject json = parent.getAsJsonObject("finisher");
        Json.unknownKeys(json, "finisher", FINISHER_KEYS);
        String owner = "The finisher on " + key;
        List<Identifier> ids = new ArrayList<>();
        List<String> kinds = new ArrayList<>();
        if (!json.has("targets") || !MobStats.entities(owner, "targets", json.get("targets"), ids, kinds) || ids.isEmpty() && kinds.isEmpty()) {
            ContentLog.LOGGER.error("{} names no targets, so the key is ignored", owner);
            return null;
        }
        float horizontal = 0.0F;
        float vertical = 0.0F;
        if (json.has("push") && json.get("push").isJsonObject()) {
            JsonObject push = json.getAsJsonObject("push");
            Json.unknownKeys(push, "finisher.push", PUSH_KEYS);
            horizontal = Json.ranged(push, "horizontal", 0.0F, 0.0F, WeaponDef.MOST_PUSH, owner);
            vertical = Json.ranged(push, "vertical", 0.0F, 0.0F, WeaponDef.MOST_PUSH, owner);
        }
        else if (json.has("push")) { ContentLog.LOGGER.error("{} gives a push that is not an object, so the push is ignored", owner); }
        return new WeaponDef.Finisher(List.copyOf(ids), List.copyOf(kinds), Json.bounded(json, "health", Float.MIN_VALUE, Float.MAX_VALUE, owner), Json.bounded(json, "damage", Float.MIN_VALUE, Float.MAX_VALUE, owner),
                Json.getString(json, "damageType", "generic").trim(), horizontal, vertical);
    }

    @Nullable private static WeaponDef.Sweep sweep(Identifier key, JsonObject parent) {
        if (!parent.has("sweep")) { return null; }
        if (!parent.get("sweep").isJsonObject()) {
            ContentLog.LOGGER.error("The sweep on {} is not an object, so the key is ignored", key);
            return null;
        }
        JsonObject json = parent.getAsJsonObject("sweep");
        Json.unknownKeys(json, "sweep", SWEEP_KEYS);
        String named = Json.getString(json, "shape", "box").trim().toLowerCase(Locale.ROOT);
        WeaponDef.Shape shape = null;
        for (WeaponDef.Shape each : WeaponDef.Shape.values()) {
            if (each.name().toLowerCase(Locale.ROOT).equals(named)) { shape = each; }
        }
        if (shape == null) {
            ContentLog.LOGGER.error("The sweep on {} has the unknown shape '{}', so the key is ignored. The shapes are box, arc, line and circle", key, named);
            return null;
        }
        String owner = "The sweep on " + key;
        return new WeaponDef.Sweep(shape,
                Json.ranged(json, "reach", 3.0F, 0.1F, WeaponDef.MOST_REACH, owner),
                Json.ranged(json, "angle", 90.0F, 1.0F, 360.0F, owner),
                Json.ranged(json, "width", 1.0F, 0.1F, WeaponDef.MOST_REACH, owner),
                Json.ranged(json, "damage", 0.5F, 0.0F, 10.0F, owner));
    }

    @Nullable private static WeaponDef.Combo combo(Identifier key, JsonObject parent) {
        if (!parent.has("combo")) { return null; }
        if (!parent.get("combo").isJsonObject()) {
            ContentLog.LOGGER.error("The combo on {} is not an object, so the key is ignored", key);
            return null;
        }
        JsonObject json = parent.getAsJsonObject("combo");
        Json.unknownKeys(json, "combo", COMBO_KEYS);
        int window = Json.getInt(json, "window", DEFAULT_WINDOW);
        if (window < 1) {
            ContentLog.LOGGER.error("The combo on {} sets window to {}, which is below 1, so {} is used instead", key, window, DEFAULT_WINDOW);
            window = DEFAULT_WINDOW;
        }
        JsonArray array = Json.getJsonArray(json, "steps", new JsonArray());
        List<WeaponDef.Step> steps = new ArrayList<>();
        for (JsonObject step : Json.objectsOrSkip(array, "A step of the combo on {} is not an object, skipping it", key)) {
            Json.unknownKeys(step, "combo.steps", STEP_KEYS);
            steps.add(new WeaponDef.Step(Json.ranged(step, "damage", 1.0F, 0.0F, 100.0F, "A step of the combo on " + key), sweep(key, step)));
        }
        if (steps.isEmpty()) {
            ContentLog.LOGGER.error("The combo on {} has no steps, so the key is ignored", key);
            return null;
        }
        return new WeaponDef.Combo(window, Collections.unmodifiableList(steps));
    }
}
