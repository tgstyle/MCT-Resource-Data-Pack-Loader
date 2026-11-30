package mctmods.resourcedatapackloader.common.scoring;

import mctmods.resourcedatapackloader.common.pack.definitions.games.ScoreDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.server.MinecraftServer;

public final class ContentRoundAdmin {
    private static final String ENDED = "ended";

    private ContentRoundAdmin() {}

    public static RoundSay end() {
        if (ContentScoring.noRoundToReset()) { return RoundSay.bad("rdpl.round.end.none"); }
        List<ScoreDef> running = new ArrayList<>();
        for (ScoreDef def : ContentScoring.all().values()) {
            if (!def.carries && def.ends() && !ContentScoring.FINISHED.contains(def.name)) { running.add(def); }
        }
        if (running.isEmpty()) { return RoundSay.bad("rdpl.round.end.none"); }
        for (ScoreDef def : running) { ContentScoring.finish(def, ENDED, null); }
        return RoundSay.good("rdpl.round.end.ok");
    }

    public static Map<TeamDef, String> scores(MinecraftServer server) {
        Map<TeamDef, String> rows = new LinkedHashMap<>();
        Scoreboard board = ContentTeams.board(server);
        for (TeamDef team : ContentTeams.all().values()) {
            List<String> held = new ArrayList<>();
            Map<ScoreObjective, Score> own = board.getObjectivesForEntity(team.name);
            for (ScoreDef def : ContentScoring.all().values()) {
                if (def.carries) { continue; }
                Score score = own.get(board.getObjective(def.name));
                held.add(def.displayName + " " + (score == null ? 0 : score.getScorePoints()));
            }
            rows.put(team, String.join(", ", held));
        }
        return rows;
    }
}
