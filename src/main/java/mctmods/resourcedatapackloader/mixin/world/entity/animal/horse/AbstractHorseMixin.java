package mctmods.resourcedatapackloader.mixin.world.entity.animal.horse;

import mctmods.resourcedatapackloader.common.entities.ContentBreeding;

import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({AbstractHorse.class, Llama.class}) public abstract class AbstractHorseMixin {
    @Inject(method = "handleEating(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)Z", at = @At("HEAD"), cancellable = true) private void rdpl$food(Player player, ItemStack itemStack, CallbackInfoReturnable<Boolean> cir) {
        AbstractHorse horse = (AbstractHorse) (Object) this;
        if (horse.isTamed() && horse.getAge() == 0 && !horse.isInLove() && ContentBreeding.accepts(horse, itemStack)) {
            horse.setInLove(player);
            cir.setReturnValue(true);
        }
    }
}
