package mctmods.resourcedatapackloader.mixin.world.level.block.entity;

import mctmods.resourcedatapackloader.common.recipes.FurnaceConversions;
import mctmods.resourcedatapackloader.common.recipes.FurnaceRecipes;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import net.minecraft.core.NonNullList;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.FurnaceBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractFurnaceBlockEntity.class) public abstract class AbstractFurnaceBlockEntityMixin {
    @ModifyReturnValue(method = "getTotalCookTime(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/level/block/entity/AbstractFurnaceBlockEntity;)I", at = @At("RETURN")) private static int rdpl$itemTime(int time, ServerLevel level, AbstractFurnaceBlockEntity entity) { return rdpl$time(entity, time); }

    @ModifyExpressionValue(method = "serverTick(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/entity/AbstractFurnaceBlockEntity;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/crafting/AbstractCookingRecipe;cookingTime()I")) private static int rdpl$finishTime(int time, @Local(argsOnly = true) AbstractFurnaceBlockEntity furnace) { return rdpl$time(furnace, time); }

    @Unique private static int rdpl$time(AbstractFurnaceBlockEntity furnace, int time) { return furnace instanceof FurnaceBlockEntity ? FurnaceRecipes.time(furnace.getItem(0), time) : time; }

    @Inject(method = "burn(Lnet/minecraft/core/NonNullList;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)V", at = @At("HEAD")) private static void rdpl$findConversion(NonNullList<ItemStack> items, ItemStack inputItemStack, ItemStack result, CallbackInfo ci, @Share("rdpl$fuel") LocalRef<ItemStack> fuel, @Share("rdpl$leaves") LocalRef<ItemStack> leaves) {
        ItemStack held = items.get(1);
        fuel.set(held);
        leaves.set(held.isEmpty() ? null : FurnaceConversions.leaves(inputItemStack, held));
    }

    @WrapOperation(method = "burn(Lnet/minecraft/core/NonNullList;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;shrink(I)V")) private static void rdpl$convertFuel(ItemStack smelted, int amount, Operation<Void> original, @Local(argsOnly = true) NonNullList<ItemStack> items, @Share("rdpl$fuel") LocalRef<ItemStack> fuel, @Share("rdpl$leaves") LocalRef<ItemStack> leaves) {
        ItemStack left = leaves.get();
        if (left != null && items.get(1) == fuel.get()) { items.set(1, left); }
        original.call(smelted, amount);
    }
}
