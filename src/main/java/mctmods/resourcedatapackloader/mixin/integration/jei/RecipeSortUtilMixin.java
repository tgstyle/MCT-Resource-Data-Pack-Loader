package mctmods.resourcedatapackloader.mixin.integration.jei;

import mctmods.resourcedatapackloader.core.integration.jei.JEICategoryOrder;

import java.util.List;
import mezz.jei.api.recipe.category.IRecipeCategory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo @Mixin(targets = "mezz.jei.gui.recipes.RecipeSortUtil", remap = false) public abstract class RecipeSortUtilMixin {
    @Inject(method = "sortRecipeCategories(Ljava/util/List;Lmezz/jei/common/transfer/RecipeTransferService;)Ljava/util/List;", at = @At("RETURN"), cancellable = true, require = 0) private static void rdpl$listedFirst(List<IRecipeCategory<?>> recipeCategories, @Coerce Object recipeTransferService, CallbackInfoReturnable<List<IRecipeCategory<?>>> cir) { cir.setReturnValue(JEICategoryOrder.reorder(cir.getReturnValue())); }
}
