package mctmods.resourcedatapackloader.common.entities.made;

import mctmods.resourcedatapackloader.common.entities.behavior.ContentBrains;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidType;

public class PackAnimal extends Animal {
    public PackAnimal(EntityType<? extends PackAnimal> type, Level level) { super(type, level); }

    @Nonnull @Override protected Brain<? extends LivingEntity> makeBrain(@Nonnull Brain.Packed packed) {
        Brain<LivingEntity> made = ContentBrains.made(this, packed);
        return made == null ? super.makeBrain(packed) : made;
    }

    @Override protected void customServerAiStep(@Nonnull ServerLevel level) {
        ContentBrains.think(this, level);
        super.customServerAiStep(level);
    }

    @Override public boolean isPushable() { return PackBehavior.type(this).pushable && super.isPushable(); }

    @Override public boolean canBeCollidedWith(@Nullable Entity other) { return PackBehavior.type(this).collidable && super.canBeCollidedWith(other); }

    @Override public boolean isPushedByFluid(@Nonnull FluidType type) { return PackBehavior.type(this).pushedByWater && super.isPushedByFluid(type); }

    @Override protected void playStepSound(@Nonnull BlockPos pos, @Nonnull BlockState state) { PackSounds.step(this, () -> super.playStepSound(pos, state)); }

    @Nonnull @Override protected SoundEvent getSwimSound() { return PackSounds.of(this, PackSounds.SWIM, super.getSwimSound()); }

    @Nonnull @Override protected SoundEvent getSwimSplashSound() { return PackSounds.of(this, PackSounds.SPLASH, super.getSwimSplashSound()); }

    @Nonnull @Override public Fallsounds getFallSounds() { return PackSounds.fall(this, super.getFallSounds()); }

    @Nullable @Override public AgeableMob getBreedOffspring(@Nonnull ServerLevel level, @Nonnull AgeableMob mate) { return PackBehavior.child(level, this); }

    @Override public boolean isFood(@Nonnull ItemStack stack) { return PackBehavior.holds(PackBehavior.type(this).breedingItems, stack); }
}
