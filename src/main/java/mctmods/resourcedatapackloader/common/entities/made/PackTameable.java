package mctmods.resourcedatapackloader.common.entities.made;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityTypeDef;

import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;

public class PackTameable extends EntityTameable {
    public PackTameable(World world) {
        super(world);
        setSize(PackBehavior.width(this), PackBehavior.height(this));
    }

    @Override protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        PackBehavior.attributes(this);
    }

    @Override public boolean getCanSpawnHere() { return PackBehavior.canSpawn(this, super.getCanSpawnHere()); }

    @Override public boolean isCreatureType(@Nonnull EnumCreatureType type, boolean forSpawnCount) { return PackBehavior.isCreatureType(this, type, forSpawnCount, super.isCreatureType(type, forSpawnCount)); }

    @Override public boolean canBePushed() { return PackBehavior.type(this).pushable && super.canBePushed(); }

    @Override public boolean canBeCollidedWith() { return PackBehavior.type(this).collidable && super.canBeCollidedWith(); }

    @Override public boolean isPushedByWater() { return PackBehavior.type(this).pushedByWater && super.isPushedByWater(); }

    @Override protected void playStepSound(@Nonnull BlockPos pos, @Nonnull Block block) { PackSounds.step(this, () -> super.playStepSound(pos, block)); }

    @Nonnull @Override protected SoundEvent getSwimSound() { return PackSounds.of(this, PackSounds.SWIM, super.getSwimSound()); }

    @Nonnull @Override protected SoundEvent getSplashSound() { return PackSounds.of(this, PackSounds.SPLASH, super.getSplashSound()); }

    @Nonnull @Override protected SoundEvent getFallSound(int height) { return PackSounds.fall(this, height, super.getFallSound(height)); }

    @Override public EntityAgeable createChild(@Nonnull EntityAgeable mate) { return PackBehavior.child(this); }

    @Override public boolean isBreedingItem(@Nonnull ItemStack stack) { return PackBehavior.holds(PackBehavior.type(this).breedingItems, stack); }

    @Override public boolean processInteract(EntityPlayer player, @Nonnull EnumHand hand) {
        ItemStack stack = player.getHeldItem(hand);
        EntityTypeDef type = PackBehavior.type(this);
        if (isTamed() || !PackBehavior.holds(type.tamingItems, stack)) { return super.processInteract(player, hand); }
        if (world.isRemote) { return true; }
        if (!player.capabilities.isCreativeMode) { stack.shrink(1); }
        boolean tamed = rand.nextFloat() < type.tamingChance && !ForgeEventFactory.onAnimalTame(this, player);
        if (tamed) {
            setTamedBy(player);
            navigator.clearPath();
            setAttackTarget(null);
        }
        playTameEffect(tamed);
        world.setEntityState(this, (byte) (tamed ? 7 : 6));
        return true;
    }
}
