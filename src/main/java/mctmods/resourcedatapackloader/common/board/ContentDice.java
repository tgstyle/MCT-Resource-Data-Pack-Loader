package mctmods.resourcedatapackloader.common.board;

import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.command.CommandShared;
import mctmods.resourcedatapackloader.common.pack.definitions.games.DiceDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.ScoreDef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserGames;
import mctmods.resourcedatapackloader.common.scoring.ContentScoring;
import mctmods.resourcedatapackloader.common.scoring.ContentScoringTie;
import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.loot.Rewards;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.common.util.worldgen.WeightedPicks;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.text.Lang;
import mctmods.resourcedatapackloader.core.util.text.Placeholders;

import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;

public final class ContentDice {
    public static final String COIN = "coin";
    private static final String BAD_ROLL = "badroll";
    private static final String NO_DECK = "nodeck";
    private static final String NO_OBJECTIVE = "noobjective";
    public static final String SILENT = "silent";
    public static final String SELF = "self";
    public static final String TEAM = "team";
    public static final String ALL = "all";
    public static final String RADIUS = "radius";
    public static final List<String> AUDIENCES = Arrays.asList(SELF, TEAM, ALL, RADIUS, SILENT);
    private static final int KEPT = 50;
    private static final int MOST_DICE = 100;
    private static final int MOST_SIDES = 1000;
    private static final Pattern ROLL = Pattern.compile("(\\d*)d(\\d+)([+-]\\d+)?");
    private static final List<Integer> SIDE_WORDS = Arrays.asList(2, 4, 6, 8, 10, 12, 20, 100);
    private static final Map<String, Map<String, Integer>> DICE = new LinkedHashMap<>();
    private static final Map<String, List<String>> DECKS = new LinkedHashMap<>();
    private static final Set<String> FIXED = new HashSet<>();
    private static final Map<String, Map<String, RunSpec>> CARD_RUNS = new HashMap<>();
    private static final Map<String, Map<String, String>> CARD_LOOT = new HashMap<>();
    private static final Map<String, String> SAYS = new LinkedHashMap<>();
    private static final Map<String, ResourceLocation> OWNERS = new HashMap<>();
    private static final Deque<String> RECENT = new ArrayDeque<>();
    private static Audience heard = new Audience(ALL, 0);
    @Nullable private static ResourceLocation heardFrom;

    private ContentDice() {}

    public static void load() {
        DICE.clear();
        DECKS.clear();
        FIXED.clear();
        CARD_RUNS.clear();
        CARD_LOOT.clear();
        SAYS.clear();
        OWNERS.clear();
        heard = new Audience(ALL, 0);
        heardFrom = null;
        Json.eachFile(PackManager.DICE, "dice file", (key, contents) -> {
            DiceDef def = ContentParserGames.diceFile(key, contents);
            if (def == null) { return; }
            take(key, def);
        });
        if (!DICE.isEmpty() || !DECKS.isEmpty()) { Summary.info("dice", "Rolling " + DICE.size() + " pack die(s) " + DICE.keySet() + " and " + DECKS.size() + " deck(s) " + DECKS.keySet()); }
    }

    private static void take(ResourceLocation key, DiceDef def) {
        if (!def.audience.isEmpty()) {
            Audience asked = Audience.parse(def.audience);
            if (asked == null) { ContentLog.LOGGER.error("Dice file {} sets audience to '{}', which is not self, team, all, radius <blocks> or silent, so it is left as it was", key, def.audience); }
            else if (heardFrom == null) {
                heard = asked;
                heardFrom = key;
            }
            else { ContentLog.LOGGER.error("Dice file {} sets audience too, and {} already set it, so the first one is kept", key, heardFrom); }
        }
        for (Map.Entry<String, Map<String, Integer>> die : def.dice.entrySet()) {
            if (DECKS.containsKey(die.getKey()) || COIN.equals(die.getKey())) { ContentLog.LOGGER.error("Dice file {} names the die '{}', which another pack already named, so it is left out", key, die.getKey()); }
            else {
                LastWins.claim(OWNERS, "Die", die.getKey(), key);
                DICE.put(die.getKey(), die.getValue());
            }
        }
        for (Map.Entry<String, List<String>> deck : def.decks.entrySet()) {
            if (DICE.containsKey(deck.getKey()) || COIN.equals(deck.getKey())) { ContentLog.LOGGER.error("Dice file {} names the deck '{}', which another pack already named, so it is left out", key, deck.getKey()); }
            else {
                LastWins.claim(OWNERS, "Deck", deck.getKey(), key);
                DECKS.put(deck.getKey(), deck.getValue());
                if (def.fixed.contains(deck.getKey())) { FIXED.add(deck.getKey()); }
                else { FIXED.remove(deck.getKey()); }
                CARD_RUNS.put(deck.getKey(), def.cardRuns.getOrDefault(deck.getKey(), Collections.emptyMap()));
                CARD_LOOT.put(deck.getKey(), def.cardLoot.getOrDefault(deck.getKey(), Collections.emptyMap()));
            }
        }
        for (Map.Entry<String, String> said : def.says.entrySet()) {
            LastWins.claim(OWNERS, "Say", said.getKey(), key);
            SAYS.put(said.getKey(), said.getValue());
        }
    }

    public static List<String> dieNames() { return new ArrayList<>(DICE.keySet()); }

    public static List<String> deckNames() { return new ArrayList<>(DECKS.keySet()); }

    public static Audience fallback() { return heard; }

    public static List<String> recent(int count) { return new ArrayList<>(RECENT).subList(0, Math.min(count, RECENT.size())); }

    public static Random random(MinecraftServer server) { return server.getWorld(0).rand; }

    public static Result coin(Random random) {
        boolean heads = random.nextBoolean();
        return new Result(heads ? 1 : 0).as(COIN).say("coin", "result", new Term(heads ? "heads" : "tails"));
    }

    public static Result die(Random random, int sides) {
        if (sides < 2 || sides > MOST_SIDES) { return Result.refused("badsides", "sides", sides); }
        int rolled = 1 + random.nextInt(sides);
        return new Result(rolled).as(notation(new int[] {1, sides, 0})).say("die", "dice", new Spell(1, sides, 0), "sides", sides, "result", rolled);
    }

    public static Result packDie(Random random, String name) {
        Map<String, Integer> faces = DICE.get(name);
        if (faces == null) { return Result.refused("nodie", "name", name); }
        Map.Entry<String, Integer> face = WeightedPicks.pick(faces.entrySet(), Map.Entry::getValue, random);
        if (face == null) { return Result.refused("nodie", "name", name); }
        return new Result(new ArrayList<>(faces.keySet()).indexOf(face.getKey()) + 1).as(name).say("packdie", "die", name, "result", face.getKey());
    }

    @Nullable private static int[] parse(String roll) {
        Matcher matched = ROLL.matcher(roll);
        if (!matched.matches()) { return null; }
        try {
            int count = matched.group(1).isEmpty() ? 1 : Integer.parseInt(matched.group(1));
            int sides = Integer.parseInt(matched.group(2));
            int shift = matched.group(3) == null ? 0 : Integer.parseInt(matched.group(3));
            if (count < 1 || count > MOST_DICE || sides < 2 || sides > MOST_SIDES) { return null; }
            return new int[] {count, sides, shift};
        }
        catch (NumberFormatException tooLong) { return null; }
    }

    public static String notation(String roll) {
        int[] spec = parse(roll);
        return spec == null ? roll : notation(spec);
    }

    private static String notation(int[] spec) { return spec[0] + "d" + spec[1] + (spec[2] == 0 ? "" : spec[2] > 0 ? "+" + spec[2] : String.valueOf(spec[2])); }

    private static List<Integer> throwOf(Random random, int[] spec) {
        List<Integer> rolls = new ArrayList<>();
        for (int one = 0; one < spec[0]; one++) { rolls.add(1 + random.nextInt(spec[1])); }
        return rolls;
    }

    private static int sum(List<Integer> rolls, int[] spec) {
        int total = spec[2];
        for (int rolled : rolls) { total += rolled; }
        return total;
    }

    public static Result dice(Random random, String roll) {
        int[] spec = parse(roll);
        if (spec == null) { return Result.refused(BAD_ROLL, "roll", roll); }
        List<Integer> rolls = throwOf(random, spec);
        int total = sum(rolls, spec);
        Spell spelled = new Spell(spec[0], spec[1], spec[2]);
        if (spec[0] == 1) { return new Result(total).as(notation(spec)).say("die", "dice", spelled, "sides", spec[1], "result", total); }
        return new Result(total).as(notation(spec)).say("dice", "dice", spelled, "rolls", rolls, "result", total);
    }

    public static Result edge(Random random, String roll, boolean higher) {
        int[] spec = parse(roll);
        if (spec == null) { return Result.refused(BAD_ROLL, "roll", roll); }
        int first = sum(throwOf(random, spec), spec);
        int second = sum(throwOf(random, spec), spec);
        int kept = higher ? Math.max(first, second) : Math.min(first, second);
        return new Result(kept).as(notation(spec)).say(higher ? "advantage" : "disadvantage", "dice", new Spell(spec[0], spec[1], spec[2]), "first", first, "second", second, "result", kept);
    }

    public static Result named(MinecraftServer server, String rolls) {
        World world = server.getWorld(0);
        if (COIN.equals(rolls)) { return coin(world.rand); }
        if (DICE.containsKey(rolls)) { return packDie(world.rand, rolls); }
        if (DECKS.containsKey(rolls)) { return draw(world, rolls); }
        return dice(world.rand, rolls);
    }

    public static Result draw(World world, String deck) {
        List<String> cards = DECKS.get(deck);
        if (cards == null) { return Result.refused(NO_DECK, "deck", deck); }
        int card = ContentDicePile.draw(world, deck, cards.size(), world.rand);
        boolean again = card < 0 && !FIXED.contains(deck);
        if (again) {
            ContentDicePile.shuffle(world, deck);
            card = ContentDicePile.draw(world, deck, cards.size(), world.rand);
        }
        if (card < 0) { return Result.refused("empty", "deck", deck); }
        return new Result(card + 1).as(deck).drew(cards.get(card)).say(again ? "reshuffled" : "draw", "deck", deck, "result", cards.get(card), "left", ContentDicePile.left(world, deck, cards.size()));
    }

    public static Result shuffle(World world, String deck) {
        List<String> cards = DECKS.get(deck);
        if (cards == null) { return Result.refused(NO_DECK, "deck", deck); }
        ContentDicePile.shuffle(world, deck);
        return new Result(cards.size()).say("shuffle", "deck", deck, "left", cards.size());
    }

    public static Result left(World world, String deck) {
        List<String> cards = DECKS.get(deck);
        if (cards == null) { return Result.refused(NO_DECK, "deck", deck); }
        int left = ContentDicePile.left(world, deck, cards.size());
        return new Result(left).say("left", "deck", deck, "left", left);
    }

    public static Result pickPlayer(MinecraftServer server) {
        List<EntityPlayerMP> players = server.getPlayerList().getPlayers();
        if (players.isEmpty()) { return Result.refused("nobody"); }
        int at = random(server).nextInt(players.size());
        return new Result(at + 1).say("pickplayer", "result", players.get(at).getName());
    }

    public static Result pickTeam(MinecraftServer server, @Nullable String team) {
        Scoreboard board = ContentTeams.board(server);
        List<String> names = new ArrayList<>();
        if (team == null) { names.addAll(board.getTeamNames()); }
        else if (!board.getTeamNames().contains(team)) { return Result.refused("noteam", "team", team); }
        else {
            for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
                if (team.equals(ContentTeams.standingOf(player))) { names.add(player.getName()); }
            }
        }
        if (names.isEmpty()) { return Result.refused("nobody"); }
        int at = random(server).nextInt(names.size());
        return new Result(at + 1).say(team == null ? "pickteam" : "pickmember", "team", team, "result", names.get(at));
    }

    public static Result teamroll(MinecraftServer server, ICommandSender sender, String roll) {
        int[] spec = parse(roll);
        if (spec == null) { return Result.refused(BAD_ROLL, "roll", roll); }
        List<String> members = new ArrayList<>();
        for (EntityPlayerMP mate : teammates(server, sender)) { members.add(mate.getName()); }
        if (members.isEmpty()) { members.add(sender.getName()); }
        Random random = random(server);
        Result result = new Result(Integer.MIN_VALUE);
        List<String> leading = new ArrayList<>();
        for (String member : members) {
            int rolled = sum(throwOf(random, spec), spec);
            result.say("teamroll", "member", member, "dice", new Spell(spec[0], spec[1], spec[2]), "result", rolled);
            if (rolled > result.value) {
                result.value = rolled;
                leading.clear();
            }
            if (rolled == result.value) { leading.add(member); }
        }
        return result.say("teamrollwin", "result", leading.get(random.nextInt(leading.size())), "score", result.value);
    }

    public static Result tiebreak(MinecraftServer server, @Nullable String objective) {
        Scoreboard board = ContentTeams.board(server);
        String name = objective == null ? tieObjective() : objective;
        ScoreObjective held = name == null ? null : board.getObjective(name);
        if (held == null) { return Result.refused(NO_OBJECTIVE, "objective", Placeholders.orDash(name)); }
        List<Score> top = ContentScoringTie.top(board.getSortedScores(held));
        if (top.size() < 2) { return Result.refused("notie", "objective", name); }
        Score drawn = top.get(random(server).nextInt(top.size()));
        return new Result(drawn.getScorePoints()).say("tiebreak", "objective", name, "sides", String.join(", ", ContentScoringTie.names(top)), "result", drawn.getPlayerName());
    }

    @Nullable private static String tieObjective() {
        for (ScoreDef def : ContentScoring.all().values()) {
            if (def.tiebreak) { return def.name; }
        }
        return ContentScoring.any() ? ContentScoring.all().keySet().iterator().next() : null;
    }

    private static List<EntityPlayerMP> teammates(MinecraftServer server, ICommandSender sender) {
        List<EntityPlayerMP> mates = new ArrayList<>();
        String side = sender instanceof EntityPlayer ? ContentTeams.standingOf((EntityPlayer) sender) : null;
        if (side == null) { return mates; }
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            if (side.equals(ContentTeams.standingOf(player))) { mates.add(player); }
        }
        return mates;
    }

    public static boolean lacks(MinecraftServer server, String objective) { return ContentTeams.board(server).getObjective(objective) == null; }

    public static void announce(MinecraftServer server, ICommandSender sender, String command, Result result, Audience audience, @Nullable String store) {
        String who = sender.getName();
        String english = text(null, result, who);
        ContentLog.LOGGER.info("{} ran /{} game {} and got {}", who, CommandShared.NAME, command, english);
        RECENT.addFirst(new SimpleDateFormat("HH:mm:ss").format(new Date()) + " " + english);
        while (RECENT.size() > KEPT) { RECENT.removeLast(); }
        if (store != null) {
            Scoreboard board = ContentTeams.board(server);
            ScoreObjective objective = board.getObjective(store);
            if (objective != null) { board.getOrCreateScore(who, objective).setScorePoints(result.value); }
        }
        if (sender instanceof EntityPlayerMP) { CardEvents.rolled((EntityPlayerMP) sender, result.what, result.value, result.drew); }
        dealt(server, sender, result);
        ScriptEventHandlers.diceRoll(sender.getEntityWorld(), sender instanceof EntityPlayerMP ? (EntityPlayerMP) sender : null, sender.getPosition(), result.what, result.value);
        if (SILENT.equals(audience.mode)) { return; }
        for (EntityPlayerMP hearer : hearers(server, sender, audience)) {
            for (Line line : result.lines) { Says.chat(hearer, TextFormatting.YELLOW, said(hearer, line, who)); }
        }
        if (sender instanceof EntityPlayerMP) { return; }
        for (Line line : result.lines) { Says.line(sender, TextFormatting.YELLOW, said(null, line, who)); }
    }

    private static void dealt(MinecraftServer server, ICommandSender sender, Result result) {
        if (result.drew.isEmpty()) { return; }
        RunSpec function = CARD_RUNS.getOrDefault(result.what, Collections.emptyMap()).get(result.drew);
        String table = CARD_LOOT.getOrDefault(result.what, Collections.emptyMap()).get(result.drew);
        if (table != null && sender instanceof EntityPlayerMP) {
            EntityPlayerMP player = (EntityPlayerMP) sender;
            Rewards.loot(player.getServerWorld(), player, table);
        }
        if (function == null) { return; }
        String asking = "Deck " + result.what + " card " + result.drew;
        Map<String, Object> bindings = new HashMap<>();
        bindings.put("deck", result.what);
        bindings.put("card", result.drew);
        if (sender instanceof EntityPlayerMP) {
            bindings.put("player", sender);
            function.runAs((EntityPlayerMP) sender, asking, bindings);
        }
        else { function.run(server, asking, bindings); }
    }

    public static void byItem(EntityPlayerMP player, String rolls, String store) {
        MinecraftServer server = player.getServer();
        if (server == null) { return; }
        if (!store.isEmpty() && lacks(server, store)) {
            Says.chat(player, TextFormatting.RED, words(player, NO_OBJECTIVE, "objective", store));
            return;
        }
        Result result = named(server, rolls);
        if (result.refused) { Says.chat(player, TextFormatting.RED, text(player, result, player.getName())); }
        else { announce(server, player, "item " + rolls, result, heard, store.isEmpty() ? null : store); }
    }

    private static List<EntityPlayerMP> hearers(MinecraftServer server, ICommandSender sender, Audience audience) {
        List<EntityPlayerMP> hearers = new ArrayList<>();
        if (ALL.equals(audience.mode)) { return new ArrayList<>(server.getPlayerList().getPlayers()); }
        if (TEAM.equals(audience.mode)) { hearers.addAll(teammates(server, sender)); }
        if (RADIUS.equals(audience.mode)) {
            Vec3d at = sender.getPositionVector();
            for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
                if (player.world == sender.getEntityWorld() && player.getDistanceSq(at.x, at.y, at.z) <= (double) audience.radius * audience.radius) { hearers.add(player); }
            }
        }
        if (hearers.isEmpty() && sender instanceof EntityPlayerMP) { hearers.add((EntityPlayerMP) sender); }
        return hearers;
    }

    public static String text(@Nullable EntityPlayer viewer, Result result, String who) {
        List<String> said = new ArrayList<>();
        for (Line line : result.lines) { said.add(said(viewer, line, who)); }
        return String.join(" / ", said);
    }

    private static String said(@Nullable EntityPlayer viewer, Line line, String who) { return words(viewer, line.key, line.pairs).replace("{player}", who); }

    public static String words(@Nullable EntityPlayer viewer, String key, Object... pairs) {
        String text = SAYS.containsKey(key) ? SAYS.get(key) : Lang.tr(viewer, "rdpl.game." + key);
        for (int at = 0; at + 1 < pairs.length; at += 2) {
            Object value = pairs[at + 1];
            text = text.replace("{" + pairs[at] + "}", value instanceof Term ? words(viewer, ((Term) value).key) : value instanceof Spell ? spelled(viewer, (Spell) value) : String.valueOf(value));
        }
        return text;
    }

    private static String spelled(@Nullable EntityPlayer viewer, Spell spell) {
        String sided = SIDE_WORDS.contains(spell.sides) ? words(viewer, "sides." + spell.sides) : words(viewer, "sides.n", "n", spell.sides);
        String digits = String.valueOf(spell.sides);
        String one = digits.startsWith("8") || "11".equals(digits) || "18".equals(digits) ? "spell.an" : "spell.one";
        String dice = spell.count == 1 ? words(viewer, one, "sides", sided) : words(viewer, "spell.many", "count", spell.count, "sides", sided);
        return spell.shift == 0 ? dice : words(viewer, spell.shift > 0 ? "spell.plus" : "spell.minus", "dice", dice, "n", Math.abs(spell.shift));
    }

    public static final class Audience {
        final String mode;
        final int radius;

        Audience(String mode, int radius) {
            this.mode = mode;
            this.radius = radius;
        }

        @Nullable public static Audience parse(String text) {
            String[] parts = text.trim().split("\\s+");
            if (RADIUS.equals(parts[0])) {
                if (parts.length != 2) { return null; }
                try { return new Audience(RADIUS, Math.max(1, Integer.parseInt(parts[1]))); }
                catch (NumberFormatException notNumber) { return null; }
            }
            return parts.length == 1 && AUDIENCES.contains(parts[0]) ? new Audience(parts[0], 0) : null;
        }
    }

    private static final class Term {
        final String key;

        Term(String key) { this.key = key; }
    }

    private static final class Spell {
        final int count;
        final int sides;
        final int shift;

        Spell(int count, int sides, int shift) {
            this.count = count;
            this.sides = sides;
            this.shift = shift;
        }
    }

    private static final class Line {
        final String key;
        final Object[] pairs;

        Line(String key, Object[] pairs) {
            this.key = key;
            this.pairs = pairs;
        }
    }

    public static final class Result {
        private final List<Line> lines = new ArrayList<>();
        private int value;
        private boolean refused;
        private String what = "";
        private String drew = "";

        Result(int value) { this.value = value; }

        Result drew(String card) {
            this.drew = card;
            return this;
        }

        Result as(String what) {
            this.what = what;
            return this;
        }

        static Result refused(String key, Object... pairs) {
            Result result = new Result(0).say(key, pairs);
            result.refused = true;
            return result;
        }

        Result say(String key, Object... pairs) {
            lines.add(new Line(key, pairs));
            return this;
        }

        public boolean refused() { return refused; }
    }
}
