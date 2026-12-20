package mctmods.resourcedatapackloader.mixin.integration.extrautils2;

import mctmods.resourcedatapackloader.core.integration.extrautils2.Exu2BasePower;

import java.util.Collection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo @Mixin(targets = "com.rwtema.extrautils2.tile.TilePassiveGenerator", remap = false) public abstract class MixinTilePassiveGenerator {
    @Shadow(remap = false) public abstract Collection<?> getTypes();

    @Inject(method = "getPower()F", at = @At("RETURN"), cancellable = true, remap = false) private void rdpl$scaleBasePower(CallbackInfoReturnable<Float> cir) {
        float scale = Exu2BasePower.scale(getTypes());
        if (scale != 1.0F) { cir.setReturnValue(cir.getReturnValue() * scale); }
    }
}
