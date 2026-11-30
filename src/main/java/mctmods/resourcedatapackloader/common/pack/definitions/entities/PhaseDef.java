package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.cards.CardWhen;

import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public record PhaseDef(float below, Map<String, Double> attributes, List<TaskDef> tasks, boolean charges, boolean pounces, boolean gusts, float gustPower, @Nullable BossBarDef bossBar, String runs, String leaveRuns, @Nullable CardWhen when) {}
