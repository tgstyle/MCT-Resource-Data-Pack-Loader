package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;

import java.util.List;

public record HurtRuleDef(List<String> attackers, List<String> victims, boolean cancel, boolean owner, boolean unlessSneaking, RunSpec runs, SpawnGateDef gate) {}
