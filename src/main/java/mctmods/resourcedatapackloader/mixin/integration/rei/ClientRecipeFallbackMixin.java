package mctmods.resourcedatapackloader.mixin.integration.rei;

import mctmods.resourcedatapackloader.client.util.ClientViewerHides;

import com.llamalad7.mixinextras.sugar.Local;
import java.util.List;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.display.RecipeDisplayEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo @Mixin(targets = "me.shedaniel.rei.impl.client.registry.display.ClientRecipeFallback", remap = false) public abstract class ClientRecipeFallbackMixin {
    @Inject(method = "loadLocalRecipeDisplays(Lnet/minecraft/core/RegistryAccess;Lnet/minecraft/world/flag/FeatureFlagSet;)Ljava/util/List;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/crafting/RecipeManager;finalizeRecipeLoading(Lnet/minecraft/world/flag/FeatureFlagSet;)V", shift = At.Shift.AFTER)) private static void rdpl$mapLocalDisplays(RegistryAccess registryAccess, FeatureFlagSet enabledFeatures, CallbackInfoReturnable<List<RecipeDisplayEntry>> cir, @Local RecipeManager recipeManager) { ClientViewerHides.local(recipeManager); }
}
