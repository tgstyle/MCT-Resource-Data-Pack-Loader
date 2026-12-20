package mctmods.resourcedatapackloader.mixin.integration.draconicevolution;

import mctmods.resourcedatapackloader.core.integration.draconic.EnergyCoreEdits;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo @Mixin(targets = "com.brandon3055.draconicevolution.world.EnergyCoreStructure", remap = false) public abstract class MixinEnergyCoreStructure {
    @Inject(method = "initialize", at = @At("RETURN"), remap = false) private void rdpl$edit(CallbackInfoReturnable<Object> cir) { EnergyCoreEdits.track(this); }
}
