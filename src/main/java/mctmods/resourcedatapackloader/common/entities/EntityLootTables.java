package mctmods.resourcedatapackloader.common.entities;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.resources.Identifier;

public final class EntityLootTables {
    private static Set<Identifier> named = new HashSet<>();
    private static int seen;

    private EntityLootTables() {}

    public static synchronized boolean owns(Identifier table) {
        int count = ContentEntities.variants().size();
        if (count != seen) {
            Set<Identifier> found = new HashSet<>();
            for (EntityVariantDef def : ContentEntities.variants()) {
                Identifier id = def.lootTable().isEmpty() ? null : Identifier.tryParse(def.lootTable());
                if (id != null) { found.add(id); }
            }
            named = found;
            seen = count;
        }
        return named.contains(table);
    }
}
