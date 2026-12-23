package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.util.IdTargets;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import net.minecraft.resources.ResourceLocation;

public record EntityOverrideDef(ResourceLocation file, IdTargets targets, EntityVariantDef variant, Set<String> present, List<SpawnAdd> spawnAdds, List<String> spawnRemoves, List<ResourceLocation> exactIds, boolean includesPackTypes) {
    public EntityOverrideDef {
        present = Collections.unmodifiableSet(present);
        spawnAdds = Collections.unmodifiableList(spawnAdds);
        spawnRemoves = Collections.unmodifiableList(spawnRemoves);
        exactIds = Collections.unmodifiableList(exactIds);
    }

    public record SpawnAdd(SpawnEntryDef entry, List<String> biomes, List<String> biomeTypes) {
        public SpawnAdd {
            biomes = Collections.unmodifiableList(biomes);
            biomeTypes = Collections.unmodifiableList(biomeTypes);
        }
    }
}
