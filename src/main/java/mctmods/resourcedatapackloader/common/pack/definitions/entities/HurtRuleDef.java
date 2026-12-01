package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import java.util.List;

public final class HurtRuleDef {
    public final List<String> attackers;
    public final List<String> victims;
    public final boolean cancel;
    public final boolean owner;
    public final boolean unlessSneaking;
    public final String runs;
    public final SpawnGateDef gate;

    public HurtRuleDef(List<String> attackers, List<String> victims, boolean cancel, boolean owner, boolean unlessSneaking, String runs, SpawnGateDef gate) {
        this.unlessSneaking = unlessSneaking;
        this.gate = gate;
        this.attackers = attackers;
        this.victims = victims;
        this.cancel = cancel;
        this.owner = owner;
        this.runs = runs;
    }
}
