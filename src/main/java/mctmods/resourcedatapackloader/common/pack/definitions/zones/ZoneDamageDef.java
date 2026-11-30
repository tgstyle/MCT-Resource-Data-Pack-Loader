package mctmods.resourcedatapackloader.common.pack.definitions.zones;

import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;

import java.util.List;
import net.minecraft.world.entity.Entity;

public final class ZoneDamageDef {
    private final List<String> entities;
    public final boolean unlessAttackerInside;
    public final boolean allowNoAttacker;

    public ZoneDamageDef(List<String> entities, boolean unlessAttackerInside, boolean allowNoAttacker) {
        this.entities = entities;
        this.unlessAttackerInside = unlessAttackerInside;
        this.allowNoAttacker = allowNoAttacker;
    }

    public boolean covers(Entity victim) { return MobStats.targets(entities, victim); }
}
