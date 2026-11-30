package mctmods.resourcedatapackloader.common.entities.spawning;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnEntryDef;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;

import net.minecraft.world.level.Level;

public final class GatedSpawnEntry {
    private GatedSpawnEntry() {}

    public static boolean barred(EntityVariantDef def, Level level) {
        if (def.spawns().isEmpty() || EntitySwap.active()) { return false; }
        for (SpawnEntryDef entry : def.spawns()) {
            if (!entry.gated() || allows(level, entry)) { return false; }
        }
        return true;
    }

    private static boolean allows(Level level, SpawnEntryDef entry) {
        if (!entry.dimensions().isEmpty() && WorldWhere.outsideDimensions(level, entry.dimensions())) { return false; }
        return entry.seasons().isEmpty() || !WorldWhere.outsideSeasons(level, "", entry.seasons());
    }
}
