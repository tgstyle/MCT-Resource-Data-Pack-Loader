package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.entities.behavior.ContentRanks;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.DownDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.DiceDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.RoundResetDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.ScoreDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.TurnsDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemGiveDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.BaseDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.RaidDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.raids.RaidTarget;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.common.util.messages.BossBars;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.scoreboard.IScoreCriteria;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.BossInfo;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class ContentParserGames {
    private static final List<String> RESET_LEADS = Collections.unmodifiableList(Arrays.asList(RoundResetDef.NONE, RoundResetDef.NOW, RoundResetDef.VOTE));
    private static final List<String> RESET_PLAYERS = Collections.unmodifiableList(Arrays.asList(RoundResetDef.NONE, RoundResetDef.VOTE));
    private static final List<String> OPENS = Collections.unmodifiableList(Arrays.asList("auto", "leader"));
    private static final List<String> LEADS = Collections.unmodifiableList(Arrays.asList(TeamDef.LEAD_NONE, TeamDef.LEAD_FIRST, TeamDef.LEAD_TOP_SCORE, TeamDef.LEAD_APPOINTED, TeamDef.LEAD_VOTE, TeamDef.LEAD_CLAIM));
    private static final List<String> RAID_TARGETS = Collections.unmodifiableList(Arrays.asList("village", "base", "player"));
    private static final List<String> BASE_CLAIMS = Collections.unmodifiableList(Arrays.asList("any", "unclaimed", "claimed"));
    private static final List<String> BASE_LOSS = Collections.unmodifiableList(Arrays.asList("defenders", "none"));
    private static final List<String> BASE_LOGOFF = Collections.unmodifiableList(Arrays.asList("pause", "continue", "end"));
    private static final List<String> BASE_BREAK = Collections.unmodifiableList(Arrays.asList("protect", "allow"));

    private static final List<String> SCORE_KEYS = Collections.unmodifiableList(Arrays.asList("name", "displayName", "criterion", "display", "render", "teamTotals", "individuals", "carries", "awardsTo", "tiebreak", "results", "points", "ends", "opens", "reset", "turns", BossBars.KEY));
    private static final List<String> RESULTS_KEYS = Collections.unmodifiableList(Arrays.asList("card", "title", "icon", "image", "background", "seconds"));
    private static final List<String> POINTS_KEYS = Collections.unmodifiableList(Arrays.asList("kill", "death", "revive", "ownKill", "raid", "order", "dimensions"));
    private static final List<String> ENDS_KEYS = Collections.unmodifiableList(Arrays.asList("atScore", "watchesBoard", "afterMinutes", "afterRounds", "resets", "intermissionSeconds", "locksTeams", "intermissionSays", "startsSays", "lastStanding", "outSays"));
    private static final List<String> OPENS_KEYS = Collections.unmodifiableList(Arrays.asList("by", "says", "leaderSays", "lobby", "lobbyJoins", "joinsSays"));
    private static final List<String> RESET_KEYS = Collections.unmodifiableList(Arrays.asList("lead", "players", "teams", "passPercent", "voteSeconds", "cooldownSeconds", "leadSays", "voteSays", "tallySays", "passSays", "failSays"));
    private static final List<String> TURNS_KEYS = Collections.unmodifiableList(Arrays.asList("order", "seconds", "gapSeconds", "held", "endsAtScore", "cycles", "mobTags", "mobTypes", "skipDead", "starts", "ends"));
    private static final List<String> RAID_KEYS = Collections.unmodifiableList(Arrays.asList("requires", "omen", "name", "color", "waves", "waveDelay", "spawnDistance", "reach", "timeout", "sound", "wins", "loses", "bell", "points", "loot", "anywhere", "target", "base", "starts", "onWave", "waveLoot", "when", BossBars.KEY));
    private static final List<String> GROUP_KEYS = Collections.unmodifiableList(Arrays.asList("entity", "count"));
    private static final List<String> BASE_KEYS = Collections.unmodifiableList(Arrays.asList("claims", "minScore", "fullScore", "radius", "weights", "decayDays", "cellFloor", "cellCap", "creative", "chance", "rollEvery", "cooldown", "onlineOnly", "loss", "loseGrace", "rewardAll", "onLogoff", "logoffGrace", "follow", "hostileToAll", "insideSpawn", "breakClaimed", "breakable", "share"));
    private static final List<String> WEIGHT_KEYS = Collections.unmodifiableList(Arrays.asList("bed", "spawn", "chest", "placed", "minutes", "claim"));
    private static final List<String> TEAM_KEYS = Collections.unmodifiableList(Arrays.asList("name", "displayName", "color", "prefix", "suffix", "friendlyFire", "mobFriendlyFire", "seeFriendlyInvisibles", "nameTags", "deathMessages", "collision", "entities", "players", "spawnBox", "joinable", "lead", "leadOn", "leadIs", "leadSays", "leadRuns", "balance", "scoreboard", "picks", "picksFrom", "gives", "standIn", "spawn", "down", "adoptsOutside"));
    private static final List<String> DOWN_KEYS = Collections.unmodifiableList(Arrays.asList("seconds", "reviveSeconds", "says", "revivedSays", "bleedOutAs"));
    private static final List<String> STAND_IN_KEYS = Collections.unmodifiableList(Arrays.asList("entity", "at"));
    private static final List<String> GIVE_KEYS = Collections.unmodifiableList(Arrays.asList("item", "count", "unbreakable"));
    private static final List<String> DICE_KEYS = Collections.unmodifiableList(Arrays.asList("requires", "audience", "says", "dice", "decks"));
    private static final List<String> DECK_KEYS = Collections.unmodifiableList(Arrays.asList("cards", "reshuffle", "runs", "loot"));

    private ContentParserGames() {}

    @Nullable public static ScoreDef scoreFile(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "score file");
        if (json == null) { return null; }
        String name = Json.getString(json, "name", key.getPath()).trim();
        if (name.isEmpty() || name.length() > 16) {
            ContentLog.LOGGER.error("Score file {} names the objective '{}', and an objective name is 1 to 16 characters, so it is left out", key, name);
            return null;
        }
        String wanted = Json.getString(json, "criterion", "dummy").trim();
        IScoreCriteria criterion = IScoreCriteria.INSTANCES.get(wanted);
        if (criterion == null) {
            ContentLog.LOGGER.error("Objective {} scores on '{}', which is not a criterion the game knows, so it is left out. dummy, deathCount, playerKillCount, totalKillCount, health and any stat. or achievement. name are the ones there are", name, wanted);
            return null;
        }
        String slot = Json.getString(json, "display", "").trim();
        if (!slot.isEmpty() && Scoreboard.getObjectiveDisplaySlotNumber(slot) < 0) {
            ContentLog.LOGGER.error("Objective {} asks to be shown in '{}', which is not list, sidebar, belowName or sidebar.team.<color>, so it is not shown", name, slot);
            slot = "";
        }
        IScoreCriteria.EnumRenderType render = null;
        if (json.has("render")) { render = IScoreCriteria.EnumRenderType.getByName(Json.getString(json, "render", "integer").trim()); }
        JsonObject results = Json.getJsonObject(json, "results", new JsonObject());
        JsonObject points = Json.getJsonObject(json, "points", new JsonObject());
        JsonObject ends = Json.getJsonObject(json, "ends", new JsonObject());
        JsonObject opens = Json.getJsonObject(json, "opens", new JsonObject());
        Json.unknownKeys(json, "the top level", SCORE_KEYS);
        Json.unknownKeys(results, "results", RESULTS_KEYS);
        Json.unknownKeys(points, "points", POINTS_KEYS);
        Json.unknownKeys(ends, "ends", ENDS_KEYS);
        Json.unknownKeys(opens, "opens", OPENS_KEYS);
        Map<String, Integer> kills = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : Json.getJsonObject(points, "kill", new JsonObject()).entrySet()) {
            String killKey = ContentRanks.killKey(key.getNamespace(), entry.getKey().trim());
            if (IdNames.isTag(killKey) && !MobStats.knownKind(killKey)) {
                ContentLog.LOGGER.error("Score file {} points.kill gives the kind '{}', which is not one of #monster, #creature, #ambient or #water_creature, so it is left out", key, killKey);
                continue;
            }
            kills.put(killKey, Json.asInt(entry.getValue(), entry.getKey(), 0));
        }
        return new ScoreDef(name, Json.getString(json, "displayName", name), criterion, slot, render,
                Json.getBoolean(json, "teamTotals", true),
                Json.getBoolean(json, "individuals", false),
                kills,
                Json.getInt(points, "death", 0),
                Json.getInt(points, "revive", 0),
                Json.getInt(ends, "atScore", 0),
                Json.getInt(ends, "afterMinutes", 0),
                Json.getInt(ends, "afterRounds", 0),
                Json.getBoolean(results, "card", false),
                Json.getString(results, "title", name + " results"),
                Json.getString(results, "icon", "").trim(),
                Json.getString(results, "image", "").trim(),
                cardColor(results, name),
                Math.max(20, Json.getInt(results, "seconds", 8) * 20),
                Json.getBoolean(json, "carries", false),
                Json.getBoolean(ends, "resets", false),
                Json.atLeast(ends, "intermissionSeconds", 10, 0),
                Json.getString(json, "awardsTo", "").trim(),
                Json.getBoolean(ends, "locksTeams", true),
                Json.getInt(points, "ownKill", 0),
                Json.getString(ends, "intermissionSays", "Round cooldown {seconds}"),
                Json.getString(ends, "startsSays", "Round starting in {seconds}"),
                opensBy(json, key),
                Json.getString(opens, "says", "Waiting for {leader} to start the round"),
                Json.getString(opens, "leaderSays", "Type /rdpl round start"),
                lobbyAt(key, opens),
                Json.getBoolean(opens, "lobbyJoins", false),
                Json.getString(opens, "joinsSays", "Round is in progress, you can join after it ends"),
                Json.getBoolean(ends, "lastStanding", false),
                Json.getString(ends, "outSays", "You are out until the round ends"),
                roundReset(key, Json.getJsonObject(json, "reset", new JsonObject())),
                Json.getBoolean(json, "tiebreak", false),
                turns(key, json),
                Json.getBoolean(points, "raid", false),
                Json.getBoolean(points, "order", false),
                BossBars.read("Score file " + key, json),
                Json.getBoolean(ends, "watchesBoard", false),
                Json.dimensions(points));
    }

    @Nullable private static TurnsDef turns(ResourceLocation key, JsonObject json) {
        if (!json.has("turns")) { return null; }
        JsonObject turns = Json.getJsonObject(json, "turns");
        Json.unknownKeys(turns, "turns", TURNS_KEYS);
        String owner = "Score file " + key + " turns";
        String order = Json.choice(turns, "order", TurnsDef.FIXED, owner, TurnsDef.ORDERS);
        String held = Json.choice(turns, "held", TurnsDef.FROZEN, owner, TurnsDef.HOLDS);
        return new TurnsDef(order, Json.atLeast(turns, "seconds", 60, 1), Json.atLeast(turns, "gapSeconds", 3, 0), held,
                Json.atLeast(turns, "endsAtScore", 0, 0), Json.atLeast(turns, "cycles", 0, 0), Json.names(turns, "mobTags"), Json.names(turns, "mobTypes"), Json.getBoolean(turns, "skipDead", false),
                Json.strings(turns, "starts"), Json.strings(turns, "ends"));
    }

    private static RoundResetDef roundReset(ResourceLocation key, JsonObject reset) {
        String owner = "Score file " + key + " reset";
        Json.unknownKeys(reset, "reset", RESET_KEYS);
        String lead = Json.choice(reset, "lead", RoundResetDef.NONE, owner, RESET_LEADS);
        String players = Json.choice(reset, "players", RoundResetDef.NONE, owner, RESET_PLAYERS);
        return new RoundResetDef(lead, RoundResetDef.VOTE.equals(players), Json.names(reset, "teams"),
                Json.clamped(reset, "passPercent", 51, 1, 100),
                Json.atLeast(reset, "voteSeconds", 30, 5),
                Json.atLeast(reset, "cooldownSeconds", 60, 0),
                Json.getString(reset, "leadSays", "{player} reset the round"),
                Json.getString(reset, "voteSays", "{player} calls a vote to reset the round: /rdpl round vote yes or no, {seconds} seconds"),
                Json.getString(reset, "tallySays", "Reset the round? {yes} yes, {no} no, {seconds}"),
                Json.getString(reset, "passSays", "The vote passed, so the round is reset"),
                Json.getString(reset, "failSays", "The vote failed, so the round goes on"));
    }

    private static String opensBy(JsonObject json, ResourceLocation key) { return Json.choice(Json.getJsonObject(json, "opens", new JsonObject()), "by", "auto", "Score file " + key + " opens", OPENS); }

    private static int cardColor(JsonObject results, String name) {
        String asked = Json.getString(results, "background", "").trim();
        return asked.isEmpty() ? 0x1E2630 : ContentTypes.rgb(asked, name + " results background");
    }

    @Nullable public static RaidDef raidFile(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "raid file");
        if (json == null) { return null; }
        Json.unknownKeys(json, "the top level", RAID_KEYS);
        if (!ContentRegistry.available(json, key)) { return null; }
        String omen = Json.getString(json, "omen", "").trim();
        if (omen.isEmpty()) {
            ContentLog.LOGGER.error("Raid {} names no omen effect, and nothing else starts a raid, so it is left out", key);
            return null;
        }
        String colorName = Json.getString(json, "color", "red").trim().toUpperCase(Locale.ROOT);
        BossInfo.Color color = BossInfo.Color.RED;
        try { color = BossInfo.Color.valueOf(colorName); }
        catch (IllegalArgumentException notABarColor) { ContentLog.LOGGER.error("Raid {} asks for the bar color '{}', which is not pink, blue, red, green, yellow, purple or white, so it is red", key, colorName); }
        List<List<RaidDef.Group>> waves = new ArrayList<>();
        if (json.has("waves")) {
            for (JsonElement wave : Json.getJsonArray(json, "waves")) {
                if (!wave.isJsonArray()) {
                    ContentLog.LOGGER.error("Raid {} has a wave that is not a list of groups, skipping it", key);
                    continue;
                }
                List<RaidDef.Group> groups = new ArrayList<>();
                for (JsonElement group : wave.getAsJsonArray()) {
                    if (!group.isJsonObject() || Json.getString(group.getAsJsonObject(), "entity", "").trim().isEmpty()) {
                        ContentLog.LOGGER.error("Raid {} has a group in wave {} that names no entity, skipping it", key, waves.size() + 1);
                        continue;
                    }
                    Json.unknownKeys(group.getAsJsonObject(), "waves", GROUP_KEYS);
                    groups.add(new RaidDef.Group(Json.getString(group.getAsJsonObject(), "entity", "").trim(), ContentParser.amount(group.getAsJsonObject(), "count", 1, 1)));
                }
                if (!groups.isEmpty()) { waves.add(groups); }
            }
        }
        if (waves.isEmpty()) {
            ContentLog.LOGGER.error("Raid {} has no wave with anyone in it, so it is left out", key);
            return null;
        }
        List<RaidTarget.Kind> target = raidTargets(json, key);
        return new RaidDef(key, omen,
                Json.getString(json, "name", "Raid"),
                color,
                waves,
                Json.atLeast(json, "waveDelay", 300, 1),
                Json.atLeast(json, "spawnDistance", 32, 8),
                Json.atLeast(json, "reach", 96, 16),
                Json.atLeast(json, "timeout", 48000, 0),
                Json.getString(json, "sound", "").trim(),
                runs(json, "wins", key),
                runs(json, "loses", key),
                bells(json),
                Json.getInt(json, "points", 0),
                Json.getString(json, "loot", "").trim(),
                Json.getBoolean(json, "anywhere", false),
                BossBars.read("Raid " + key, json, color, BossInfo.Overlay.NOTCHED_10),
                target,
                RaidTarget.Kind.anyGuarded(target) ? baseDef(Json.object(json, "base"), "Raid " + key + " base") : null,
                runs(json, "starts", key),
                runs(json, "onWave", key),
                Json.getString(json, "waveLoot", "").trim(),
                json.has("when") ? CardParser.when(Json.getJsonObject(json, "when"), key, "Raid") : null);
    }

    private static List<RaidTarget.Kind> raidTargets(JsonObject json, ResourceLocation key) {
        List<RaidTarget.Kind> kinds = new ArrayList<>();
        if (json.has("target")) {
            List<String> asked = json.get("target").isJsonPrimitive() ? Collections.singletonList(Json.getString(json, "target", "").trim()) : Json.names(json, "target");
            for (String name : asked) {
                RaidTarget.Kind kind = RAID_TARGETS.contains(name) ? RaidTarget.Kind.parse(name) : null;
                if (kind == null) { ContentLog.LOGGER.error("Raid {} names the target '{}', which is not one of {}, so it is dropped", key, name, RAID_TARGETS); }
                else if (!kinds.contains(kind)) { kinds.add(kind); }
            }
        }
        if (kinds.isEmpty()) { kinds.add(RaidTarget.Kind.VILLAGE); }
        return Collections.unmodifiableList(kinds);
    }

    private static BaseDef baseDef(JsonObject base, String owner) {
        JsonObject weights = Json.object(base, "weights");
        Json.unknownKeys(base, "base", BASE_KEYS);
        Json.unknownKeys(weights, "base.weights", WEIGHT_KEYS);
        String weighed = owner + " weights";
        return new BaseDef(Json.choice(base, "claims", "any", owner, BASE_CLAIMS),
                number(base, "minScore", 40, 0, Double.MAX_VALUE, owner),
                number(base, "fullScore", 0, 0, Double.MAX_VALUE, owner),
                (int) number(base, "radius", 48, 16, 128, owner),
                new BaseDef.Weights(number(weights, "bed", BaseDef.BED_WEIGHT, 0, Double.MAX_VALUE, weighed),
                        number(weights, "spawn", BaseDef.SPAWN_WEIGHT, 0, Double.MAX_VALUE, weighed),
                        number(weights, "chest", BaseDef.CHEST_WEIGHT, 0, Double.MAX_VALUE, weighed),
                        number(weights, "placed", BaseDef.PLACED_WEIGHT, 0, Double.MAX_VALUE, weighed),
                        number(weights, "minutes", BaseDef.MINUTES_WEIGHT, 0, Double.MAX_VALUE, weighed),
                        number(weights, "claim", BaseDef.CLAIM_WEIGHT, 0, Double.MAX_VALUE, weighed)),
                number(base, "decayDays", 0, 0, Double.MAX_VALUE, owner),
                number(base, "cellFloor", 1, -Double.MAX_VALUE, Double.MAX_VALUE, owner),
                (int) number(base, "cellCap", BaseDef.DEFAULT_CELL_CAP, BaseDef.MIN_CELL_CAP, Integer.MAX_VALUE, owner),
                Json.getBoolean(base, "creative", false),
                number(base, "chance", 1, 0, 1, owner),
                (int) number(base, "rollEvery", 6000, 20, Integer.MAX_VALUE, owner),
                (int) number(base, "cooldown", 0, 0, Integer.MAX_VALUE, owner),
                Json.getBoolean(base, "onlineOnly", true),
                Json.choice(base, "loss", "defenders", owner, BASE_LOSS),
                (int) number(base, "loseGrace", 600, 20, Integer.MAX_VALUE, owner),
                Json.getBoolean(base, "rewardAll", false),
                Json.choice(base, "onLogoff", "pause", owner, BASE_LOGOFF),
                (int) number(base, "logoffGrace", 1200, 20, Integer.MAX_VALUE, owner),
                Json.getBoolean(base, "follow", true),
                Json.getBoolean(base, "hostileToAll", true),
                Json.getBoolean(base, "insideSpawn", false),
                Json.choice(base, "breakClaimed", "protect", owner, BASE_BREAK),
                breakable(base, owner),
                Json.getBoolean(base, "share", false));
    }

    private static double number(JsonObject json, String member, double fallback, double low, double high, String owner) {
        return Json.ranged(json, member, fallback, low, high, owner);
    }

    private static List<Block> breakable(JsonObject base, String owner) {
        List<Block> blocks = new ArrayList<>();
        for (String name : Json.names(base, "breakable")) {
            ResourceLocation id = new ResourceLocation(name);
            if (ForgeRegistries.BLOCKS.containsKey(id)) { blocks.add(ForgeRegistries.BLOCKS.getValue(id)); }
            else { ContentLog.LOGGER.error("{} lists the breakable block {}, which nothing registers, so it is dropped", owner, name); }
        }
        return Collections.unmodifiableList(blocks);
    }

    private static List<String> bells(JsonObject json) {
        if (!json.has("bell")) { return Collections.emptyList(); }
        if (json.get("bell").isJsonArray()) { return Json.strings(json, "bell"); }
        return Collections.singletonList(Json.getString(json, "bell", "").trim());
    }

    public static RunSpec runs(JsonObject json, String member, ResourceLocation key) {
        return RunSpec.read(json, member, key.toString());
    }

    @Nullable public static TeamDef teamFile(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "team file");
        if (json == null) { return null; }
        String name = Json.getString(json, "name", key.getPath()).trim();
        if (name.isEmpty() || name.length() > 16) {
            ContentLog.LOGGER.error("Team file {} names the team '{}', and a team name is 1 to 16 characters, so the team is left out", key, name);
            return null;
        }
        Json.unknownKeys(json, "the top level", TEAM_KEYS);
        TextFormatting color = TextFormatting.getValueByName(Settings.lower(Json.getString(json, "color", "white")));
        if (color == null || !color.isColor()) {
            ContentLog.LOGGER.error("Team {} asks for the color '{}', which is not one of the sixteen text colors, so it is white", name, Json.getString(json, "color", ""));
            color = TextFormatting.WHITE;
        }
        return new TeamDef(name,
                Json.getString(json, "displayName", name),
                color,
                Json.getString(json, "prefix", ""),
                Json.getString(json, "suffix", ""),
                Json.getBoolean(json, "friendlyFire", false),
                Json.getBoolean(json, "mobFriendlyFire", Json.getBoolean(json, "friendlyFire", false)),
                Json.getBoolean(json, "seeFriendlyInvisibles", true),
                visible(json, "nameTags", key),
                visible(json, "deathMessages", key),
                collision(json, key),
                Json.names(json, "entities"),
                Json.names(json, "players"),
                box(json, key),
                Json.getBoolean(json, "joinable", true),
                leadWay(json, name),
                Json.getString(json, "leadOn", "").trim(),
                Json.getString(json, "leadIs", "").trim(),
                Json.getString(json, "leadSays", "You are the current round leader"),
                runs(json, "leadRuns", key),
                Json.getBoolean(json, "balance", false),
                Json.getBoolean(json, "scoreboard", true),
                Json.atLeast(json, "picks", 0, 0),
                Json.names(json, "picksFrom"),
                gives(key, json),
                standIn(json), standInAt(key, json), spawnAt(key, json), down(json), Json.getBoolean(json, "adoptsOutside", false));
    }

    @Nullable private static DownDef down(JsonObject json) {
        JsonObject asked = Json.objectOrNull(json, "down");
        if (asked == null) { return null; }
        Json.unknownKeys(asked, "down", DOWN_KEYS);
        int seconds = Json.atLeast(asked, "seconds", 0, 0);
        if (seconds == 0) { return null; }
        return new DownDef(seconds, Json.atLeast(asked, "reviveSeconds", 5, 1),
                Json.getString(asked, "says", "You are down and bleed out in {seconds} seconds unless a teammate revives you"),
                Json.getString(asked, "revivedSays", "You were revived"),
                DownDef.CAUSE.equals(Json.choice(asked, "bleedOutAs", DownDef.OUT_OF_WORLD, "down", Arrays.asList(DownDef.OUT_OF_WORLD, DownDef.CAUSE))));
    }

    @Nullable private static int[] lobbyAt(ResourceLocation key, JsonObject opens) {
        return dimensionPoint(key, Json.getString(opens, "lobby", ""),
                "Score file {} gives opens.lobby '{}', whose dimension is not a whole number, so the lobby has no area of its own",
                "Score file {} gives opens.lobby '{}', which is not three whole numbers x,y,z, so the lobby has no area of its own");
    }

    @Nullable private static int[] dimensionPoint(ResourceLocation key, String given, String badDimension, String refused) {
        String asked = given.trim();
        int colon = asked.indexOf(':');
        int dimension = 0;
        if (colon > 0) {
            try { dimension = Integer.parseInt(asked.substring(0, colon).trim()); }
            catch (NumberFormatException notADimension) {
                ContentLog.LOGGER.error(badDimension, key, asked);
                return null;
            }
            asked = asked.substring(colon + 1);
        }
        int[] at = point(key, asked, refused);
        return at == null ? null : new int[] { dimension, at[0], at[1], at[2] };
    }

    @Nullable private static int[] spawnAt(ResourceLocation key, JsonObject json) {
        return dimensionPoint(key, Json.getString(json, "spawn", ""),
                "Team file {} gives spawn '{}', whose dimension is not a whole number, so the side has no spawn of its own",
                "Team file {} gives spawn '{}', which is not dim:x,y,z or three whole numbers x,y,z, so the side has no spawn of its own");
    }

    @Nullable private static int[] point(ResourceLocation key, String asked, String refused) {
        String at = asked.trim();
        if (at.isEmpty()) { return null; }
        String[] parts = at.split(",");
        if (parts.length == 3) {
            try { return new int[] { Integer.parseInt(parts[0].trim()), Integer.parseInt(parts[1].trim()), Integer.parseInt(parts[2].trim()) }; }
            catch (NumberFormatException notNumbers) { ContentLog.LOGGER.debug("{} holds {}, which does not read as whole numbers", key, at); }
        }
        ContentLog.LOGGER.error(refused, key, at);
        return null;
    }

    private static String standIn(JsonObject json) {
        JsonObject held = Json.objectOrNull(json, "standIn");
        if (held == null) { return ""; }
        Json.unknownKeys(held, "standIn", STAND_IN_KEYS);
        return Json.getString(held, "entity", "").trim();
    }

    @Nullable private static int[] standInAt(ResourceLocation key, JsonObject json) {
        JsonObject held = Json.objectOrNull(json, "standIn");
        if (held == null) { return null; }
        String at = Json.getString(held, "at", "");
        int[] found = dimensionPoint(key, at, "Team file {} gives standIn an 'at' of '{}', whose dimension is not a whole number, so no stand-in is kept",
                "Team file {} gives standIn an 'at' of '{}', which is not dim:x,y,z or three whole numbers x,y,z, so no stand-in is kept");
        if (found == null && at.trim().isEmpty()) { ContentLog.LOGGER.error("Team file {} gives standIn no 'at', so no stand-in is kept", key); }
        return found;
    }

    private static List<ItemGiveDef> gives(ResourceLocation key, JsonObject json) {
        List<ItemGiveDef> values = new ArrayList<>();
        if (!json.has("gives")) { return values; }
        for (JsonElement held : Json.getJsonArray(json, "gives")) {
            if (held.isJsonPrimitive()) { values.add(new ItemGiveDef(held.getAsString().trim(), 1, false)); }
            else if (held.isJsonObject()) {
                Json.unknownKeys(held.getAsJsonObject(), "gives", GIVE_KEYS);
                values.add(new ItemGiveDef(Json.getString(held.getAsJsonObject(), "item", "").trim(), Json.atLeast(held.getAsJsonObject(), "count", 1, 1), Json.getBoolean(held.getAsJsonObject(), "unbreakable", false))); }
            else { ContentLog.LOGGER.error("Team file {} lists something under gives that is neither an item name nor an object, skipping it", key); }
        }
        return values;
    }

    private static String leadWay(JsonObject json, String team) { return Json.choice(json, "lead", TeamDef.LEAD_NONE, "Team " + team, LEADS); }

    private static Team.EnumVisible visible(JsonObject json, String field, ResourceLocation key) {
        String asked = Json.getString(json, field, "always").trim();
        for (Team.EnumVisible held : Team.EnumVisible.values()) {
            if (held.internalName.equalsIgnoreCase(asked)) { return held; }
        }
        ContentLog.LOGGER.error("Team file {} sets {} to '{}', which is not always, never, hideForOtherTeams or hideForOwnTeam, so it is always", key, field, asked);
        return Team.EnumVisible.ALWAYS;
    }

    private static Team.CollisionRule collision(JsonObject json, ResourceLocation key) {
        String asked = Json.getString(json, "collision", "always").trim();
        for (Team.CollisionRule held : Team.CollisionRule.values()) {
            if (held.name.equalsIgnoreCase(asked)) { return held; }
        }
        ContentLog.LOGGER.error("Team file {} sets collision to '{}', which is not always, never, pushOtherTeams or pushOwnTeam, so it is always", key, asked);
        return Team.CollisionRule.ALWAYS;
    }

    @Nullable private static int[] box(JsonObject json, ResourceLocation key) {
        if (!json.has("spawnBox")) { return null; }
        if (!json.get("spawnBox").isJsonArray() || json.getAsJsonArray("spawnBox").size() != 6) {
            ContentLog.LOGGER.error("Team file {} has a spawnBox that is not six whole numbers, x y z to x y z, so nothing joins by where it spawns", key);
            return null;
        }
        int[] box = new int[6];
        int at = 0;
        for (JsonElement entry : json.getAsJsonArray("spawnBox")) { box[at++] = Json.asInt(entry, "spawnBox", 0); }
        for (int side = 0; side < 3; side++) {
            if (box[side] > box[side + 3]) {
                int swap = box[side];
                box[side] = box[side + 3];
                box[side + 3] = swap;
            }
        }
        return box;
    }

    @Nullable public static DiceDef diceFile(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "dice file");
        if (json == null) { return null; }
        Json.unknownKeys(json, "the top level", DICE_KEYS);
        if (!ContentRegistry.available(json, key)) { return null; }
        Map<String, String> says = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : Json.getJsonObject(json, "says", new JsonObject()).entrySet()) {
            if (entry.getValue().isJsonPrimitive()) { says.put(entry.getKey().trim(), entry.getValue().getAsString()); }
            else { ContentLog.LOGGER.error("Dice file {} gives the wording '{}' something that is not text, so it is left out", key, entry.getKey()); }
        }
        Map<String, Map<String, Integer>> dice = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> die : Json.getJsonObject(json, "dice", new JsonObject()).entrySet()) {
            if (!die.getValue().isJsonObject()) {
                ContentLog.LOGGER.error("Dice file {} gives the die '{}' something that is not a set of faces and weights, so it is left out", key, die.getKey());
                continue;
            }
            Map<String, Integer> faces = new LinkedHashMap<>();
            for (Map.Entry<String, JsonElement> face : die.getValue().getAsJsonObject().entrySet()) {
                int weight = face.getValue().isJsonPrimitive() && face.getValue().getAsJsonPrimitive().isNumber() ? face.getValue().getAsInt() : 0;
                if (weight < 1) { ContentLog.LOGGER.error("Dice file {} weighs the face '{}' of '{}' at something that is not a whole number of 1 or more, so the face is left out", key, face.getKey(), die.getKey()); }
                else { faces.put(face.getKey(), weight); }
            }
            if (faces.isEmpty()) { ContentLog.LOGGER.error("Dice file {} gives the die '{}' no faces, so it is left out", key, die.getKey()); }
            else { dice.put(die.getKey().trim(), faces); }
        }
        Map<String, List<String>> decks = new LinkedHashMap<>();
        JsonObject held = Json.getJsonObject(json, "decks", new JsonObject());
        Set<String> fixed = new HashSet<>();
        Map<String, Map<String, RunSpec>> cardRuns = new LinkedHashMap<>();
        Map<String, Map<String, String>> cardLoot = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> deck : held.entrySet()) {
            boolean object = deck.getValue().isJsonObject();
            if (object) { Json.unknownKeys(deck.getValue().getAsJsonObject(), "decks." + deck.getKey(), DECK_KEYS); }
            List<String> cards = object ? Json.names(deck.getValue().getAsJsonObject(), "cards") : Json.names(held, deck.getKey());
            if (cards.isEmpty()) { ContentLog.LOGGER.error("Dice file {} gives the deck '{}' no cards, so it is left out", key, deck.getKey()); }
            else {
                decks.put(deck.getKey().trim(), cards);
                if (object && !Json.getBoolean(deck.getValue().getAsJsonObject(), "reshuffle", true)) { fixed.add(deck.getKey().trim()); }
                if (object) {
                    cardRuns.put(deck.getKey().trim(), perRuns(key, deck.getKey(), cards, deck.getValue().getAsJsonObject()));
                    cardLoot.put(deck.getKey().trim(), perLoot(key, deck.getKey(), cards, deck.getValue().getAsJsonObject()));
                }
            }
        }
        return new DiceDef(Json.getString(json, "audience", "").trim(), says, dice, decks, fixed, cardRuns, cardLoot);
    }

    private static Map<String, RunSpec> perRuns(ResourceLocation key, String deck, List<String> cards, JsonObject object) {
        Map<String, RunSpec> given = new LinkedHashMap<>();
        JsonObject held = Json.getJsonObject(object, "runs", new JsonObject());
        for (Map.Entry<String, JsonElement> entry : held.entrySet()) {
            String card = entry.getKey();
            if (cards.contains(card)) { given.put(card, runs(held, card, key)); }
            else { ContentLog.LOGGER.error("Dice file {} gives the deck '{}' runs for the card '{}', which is not one of its cards, so it is left out", key, deck, card); }
        }
        return given;
    }

    private static Map<String, String> perLoot(ResourceLocation key, String deck, List<String> cards, JsonObject object) {
        Map<String, String> given = new LinkedHashMap<>();
        for (Map.Entry<String, String> entry : Json.map(object, "loot").entrySet()) {
            if (cards.contains(entry.getKey())) { given.put(entry.getKey(), entry.getValue().trim()); }
            else { ContentLog.LOGGER.error("Dice file {} gives the deck '{}' loot for the card '{}', which is not one of its cards, so it is left out", key, deck, entry.getKey()); }
        }
        return given;
    }
}
