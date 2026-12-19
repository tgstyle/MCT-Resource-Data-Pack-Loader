package mctmods.resourcedatapackloader.mixin.integration.horsepower;

import mctmods.resourcedatapackloader.common.recipes.bridge.RecipeBridges;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo @Mixin(targets = "se.gory_moon.horsepower.recipes.HPRecipes", remap = false) public abstract class MixinHPRecipes {
    @Inject(method = "reloadRecipes(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", at = @At("TAIL"), remap = false) private void rdpl$reapplyBridges(CallbackInfo ci) { RecipeBridges.reapplyFor("horsepower"); }
}
