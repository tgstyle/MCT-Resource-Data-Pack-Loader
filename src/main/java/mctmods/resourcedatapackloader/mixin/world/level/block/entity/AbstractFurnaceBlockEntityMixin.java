package mctmods.resourcedatapackloader.mixin.world.level.block.entity;

import mctmods.resourcedatapackloader.common.blocks.ContentOverrides;
import mctmods.resourcedatapackloader.common.recipes.FurnaceConversions;
import mctmods.resourcedatapackloader.common.recipes.FurnaceRecipes;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import javax.annotation.Nullable;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.FurnaceBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractFurnaceBlockEntity.class) public abstract class AbstractFurnaceBlockEntityMixin {
    @ModifyReturnValue(method = "getTotalCookTime(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/level/block/entity/AbstractFurnaceBlockEntity;)I", at = @At("RETURN")) private static int rdpl$itemTime(int time, Level level, AbstractFurnaceBlockEntity blockEntity) {
        if (level.isClientSide || !(blockEntity instanceof FurnaceBlockEntity)) { return time; }
        return FurnaceRecipes.time(blockEntity.getItem(0), time);
    }

    @WrapOperation(method = "serverTick(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/entity/AbstractFurnaceBlockEntity;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;hasCraftingRemainingItem()Z")) private static boolean rdpl$fuelRemainder(ItemStack fuel, Operation<Boolean> original) {
        return original.call(fuel) && ContentOverrides.remainderTakesSlot(fuel);
    }

    @Inject(method = "burn(Lnet/minecraft/core/RegistryAccess;Lnet/minecraft/world/item/crafting/RecipeHolder;Lnet/minecraft/core/NonNullList;ILnet/minecraft/world/level/block/entity/AbstractFurnaceBlockEntity;)Z", at = @At("HEAD")) private static void rdpl$findConversion(RegistryAccess registryAccess, @Nullable RecipeHolder<?> recipe, NonNullList<ItemStack> inventory, int maxStackSize, AbstractFurnaceBlockEntity furnace, CallbackInfoReturnable<Boolean> cir, @Share("rdpl$fuel") LocalRef<ItemStack> fuel, @Share("rdpl$leaves") LocalRef<ItemStack> leaves) {
        ItemStack held = inventory.get(1);
        fuel.set(held);
        leaves.set(held.isEmpty() ? null : FurnaceConversions.leaves(inventory.get(0), held));
    }

    @WrapOperation(method = "burn(Lnet/minecraft/core/RegistryAccess;Lnet/minecraft/world/item/crafting/RecipeHolder;Lnet/minecraft/core/NonNullList;ILnet/minecraft/world/level/block/entity/AbstractFurnaceBlockEntity;)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;shrink(I)V")) private static void rdpl$convertFuel(ItemStack smelted, int decrement, Operation<Void> original, @Local(argsOnly = true) NonNullList<ItemStack> inventory, @Share("rdpl$fuel") LocalRef<ItemStack> fuel, @Share("rdpl$leaves") LocalRef<ItemStack> leaves) {
        ItemStack left = leaves.get();
        if (left != null && inventory.get(1) == fuel.get()) { inventory.set(1, left); }
        original.call(smelted, decrement);
    }
}
