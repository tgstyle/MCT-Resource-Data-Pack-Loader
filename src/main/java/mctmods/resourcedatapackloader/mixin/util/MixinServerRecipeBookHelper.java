package mctmods.resourcedatapackloader.mixin.util;

import mctmods.resourcedatapackloader.common.recipes.CraftRules;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ServerRecipeBookHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerRecipeBookHelper.class) public abstract class MixinServerRecipeBookHelper {
    @Shadow private InventoryCrafting field_194336_g;

    @Inject(method = "func_194327_a", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/InventoryPlayer;markDirty()V"), require = 1) private void rdpl$judgePlaced(EntityPlayerMP p_194327_1_, IRecipe p_194327_2_, boolean p_194327_3_, CallbackInfo ci) {
        if (CraftRules.judgesInputs()) { field_194336_g.markDirty(); }
    }
}
