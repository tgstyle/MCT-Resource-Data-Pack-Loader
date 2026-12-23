package mctmods.resourcedatapackloader.common.entities;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.util.ResourceLocation;

public final class EntityLootTables {
    private static Set<ResourceLocation> named = new HashSet<>();
    private static int seen;

    private EntityLootTables() {}

    public static synchronized boolean owns(ResourceLocation table) {
        int count = ContentEntities.variants().size();
        if (count != seen) {
            Set<ResourceLocation> found = new HashSet<>();
            for (EntityVariantDef def : ContentEntities.variants()) {
                if (!def.lootTable.isEmpty()) { found.add(new ResourceLocation(def.lootTable)); }
            }
            named = found;
            seen = count;
        }
        return named.contains(table);
    }
}
