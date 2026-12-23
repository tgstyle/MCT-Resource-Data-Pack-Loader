package mctmods.resourcedatapackloader.mixin.world.level.block.entity;

import mctmods.resourcedatapackloader.common.blocks.ContentOverrides;
import mctmods.resourcedatapackloader.common.recipes.FurnaceConversions;
import mctmods.resourcedatapackloader.common.recipes.FurnaceRecipes;

import javax.annotation.Nullable;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.FurnaceBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractFurnaceBlockEntity.class) public abstract class AbstractFurnaceBlockEntityMixin {
    @Shadow protected NonNullList<ItemStack> items;
    @Unique @Nullable private ItemStack rdpl$fuel;
    @Unique @Nullable private ItemStack rdpl$leaves;

    @Inject(method = "getTotalCookTime(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/level/block/entity/AbstractFurnaceBlockEntity;)I", at = @At("RETURN"), cancellable = true) private static void rdpl$itemTime(Level level, AbstractFurnaceBlockEntity blockEntity, CallbackInfoReturnable<Integer> cir) {
        if (level.isClientSide || !(blockEntity instanceof FurnaceBlockEntity)) { return; }
        cir.setReturnValue(FurnaceRecipes.time(blockEntity.getItem(0), cir.getReturnValue()));
    }

    @Redirect(method = "serverTick(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/entity/AbstractFurnaceBlockEntity;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;hasCraftingRemainingItem()Z", remap = false)) private static boolean rdpl$fuelRemainder(ItemStack fuel) {
        return fuel.hasCraftingRemainingItem() && ContentOverrides.remainderTakesSlot(fuel);
    }

    @Inject(method = "burn(Lnet/minecraft/core/RegistryAccess;Lnet/minecraft/world/item/crafting/Recipe;Lnet/minecraft/core/NonNullList;I)Z", at = @At("HEAD")) private void rdpl$findConversion(CallbackInfoReturnable<Boolean> cir) {
        rdpl$fuel = items.get(1);
        rdpl$leaves = rdpl$fuel.isEmpty() ? null : FurnaceConversions.leaves(items.get(0), rdpl$fuel);
    }

    @Inject(method = "burn(Lnet/minecraft/core/RegistryAccess;Lnet/minecraft/world/item/crafting/Recipe;Lnet/minecraft/core/NonNullList;I)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;shrink(I)V")) private void rdpl$convertFuel(CallbackInfoReturnable<Boolean> cir) {
        if (rdpl$leaves != null && items.get(1) == rdpl$fuel) { items.set(1, rdpl$leaves); }
    }

    @Inject(method = "burn(Lnet/minecraft/core/RegistryAccess;Lnet/minecraft/world/item/crafting/Recipe;Lnet/minecraft/core/NonNullList;I)Z", at = @At("RETURN")) private void rdpl$clearConversion(CallbackInfoReturnable<Boolean> cir) {
        rdpl$fuel = null;
        rdpl$leaves = null;
    }
}
