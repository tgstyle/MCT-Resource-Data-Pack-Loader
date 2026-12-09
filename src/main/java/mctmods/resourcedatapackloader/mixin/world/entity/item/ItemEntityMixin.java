package mctmods.resourcedatapackloader.mixin.world.entity.item;

import mctmods.resourcedatapackloader.common.entities.behavior.ContentEntityTicks;
import mctmods.resourcedatapackloader.common.environment.ContentPhysics;
import mctmods.resourcedatapackloader.common.items.ItemWorldConversions;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemEntity.class) public abstract class ItemEntityMixin {
    @Inject(method = "tick", at = @At("HEAD"), cancellable = true) private void rdpl$slowTick(CallbackInfo ci) {
        ItemEntity self = (ItemEntity) (Object) this;
        ItemWorldConversions.tick(self);
        if (!ContentEntityTicks.slowedNow(self)) { return; }
        if (self.age != Short.MIN_VALUE) { self.age++; }
        ci.cancel();
    }

    @ModifyConstant(method = "tick", constant = @Constant(doubleValue = -0.04D)) private double rdpl$worldGravity(double vanilla) { return ContentPhysics.scaledFall((Entity) (Object) this, vanilla); }

    @Inject(method = "hurt(Lnet/minecraft/world/damagesource/DamageSource;F)Z", at = @At("HEAD"), cancellable = true) private void rdpl$burnConversion(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (ItemWorldConversions.sparedByFire((ItemEntity) (Object) this, source)) { cir.setReturnValue(false); }
    }
}
