package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.board.ContentDice;
import mctmods.resourcedatapackloader.common.cards.CardIds;
import mctmods.resourcedatapackloader.common.cards.CardLook;
import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.cards.TravelRoute;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentRanks;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.syncdata.DataCheck;
import mctmods.resourcedatapackloader.common.syncdata.DataSets;
import mctmods.resourcedatapackloader.common.syncdata.SyncData;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.entity.WornCheck;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

public final class CardParser {
    private static final List<String> CARD_KEYS = List.of("trigger", "dimension", "biomes", "structures", "caveRegions", "radius", "advancement", "item", "entity", "count", "below", "above", "time", "day", "minutes", "objective", "scoreOf", "score", "roll", "drew", "order", "exposure", "reward", "loss", "environment", "portway", "portal", "gate", "raid", "dialog", "data", "game", "loot", "rank", "entities", "killedBy", "includeVariants", "at", "damageType", "network", "reason", "level", "atLeast", "atMost", "when", "change", "title", "lines", "icon", "color", "image", "background", "font", "style", "ticks", "sound", "audience", "repeat", "cooldown", "runs", "sets", "worldSets", "teamSets", "requires", "every", "group", "team", "points");
    private static final List<String> WHEN_KEYS = List.of("biomes", "environments", "season", "dimension", "timeFrom", "timeTo", "dayAtLeast", "advancement", "gameMode", "portway", "network", "via", "scoreAtLeast", "dietAtLeast", "dietCount", "team", "objective", "notTeam", "anyTeam", "scoreOf", "worn", "each", "data", "gate", "structures", "radius", "caveRegions", "dimensionIs", "tag", "noTag", "holds");
    private static final List<String> CARD_ALLOWED = withScript(CARD_KEYS);
    private static final List<String> WHEN_ALLOWED = withScript(WHEN_KEYS);
    private static final List<String> POINTS_KEYS = List.of("objective", "amount");
    private static final int MOST_LINES = 16;
    private static final int METER_TICKS = 40;
    private static final int METER_STEP = 20;

    private CardParser() {}

    @Nullable public static CardRule parse(ResourceLocation id, String contents) {
        JsonObject json = Json.object(id, contents, "card file");
        if (json == null) { return null; }
        Json.unknownKeys(json, "the top level", CARD_ALLOWED);
        String key = id.toString();
        CardRule rule = new CardRule(key);
        boolean builtin = CardIds.ALL.contains(key);
        rule.trigger = builtin ? CardRule.BUILTIN : Settings.lower(Json.getString(json, "trigger", ""));
        if (!builtin && !CardRule.TRIGGERS.contains(rule.trigger)) {
            ContentLog.LOGGER.error("Card rule {} has trigger '{}', which is not one of {}, so it is skipped", key, rule.trigger, CardRule.TRIGGERS);
            return null;
        }
        rule.dimension = CardPlace.dimensionId(Json.getString(json, "dimension", "").trim());
        rule.biomes = Json.strings(json, "biomes");
        rule.structures = Json.strings(json, "structures");
        rule.caveRegions = regions(json, id);
        rule.radius = Math.max(1, Json.getInt(json, "radius", CardPlace.NEAR));
        rule.advancement = Json.getString(json, "advancement", "").trim();
        rule.item = Json.getString(json, "item", "").trim();
        rule.entity = Json.getString(json, "entity", "").trim();
        if (!victims(rule, json)) { return null; }
        rule.count = Math.max(1, Json.getInt(json, "count", 1));
        rule.below = json.has("below") ? Json.getInt(json, "below") : null;
        rule.above = json.has("above") ? Json.getInt(json, "above") : null;
        rule.time = Math.floorMod(Json.getInt(json, "time", 0), Level.TICKS_PER_DAY);
        rule.day = json.has("day") ? Math.max(0L, Json.getInt(json, "day")) : -1L;
        rule.minutes = Math.max(0, Json.getInt(json, "minutes", 0));
        rule.objective = Json.getString(json, "objective", "").trim();
        rule.scoreOfTeam = "team".equals(Json.getString(json, "scoreOf", "player").trim());
        rule.score = Json.getInt(json, "score", 1);
        rule.roll = ContentDice.notation(Json.getString(json, "roll", "").trim());
        rule.drew = Json.getString(json, "drew", "");
        rule.order = Json.getString(json, "order", "").trim();
        rule.exposure = Json.getString(json, "exposure", "").trim();
        rule.reward = Json.getString(json, "reward", "").trim();
        rule.loss = json.has("loss") ? Json.getBoolean(json, "loss") : null;
        rule.environment = Json.getString(json, "environment", "").trim();
        rule.portway = Json.getString(json, "portway", "").trim();
        rule.portal = Json.getString(json, "portal", "").trim();
        rule.gate = Json.getString(json, "gate", "").trim();
        rule.raid = Json.getString(json, "raid", "").trim();
        rule.dialog = Json.getString(json, "dialog", "").trim();
        rule.data = Json.getString(json, "data", "").trim();
        if (!rule.data.isEmpty() && !SyncData.valid(rule.data)) {
            ContentLog.LOGGER.error("Card rule {} has data '{}', which is not a valid synced value name, so it is skipped", key, rule.data);
            return null;
        }
        rule.game = Json.getString(json, "game", "").trim();
        rule.loot = Json.getString(json, "loot", "").trim();
        rule.rank = ContentRanks.key(id.getNamespace(), Json.getString(json, "rank", "").trim());
        rule.network = Json.getString(json, "network", "").trim();
        rule.reason = Json.getString(json, "reason", "").trim();
        rule.group = Json.getString(json, "group", "").trim();
        rule.team = Json.getString(json, "team", "").trim();
        if (json.has("points")) { points(rule, Json.getJsonObject(json, "points")); }
        rule.level = json.has("level") ? Json.getInt(json, "level") : null;
        rule.atLeast = json.has("atLeast") ? Json.getInt(json, "atLeast") : null;
        rule.atMost = json.has("atMost") ? Json.getInt(json, "atMost") : null;
        if (json.has("change")) {
            if (CardRule.ENVIRONMENT_CHANGE.equals(rule.trigger) || CardRule.CARRY.equals(rule.trigger)) { rule.changes = Json.choice(json, "change", CardRule.ENTER, "Card rule " + key, CardRule.CHANGES); }
            else { ContentLog.LOGGER.error("Card rule {} sets change, which only the environment_change and carry triggers read, ignoring it", key); }
        }
        if (json.has("when")) { rule.when = when(Json.getJsonObject(json, "when"), id, "Card rule"); }
        rule.title = json.has("title") ? Json.getString(json, "title") : null;
        rule.lines = json.has("lines") ? lines(key, json) : null;
        rule.icon = optional(json, "icon");
        rule.color = optional(json, "color");
        rule.image = optional(json, "image");
        rule.background = json.has("background") ? Json.getBoolean(json, "background") : null;
        rule.font = optional(json, "font");
        String owner = "Card rule " + key;
        rule.style = Json.choice(json, "style", null, owner, CardLook.STYLES);
        rule.ticks = Math.max(0, Json.getInt(json, "ticks", 0));
        rule.sound = Json.getString(json, "sound", "").trim();
        rule.audience = Json.choice(json, "audience", CardRule.PLAYER, owner, CardRule.AUDIENCES);
        rule.repeat = Json.choice(json, "repeat", CardRule.ALWAYS, owner, CardRule.REPEATS);
        rule.cooldown = Math.max(0, Json.getInt(json, "cooldown", 0));
        rule.runs = RunSpec.of(Json.getString(json, Json.RUNS, ""), ScriptRef.read(id, json));
        rule.sets = DataSets.parse(json, "Card rule", key, id);
        if (CardRule.WORN.equals(rule.trigger)) { meter(rule, json); }
        rule.requires = Json.strings(json, "requires");
        return missing(rule) ? null : rule;
    }

    private static List<String> withScript(List<String> keys) { return Lists.plus(keys, ScriptRef.KEYS); }

    private static boolean victims(CardRule rule, JsonObject json) {
        String owner = "Card rule " + rule.key;
        rule.includeVariants = Json.getBoolean(json, "includeVariants", false);
        rule.damageTypes = Json.strings(json, "damageType");
        rule.at = Json.choice(json, "at", CardRule.KILLER, owner, CardRule.PLACES);
        rule.killedBy = names(owner, json, "killedBy");
        if (json.has("killedBy") && rule.killedBy.isEmpty()) {
            ContentLog.LOGGER.error("{} gives killedBy no usable entity, so it is skipped", owner);
            return false;
        }
        if (!CardRule.KILL.equals(rule.trigger)) { return true; }
        List<String> kills = new ArrayList<>(names(owner, json, "entity"));
        kills.addAll(names(owner, json, "entities"));
        rule.entities = Collections.unmodifiableList(kills);
        if (kills.isEmpty() && (json.has("entities") || !Json.getString(json, "entity", "").trim().isEmpty())) {
            ContentLog.LOGGER.error("{} gives entity and entities no usable entity, so it is skipped", owner);
            return false;
        }
        return true;
    }

    private static void points(CardRule rule, JsonObject points) {
        Json.unknownKeys(points, "points", POINTS_KEYS);
        String objective = Json.getString(points, "objective", "").trim();
        if (objective.isEmpty()) {
            ContentLog.LOGGER.error("Card rule {} has points but no objective, so it pays nothing", rule.key);
            return;
        }
        rule.payObjective = objective;
        rule.payAmount = Json.getInt(points, "amount", 1);
    }

    private static List<String> names(String owner, JsonObject json, String member) {
        List<String> found = json.has(member) ? MobStats.list(owner, member, json.get(member)) : null;
        return found == null ? Collections.emptyList() : found;
    }

    private static void meter(CardRule rule, JsonObject json) {
        int asked = Json.getInt(json, "every", METER_TICKS);
        rule.every = Math.max(METER_STEP, (asked + METER_STEP - 1) / METER_STEP * METER_STEP);
        if (rule.every != asked) { ContentLog.LOGGER.error("Card rule {} sets every {}, which is not a multiple of 20 ticks, so it refreshes every {} ticks", rule.key, asked, rule.every); }
        if (rule.cooldown > 0 || !CardRule.ALWAYS.equals(rule.repeat)) { ContentLog.LOGGER.warn("Card rule {} has trigger worn and sets cooldown or repeat, which a meter ignores", rule.key); }
    }

    public static CardWhen when(JsonObject json, ResourceLocation key, String kind) {
        CardWhen when = new CardWhen();
        Json.unknownKeys(json, "when", WHEN_ALLOWED);
        when.biomes = Json.strings(json, "biomes");
        when.environments = Json.strings(json, "environments");
        when.seasons = Json.strings(json, "season");
        when.dimension = CardPlace.dimensionId(Json.getString(json, "dimension", "").trim());
        when.structures = Json.strings(json, "structures");
        when.radius = Math.max(1, Json.getInt(json, "radius", CardPlace.NEAR));
        when.caveRegions = regions(json, key);
        when.gate = Json.strings(json, "gate");
        when.dimensionIs = CardPlace.dimensionIds(Json.strings(json, "dimensionIs"));
        when.tag = Json.strings(json, "tag");
        when.noTag = Json.strings(json, "noTag");
        if (json.has("holds")) {
            JsonObject holds = Json.getJsonObject(json, "holds");
            when.holds = ContentStacks.parse(key, Json.getString(holds, "item", "").trim(), Math.max(1, Json.getInt(holds, "count", 1)));
        }
        when.timeFrom = CardPlace.tickOf(json, "timeFrom");
        when.timeTo = CardPlace.tickOf(json, "timeTo");
        when.dayAtLeast = json.has("dayAtLeast") ? Math.max(0L, Json.getInt(json, "dayAtLeast")) : -1L;
        when.advancement = Json.getString(json, "advancement", "").trim();
        when.gameMode = Json.getString(json, "gameMode", "").trim();
        when.portway = Json.getString(json, "portway", "").trim();
        when.network = Json.getString(json, "network", "").trim();
        when.via = Json.choice(json, "via", "", key, TravelRoute.ROUTES);
        when.script = ScriptRef.read(key, json);
        when.standing = Standing.parse(json);
        when.worn = WornCheck.parse(json, key, kind);
        if (json.has("data")) { when.data = DataCheck.parse(json.get("data"), kind, "when", key); }
        return when;
    }

    private static List<ResourceLocation> regions(JsonObject json, ResourceLocation key) {
        List<ResourceLocation> regions = new ArrayList<>();
        for (String name : Json.strings(json, "caveRegions")) { regions.add(ResourceLocation.parse(IdNames.namespaced(name, key.getNamespace()))); }
        return Collections.unmodifiableList(regions);
    }

    private static List<String> lines(String key, JsonObject json) {
        JsonArray array = Json.getJsonArray(json, "lines");
        List<String> lines = new ArrayList<>();
        for (JsonElement element : array) {
            if (!element.isJsonPrimitive()) {
                ContentLog.LOGGER.error("Card rule {} has a line that is not text, skipping it", key);
                continue;
            }
            if (lines.size() < MOST_LINES) { lines.add(Json.asString(element, "lines", "")); }
        }
        return Collections.unmodifiableList(lines);
    }

    @Nullable private static String optional(JsonObject json, String member) { return json.has(member) ? Json.getString(json, member).trim() : null; }

    private static boolean missing(CardRule rule) {
        String needs = needs(rule);
        if (needs == null) { return false; }
        ContentLog.LOGGER.error("Card rule {} has trigger {} but no {}, so it is skipped", rule.key, rule.trigger, needs);
        return true;
    }

    @Nullable private static String needs(CardRule rule) {
        if (!CardRule.BUILTIN.equals(rule.trigger) && (rule.lines == null || rule.lines.isEmpty()) && (rule.title == null || rule.title.isEmpty())) { return "title or lines"; }
        return switch (rule.trigger) {
            case CardRule.DIMENSION_ENTER -> rule.dimension.isEmpty() ? "dimension" : null;
            case CardRule.BIOME_ENTER -> rule.biomes.isEmpty() ? "biomes" : null;
            case CardRule.STRUCTURE_ENTER -> rule.structures.isEmpty() ? "structures" : null;
            case CardRule.CAVE_REGION_ENTER -> rule.caveRegions.isEmpty() ? "caveRegions" : null;
            case CardRule.ADVANCEMENT -> rule.advancement.isEmpty() ? "advancement" : null;
            case CardRule.CRAFT, CardRule.PICKUP, CardRule.CONSUME, CardRule.USE, CardRule.SMELT, CardRule.TOSS -> rule.item.isEmpty() ? "item" : null;
            case CardRule.Y_LEVEL -> rule.below == null && rule.above == null ? "below or above" : null;
            case CardRule.PLAY_TIME -> rule.minutes <= 0 ? "minutes" : null;
            case CardRule.SCORE -> rule.objective.isEmpty() ? "objective" : null;
            case CardRule.WORN -> rule.when == null || !rule.when.worn.present() ? "when.worn" : null;
            default -> null;
        };
    }
}
