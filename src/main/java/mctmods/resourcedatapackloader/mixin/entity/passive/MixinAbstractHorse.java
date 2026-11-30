package mctmods.resourcedatapackloader.mixin.entity.passive;

import mctmods.resourcedatapackloader.common.entities.ContentBreeding;

import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.entity.passive.EntityLlama;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({AbstractHorse.class, EntityLlama.class}) public abstract class MixinAbstractHorse {
    @Inject(method = "handleEating", at = @At("HEAD"), cancellable = true) private void rdpl$food(EntityPlayer player, ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        AbstractHorse horse = (AbstractHorse) (Object) this;
        if (horse.isTame() && horse.getGrowingAge() == 0 && !horse.isInLove() && ContentBreeding.accepts(horse, stack)) {
            horse.setInLove(player);
            cir.setReturnValue(true);
        }
    }
}
