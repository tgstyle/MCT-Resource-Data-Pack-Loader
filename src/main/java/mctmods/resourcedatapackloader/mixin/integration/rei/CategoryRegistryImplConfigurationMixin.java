package mctmods.resourcedatapackloader.mixin.integration.rei;

import mctmods.resourcedatapackloader.core.integration.rei.REICatalystRemovals;

import java.util.List;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo @Mixin(targets = "me.shedaniel.rei.impl.client.registry.category.CategoryRegistryImpl$Configuration", remap = false) public abstract class CategoryRegistryImplConfigurationMixin {
    @Shadow public abstract CategoryIdentifier<?> getCategoryIdentifier();

    @Inject(method = "getWorkstations()Ljava/util/List;", at = @At("RETURN"), cancellable = true, require = 0) private void rdpl$removeWorkstations(CallbackInfoReturnable<List<EntryIngredient>> cir) { cir.setReturnValue(REICatalystRemovals.filter(this.getCategoryIdentifier(), cir.getReturnValue())); }
}
