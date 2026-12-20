package mctmods.resourcedatapackloader.mixin.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.integration.astralsorcery.AstralInfusionTuning;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo @Mixin(targets = "hellfirepvp.astralsorcery.common.crafting.infusion.AbstractInfusionRecipe", remap = false) public abstract class MixinAbstractInfusionRecipe implements AstralInfusionTuning {
    @Shadow private boolean consumeMultiple;
    @Unique private int rdpl$craftTicks;

    @Inject(method = "craftingTickTime()I", at = @At("HEAD"), cancellable = true, remap = false) private void rdpl$overrideTicks(CallbackInfoReturnable<Integer> info) {
        if (this.rdpl$craftTicks > 0) {
            info.setReturnValue(this.rdpl$craftTicks);
        }
    }

    @Override public void rdpl$craftTicks(int ticks) {
        this.rdpl$craftTicks = ticks;
    }

    @Override public void rdpl$consumeMultiple(boolean consume) {
        this.consumeMultiple = consume;
    }
}
