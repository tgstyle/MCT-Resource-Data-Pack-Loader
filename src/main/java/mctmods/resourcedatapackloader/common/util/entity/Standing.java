package mctmods.resourcedatapackloader.common.util.entity;

import mctmods.resourcedatapackloader.common.diet.ContentDiet;
import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.stages.Stages;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.GameProfileCache;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;

public final class Standing {
    public static final List<String> KEYS = List.of("tag", "notTeam", "anyTeam", "scoreOf");
    public static final Standing NONE = new Standing(List.of(), List.of(), false, List.of(), "", null, false, 0, false, null, null);
    private final List<String> teams;
    private final List<String> notTeams;
    private final boolean anyTeam;
    private final List<String> tags;
    private final String objective;
    @Nullable private final Integer scoreAtLeast;
    private final boolean teamScore;
    private final int dietAtLeast;
    private final boolean lifetime;
    @Nullable private final Float luckAtLeast;
    @Nullable private final Float luckAtMost;
    private static boolean dietWaiting;

    private Standing(List<String> teams, List<String> notTeams, boolean anyTeam, List<String> tags, String objective, @Nullable Integer scoreAtLeast, boolean teamScore, int dietAtLeast, boolean lifetime, @Nullable Float luckAtLeast, @Nullable Float luckAtMost) {
        this.teams = teams;
        this.notTeams = notTeams;
        this.anyTeam = anyTeam;
        this.tags = tags;
        this.objective = objective;
        this.scoreAtLeast = scoreAtLeast;
        this.teamScore = teamScore;
        this.dietAtLeast = dietAtLeast;
        this.lifetime = lifetime;
        this.luckAtLeast = luckAtLeast;
        this.luckAtMost = luckAtMost;
    }

    public static Standing parse(JsonObject json) {
        Integer least = json.has("scoreAtLeast") ? Json.getInt(json, "scoreAtLeast") : null;
        int diet = json.has("dietAtLeast") ? Math.max(1, Json.getInt(json, "dietAtLeast")) : 0;
        if (diet > 0 && !ContentDiet.loaded()) {
            if (ContentDiet.ran()) { reportNoDiet(); }
            else { dietWaiting = true; }
        }
        boolean teamScore = "team".equals(Json.getString(json, "scoreOf", "player").trim());
        Float luckLeast = json.has("luckAtLeast") ? Json.getFloat(json, "luckAtLeast") : null;
        Float luckMost = json.has("luckAtMost") ? Json.getFloat(json, "luckAtMost") : null;
        return new Standing(Json.names(json, "team"), Json.names(json, "notTeam"), Json.getBoolean(json, "anyTeam", false), Json.names(json, "tag"), Json.getString(json, "objective", "").trim(), least, teamScore, diet, diet > 0 && ContentDiet.lifetime(json, "A dietAtLeast condition"), luckLeast, luckMost);
    }

    public static void settleDiet() {
        if (dietWaiting && !ContentDiet.loaded()) { reportNoDiet(); }
        dietWaiting = false;
    }

    private static void reportNoDiet() { ContentLog.LOGGER.error("A dietAtLeast condition is set, but no diet file is loaded, so it is never met"); }

    public boolean met(ServerPlayer player) {
        if (!tags.isEmpty() && !Stages.all(player).containsAll(tags)) { return false; }
        String held = teamOf(player);
        if (teamFails(held)) { return false; }
        if (!objective.isEmpty() && scoreAtLeast != null) {
            Integer score = teamScore ? score(player, held, objective) : score(player, objective);
            if (score == null || score < scoreAtLeast) { return false; }
        }
        if (luckAtLeast != null && player.getLuck() < luckAtLeast || luckAtMost != null && player.getLuck() > luckAtMost) { return false; }
        return dietAtLeast == 0 || (lifetime ? ContentDiet.eatenEver(player) : ContentDiet.distinct(player)) >= dietAtLeast;
    }

    private boolean teamFails(String held) { return !teams.isEmpty() && !teams.contains(held) || notTeams.contains(held) || anyTeam && held.isEmpty(); }

    public boolean failsKnown(Player player) {
        String held = teamOf(player);
        if (teamFails(held)) { return true; }
        if (objective.isEmpty() || scoreAtLeast == null) { return false; }
        Integer score = teamScore ? score(player, held, objective) : score(player, objective);
        return score != null && score < scoreAtLeast;
    }

    public boolean halfScore() { return objective.isEmpty() != (scoreAtLeast == null); }

    public Standing withoutScore() { return new Standing(teams, notTeams, anyTeam, tags, "", null, teamScore, dietAtLeast, lifetime, luckAtLeast, luckAtMost); }

    public boolean metClient(Player player, int eatenKinds, int recentKinds) {
        if (teamFails(teamOf(player))) { return false; }
        return dietAtLeast == 0 || (lifetime ? eatenKinds : recentKinds) >= dietAtLeast;
    }

    public boolean needsDiet() { return dietAtLeast > 0; }

    public boolean any() { return !teams.isEmpty() || !notTeams.isEmpty() || anyTeam || !tags.isEmpty() || dietAtLeast > 0 || anyUnsynced(); }

    public boolean anyUnsynced() { return !objective.isEmpty() && scoreAtLeast != null || luckAtLeast != null || luckAtMost != null; }

    public boolean unreadable(ServerPlayer player) {
        Scoreboard board = player.level().getScoreboard();
        for (String team : teams) {
            if (Scores.team(board, team) == null) { return true; }
        }
        return !objective.isEmpty() && Scores.objective(board, objective) == null;
    }

    public boolean earnedBy(ServerPlayer player) { return any() && met(player); }

    public static String teamOf(Player player) {
        PlayerTeam held = Scores.teamOf(player);
        return held == null ? "" : held.getName();
    }

    public static String teamOf(Level level, UUID id) {
        MinecraftServer server = level.getServer();
        if (server == null) { return ""; }
        ServerPlayer online = server.getPlayerList().getPlayer(id);
        if (online != null) { return teamOf(online); }
        GameProfileCache cache = server.getProfileCache();
        Optional<GameProfile> known = cache == null ? Optional.empty() : cache.get(id);
        PlayerTeam held = known.map(profile -> ContentTeams.teamOf(server, profile.getName())).orElse(null);
        return held == null ? "" : held.getName();
    }

    @Nullable public static Integer score(Player player, String objective) { return score(player, player.getScoreboardName(), objective); }

    @Nullable public static Integer score(Player player, boolean ofTeam, String objective) { return ofTeam ? score(player, teamOf(player), objective) : score(player, objective); }

    @Nullable private static Integer score(Player player, String row, String objective) {
        if (row.isEmpty()) { return null; }
        Scoreboard board = player.level().getScoreboard();
        Objective found = Scores.objective(board, objective);
        if (found == null || Scores.lacks(board, row, found)) { return null; }
        return Scores.score(board, row, found);
    }
}
