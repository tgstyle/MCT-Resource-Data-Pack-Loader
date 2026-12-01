package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.MeteorDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyEventDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.VisitedChanceDef;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;

public final class ContentParserSkyEvents {
    private static final String KEY = "skyEvents";
    private static final String STAR = "star";
    private static final String METEOR = "meteor";
    private static final String PER_MINUTE = "player_minute";
    private static final float CHANCE = 0.3F;
    private static final int[] HEIGHT = { 32, 64 };
    private static final int RADIUS = 128;
    private static final int MOST_RADIUS = 100000;
    private static final int MOST_SUMMONS = 64;
    private static final float MOST_POWER = 16.0F;
    private static final ResourceLocation BODY = ResourceLocation.fromNamespaceAndPath("minecraft", "magma_block");
    private static final List<String> STAR_KEYS = keys("item", "lightBlock");
    private static final List<String> AFTER_KEYS = List.of("dimension", "chance");
    private static final List<String> METEOR_KEYS = keys("graceDays", "radius", "block", "keepOff", "structures", "explosion", "summons", "message", "locateAs");
    private static final List<String> CHANCE_KEYS = List.of("day", "night");
    private static final List<String> KEEP_KEYS = List.of("chunks", "ticks");
    private static final List<String> STRUCTURE_KEYS = List.of("template", "weight");
    private static final List<String> SUMMON_KEYS = List.of("entity", "min", "max");

    private ContentParserSkyEvents() {}

    public static List<SkyEventDef> parse(ResourceLocation key, JsonObject json) {
        if (!json.has(KEY)) { return List.of(); }
        String owner = "Dimension " + key + " " + KEY;
        if (!json.get(KEY).isJsonArray()) {
            ContentLog.LOGGER.error("{} is not an array of events, ignoring it", owner);
            return List.of();
        }
        List<SkyEventDef> found = new ArrayList<>();
        for (JsonObject entry : Json.objectsOrSkip(json.getAsJsonArray(KEY), "{} has an entry that is not an object, ignoring it", owner)) {
            SkyEventDef made = event(owner, entry);
            if (made != null) { found.add(made); }
        }
        return Collections.unmodifiableList(found);
    }

    @Nullable private static SkyEventDef event(String owner, JsonObject entry) {
        String type = Settings.lower(Json.getString(entry, "type", ""));
        boolean meteor = METEOR.equals(type);
        if (!meteor && !STAR.equals(type)) {
            ContentLog.LOGGER.error("{} gives the type '{}', which is neither '{}' nor '{}', ignoring it", owner, type, STAR, METEOR);
            return null;
        }
        Json.unknownKeys(entry, owner, meteor ? METEOR_KEYS : STAR_KEYS);
        String per = Settings.lower(Json.getString(entry, "per", PER_MINUTE));
        if (!PER_MINUTE.equals(per)) {
            ContentLog.LOGGER.error("{} gives per '{}', which is not '{}', ignoring the event", owner, per, PER_MINUTE);
            return null;
        }
        ResourceLocation item = meteor ? null : location(entry, "item");
        if (!meteor && item == null) {
            ContentLog.LOGGER.error("{} gives a star with no item, ignoring it", owner);
            return null;
        }
        String named = Json.getString(entry, "trail", "").trim();
        SimpleParticleType trail = named.isEmpty() ? null : Registered.find(BuiltInRegistries.PARTICLE_TYPE, ResourceLocation.tryParse(Settings.lower(named))) instanceof SimpleParticleType simple ? simple : null;
        if (!named.isEmpty() && trail == null) { ContentLog.LOGGER.error("{} names the trail '{}', which is no simple particle Minecraft knows, so it shows none", owner, named); }
        int[] height = Json.pair(owner, entry, "height", HEIGHT, 1, 256);
        boolean nightOnly = Json.getBoolean(entry, "night", false);
        float[] chance = chances(owner, entry, nightOnly);
        return new SkyEventDef(chance[0], chance[1], item, height[0], height[1], Json.getString(entry, "sound", "").trim(), trail, meteor ? meteor(owner, entry) : null,
                meteor ? null : location(entry, "lightBlock"), afterVisit(owner, entry, nightOnly, chance));
    }

    @Nullable private static VisitedChanceDef afterVisit(String owner, JsonObject entry, boolean nightOnly, float[] own) {
        JsonObject after = Json.optionalObject(entry, "afterVisit");
        if (after == null) { return null; }
        Json.unknownKeys(after, owner + " afterVisit", AFTER_KEYS);
        String dimension = Json.getString(after, "dimension", "").trim();
        if (dimension.isEmpty()) {
            ContentLog.LOGGER.error("{} has an afterVisit with no dimension, ignoring it", owner);
            return null;
        }
        float[] chance = after.has("chance") ? chances(owner, after, nightOnly) : own;
        return new VisitedChanceDef(CardPlace.dimensionId(dimension), chance[0], chance[1]);
    }

    private static float[] chances(String owner, JsonObject holder, boolean nightOnly) {
        JsonObject split = Json.optionalObject(holder, "chance");
        if (split != null) { Json.unknownKeys(split, owner + " chance", CHANCE_KEYS); }
        float day = split == null ? Json.clamped(holder, "chance", CHANCE, 0.0F, 1.0F) : Json.clamped(split, "day", CHANCE, 0.0F, 1.0F);
        float night = split == null ? day : Json.clamped(split, "night", CHANCE, 0.0F, 1.0F);
        return new float[] { nightOnly ? 0.0F : day, night };
    }

    private static MeteorDef meteor(String owner, JsonObject entry) {
        JsonObject keep = Json.object(entry, "keepOff");
        Json.unknownKeys(keep, owner + " keepOff", KEEP_KEYS);
        ResourceLocation block = location(entry, "block");
        return new MeteorDef(Json.atLeast(entry, "graceDays", 0, 0), Json.clamped(entry, "radius", RADIUS, 0, MOST_RADIUS), block == null ? BODY : block,
                Json.atLeast(keep, "chunks", 0, 0), Json.atLeast(keep, "ticks", 0, 0), structures(owner, entry), Json.clamped(entry, "explosion", 0.0F, 0.0F, MOST_POWER),
                summons(owner, entry), Json.getString(entry, "message", "").trim(), Json.getString(entry, "locateAs", "").trim());
    }

    private static List<MeteorDef.Structure> structures(String owner, JsonObject entry) {
        List<MeteorDef.Structure> found = new ArrayList<>();
        for (JsonObject each : Json.objectsOrSkip(Json.getJsonArray(entry, "structures", new JsonArray()), "{} has a structures entry that is not an object, ignoring it", owner)) {
            Json.unknownKeys(each, owner + " structures", STRUCTURE_KEYS);
            ResourceLocation template = location(each, "template");
            if (template == null) {
                ContentLog.LOGGER.error("{} has a structures entry with no template, ignoring it", owner);
                continue;
            }
            found.add(new MeteorDef.Structure(template, Json.atLeast(each, "weight", 1, 1)));
        }
        return Collections.unmodifiableList(found);
    }

    private static List<MeteorDef.Summon> summons(String owner, JsonObject entry) {
        List<MeteorDef.Summon> found = new ArrayList<>();
        for (JsonObject each : Json.objectsOrSkip(Json.getJsonArray(entry, "summons", new JsonArray()), "{} has a summons entry that is not an object, ignoring it", owner)) {
            Json.unknownKeys(each, owner + " summons", SUMMON_KEYS);
            ResourceLocation entity = location(each, "entity");
            if (entity == null) {
                ContentLog.LOGGER.error("{} has a summons entry with no entity, ignoring it", owner);
                continue;
            }
            int min = Json.clamped(each, "min", 1, 0, MOST_SUMMONS);
            int max = Json.clamped(each, "max", min, 0, MOST_SUMMONS);
            if (max < min) {
                ContentLog.LOGGER.error("{} summons {} with max {} below min {}, so {} are summoned", owner, entity, max, min, min);
                max = min;
            }
            found.add(new MeteorDef.Summon(entity, min, max));
        }
        return Collections.unmodifiableList(found);
    }

    @Nullable private static ResourceLocation location(JsonObject object, String key) {
        String named = Json.getString(object, key, "").trim();
        return named.isEmpty() ? null : ResourceLocation.tryParse(named);
    }

    private static List<String> keys(String... own) {
        List<String> all = new ArrayList<>(List.of("type", "chance", "per", "night", "height", "sound", "trail", "afterVisit"));
        all.addAll(List.of(own));
        return Collections.unmodifiableList(all);
    }
}
