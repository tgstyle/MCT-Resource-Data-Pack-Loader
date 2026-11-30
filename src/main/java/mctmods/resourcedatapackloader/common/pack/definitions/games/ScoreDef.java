package mctmods.resourcedatapackloader.common.pack.definitions.games;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.BossBarDef;

import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.scoreboard.IScoreCriteria;

public final class ScoreDef {
    public final String name;
    public final String displayName;
    public final IScoreCriteria criterion;
    public final String slot;
    @Nullable public final IScoreCriteria.EnumRenderType render;
    public final boolean teamTotals;
    public final boolean individuals;
    public final Map<String, Integer> killPoints;
    public final int deathPoints;
    public final int revivePoints;
    public final int endsAtScore;
    public final int endsAfterMinutes;
    public final int endsAfterRounds;
    public final boolean resultsCard;
    public final String resultsTitle;
    public final String resultsIcon;
    public final String resultsImage;
    public final int resultsBackground;
    public final int resultsTicks;
    public final boolean carries;
    public final boolean endsResets;
    public final int endsIntermission;
    public final String awardsTo;
    public final boolean endsLocksTeams;
    public final int ownKillPoints;
    public final String intermissionSays;
    public final String startsSays;
    public final String opensBy;
    public final String opensSays;
    public final String opensLeaderSays;
    @Nullable public final int[] opensLobby;
    public final boolean opensLobbyJoins;
    public final String opensJoinsSays;
    public final boolean endsLastStanding;
    public final String endsOutSays;
    public final RoundResetDef reset;
    public final boolean tiebreak;
    @Nullable public final TurnsDef turns;
    public final boolean raidPoints;
    public final boolean orderPoints;
    @Nullable public final BossBarDef bossBar;
    public final boolean watchesBoard;
    public final List<Integer> dimensions;

    public ScoreDef(String name, String displayName, IScoreCriteria criterion, String slot,
                    @Nullable IScoreCriteria.EnumRenderType render, boolean teamTotals, boolean individuals,
                    Map<String, Integer> killPoints, int deathPoints, int revivePoints, int endsAtScore, int endsAfterMinutes, int endsAfterRounds,
                    boolean resultsCard, String resultsTitle, String resultsIcon, String resultsImage,
                    int resultsBackground, int resultsTicks,
                    boolean carries, boolean endsResets, int endsIntermission, String awardsTo, boolean endsLocksTeams,
                    int ownKillPoints, String intermissionSays, String startsSays, String opensBy, String opensSays, String opensLeaderSays, @Nullable int[] opensLobby, boolean opensLobbyJoins, String opensJoinsSays, boolean endsLastStanding, String endsOutSays, RoundResetDef reset, boolean tiebreak, @Nullable TurnsDef turns, boolean raidPoints, boolean orderPoints, @Nullable BossBarDef bossBar, boolean watchesBoard, List<Integer> dimensions) {
        this.name = name;
        this.displayName = displayName;
        this.criterion = criterion;
        this.slot = slot;
        this.render = render;
        this.teamTotals = teamTotals;
        this.individuals = individuals;
        this.killPoints = killPoints;
        this.deathPoints = deathPoints;
        this.revivePoints = revivePoints;
        this.endsAtScore = endsAtScore;
        this.endsAfterMinutes = endsAfterMinutes;
        this.endsAfterRounds = endsAfterRounds;
        this.resultsCard = resultsCard;
        this.resultsTitle = resultsTitle;
        this.resultsIcon = resultsIcon;
        this.resultsImage = resultsImage;
        this.resultsBackground = resultsBackground;
        this.resultsTicks = resultsTicks;
        this.carries = carries;
        this.endsResets = endsResets;
        this.endsIntermission = endsIntermission;
        this.awardsTo = awardsTo;
        this.endsLocksTeams = endsLocksTeams;
        this.ownKillPoints = ownKillPoints;
        this.intermissionSays = intermissionSays;
        this.startsSays = startsSays;
        this.opensBy = opensBy;
        this.opensSays = opensSays;
        this.opensLeaderSays = opensLeaderSays;
        this.opensLobby = opensLobby;
        this.opensLobbyJoins = opensLobbyJoins;
        this.opensJoinsSays = opensJoinsSays;
        this.endsLastStanding = endsLastStanding;
        this.endsOutSays = endsOutSays;
        this.reset = reset;
        this.tiebreak = tiebreak;
        this.turns = turns;
        this.raidPoints = raidPoints;
        this.orderPoints = orderPoints;
        this.bossBar = bossBar;
        this.watchesBoard = watchesBoard;
        this.dimensions = dimensions;
    }

    public boolean scoresIn(int dimension) { return dimensions.isEmpty() || dimensions.contains(dimension); }

    public boolean ends() { return endsAtScore > 0 || endsAfterMinutes > 0 || endsAfterRounds > 0 || endsLastStanding || turns != null && turns.ends(); }

    public boolean unfed() { return killPoints.isEmpty() && deathPoints == 0; }

    public boolean shown() { return !slot.isEmpty(); }
}
