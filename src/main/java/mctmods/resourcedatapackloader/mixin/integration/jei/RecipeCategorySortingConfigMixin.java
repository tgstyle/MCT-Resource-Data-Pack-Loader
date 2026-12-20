package mctmods.resourcedatapackloader.mixin.integration.jei;

import mctmods.resourcedatapackloader.core.integration.jei.JEICategoryOrder;

import java.util.Collection;
import java.util.Comparator;
import mezz.jei.api.recipe.types.IRecipeType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo @Mixin(targets = "mezz.jei.library.config.RecipeCategorySortingConfig", remap = false) public abstract class RecipeCategorySortingConfigMixin {
    @Inject(method = "getComparator(Ljava/util/Collection;)Ljava/util/Comparator;", at = @At("RETURN"), cancellable = true, require = 0) private static void rdpl$listedFirst(Collection<IRecipeType<?>> recipeTypes, CallbackInfoReturnable<Comparator<IRecipeType<?>>> cir) { cir.setReturnValue(JEICategoryOrder.wrap(cir.getReturnValue())); }
}
