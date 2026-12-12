package mctmods.resourcedatapackloader.common.pack.definitions.schedules;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnGateDef;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;

public record ScheduleDef(String id, long after, long every, RunSpec runs, int at, SpawnGateDef gate) {}
