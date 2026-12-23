package mctmods.resourcedatapackloader.common.blocks.fluid;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidBehaviorDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidDef;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.pathfinder.PathType;
import net.neoforged.neoforge.common.SoundActions;

final class ContentFluidProperties {
    private static final float DEFAULT_FALL_MULTIPLIER = 0.5F;

    private ContentFluidProperties() {}

    static Fluid.Properties of(FluidDef def) {
        FluidBehaviorDef.Creatures creatures = def.behavior().creatures();
        boolean swim = Boolean.TRUE.equals(creatures.swim());
        Fluid.Properties properties = Fluid.Properties.of().descriptionId(def.descriptionId()).lightEmission(def.luminosity()).rarity(def.rarity()).fallDistanceMultiplier(def.waterMaterial() || swim ? 0.0F : DEFAULT_FALL_MULTIPLIER);
        if (def.bucket()) { properties.bucketItem(ResourceKey.create(Registries.ITEM, FluidDef.bucketOf(def.id()))); }
        if (def.waterMaterial()) { properties.canExtinguish(true).supportsBoating(true).canHydrate(true); }
        else {
            properties.canDrown(false).canPushEntity(false);
            if (def.lavaMaterial()) {
                properties.pathType(PathType.LAVA).adjacentPathType(null)
                        .soundEvent(SoundEvents.BUCKET_FILL_LAVA).sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY_LAVA);
            }
        }
        if (swim) { properties.canExtinguish(true); }
        Boolean drown = creatures.drown();
        if (drown != null) { properties.canDrown(drown); }
        if (creatures.push() != null) { properties.canPushEntity(true); }
        return properties;
    }
}
