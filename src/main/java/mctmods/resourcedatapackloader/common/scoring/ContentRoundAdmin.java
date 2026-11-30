package mctmods.resourcedatapackloader.common.scoring;

import mctmods.resourcedatapackloader.common.pack.definitions.games.ScoreDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;
import mctmods.resourcedatapackloader.common.util.entity.Scores;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class ContentRoundAdmin {
    private static final String ENDED = "ended";

    private ContentRoundAdmin() {}

    public static RoundSay end() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null || ContentScoring.noRoundToReset()) { return RoundSay.bad("rdpl.round.end.none"); }
        List<ScoreDef> running = new ArrayList<>();
        for (ScoreDef def : ContentScoring.all().values()) {
            if (!def.carries() && def.ends() && !ContentScoring.FINISHED.contains(def.name())) { running.add(def); }
        }
        if (running.isEmpty()) { return RoundSay.bad("rdpl.round.end.none"); }
        for (ScoreDef def : running) { ContentScoring.finish(server, def, ENDED, null); }
        return RoundSay.good("rdpl.round.end.ok");
    }

    public static Map<TeamDef, String> scores(MinecraftServer server) {
        Map<TeamDef, String> rows = new LinkedHashMap<>();
        Scoreboard board = Scores.board(server);
        for (TeamDef team : ContentTeams.all().values()) {
            List<String> held = new ArrayList<>();
            for (ScoreDef def : ContentScoring.all().values()) {
                if (def.carries()) { continue; }
                Objective objective = Scores.objective(board, def.name());
                held.add(def.displayName() + " " + (objective == null || Scores.lacks(board, team.name(), objective) ? 0 : Scores.score(board, team.name(), objective)));
            }
            rows.put(team, String.join(", ", held));
        }
        return rows;
    }
}
