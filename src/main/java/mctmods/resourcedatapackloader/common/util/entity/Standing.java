package mctmods.resourcedatapackloader.common.util.entity;

import mctmods.resourcedatapackloader.common.diet.ContentDiet;
import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.stages.Stages;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;

public final class Standing {
    public static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("tag", "notTeam", "anyTeam", "scoreOf"));
    public static final Standing NONE = new Standing(Collections.emptyList(), Collections.emptyList(), false, Collections.emptyList(), "", null, false, 0, false, null, null);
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
        Integer least = Json.intOrNull(json, "scoreAtLeast");
        Integer atLeast = Json.intOrNull(json, "dietAtLeast");
        int diet = atLeast == null ? 0 : Math.max(1, atLeast);
        if (diet > 0 && !ContentDiet.loaded()) { ContentLog.LOGGER.error("A dietAtLeast condition is set, but no diet file is loaded, so it is never met"); }
        boolean teamScore = "team".equals(Json.getString(json, "scoreOf", "player").trim());
        return new Standing(names(json, "team"), names(json, "notTeam"), Json.getBoolean(json, "anyTeam", false), names(json, "tag"), Json.getString(json, "objective", "").trim(), least, teamScore, diet, diet > 0 && ContentDiet.lifetime(json, "A dietAtLeast condition"), Json.floatOrNull(json, "luckAtLeast"), Json.floatOrNull(json, "luckAtMost"));
    }

    public static List<String> names(JsonObject json, String key) {
        if (json.has(key) && json.get(key).isJsonPrimitive()) {
            String one = Json.getString(json, key, "").trim();
            return one.isEmpty() ? Collections.emptyList() : Collections.singletonList(one);
        }
        return Json.strings(json, key);
    }

    public boolean met(EntityPlayer player) {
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

    public boolean metClient(EntityPlayer player, int eatenKinds, int recentKinds) {
        if (teamFails(teamOf(player))) { return false; }
        return dietAtLeast == 0 || (lifetime ? eatenKinds : recentKinds) >= dietAtLeast;
    }

    public boolean needsDiet() { return dietAtLeast > 0; }

    private boolean teamFails(String held) { return !teams.isEmpty() && !teams.contains(held) || notTeams.contains(held) || anyTeam && held.isEmpty(); }

    public boolean failsKnown(EntityPlayer player) {
        String held = teamOf(player);
        if (teamFails(held)) { return true; }
        if (objective.isEmpty() || scoreAtLeast == null) { return false; }
        Integer score = teamScore ? score(player, held, objective) : score(player, objective);
        return score != null && score < scoreAtLeast;
    }

    public boolean halfScore() { return objective.isEmpty() != (scoreAtLeast == null); }

    public Standing withoutScore() { return new Standing(teams, notTeams, anyTeam, tags, "", null, teamScore, dietAtLeast, lifetime, luckAtLeast, luckAtMost); }

    public boolean any() { return !tags.isEmpty() || !teams.isEmpty() || !notTeams.isEmpty() || anyTeam || dietAtLeast > 0 || anyUnsynced(); }

    public boolean anyUnsynced() { return !objective.isEmpty() && scoreAtLeast != null || luckAtLeast != null || luckAtMost != null; }

    public boolean unreadable(EntityPlayer player) {
        Scoreboard board = player.world.getScoreboard();
        return !board.getTeamNames().containsAll(teams) || !objective.isEmpty() && board.getObjective(objective) == null;
    }

    public boolean earnedBy(EntityPlayer player) { return any() && met(player); }

    public static String teamOf(EntityPlayer player) {
        ScorePlayerTeam held = team(player);
        return held == null ? "" : held.getName();
    }

    public static String teamOf(World world, UUID id) {
        EntityPlayer online = world.getPlayerEntityByUUID(id);
        if (online != null) { return teamOf(online); }
        MinecraftServer server = world.getMinecraftServer();
        if (server == null) { return ""; }
        GameProfile profile = server.getPlayerProfileCache().getProfileByUUID(id);
        if (profile == null) { return ""; }
        ScorePlayerTeam held = ContentTeams.teamOf(world, profile.getName());
        return held == null ? "" : held.getName();
    }

    @Nullable public static ScorePlayerTeam team(EntityPlayer player) { return ContentTeams.teamOf(player.world, player.getName()); }

    @Nullable public static Integer score(EntityPlayer player, String objective) { return score(player, player.getName(), objective); }

    @Nullable public static Integer score(EntityPlayer player, boolean ofTeam, String objective) { return ofTeam ? score(player, teamOf(player), objective) : score(player, objective); }

    @Nullable private static Integer score(EntityPlayer player, String row, String objective) {
        if (row.isEmpty()) { return null; }
        Scoreboard board = player.world.getScoreboard();
        ScoreObjective found = board.getObjective(objective);
        if (found == null || !board.entityHasObjective(row, found)) { return null; }
        return board.getOrCreateScore(row, found).getScorePoints();
    }
}
