package mctmods.resourcedatapackloader.common.pack.definitions.schedules;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnGateDef;

public record ScheduleDef(String id, long after, long every, String runs, int at, SpawnGateDef gate) {}
