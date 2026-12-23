package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.util.IdTargets;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import net.minecraft.util.ResourceLocation;

public final class EntityOverrideDef {
    public final ResourceLocation file;
    public final IdTargets targets;
    public final EntityVariantDef variant;
    public final Set<String> present;
    public final List<SpawnAdd> spawnAdds;
    public final List<String> spawnRemoves;
    public final List<ResourceLocation> exactIds;
    public final boolean includesPackTypes;

    public EntityOverrideDef(ResourceLocation file, IdTargets targets, EntityVariantDef variant, Set<String> present, List<SpawnAdd> spawnAdds, List<String> spawnRemoves, List<ResourceLocation> exactIds, boolean includesPackTypes) {
        this.includesPackTypes = includesPackTypes;
        this.file = file;
        this.targets = targets;
        this.variant = variant;
        this.present = Collections.unmodifiableSet(present);
        this.spawnAdds = Collections.unmodifiableList(spawnAdds);
        this.spawnRemoves = Collections.unmodifiableList(spawnRemoves);
        this.exactIds = Collections.unmodifiableList(exactIds);
    }

    public static final class SpawnAdd {
        public final SpawnEntryDef entry;
        public final List<String> biomes;
        public final List<String> biomeTypes;

        public SpawnAdd(SpawnEntryDef entry, List<String> biomes, List<String> biomeTypes) {
            this.entry = entry;
            this.biomes = Collections.unmodifiableList(biomes);
            this.biomeTypes = Collections.unmodifiableList(biomeTypes);
        }
    }
}
