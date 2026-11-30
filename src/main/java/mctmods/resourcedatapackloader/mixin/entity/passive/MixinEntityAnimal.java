package mctmods.resourcedatapackloader.mixin.entity.passive;

import mctmods.resourcedatapackloader.common.entities.ContentBreeding;

import net.minecraft.entity.monster.EntityPolarBear;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({EntityAnimal.class, EntityPig.class, EntityChicken.class, EntityRabbit.class, EntityWolf.class, EntityOcelot.class, EntityPolarBear.class}) public abstract class MixinEntityAnimal {
    @Inject(method = "isBreedingItem", at = @At("RETURN"), cancellable = true) private void rdpl$food(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (ContentBreeding.accepts((EntityAnimal) (Object) this, stack)) { cir.setReturnValue(true); }
    }
}
