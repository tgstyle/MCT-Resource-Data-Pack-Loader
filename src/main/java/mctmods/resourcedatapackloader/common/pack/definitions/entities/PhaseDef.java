package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;

import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public final class PhaseDef {
    public final float below;
    public final Map<String, Double> attributes;
    public final List<TaskDef> tasks;
    public final boolean charges;
    public final boolean pounces;
    public final boolean gusts;
    public final float gustPower;
    @Nullable public final BossBarDef bossBar;
    public final RunSpec runs;
    public final RunSpec leaveRuns;
    @Nullable public final CardWhen when;

    public PhaseDef(float below, Map<String, Double> attributes, List<TaskDef> tasks, boolean charges, boolean pounces, boolean gusts, float gustPower, @Nullable BossBarDef bossBar, RunSpec runs, RunSpec leaveRuns, @Nullable CardWhen when) {
        this.runs = runs;
        this.leaveRuns = leaveRuns;
        this.when = when;
        this.below = below;
        this.attributes = attributes;
        this.tasks = tasks;
        this.charges = charges;
        this.pounces = pounces;
        this.gusts = gusts;
        this.gustPower = gustPower;
        this.bossBar = bossBar;
    }
}
