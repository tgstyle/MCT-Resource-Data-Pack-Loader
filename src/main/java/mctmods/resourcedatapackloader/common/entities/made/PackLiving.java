package mctmods.resourcedatapackloader.common.entities.made;

import mctmods.resourcedatapackloader.common.entities.behavior.ContentBrains;

import com.mojang.serialization.Dynamic;
import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidType;

public class PackLiving extends PathfinderMob {
    public PackLiving(EntityType<? extends PackLiving> type, Level level) { super(type, level); }

    @Nonnull @Override protected Brain.Provider<?> brainProvider() { return ContentBrains.provider(this, super.brainProvider()); }

    @Nonnull @Override protected Brain<?> makeBrain(@Nonnull Dynamic<?> dynamic) { return ContentBrains.made(this, super.makeBrain(dynamic)); }

    @Override protected void customServerAiStep() {
        ContentBrains.think(this);
        super.customServerAiStep();
    }

    @Override public boolean isPushable() { return PackBehavior.type(this).pushable && super.isPushable(); }

    @Override public boolean canBeCollidedWith() { return PackBehavior.type(this).collidable && super.canBeCollidedWith(); }

    @Override public boolean isPushedByFluid(@Nonnull FluidType type) { return PackBehavior.type(this).pushedByWater && super.isPushedByFluid(type); }

    @Override protected void playStepSound(@Nonnull BlockPos pos, @Nonnull BlockState state) { PackSounds.step(this, () -> super.playStepSound(pos, state)); }

    @Nonnull @Override protected SoundEvent getSwimSound() { return PackSounds.of(this, PackSounds.SWIM, super.getSwimSound()); }

    @Nonnull @Override protected SoundEvent getSwimSplashSound() { return PackSounds.of(this, PackSounds.SPLASH, super.getSwimSplashSound()); }

    @Nonnull @Override public Fallsounds getFallSounds() { return PackSounds.fall(this, super.getFallSounds()); }
}
