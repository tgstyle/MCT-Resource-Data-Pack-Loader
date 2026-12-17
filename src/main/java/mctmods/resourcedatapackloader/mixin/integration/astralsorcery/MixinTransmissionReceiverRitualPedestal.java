package mctmods.resourcedatapackloader.mixin.integration.astralsorcery;

import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo @Mixin(targets = "hellfirepvp.astralsorcery.common.tile.TileRitualPedestal$TransmissionReceiverRitualPedestal", remap = false) public abstract class MixinTransmissionReceiverRitualPedestal {
    @Shadow private double collectionChannelBuffer;

    @Inject(method = "doMainEffect(Lnet/minecraft/world/World;Lhellfirepvp/astralsorcery/common/constellation/effect/ConstellationEffect;Lhellfirepvp/astralsorcery/common/constellation/IMinorConstellation;)V", at = @At("HEAD"), cancellable = true, remap = false) private void rdpl$skipWithoutEffect(World world, @Coerce Object ce, @Coerce Object trait, CallbackInfo info) {
        if (ce == null) {
            this.collectionChannelBuffer = 0.0;
            info.cancel();
        }
    }
}
