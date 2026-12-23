package mctmods.resourcedatapackloader.common.entities;

import mctmods.resourcedatapackloader.common.entities.made.PackAnimal;
import mctmods.resourcedatapackloader.common.entities.made.PackArrow;
import mctmods.resourcedatapackloader.common.entities.made.PackBehavior;
import mctmods.resourcedatapackloader.common.entities.made.PackLiving;
import mctmods.resourcedatapackloader.common.entities.made.PackMob;
import mctmods.resourcedatapackloader.common.entities.made.PackTameable;
import mctmods.resourcedatapackloader.common.entities.made.PackThing;
import mctmods.resourcedatapackloader.common.entities.made.PackThrown;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityTypeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineVanilla;

import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

final class ContentEntityKinds {
    private ContentEntityKinds() {}

    static boolean register(RegisterEvent.RegisterHelper<EntityType<?>> helper, Identifier key, EntityVariantDef def) {
        EntityTypeDef type = def.type();
        if (type == null) { return false; }
        EntityType.EntityFactory<?> made = factory(type);
        EntityType.EntityFactory<Entity> factory = (own, level) -> EntityClassMaker.make(made, own, level, def);
        EntityType.Builder<Entity> builder = LineVanilla.velocity(EntityType.Builder.of(factory, category(type))
                .sized(PackBehavior.width(def), PackBehavior.height(def))
                .clientTrackingRange(def.tracking().range()).updateInterval(def.tracking().frequency()), def.tracking().velocity());
        if (def.flags().fireproof()) { builder = builder.fireImmune(); }
        ResourceKey<EntityType<?>> typeKey = ResourceKey.create(Registries.ENTITY_TYPE, key);
        EntityType<Entity> built = builder.build(typeKey);
        helper.register(key, built);
        ContentEntities.BY_TYPE.put(built, def);
        ContentEntities.TYPES.put(key, built);
        if (!type.living() && !def.spawns().isEmpty()) { ContentLog.LOGGER.error("Entity type {} has spawns, which need a living kind, so they are ignored", key); }
        ContentLog.LOGGER.debug("Entity type {} of kind {} read from the pack with attributes {}", key, type.kind, def.attributes());
        return true;
    }

    private static MobCategory category(EntityTypeDef type) {
        if (type.creatureType != null && type.living()) { return type.creatureType; }
        return switch (type.kind) {
            case EntityTypeDef.MOB -> MobCategory.MONSTER;
            case EntityTypeDef.ANIMAL -> MobCategory.CREATURE;
            default -> MobCategory.MISC;
        };
    }

    private static EntityType.EntityFactory<?> factory(EntityTypeDef type) {
        return switch (type.kind) {
            case EntityTypeDef.MOB -> (EntityType.EntityFactory<PackMob>) PackMob::new;
            case EntityTypeDef.ANIMAL -> type.tamed() ? (EntityType.EntityFactory<PackTameable>) PackTameable::new : (EntityType.EntityFactory<PackAnimal>) PackAnimal::new;
            case EntityTypeDef.PROJECTILE -> (EntityType.EntityFactory<PackThrown>) PackThrown::new;
            case EntityTypeDef.ARROW -> (EntityType.EntityFactory<PackArrow>) PackArrow::new;
            case EntityTypeDef.NONLIVING -> (EntityType.EntityFactory<PackThing>) PackThing::new;
            default -> (EntityType.EntityFactory<PackLiving>) PackLiving::new;
        };
    }

    @SuppressWarnings("unchecked") static void attributes(EntityAttributeCreationEvent event, EntityType<?> type, EntityTypeDef kind, EntityVariantDef def) {
        AttributeSupplier.Builder builder = PackBehavior.defaults(kind);
        for (Map.Entry<String, Double> entry : def.attributes().entrySet()) {
            Holder<Attribute> attribute = ContentAttributes.find(entry.getKey(), def.key());
            if (attribute != null) { builder.add(attribute, entry.getValue()); }
        }
        event.put((EntityType<? extends LivingEntity>) type, builder.build());
    }

    @SuppressWarnings("unchecked") static void place(RegisterSpawnPlacementsEvent event, EntityType<?> type, EntityTypeDef def) {
        SpawnPlacementType where = switch (def.spawnPlacement) {
            case EntityTypeDef.WATER -> SpawnPlacementTypes.IN_WATER;
            case EntityTypeDef.LAVA -> SpawnPlacementTypes.IN_LAVA;
            case EntityTypeDef.AIR, EntityTypeDef.ANYWHERE -> SpawnPlacementTypes.NO_RESTRICTIONS;
            default -> SpawnPlacementTypes.ON_GROUND;
        };
        boolean fluid = EntityTypeDef.WATER.equals(def.spawnPlacement) || EntityTypeDef.LAVA.equals(def.spawnPlacement);
        Heightmap.Types map = fluid ? Heightmap.Types.WORLD_SURFACE : Heightmap.Types.MOTION_BLOCKING_NO_LEAVES;
        event.register((EntityType<Mob>) type, where, map, (kind, level, reason, pos, random) -> PackBehavior.canSpawn(def, level, pos, kindRule(def, kind, level, reason, pos, random)), RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }

    @SuppressWarnings("unchecked") private static boolean kindRule(EntityTypeDef def, EntityType<?> kind, ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos, RandomSource random) {
        return switch (def.kind) {
            case EntityTypeDef.MOB -> Monster.checkMonsterSpawnRules((EntityType<? extends Monster>) kind, level, reason, pos, random);
            case EntityTypeDef.ANIMAL -> Animal.checkAnimalSpawnRules((EntityType<? extends Animal>) kind, level, reason, pos, random);
            default -> Mob.checkMobSpawnRules((EntityType<? extends Mob>) kind, level, reason, pos, random);
        };
    }
}
