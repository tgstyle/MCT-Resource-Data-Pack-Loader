package mctmods.resourcedatapackloader.mixin.integration.extraplanets;

import mctmods.resourcedatapackloader.common.gates.RocketFlights;
import mctmods.resourcedatapackloader.common.items.RocketCargo;

import com.mjr.extraplanets.api.prefabs.entity.EntityElectricAutoRocket;
import com.mjr.extraplanets.api.prefabs.entity.EntityElectricSpaceshipBase;
import micdoodle8.mods.galacticraft.api.entity.ICargoEntity.EnumCargoLoadingState;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = EntityElectricAutoRocket.class, remap = false) public class MixinEntityElectricAutoRocket {
    @Inject(method = "addCargo(Lnet/minecraft/item/ItemStack;Z)Lmicdoodle8/mods/galacticraft/api/entity/ICargoEntity$EnumCargoLoadingState;", at = @At("HEAD"), cancellable = true) private void rdpl$packCargoFilter(ItemStack stack, boolean doAdd, CallbackInfoReturnable<EnumCargoLoadingState> cir) {
        if (RocketCargo.refuses(this, stack)) { cir.setReturnValue(EnumCargoLoadingState.FULL); }
    }

    @Inject(method = "igniteWithResult()Z", at = @At("HEAD"), cancellable = true) private void rdpl$packRequiredPayload(CallbackInfoReturnable<Boolean> cir) {
        if (RocketCargo.grounded((Entity) (Object) this)) { cir.setReturnValue(false); }
    }

    @Unique private boolean rdpl$arriving;

    @Inject(method = "landEntity(Lnet/minecraft/util/math/BlockPos;)V", at = @At("HEAD")) private void rdpl$noteArrival(BlockPos pos, CallbackInfo ci) {
        rdpl$arriving = ((EntityElectricSpaceshipBase) (Object) this).launchPhase == EntityElectricSpaceshipBase.EnumLaunchPhase.LANDING.ordinal();
    }

    @Inject(method = "landEntity(Lnet/minecraft/util/math/BlockPos;)V", at = @At(value = "INVOKE", target = "Lcom/mjr/extraplanets/api/prefabs/entity/EntityElectricAutoRocket;onRocketLand(Lnet/minecraft/util/math/BlockPos;)V", shift = At.Shift.AFTER)) private void rdpl$landed(BlockPos pos, CallbackInfo ci) {
        if (rdpl$arriving) { RocketFlights.landed((Entity) (Object) this); }
    }
}
