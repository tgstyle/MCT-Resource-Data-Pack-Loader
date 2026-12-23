package mctmods.resourcedatapackloader.common.entities;

import mctmods.resourcedatapackloader.common.entities.made.PackAnimal;
import mctmods.resourcedatapackloader.common.entities.made.PackArrow;
import mctmods.resourcedatapackloader.common.entities.made.PackLiving;
import mctmods.resourcedatapackloader.common.entities.made.PackMob;
import mctmods.resourcedatapackloader.common.entities.made.PackTameable;
import mctmods.resourcedatapackloader.common.entities.made.PackThing;
import mctmods.resourcedatapackloader.common.entities.made.PackThrown;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityTypeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.tabs.ContentTabs;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.registries.IForgeRegistry;

final class ContentEntityKinds {
    private ContentEntityKinds() {}

    static boolean register(IForgeRegistry<EntityEntry> registry, ResourceLocation key, EntityVariantDef def, int network) {
        EntityTypeDef type = def.type;
        if (type == null) { return false; }
        if (def.rocket != null) {
            ContentLog.LOGGER.error("Entity type {} has a galacticraft block, which needs a rocket variant, so the type is left out", key);
            return false;
        }
        Class<? extends Entity> made = EntityClassMaker.make(classFor(type), key.getNamespace() + "_" + key.getPath(), def.ignoresSpawnRules && type.living(), def.hostile && type.living(), false, def.storage != null);
        if (made == null) { return false; }
        EntityEntryBuilder<Entity> builder = EntityEntryBuilder.create();
        builder.entity(made).id(key, network)
                .name(key.getNamespace() + "." + key.getPath())
                .tracker(def.trackingRange, def.trackingFrequency, def.trackVelocity);
        if (type.living() && def.egg) {
            builder.egg(ContentEntityTypes.eggColor(def, true), ContentEntityTypes.eggColor(def, false));
            ContentTabs.declareEgg(key);
        }
        registry.register(builder.build());
        ContentEntities.BY_CLASS.put(made, def);
        if (type.living()) { ContentEntityTypes.addSpawns(made, def); }
        else if (!def.spawns.isEmpty()) { ContentLog.LOGGER.error("Entity type {} has spawns, which need a living kind, so they are ignored", key); }
        ContentLog.LOGGER.debug("Entity type {} of kind {} read from the pack with attributes {}", key, type.kind, def.combat.attributes);
        return true;
    }

    private static Class<? extends Entity> classFor(EntityTypeDef type) {
        switch (type.kind) {
            case EntityTypeDef.MOB: return PackMob.class;
            case EntityTypeDef.ANIMAL: return type.tamed() ? PackTameable.class : PackAnimal.class;
            case EntityTypeDef.PROJECTILE: return PackThrown.class;
            case EntityTypeDef.ARROW: return PackArrow.class;
            case EntityTypeDef.NONLIVING: return PackThing.class;
            default: return PackLiving.class;
        }
    }
}
