package mctmods.resourcedatapackloader.common.scoring;

import mctmods.resourcedatapackloader.common.pack.definitions.games.ScoreDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.server.MinecraftServer;

public final class ContentScoringPay {
    private ContentScoringPay() {}

    public static void award(MinecraftServer server, String objective, String row, int points, boolean paysClosed, boolean paysMembers) {
        Scoreboard board = ContentTeams.board(server);
        ScoreObjective held = board.getObjective(objective);
        if (held == null) {
            ContentLog.LOGGER.error("A board game pays {} points to {}, which is not an objective this world keeps, so nothing is paid", points, objective);
            return;
        }
        ScoreDef def = ContentScoring.all().get(objective);
        boolean over = def != null && def.ends() && ContentScoring.FINISHED.contains(def.name);
        if (over || !paysClosed && ContentScoring.closed) {
            ContentLog.LOGGER.info("{} is not paid {} in {} for a board game, since {}", row, points, objective, over ? "that round is over" : "scoring is closed");
            return;
        }
        List<EntityPlayerMP> members = def != null && paysMembers ? members(server, board, row) : new ArrayList<>();
        if (members.isEmpty()) {
            int total = ContentScoring.bump(board, held, row, points);
            if (def != null) { ContentScoring.watch(def, total); }
        }
        else { for (EntityPlayerMP member : members) { payMember(board, held, def, member, points); } }
        ContentLog.LOGGER.info("{} is paid {} in {} for a board game", row, points, objective);
    }

    private static void payMember(Scoreboard board, ScoreObjective held, ScoreDef def, EntityPlayerMP member, int points) {
        if (def.individuals) { ContentScoring.bump(board, held, member.getName(), points); }
        if (!def.teamTotals) { return; }
        String side = ContentScoring.sideOf(member.world, member, member.getName());
        if (side != null) { ContentScoring.watch(def, ContentScoring.bump(board, held, side, points)); }
    }

    @SuppressWarnings({"ConstantConditions", "ConstantValue"}) private static List<EntityPlayerMP> members(MinecraftServer server, Scoreboard board, String row) {
        List<EntityPlayerMP> found = new ArrayList<>();
        EntityPlayerMP player = server.getPlayerList().getPlayerByUsername(row);
        if (player != null) {
            found.add(player);
            return found;
        }
        ScorePlayerTeam team = board.getTeam(row);
        if (team == null) { return found; }
        for (String name : team.getMembershipCollection()) {
            EntityPlayerMP one = server.getPlayerList().getPlayerByUsername(name);
            if (one != null) { found.add(one); }
        }
        return found;
    }

    public static void watchBoards(@Nullable MinecraftServer server) {
        if (server == null) { return; }
        Scoreboard board = ContentTeams.board(server);
        for (ScoreDef def : ContentScoring.all().values()) {
            if (!def.watchesBoard || def.endsAtScore <= 0 || ContentScoring.FINISHED.contains(def.name)) { continue; }
            ScoreObjective objective = board.getObjective(def.name);
            if (objective == null) { continue; }
            int top = Integer.MIN_VALUE;
            for (Score one : board.getSortedScores(objective)) { top = Math.max(top, one.getScorePoints()); }
            if (top != Integer.MIN_VALUE) { ContentScoring.watch(def, top); }
        }
    }
}
