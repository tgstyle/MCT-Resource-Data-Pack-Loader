package mctmods.resourcedatapackloader.mixin.world.inventory;

import mctmods.resourcedatapackloader.common.recipes.RecipeRemainders;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.NonNullList;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ResultSlot.class) public abstract class ResultSlotMixin {
    @Shadow @Final private CraftingContainer craftSlots;

    @WrapOperation(method = "onTake(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/item/ItemStack;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/ResultSlot;getRemainingItems(Lnet/minecraft/world/item/crafting/CraftingInput;Lnet/minecraft/world/level/Level;)Lnet/minecraft/core/NonNullList;")) private NonNullList<ItemStack> rdpl$onGrid(ResultSlot slot, CraftingInput input, Level level, Operation<NonNullList<ItemStack>> original, @Local CraftingInput.Positioned positioned) {
        return RecipeRemainders.onGrid(positioned.left(), positioned.top(), craftSlots.getWidth(), craftSlots.getContainerSize(), () -> original.call(slot, input, level));
    }

    @Inject(method = "getRemainingItems(Lnet/minecraft/world/item/crafting/CraftingInput;Lnet/minecraft/world/level/Level;)Lnet/minecraft/core/NonNullList;", at = @At("RETURN")) private void rdpl$leaveReturns(CraftingInput input, Level level, CallbackInfoReturnable<NonNullList<ItemStack>> cir) {
        if (!(level instanceof ServerLevel server) || RecipeRemainders.noneMarked()) { return; }
        server.recipeAccess().getRecipeFor(RecipeType.CRAFTING, input, server).ifPresent(holder -> RecipeRemainders.leaveReturns(holder.id().identifier(), input, cir.getReturnValue()));
    }
}
