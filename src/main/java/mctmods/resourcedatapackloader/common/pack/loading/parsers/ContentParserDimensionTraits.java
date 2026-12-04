package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.gates.GateSync;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.AmbienceDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.RainDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.WindDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.common.util.entity.Immunity;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;

public final class ContentParserDimensionTraits {
    private static final int STARS = 1500;
    private static final float STAR_SIZE = 0.15F;
    private static final int CYCLE_LOW = 1000;
    private static final int THUNDER_LOW = 3600;
    private static final int THUNDER_HIGH = 15600;
    private static final int CALM_LOW = 12000;
    private static final int CALM_HIGH = 180000;
    private static final List<String> COLOR_MODES = Collections.unmodifiableList(Arrays.asList("multiply", "solid"));
    private static final List<String> PHYSICS_KEYS = Collections.unmodifiableList(Arrays.asList("gravity", "fallDamage", "arrowGravity"));
    private static final List<String> WEATHER_KEYS = Collections.unmodifiableList(Arrays.asList("precipitation", "lightning", "snow", "freeze", "alwaysRain", "cycle", "rain", "wind"));
    private static final List<String> CYCLE_KEYS = Collections.unmodifiableList(Arrays.asList("rainTicks", "clearTicks", "thunderTicks", "calmTicks", "maxStrength", "thunderStrength"));
    private static final List<String> RAIN_KEYS = Collections.unmodifiableList(Arrays.asList("particle", "sound", "volume", "interval", "color", "snowColor", "splashColor", "colorMode", "angle", "heading", "splashUpward"));
    private static final List<String> WIND_KEYS = Collections.unmodifiableList(Arrays.asList("gust", "every", "swing"));
    private static final List<String> AMBIENCE_KEYS = Collections.unmodifiableList(Arrays.asList("music", "musicDelay", "loopSound", "ambientSound", "soundChance", "particle", "particleChance", "particleColor"));
    private static final List<String> DARK_DAMAGE_KEYS = Collections.unmodifiableList(Arrays.asList("damage", "interval", "brightness", "immunity", "immuneItems", "immuneTeams"));
    private static final List<String> MOON_KEYS = Collections.unmodifiableList(Arrays.asList("texture", "size", "tilt", "roll", "spin", "flip", "phases"));
    private static final List<String> STARS_KEYS = Collections.unmodifiableList(Arrays.asList("count", "size"));
    private static final List<String> BODY_KEYS = Collections.unmodifiableList(Arrays.asList("texture", "size", "angle", "tilt", "followsTime", "roll", "spin", "flip", "body", "gate", "brightness", "auraColor", "auraSize", "auraHorizon", "lineCount", "lineStart", "lineLength", "lineWidth", "lineColor"));
    private static final String RAIN_PARTICLE = "droplet";
    private static final String RAIN_SOUND = "minecraft:weather.rain";
    private static final String WHITE = "#FFFFFF";
    private static final float MAX_ANGLE = 180.0F;
    private static final String CYCLE = "a weather cycle";
    private static final String AMBIENCE = "an ambience";
    private static final String WIND = "a wind";
    private static final float GUST = 15.0F;
    private static final float MAX_GUST = 90.0F;
    private static final float SWING = 30.0F;
    private static final int EVERY_LOW = 200;
    private static final int EVERY_HIGH = 600;
    private static final int MUSIC_LOW = 12000;
    private static final int MUSIC_HIGH = 24000;
    private static final int RAIN_HIGH = 4600;
    private static final int CLEAR_HIGH = 3000;
    private static final float DARK_DAMAGE = 2.0F;
    private static final int DARK_INTERVAL = 100;
    private static final float DARK_BRIGHTNESS = 0.05F;
    static final float SOUND_CHANCE = 0.0111F;
    static final float PARTICLE_CHANCE = 0.00625F;

    private ContentParserDimensionTraits() {}

    public static DimensionTraitsDef traits(ResourceLocation key, JsonObject json, boolean belt) {
        JsonObject physics = Json.getJsonObject(json, "physics", new JsonObject());
        JsonObject time = Json.getJsonObject(json, "time", new JsonObject());
        JsonObject weather = Json.getJsonObject(json, "weather", new JsonObject());
        JsonObject sky = Json.getJsonObject(json, "sky", new JsonObject());
        Json.unknownKeys(physics, "physics", PHYSICS_KEYS);
        Json.unknownKeys(weather, "weather", WEATHER_KEYS);
        boolean still = belt && !time.has("dayLength") && !sky.has("fixedTime");
        long day = still ? DimensionTraitsDef.NO_DAY : Json.getInt(time, "dayLength", (int) DimensionTraitsDef.VANILLA_DAY);
        if (!still && day <= 0L) {
            ContentLog.LOGGER.error("Dimension {} gives a dayLength of {}, which is not above zero, using {}", key, day, DimensionTraitsDef.VANILLA_DAY);
            day = DimensionTraitsDef.VANILLA_DAY;
        }
        boolean precipitation = Json.getBoolean(weather, "precipitation", true);
        boolean alwaysRain = Json.getBoolean(weather, "alwaysRain", false);
        if (alwaysRain && !precipitation) {
            ContentLog.LOGGER.error("Dimension {} asks for alwaysRain with precipitation off, so it stays dry", key);
            alwaysRain = false;
        }
        if (sky.has("sun") || sky.has("moon") || sky.has("bodies") || sky.has("stars")) { VanillaClients.clientDrawn("Dimension file " + key, "sky"); }
        if (json.has("ambience")) { VanillaClients.clientDrawn("Dimension file " + key, "ambience"); }
        return new DimensionTraitsDef(
                factor(key, physics, "gravity"),
                factor(key, physics, "fallDamage"),
                factor(key, physics, "arrowGravity"),
                day,
                precipitation,
                Json.getBoolean(weather, "lightning", true),
                Json.getBoolean(weather, "snow", true),
                Json.getBoolean(weather, "freeze", true),
                alwaysRain,
                weather.has("cycle") ? cycle(key, Json.getJsonObject(weather, "cycle")) : null,
                weather.has("rain") || weather.has("wind") ? rain(key, Json.getJsonObject(weather, "rain", new JsonObject()), weather.has("wind") ? wind(key, Json.getJsonObject(weather, "wind")) : null) : null,
                sky(key, sky),
                sky.has("moon") ? moon(key, Json.getJsonObject(sky, "moon")) : null,
                json.has("ambience") ? ambience(key, Json.getJsonObject(json, "ambience")) : null,
                json.has("darkDamage") ? darkDamage(key, Json.getJsonObject(json, "darkDamage")) : null,
                ContentParserSkyEvents.parse(key, json));
    }

    private static DimensionTraitsDef.DarkDamage darkDamage(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "darkDamage", DARK_DAMAGE_KEYS);
        float damage = Json.getFloat(json, "damage", DARK_DAMAGE);
        if (!(damage > 0.0F)) {
            ContentLog.LOGGER.error("Dimension {} gives darkDamage.damage of {}, which is not above zero, using {}", key, damage, DARK_DAMAGE);
            damage = DARK_DAMAGE;
        }
        int interval = Json.getInt(json, "interval", DARK_INTERVAL);
        if (interval < 1) {
            ContentLog.LOGGER.error("Dimension {} gives darkDamage.interval of {}, which is below 1, using {}", key, interval, DARK_INTERVAL);
            interval = DARK_INTERVAL;
        }
        return new DimensionTraitsDef.DarkDamage(damage, interval, Json.ranged(json, "brightness", DARK_BRIGHTNESS, 0.0F, 1.0F, "Dimension " + key + " darkDamage"), Immunity.parse(key, json));
    }

    private static DimensionTraitsDef.Moon moon(ResourceLocation key, JsonObject moon) {
        Json.unknownKeys(moon, "moon", MOON_KEYS);
        return new DimensionTraitsDef.Moon(new ResourceLocation(Json.getString(moon, "texture", DimensionTraitsDef.VANILLA_MOON_TEXTURE.toString()).trim()), Json.atLeast(moon, "size", DimensionTraitsDef.VANILLA_MOON, 0.0F),
                ContentParserSkyLook.finite(key, moon, "sky.moon", "tilt"), ContentParserSkyLook.pose(key, moon, "sky.moon"), Json.getBoolean(moon, "phases", true));
    }

    private static AmbienceDef ambience(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "ambience", AMBIENCE_KEYS);
        int[] delay = span(key, json, AMBIENCE, "musicDelay", MUSIC_LOW, MUSIC_HIGH);
        String particle = Json.getString(json, "particle", "").trim();
        if (!particle.isEmpty() && EnumParticleTypes.getByName(particle) == null) {
            ContentLog.LOGGER.error("Dimension {} names the ambience particle '{}', which is no particle Minecraft knows, so it shows none", key, particle);
            particle = "";
        }
        return new AmbienceDef(Json.location(json, "music"), delay[0], delay[1], Json.location(json, "loopSound"),
                Json.getString(json, "ambientSound", "").trim(),
                chance(key, json, "soundChance", SOUND_CHANCE),
                particle,
                chance(key, json, "particleChance", PARTICLE_CHANCE),
                json.has("particleColor") ? ContentTypes.rgb(Json.getString(json, "particleColor").trim(), key + " ambience particleColor") : AmbienceDef.NO_COLOR);
    }

    private static float chance(ResourceLocation key, JsonObject json, String member, float fallback) { return Json.ranged(json, member, fallback, 0.0F, 1.0F, "Dimension " + key + " ambience"); }

    private static RainDef rain(ResourceLocation key, JsonObject json, @Nullable WindDef wind) {
        Json.unknownKeys(json, "rain", RAIN_KEYS);
        String particle = Settings.lower(Json.getString(json, "particle", RAIN_PARTICLE));
        if (EnumParticleTypes.getByName(particle) == null) {
            ContentLog.LOGGER.error("Dimension {} names rain particle '{}', which is no particle Minecraft knows, using {}", key, particle, RAIN_PARTICLE);
            particle = RAIN_PARTICLE;
        }
        float angle = Json.ranged(json, "angle", 0.0F, 0.0F, MAX_ANGLE, "Dimension " + key + " rain");
        return new RainDef(particle,
                new ResourceLocation(Json.getString(json, "sound", RAIN_SOUND).trim()),
                Json.atLeast(json, "volume", 0.2F, 0.0F),
                Json.atLeast(json, "interval", 3, 0),
                ContentTypes.rgb(Json.getString(json, "color", WHITE).trim(), key + " rain color"),
                ContentTypes.rgb(Json.getString(json, "snowColor", WHITE).trim(), key + " rain snowColor"),
                json.has("splashColor") ? ContentTypes.rgb(Json.getString(json, "splashColor", WHITE).trim(), key + " rain splashColor") : -1,
                Json.choiceIs(json, "colorMode", "multiply", "Dimension " + key + " rain", COLOR_MODES, "solid"),
                angle,
                Json.getFloat(json, "heading", 0.0F),
                Json.getBoolean(json, "splashUpward", false),
                wind);
    }

    private static WindDef wind(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "wind", WIND_KEYS);
        return new WindDef(degrees(key, json, "gust", GUST, MAX_GUST),
                span(key, json, WIND, "every", EVERY_LOW, EVERY_HIGH),
                degrees(key, json, "swing", SWING, MAX_ANGLE));
    }

    private static float degrees(ResourceLocation key, JsonObject json, String member, float fallback, float most) { return Json.ranged(json, member, fallback, 0.0F, most, "Dimension " + key + " wind"); }

    private static double factor(ResourceLocation key, JsonObject physics, String member) {
        if (!physics.has(member)) { return -1.0D; }
        double value = Json.getFloat(physics, member);
        if (value > 0.0D) { return value; }
        ContentLog.LOGGER.error("Dimension {} gives physics {} of {}, which is not above zero, ignoring it", key, member, value);
        return -1.0D;
    }

    private static DimensionTraitsDef.Cycle cycle(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "cycle", CYCLE_KEYS);
        int[] rain = span(key, json, CYCLE, "rainTicks", CYCLE_LOW, RAIN_HIGH);
        int[] clear = span(key, json, CYCLE, "clearTicks", CYCLE_LOW, CLEAR_HIGH);
        int[] thunder = json.has("thunderTicks") ? span(key, json, CYCLE, "thunderTicks", THUNDER_LOW, THUNDER_HIGH) : new int[] {0, 0};
        int[] calm = span(key, json, CYCLE, "calmTicks", CALM_LOW, CALM_HIGH);
        return new DimensionTraitsDef.Cycle(rain, clear, strength(key, json, "maxStrength", 0.6F), thunder, calm, strength(key, json, "thunderStrength", 1.0F));
    }

    private static float strength(ResourceLocation key, JsonObject json, String member, float fallback) {
        float strength = Json.getFloat(json, member, fallback);
        if (strength > 0.0F && strength <= 1.0F) { return strength; }
        ContentLog.LOGGER.error("Dimension {} gives a weather cycle {} of {}, which is not above 0 and at most 1, using {}", key, member, strength, fallback);
        return fallback;
    }

    private static int[] span(ResourceLocation key, JsonObject json, String block, String member, int low, int high) {
        if (!json.has(member)) { return new int[] {low, high}; }
        JsonElement value = json.get(member);
        int min;
        int max;
        int[] both = Json.intPair(value, member, 0);
        if (both != null) {
            min = both[0];
            max = both[1];
        }
        else if (value.isJsonPrimitive()) {
            min = Json.asInt(value, member, 0);
            max = min;
        }
        else {
            ContentLog.LOGGER.error("Dimension {} gives {} {} of {}, which is neither a number nor [min, max], using [{}, {}]", key, block, member, value, low, high);
            return new int[] {low, high};
        }
        if (min <= 0 || max < min) {
            ContentLog.LOGGER.error("Dimension {} gives {} {} of {}, which needs 0 < min <= max, using [{}, {}]", key, block, member, value, low, high);
            return new int[] {low, high};
        }
        return new int[] {min, max};
    }

    @Nullable private static DimensionTraitsDef.Sky sky(ResourceLocation key, JsonObject sky) {
        if (!sky.has("sun") && !sky.has("moon") && !sky.has("bodies") && !sky.has("stars")) { return null; }
        JsonObject sun = Json.getJsonObject(sky, "sun", new JsonObject());
        JsonObject stars = Json.getJsonObject(sky, "stars", new JsonObject());
        Json.unknownKeys(stars, "stars", STARS_KEYS);
        List<DimensionTraitsDef.Body> bodies = null;
        if (sky.has("bodies")) {
            List<DimensionTraitsDef.Body> found = new ArrayList<>();
            JsonArray list = Json.getJsonArray(sky, "bodies");
            for (JsonElement element : list) {
                if (!element.isJsonObject() || !element.getAsJsonObject().has("texture")) {
                    ContentLog.LOGGER.error("Dimension {} lists a sky body {} with no texture, ignoring it", key, element);
                    continue;
                }
                JsonObject body = element.getAsJsonObject();
                Json.unknownKeys(body, "bodies", BODY_KEYS);
                String ringBody = Json.getString(body, "body", "").trim();
                String gate = Json.getString(body, "gate", "").trim();
                if (!gate.isEmpty()) {
                    GateSync.watch(gate);
                    VanillaClients.clientDrawn("Dimension file " + key, "sky.bodies.gate");
                }
                found.add(new DimensionTraitsDef.Body(new ResourceLocation(Json.getString(body, "texture").trim()),
                        Json.atLeast(body, "size", 20.0F, 0.0F),
                        Json.getFloat(body, "angle", 180.0F),
                        Json.getFloat(body, "tilt", 0.0F),
                        Json.getBoolean(body, "followsTime", true),
                        ContentParserSkyLook.pose(key, body, "sky.bodies"),
                        ringBody.isEmpty() ? null : ringBody,
                        gate,
                        body.has("brightness") ? ContentParserSkyLook.unit(key, body, "brightness", 1.0F) : DimensionTraitsDef.Body.UNSET_BRIGHTNESS,
                        ContentParserSkyLook.haze(key, body)));
            }
            bodies = Collections.unmodifiableList(found);
        }
        return new DimensionTraitsDef.Sky(new ResourceLocation(Json.getString(sun, "texture", DimensionTraitsDef.VANILLA_SUN_TEXTURE.toString()).trim()),
                Json.atLeast(sun, "size", DimensionTraitsDef.VANILLA_SUN, 0.0F),
                ContentParserSkyLook.finite(key, sun, "sky.sun", "tilt"),
                ContentParserSkyLook.pose(key, sun, "sky.sun"),
                bodies,
                Json.atLeast(stars, "count", STARS, 0),
                Json.atLeast(stars, "size", STAR_SIZE, 0.0F));
    }
}
