package mctmods.resourcedatapackloader.mixin.integration.betterf3;

import mctmods.resourcedatapackloader.core.integration.betterf3.DebugTextModule;

import com.worador.f3hud.InfoModule;
import java.util.List;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SuppressWarnings("public-target") @Mixin(targets = "com.worador.f3hud.ModuleRegistry", remap = false) public abstract class MixinModuleRegistry {
    @Shadow @Final private static List<InfoModule> LEFT;
    @Shadow @Final private static List<InfoModule> RIGHT;

    @Inject(method = "init", at = @At("TAIL"), remap = false) private static void rdpl$debugText(CallbackInfo ci) { DebugTextModule.addTo(LEFT, RIGHT); }
}
