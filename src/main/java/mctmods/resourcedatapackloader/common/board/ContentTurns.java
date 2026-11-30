package mctmods.resourcedatapackloader.common.board;

import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.pack.definitions.games.ScoreDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.TurnsDef;
import mctmods.resourcedatapackloader.common.scoring.ContentScoring;
import mctmods.resourcedatapackloader.common.scoring.ContentScoringTie;
import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.scoring.ScoringState;
import mctmods.resourcedatapackloader.common.util.TellThrottle;
import mctmods.resourcedatapackloader.common.util.entity.Scores;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.math.TurnClock;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Util;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.GameType;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;

public final class ContentTurns {
    private static final long NOTE_TICKS = 60L;
    private static final List<String> SEEN = new ArrayList<>();
    private static final List<String> ORDER = new ArrayList<>();
    private static final Set<UUID> HELD = new HashSet<>();
    private static final Map<String, GameType> ASIDE = new LinkedHashMap<>();
    private static final TellThrottle TOLD = new TellThrottle(NOTE_TICKS);
    private static final TurnClock CLOCK = new TurnClock();
    @Nullable private static ScoreDef playing;
    @Nullable private static String current;
    @Nullable private static String lastWinner;
    private static boolean ended;
    private static int at;
    private static int cycle;
    private static int gap;
    private static final String KEY_CURRENT = "current";
    private static final String KEY_AT = "at";
    private static final String KEY_CYCLE = "cycle";
    private static final String KEY_ORDER = "order";
    private static final String KEY_SEEN = "seen";
    private static final String KEY_WINNER = "lastWinner";
    private static final String KEY_ENDED = "ended";
    private static final String KEY_ASIDE = "aside";
    private static final String KEY_LEFT = "left";

    private ContentTurns() {}

    @Nullable private static ScoreDef turnsDef() {
        for (ScoreDef def : ContentScoring.all().values()) {
            if (def.turns() != null) { return def; }
        }
        return null;
    }

    public static boolean free(Entity who) { return !HELD.contains(who.getUUID()); }

    public static boolean holdsNobody() { return HELD.isEmpty(); }

    public static void second(MinecraftServer server, boolean open) {
        ScoreDef def = turnsDef();
        if (def == null) { return; }
        TurnsDef turns = def.turns();
        if (ended || !open || turns == null) {
            stop(server);
            return;
        }
        playing = def;
        Map<String, List<Entity>> groups = groups(server, turns);
        if (reached(server, def, turns)) {
            ContentLog.LOGGER.info("A side reached {} in {}, so the turns are over", turns.endsAtScore(), def.name());
            ContentScoring.finish(server, def, "turns", null);
            return;
        }
        if (gap > 0) {
            if (--gap == 0) { advance(server, def, turns, groups); }
            else { bar(server, "turngap", "seconds", gap); }
        }
        else if (current != null && !groups.containsKey(current)) {
            ContentLog.LOGGER.info("{} has nobody left in play, so its turn ends", current);
            endTurn(server, def, turns, groups);
        }
        else if (current == null) { advance(server, def, turns, groups); }
        else if (CLOCK.runsOut()) {
            tellAll(server, "turnout", "group", shown(current));
            ContentLog.LOGGER.info("{} ran out of time", current);
            endTurn(server, def, turns, groups);
        }
        else {
            if (CLOCK.warns()) { warn(def, groups.get(current)); }
            bar(server, "turnclock", "group", shown(current), "seconds", CLOCK.left());
        }
        if (!ended) { hold(server, turns, groups); }
    }

    private static void advance(MinecraftServer server, ScoreDef def, TurnsDef turns, Map<String, List<Entity>> groups) {
        if (groups.isEmpty()) { return; }
        while (true) {
            if (at >= ORDER.size()) {
                if (!ORDER.isEmpty()) { cycle++; }
                if (turns.cycles() > 0 && cycle >= turns.cycles()) {
                    ContentLog.LOGGER.info("All {} cycle(s) of turns are played, so the turns are over", cycle);
                    ContentScoring.finish(server, def, "turns", null);
                    return;
                }
                order(server, def, turns, groups);
                at = 0;
            }
            String next = ORDER.get(at++);
            if (groups.containsKey(next)) {
                begin(server, turns, next, groups.get(next));
                return;
            }
            ContentLog.LOGGER.info("{} has nobody left in play, so its turn is skipped", next);
        }
    }

    private static void order(MinecraftServer server, ScoreDef def, TurnsDef turns, Map<String, List<Entity>> groups) {
        ORDER.clear();
        for (String group : SEEN) {
            if (groups.containsKey(group)) { ORDER.add(group); }
        }
        if (TurnsDef.RANDOM.equals(turns.order())) { Util.shuffle(ORDER, ContentDice.random(server)); }
        else if (TurnsDef.LOWEST_FIRST.equals(turns.order())) { ORDER.sort(Comparator.comparingInt(group -> score(server, def, group))); }
        else if (TurnsDef.LAST_WINNER.equals(turns.order()) && lastWinner != null && ORDER.remove(lastWinner)) { ORDER.addFirst(lastWinner); }
        ContentLog.LOGGER.info("Cycle {} of turns in {} goes {}", cycle + 1, def.name(), ORDER);
    }

    private static void begin(MinecraftServer server, TurnsDef turns, String group, List<Entity> members) {
        current = group;
        CardEvents.turned(CardRule.TURN_START, group, turns.starts(), members);
        CLOCK.start(turns.seconds());
        ContentLog.LOGGER.info("{} takes its turn for {} second(s)", group, turns.seconds());
        tellAll(server, "turn", "group", shown(group), "seconds", turns.seconds());
    }

    private static void endTurn(MinecraftServer server, ScoreDef def, TurnsDef turns, Map<String, List<Entity>> groups) {
        String over = current;
        if (over != null) { CardEvents.turned(CardRule.TURN_END, over, turns.ends(), groups.getOrDefault(over, List.of())); }
        current = null;
        CLOCK.stop();
        gap = turns.gapSeconds();
        if (gap == 0) { advance(server, def, turns, groups); }
    }

    private static void warn(ScoreDef def, List<Entity> members) {
        boolean last = CLOCK.lastWarning();
        for (Entity one : members) {
            if (!(one instanceof ServerPlayer player)) { continue; }
            Says.line(player, last ? ChatFormatting.RED : ChatFormatting.YELLOW, ContentDice.words(player, "turnwarn", "group", shown(current), "seconds", CLOCK.left()));
            TurnClock.ping(player, last);
        }
        ContentLog.LOGGER.info("{} has {} second(s) left of its turn in {}", current, CLOCK.left(), def.name());
    }

    private static void hold(MinecraftServer server, TurnsDef turns, Map<String, List<Entity>> groups) {
        HELD.clear();
        GameType mode = GameType.byName(turns.held());
        for (Map.Entry<String, List<Entity>> group : groups.entrySet()) {
            boolean waits = !group.getKey().equals(current);
            for (Entity one : group.getValue()) {
                if (!(one instanceof ServerPlayer player)) {
                    if (waits) { HELD.add(one.getUUID()); }
                    continue;
                }
                String name = player.getGameProfile().name();
                if (!waits) { back(player); }
                else if (TurnsDef.FROZEN.equals(turns.held())) { HELD.add(player.getUUID()); }
                else if (!ASIDE.containsKey(name)) {
                    ASIDE.put(name, player.gameMode.getGameModeForPlayer());
                    player.setGameMode(mode);
                }
            }
        }
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (ASIDE.containsKey(player.getGameProfile().name()) && groupOf(turns, player.level(), player) == null) { back(player); }
        }
    }

    private static void back(ServerPlayer player) {
        GameType was = ASIDE.remove(player.getGameProfile().name());
        if (was != null) { player.setGameMode(was); }
    }

    private static void stop(MinecraftServer server) {
        current = null;
        CLOCK.stop();
        HELD.clear();
        playing = null;
        if (ASIDE.isEmpty()) { return; }
        for (ServerPlayer player : server.getPlayerList().getPlayers()) { back(player); }
    }

    public static void over(MinecraftServer server, ScoreDef def, @Nullable String winner) {
        if (def.turns() == null) { return; }
        ended = true;
        lastWinner = winner == null ? leader(server, def) : winner;
        stop(server);
    }

    public static void reset(MinecraftServer server) {
        ended = false;
        ORDER.clear();
        at = 0;
        cycle = 0;
        gap = 0;
        stop(server);
    }

    public static CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        if (current != null) { tag.putString(KEY_CURRENT, current); }
        if (lastWinner != null) { tag.putString(KEY_WINNER, lastWinner); }
        tag.putInt(KEY_AT, at);
        tag.putInt(KEY_CYCLE, cycle);
        tag.putBoolean(KEY_ENDED, ended);
        tag.putInt(KEY_LEFT, CLOCK.left());
        tag.put(KEY_ORDER, ScoringState.strings(ORDER));
        tag.put(KEY_SEEN, ScoringState.strings(SEEN));
        tag.put(KEY_ASIDE, ScoringState.modes(ASIDE));
        return tag;
    }

    public static void load(CompoundTag tag) {
        ORDER.clear();
        SEEN.clear();
        ASIDE.clear();
        HELD.clear();
        ScoringState.readStrings(tag, KEY_ORDER, ORDER);
        ScoringState.readStrings(tag, KEY_SEEN, SEEN);
        ScoringState.readModes(tag.getCompoundOrEmpty(KEY_ASIDE), ASIDE);
        at = tag.getIntOr(KEY_AT, 0);
        cycle = tag.getIntOr(KEY_CYCLE, 0);
        ended = tag.getBooleanOr(KEY_ENDED, false);
        lastWinner = tag.getString(KEY_WINNER).orElse(null);
        current = tag.getString(KEY_CURRENT).orElse(null);
        gap = 0;
        playing = null;
        ScoreDef def = turnsDef();
        if (current != null && def != null && def.turns() != null) { CLOCK.start(tag.getIntOr(KEY_LEFT, 0) > 0 ? tag.getIntOr(KEY_LEFT, 0) : def.turns().seconds()); }
        else {
            current = null;
            CLOCK.stop();
        }
    }

    public static void rehold(ServerPlayer player) {
        if (!ASIDE.containsKey(player.getGameProfile().name())) { return; }
        ScoreDef def = turnsDef();
        if (def == null || def.turns() == null || ended) { back(player); }
        else { player.setGameMode(GameType.byName(def.turns().held(), GameType.ADVENTURE)); }
    }

    @Nullable public static String pass(MinecraftServer server, @Nullable ServerPlayer player) {
        ScoreDef def = playing;
        TurnsDef turns = def == null ? null : def.turns();
        if (def == null || turns == null || current == null) { return "noturns"; }
        if (player != null && !current.equals(groupOf(turns, player.level(), player))) { return "notturn"; }
        tellAll(server, "turnpass", "group", shown(current));
        ContentLog.LOGGER.info("{} passed the turn of {}", player == null ? "The server" : player.getGameProfile().name(), current);
        Map<String, List<Entity>> groups = groups(server, turns);
        endTurn(server, def, turns, groups);
        if (!ended) { hold(server, turns, groups); }
        return null;
    }

    public static void byItem(ServerPlayer player) {
        String refusal = pass(player.level().getServer(), player);
        if (refusal != null) { Says.line(player, ChatFormatting.RED, ContentDice.words(player, refusal)); }
    }

    public static boolean refused(ServerPlayer player) {
        if (free(player)) { return false; }
        long now = player.level().getGameTime();
        if (TOLD.ready(player.getGameProfile().name(), now)) {
            TOLD.mark(player.getGameProfile().name(), now);
            Says.line(player, ChatFormatting.GRAY, ContentDice.words(player, "notturn"));
        }
        return true;
    }

    private static Map<String, List<Entity>> groups(MinecraftServer server, TurnsDef turns) {
        Map<String, List<Entity>> groups = new LinkedHashMap<>();
        ServerLevel overworld = server.overworld();
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            String name = player.getGameProfile().name();
            if (ContentScoring.OUT.containsKey(name) || player.isSpectator() && !ASIDE.containsKey(name)) { continue; }
            if (turns.skipDead() && !player.isAlive()) { continue; }
            String group = groupOf(turns, overworld, player);
            if (group != null) { groups.computeIfAbsent(group, _ -> new ArrayList<>()).add(player); }
        }
        ContentTeams.eachAlive(server, Mob.class, (level, mob) -> {
            String group = groupOf(turns, level, mob);
            if (group != null) { groups.computeIfAbsent(group, _ -> new ArrayList<>()).add(mob); }
        });
        for (String group : groups.keySet()) {
            if (!SEEN.contains(group)) { SEEN.add(group); }
        }
        return groups;
    }

    @Nullable private static String groupOf(TurnsDef turns, ServerLevel level, Entity who) {
        String side = ContentScoring.sideOf(level, who);
        if (who instanceof ServerPlayer player) { return side == null ? player.getGameProfile().name() : side; }
        if (side != null) { return side; }
        for (String tag : turns.mobTags()) {
            if (who.entityTags().contains(tag)) { return tag; }
        }
        String id = EntityType.getKey(who.getType()).toString();
        return turns.mobTypes().contains(id) ? id : null;
    }

    private static boolean reached(MinecraftServer server, ScoreDef def, TurnsDef turns) {
        if (turns.endsAtScore() <= 0) { return false; }
        for (String group : SEEN) {
            if (score(server, def, group) >= turns.endsAtScore()) { return true; }
        }
        return false;
    }

    private static int score(MinecraftServer server, ScoreDef def, String group) {
        Scoreboard board = Scores.board(server);
        Objective objective = Scores.objective(board, def.name());
        return objective == null || Scores.lacks(board, group, objective) ? 0 : Scores.score(board, group, objective);
    }

    @Nullable public static String leader(MinecraftServer server, ScoreDef def) {
        Scoreboard board = Scores.board(server);
        Objective objective = Scores.objective(board, def.name());
        if (objective == null) { return null; }
        List<Scores.Row> top = ContentScoringTie.top(Scores.rows(board, objective));
        return top.size() == 1 ? top.getFirst().owner() : null;
    }

    public static String shown(String group) {
        TeamDef side = ContentTeams.named(group);
        return side == null ? group : side.displayName();
    }

    private static void tellAll(MinecraftServer server, String key, Object... pairs) { for (ServerPlayer player : server.getPlayerList().getPlayers()) { Says.line(player, ChatFormatting.GOLD, ContentDice.words(player, key, pairs)); } }

    private static void bar(MinecraftServer server, String key, Object... pairs) { for (ServerPlayer player : server.getPlayerList().getPlayers()) { player.sendOverlayMessage(Says.marked(ContentDice.words(player, key, pairs), ChatFormatting.YELLOW)); } }
}
