package mctmods.resourcedatapackloader.common.pack.definitions.schedules;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnGateDef;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;

public final class ScheduleDef {
    public final String id;
    public final long after;
    public final long every;
    public final RunSpec runs;
    public final int at;
    public final SpawnGateDef gate;

    public ScheduleDef(String id, long after, long every, RunSpec runs, int at, SpawnGateDef gate) {
        this.id = id;
        this.at = at;
        this.gate = gate;
        this.after = after;
        this.every = every;
        this.runs = runs;
    }
}
