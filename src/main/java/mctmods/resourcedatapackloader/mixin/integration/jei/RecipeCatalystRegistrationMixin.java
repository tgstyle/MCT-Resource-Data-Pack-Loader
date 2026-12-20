package mctmods.resourcedatapackloader.mixin.integration.jei;

import mctmods.resourcedatapackloader.core.integration.jei.JEICatalystRemovals;

import com.google.common.collect.ImmutableListMultimap;
import java.util.function.Consumer;
import mezz.jei.api.gui.builder.IIngredientAcceptor;
import mezz.jei.api.recipe.types.IRecipeType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo @Mixin(targets = "mezz.jei.library.load.registration.RecipeCatalystRegistration", remap = false) public abstract class RecipeCatalystRegistrationMixin {
    @Inject(method = "getCraftingStations()Lcom/google/common/collect/ImmutableListMultimap;", at = @At("RETURN"), cancellable = true, require = 0) private void rdpl$removeCatalysts(CallbackInfoReturnable<ImmutableListMultimap<IRecipeType<?>, Consumer<IIngredientAcceptor<?>>>> cir) { cir.setReturnValue(JEICatalystRemovals.filter(cir.getReturnValue())); }
}
