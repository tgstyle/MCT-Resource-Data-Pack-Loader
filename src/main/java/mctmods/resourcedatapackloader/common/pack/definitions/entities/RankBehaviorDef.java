package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import java.util.List;

public record RankBehaviorDef(List<String> digBlocks, boolean digTileEntities, boolean digWhenBlocked, int digRepair, List<RankUseDef> uses, List<TaskDef> tasks, float hostileChance, boolean hostileVillagers, boolean digOffhand) {
    public static final RankBehaviorDef NONE = new RankBehaviorDef(List.of(), true, false, 0, List.of(), List.of(), 0.0F, false, false);
}
