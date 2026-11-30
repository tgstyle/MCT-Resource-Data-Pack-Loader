package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import java.util.Collections;
import java.util.List;

public final class RankBehaviorDef {
    public static final RankBehaviorDef NONE = new RankBehaviorDef(Collections.emptyList(), true, false, 0, Collections.emptyList(), Collections.emptyList(), 0.0F);
    public final List<String> digBlocks;
    public final boolean digTileEntities;
    public final boolean digWhenBlocked;
    public final int digRepair;
    public final List<RankUseDef> uses;
    public final List<TaskDef> tasks;
    public final float hostileChance;

    public RankBehaviorDef(List<String> digBlocks, boolean digTileEntities, boolean digWhenBlocked, int digRepair, List<RankUseDef> uses, List<TaskDef> tasks, float hostileChance) {
        this.digBlocks = Collections.unmodifiableList(digBlocks);
        this.digTileEntities = digTileEntities;
        this.digWhenBlocked = digWhenBlocked;
        this.digRepair = digRepair;
        this.uses = Collections.unmodifiableList(uses);
        this.tasks = Collections.unmodifiableList(tasks);
        this.hostileChance = hostileChance;
    }
}
