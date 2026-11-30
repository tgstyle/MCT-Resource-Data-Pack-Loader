package mctmods.resourcedatapackloader.common.scoring;

import mctmods.resourcedatapackloader.common.pack.definitions.games.ScoreDef;
import mctmods.resourcedatapackloader.common.util.entity.Scores;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;

public final class ContentScoringPay {
    private ContentScoringPay() {}

    public static void award(MinecraftServer server, String objective, String row, int points, boolean paysClosed, boolean paysMembers) {
        Scoreboard board = Scores.board(server);
        Objective held = Scores.objective(board, objective);
        if (held == null) {
            ContentLog.LOGGER.error("A board game pays {} points to {}, which is not an objective this world keeps, so nothing is paid", points, objective);
            return;
        }
        ScoreDef def = ContentScoring.all().get(objective);
        boolean over = def != null && def.ends() && ContentScoring.FINISHED.contains(def.name());
        if (over || !paysClosed && ContentScoring.closed) {
            ContentLog.LOGGER.info("{} is not paid {} in {} for a board game, since {}", row, points, objective, over ? "that round is over" : "scoring is closed");
            return;
        }
        List<ServerPlayer> members = def != null && paysMembers ? members(server, board, row) : new ArrayList<>();
        if (members.isEmpty()) {
            int total = ContentScoring.bump(board, held, row, points);
            if (def != null) { ContentScoring.watch(server, def, total); }
        }
        else { for (ServerPlayer member : members) { payMember(server, board, held, def, member, points); } }
        ContentLog.LOGGER.info("{} is paid {} in {} for a board game", row, points, objective);
    }

    private static void payMember(MinecraftServer server, Scoreboard board, Objective held, ScoreDef def, ServerPlayer member, int points) {
        if (def.individuals()) { ContentScoring.bump(board, held, member.getGameProfile().getName(), points); }
        if (!def.teamTotals()) { return; }
        String side = ContentScoring.sideOf(member.serverLevel(), member);
        if (side != null) { ContentScoring.watch(server, def, ContentScoring.bump(board, held, side, points)); }
    }

    private static List<ServerPlayer> members(MinecraftServer server, Scoreboard board, String row) {
        List<ServerPlayer> found = new ArrayList<>();
        ServerPlayer player = server.getPlayerList().getPlayerByName(row);
        if (player != null) {
            found.add(player);
            return found;
        }
        PlayerTeam team = Scores.team(board, row);
        if (team == null) { return found; }
        for (String name : Scores.members(team)) {
            ServerPlayer one = server.getPlayerList().getPlayerByName(name);
            if (one != null) { found.add(one); }
        }
        return found;
    }

    public static void watchBoards(@Nullable MinecraftServer server) {
        if (server == null) { return; }
        Scoreboard board = Scores.board(server);
        for (ScoreDef def : ContentScoring.all().values()) {
            if (!def.watchesBoard() || def.endsAtScore() <= 0 || ContentScoring.FINISHED.contains(def.name())) { continue; }
            Objective objective = Scores.objective(board, def.name());
            if (objective == null) { continue; }
            List<Scores.Row> rows = Scores.rows(board, objective);
            if (!rows.isEmpty()) { ContentScoring.watch(server, def, rows.getFirst().value()); }
        }
    }
}
