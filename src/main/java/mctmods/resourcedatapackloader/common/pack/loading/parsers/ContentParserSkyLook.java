package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.gates.GateSync;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyHazeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyLookDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyFlip;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyPoseDef;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;

public final class ContentParserSkyLook {
    public static final String SAMPLE = "sample";
    private static final List<String> KEYS = List.of("fogDensity", "fogGroundWeight", "lightSkyColor", "lightBlockColor", "skyFactor", "cloudSpeed", "cloudLayers", "sunBrightness", "moonBrightness", "heat", "snowColor", "waterFogColor", "lavaFogColor", "starColor", "starTwinkle", "lightningColor", "skybox", "aurora", "rainbow", "grassTint", "foliageTint", "birchTint", "nightVisionColor", "fogDimsSky");
    private static final List<String> FACES = List.of("up", "down", "north", "east", "south", "west");
    private static final List<String> SUN_KEYS = List.of("texture", "size", "tilt", "roll", "spin", "flip", "color", "auraColor", "auraSize", "auraHorizon", "lineCount", "lineStart", "lineLength", "lineWidth", "lineColor", "gate");
    private static final List<String> SKYBOX_KEYS = List.of("gate", "yaw", "pitch", "roll", "spin", "flip", "followsTime", "panorama", "up", "down", "north", "east", "south", "west");
    private static final List<String> AURORA_KEYS = List.of("color", "topColor", "yaw", "gate");
    private static final List<String> RAINBOW_KEYS = List.of("gate");
    private static final List<String> HEAT_KEYS = List.of("strength", "minTemperature", "dayOnly", "mode", "startDistance");
    private static final List<String> LAYER_KEYS = List.of("color", "height", "speed");
    public static final List<String> SKY_KEYS = List.of("skyColor", "cloudColor", "fogColor", "cloudHeight", "hasSkyLight", "surfaceWorld", "respawn", "spawning", "groundLevel", "movementFactor", "fixedTime", "sunriseColors", "nether", "beds", "waterVaporizes", "showFog", "ambientLight", "starBrightness", "respawnDimension", "renderSky", "renderClouds", "renderWeather",
            "fogDensity", "fogGroundWeight", "lightSkyColor", "lightBlockColor", "skyFactor", "cloudSpeed", "cloudLayers", "sunBrightness", "moonBrightness", "heat", "snowColor", "waterFogColor", "lavaFogColor", "starColor", "starTwinkle", "lightningColor", "skybox", "aurora", "rainbow", "grassTint", "foliageTint", "birchTint", "nightVisionColor", "fogDimsSky", "tintMode", "nightVisionFog",
            "sun", "moon", "bodies", "stars", "darkness");
    private static final int AURORA = 0x40FF90;
    private static final int AURORA_TOP = 0x8040FF;
    private static final List<String> HAZE = List.of("color", "auraColor", "auraSize", "auraHorizon", "lineCount", "lineStart", "lineLength", "lineWidth", "lineColor");
    private static final List<String> BODY_HAZE = List.of("auraColor", "auraSize", "auraHorizon", "lineCount", "lineStart", "lineLength", "lineWidth", "lineColor");
    private static final int LINE_COLOR = 0x40C0C0C0;
    public static final float GROUND_WEIGHT = 0.5F;
    private static final float HOT = 1.5F;
    private static final float HEAT_STRENGTH = 0.1F;
    private static final float HEAT_START = 32.0F;
    private static final String SCREEN = "screen";
    private static final String WORLD = "world";
    private static final List<String> MODES = List.of(SCREEN, WORLD);
    private static final List<String> TINT_MODES = List.of("multiply", "overlay", "absolute");

    private ContentParserSkyLook() {}

    public static boolean samples(JsonObject sky) { return SAMPLE.equals(Settings.lower(Json.getString(sky, "fogColor", ""))); }

    @Nullable public static SkyLookDef look(ResourceLocation key, JsonObject sky, int cloudHeight, int cloudColor) {
        boolean sample = samples(sky);
        JsonObject sun = Json.getJsonObject(sky, "sun", new JsonObject());
        Json.unknownKeys(sun, "sun", SUN_KEYS);
        if (!sample && KEYS.stream().noneMatch(sky::has) && HAZE.stream().noneMatch(sun::has)) { return null; }
        float cloudSpeed = Json.getFloat(sky, "cloudSpeed", 1.0F);
        String owner = "Dimension " + key + " sky.sun";
        return new SkyLookDef(sample, unit(key, sky, "fogDensity", 0.0F), unit(key, sky, "fogGroundWeight", GROUND_WEIGHT), color(key, sky, "lightSkyColor"), color(key, sky, "lightBlockColor"),
                unit(key, sky, "skyFactor", 1.0F), cloudSpeed, layers(key, sky, cloudHeight, cloudSpeed, cloudColor), unit(key, sky, "sunBrightness", 1.0F), unit(key, sky, "moonBrightness", 1.0F),
                sky.has("heat") ? heat(key, Json.getJsonObject(sky, "heat")) : null, color(key, sky, "snowColor"), color(key, sky, "waterFogColor"), color(key, sky, "lavaFogColor"),
                color(key, sky, "starColor"), unit(key, sky, "starTwinkle", 0.0F), color(key, sky, "lightningColor"), skybox(key, sky),
                sky.has("aurora") ? aurora(key, Json.getJsonObject(sky, "aurora")) : null, rainbow(sky), rainbowGate(key, sky), unit(key, sky, "fogDimsSky", 0.0F),
                color(key, sun, "color"), color(key, sun, "auraColor"), auraSize(key, sun), finite(key, sun, "sky.sun", "auraHorizon"),
                (int) Json.ranged(sun, "lineCount", 0.0F, 0.0F, 64.0F, owner), Json.ranged(sun, "lineStart", 0.25F, 0.0F, 1000.0F, owner),
                Json.ranged(sun, "lineLength", 3.0F, 0.0F, 1000.0F, owner), Json.ranged(sun, "lineWidth", 0.02F, 0.0F, 10.0F, owner), argb(key, sun, "sky.sun"), color(key, sky, "grassTint"), color(key, sky, "foliageTint"), color(key, sky, "birchTint"), color(key, sky, "nightVisionColor"),
                tintMode(key, sky), Json.getBoolean(sky, "nightVisionFog", true));
    }

    private static int tintMode(ResourceLocation key, JsonObject sky) { return TINT_MODES.indexOf(Json.choice(sky, "tintMode", TINT_MODES.get(SkyLookDef.MULTIPLY), "Dimension " + key + " sky", TINT_MODES)); }

    private static boolean rainbow(JsonObject sky) { return sky.has("rainbow") && sky.get("rainbow").isJsonObject() || Json.getBoolean(sky, "rainbow", false); }

    private static String rainbowGate(ResourceLocation key, JsonObject sky) {
        JsonObject rainbow = Json.optionalObject(sky, "rainbow");
        if (rainbow == null) { return ""; }
        Json.unknownKeys(rainbow, "rainbow", RAINBOW_KEYS);
        return gate(key, rainbow, "sky.rainbow");
    }

    static String gate(ResourceLocation key, JsonObject json, String owner) {
        String gate = Json.getString(json, "gate", "").trim();
        if (gate.isEmpty()) { return gate; }
        GateSync.watch(gate);
        VanillaClients.clientDrawn("Dimension " + key, owner + ".gate");
        return gate;
    }

    @Nullable private static SkyLookDef.Skybox skybox(ResourceLocation key, JsonObject sky) {
        if (!sky.has("skybox")) { return null; }
        JsonObject box = Json.getJsonObject(sky, "skybox");
        Json.unknownKeys(box, "skybox", SKYBOX_KEYS);
        String owner = "sky.skybox";
        float yaw = finite(key, box, owner, "yaw");
        float pitch = finite(key, box, owner, "pitch");
        float roll = finite(key, box, owner, "roll");
        float spin = finite(key, box, owner, "spin");
        boolean follows = Json.getBoolean(box, "followsTime", false);
        SkyFlip flip = flip(key, box, owner);
        String gate = gate(key, box, owner);
        if (box.has("panorama")) { return new SkyLookDef.Skybox(ResourceLocation.parse(Json.getString(box, "panorama").trim()), List.of(), yaw, pitch, roll, spin, follows, flip, gate); }
        List<ResourceLocation> faces = new ArrayList<>();
        for (String face : FACES) {
            if (!box.has(face)) {
                ContentLog.LOGGER.error("Dimension {} gives sky.skybox with no {} face and no panorama, so it draws no skybox", key, face);
                return null;
            }
            faces.add(ResourceLocation.parse(Json.getString(box, face).trim()));
        }
        return new SkyLookDef.Skybox(null, List.copyOf(faces), yaw, pitch, roll, spin, follows, flip, gate);
    }

    private static SkyLookDef.Aurora aurora(ResourceLocation key, JsonObject aurora) {
        Json.unknownKeys(aurora, "aurora", AURORA_KEYS);
        int color = color(key, aurora, "color");
        int top = color(key, aurora, "topColor");
        return new SkyLookDef.Aurora(color == SkyLookDef.UNSET ? AURORA : color, top == SkyLookDef.UNSET ? AURORA_TOP : top, finite(key, aurora, "sky.aurora", "yaw"), gate(key, aurora, "sky.aurora"));
    }

    static float finite(ResourceLocation key, JsonObject json, String owner, String member) {
        float value = Json.getFloat(json, member, 0.0F);
        if (Float.isFinite(value)) { return value; }
        ContentLog.LOGGER.error("Dimension {} gives {}.{} of {}, which is not a finite number, using 0", key, owner, member, value);
        return 0.0F;
    }

    private static float auraSize(ResourceLocation key, JsonObject sun) {
        float value = Json.getFloat(sun, "auraSize", SkyLookDef.AURA_SIZE);
        if (Float.isFinite(value)) { return value; }
        ContentLog.LOGGER.error("Dimension {} gives sky.sun.auraSize of {}, which is not a finite number, using {}", key, value, SkyLookDef.AURA_SIZE);
        return SkyLookDef.AURA_SIZE;
    }

    static SkyFlip flip(ResourceLocation key, JsonObject json, String owner) {
        if (!json.has("flip")) { return SkyFlip.NONE; }
        String asked = Json.getString(json, "flip", "").trim();
        SkyFlip flip = SkyFlip.parse(asked);
        if (flip != null) { return flip; }
        ContentLog.LOGGER.error("Dimension {} gives {}.flip of '{}', which is not horizontal, vertical or both, using none", key, owner, asked);
        return SkyFlip.NONE;
    }

    static SkyPoseDef pose(ResourceLocation key, JsonObject json, String owner) { return new SkyPoseDef(finite(key, json, owner, "roll"), finite(key, json, owner, "spin"), flip(key, json, owner)); }

    static float unit(ResourceLocation key, JsonObject json, String member, float fallback) { return Json.ranged(json, member, fallback, 0.0F, 1.0F, "Dimension " + key + " sky"); }

    static int color(ResourceLocation key, JsonObject json, String member) {
        String value = Json.getString(json, member, "").trim();
        return value.isEmpty() ? SkyLookDef.UNSET : ContentParser.color(value, key + " sky." + member) & 0xFFFFFF;
    }

    static int argb(ResourceLocation key, JsonObject json, String path) {
        String value = Json.getString(json, "lineColor", "").trim();
        if (value.isEmpty()) { return LINE_COLOR; }
        Long parsed = ContentTypes.hex(value);
        if (parsed == null) {
            ContentLog.LOGGER.error("Color '{}' in {} {}.lineColor is not hexadecimal, using white", value, key, path);
            return 0xFFFFFFFF;
        }
        return ContentTypes.hexDigits(value) <= 6 ? parsed.intValue() | 0xFF000000 : parsed.intValue();
    }

    @Nullable static SkyHazeDef haze(ResourceLocation key, JsonObject json) {
        if (BODY_HAZE.stream().noneMatch(json::has)) { return null; }
        String owner = "Dimension " + key + " sky.bodies";
        return new SkyHazeDef(color(key, json, "auraColor"), Json.ranged(json, "auraSize", SkyLookDef.AURA_SIZE, 0.0F, 1000.0F, owner), Json.ranged(json, "auraHorizon", 0.0F, 0.0F, 90.0F, owner),
                (int) Json.ranged(json, "lineCount", 0.0F, 0.0F, 64.0F, owner), Json.ranged(json, "lineStart", 0.25F, 0.0F, 1000.0F, owner),
                Json.ranged(json, "lineLength", 3.0F, 0.0F, 1000.0F, owner), Json.ranged(json, "lineWidth", 0.02F, 0.0F, 10.0F, owner), argb(key, json, "sky.bodies"));
    }

    private static List<SkyLookDef.CloudLayer> layers(ResourceLocation key, JsonObject sky, int cloudHeight, float cloudSpeed, int cloudColor) {
        if (!sky.has("cloudLayers")) { return List.of(); }
        List<SkyLookDef.CloudLayer> layers = new ArrayList<>();
        for (JsonElement element : Json.getJsonArray(sky, "cloudLayers")) {
            JsonObject layer = GsonHelper.convertToJsonObject(element, "cloud layer");
            Json.unknownKeys(layer, "cloudLayers", LAYER_KEYS);
            String tint = Json.getString(layer, "color", "").trim();
            layers.add(new SkyLookDef.CloudLayer(Json.getFloat(layer, "height", cloudHeight), Json.getFloat(layer, "speed", cloudSpeed), tint.isEmpty() ? cloudColor : ContentParser.color(tint, key + " sky.cloudLayers") & 0xFFFFFF));
        }
        return List.copyOf(layers);
    }

    private static SkyLookDef.Heat heat(ResourceLocation key, JsonObject heat) {
        Json.unknownKeys(heat, "heat", HEAT_KEYS);
        return new SkyLookDef.Heat(unit(key, heat, "strength", HEAT_STRENGTH), Json.getFloat(heat, "minTemperature", HOT), Json.getBoolean(heat, "dayOnly", true), followsWorld(key, heat), startDistance(key, heat));
    }

    private static boolean followsWorld(ResourceLocation key, JsonObject heat) { return WORLD.equals(Json.choice(heat, "mode", SCREEN, "Dimension " + key + " sky.heat", MODES)); }

    private static float startDistance(ResourceLocation key, JsonObject heat) {
        float value = Json.getFloat(heat, "startDistance", HEAT_START);
        if (value >= 0.0F) { return value; }
        ContentLog.LOGGER.error("Dimension {} gives sky.heat.startDistance {}, which is below zero, using {}", key, value, HEAT_START);
        return HEAT_START;
    }
}
