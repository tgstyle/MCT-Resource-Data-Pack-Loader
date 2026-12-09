package mctmods.resourcedatapackloader.mixin.entity.item;

import mctmods.resourcedatapackloader.common.environment.ContentPhysics;
import mctmods.resourcedatapackloader.common.items.ItemWorldConversions;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityItem.class) public abstract class MixinEntityItem extends Entity {
    @Unique private int rdpl$fluidTicks;

    public MixinEntityItem(World worldIn) { super(worldIn); }

    @ModifyConstant(method = "onUpdate", constant = @Constant(doubleValue = 0.03999999910593033D), require = 0, expect = 0) private double rdpl$worldGravity(double base) { return ContentPhysics.gravity(world, base); }

    @Inject(method = "onUpdate", at = @At("HEAD")) private void rdpl$inFluid(CallbackInfo ci) { rdpl$fluidTicks = ItemWorldConversions.fluidTicks((EntityItem) (Object) this, rdpl$fluidTicks); }

    @Inject(method = "attackEntityFrom", at = @At("HEAD"), cancellable = true) private void rdpl$burn(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (ItemWorldConversions.fireSpared((EntityItem) (Object) this, source) || source.isFireDamage() && isImmuneToFire()) { cir.setReturnValue(false); }
    }
}
