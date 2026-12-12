package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;

import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public record PhaseDef(float below, Map<String, Double> attributes, List<TaskDef> tasks, boolean charges, boolean pounces, boolean gusts, float gustPower, @Nullable BossBarDef bossBar, RunSpec runs, RunSpec leaveRuns, @Nullable CardWhen when) {}
