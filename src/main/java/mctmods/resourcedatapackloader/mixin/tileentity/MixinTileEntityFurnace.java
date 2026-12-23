package mctmods.resourcedatapackloader.mixin.tileentity;

import mctmods.resourcedatapackloader.common.recipes.FurnaceConversions;
import mctmods.resourcedatapackloader.common.recipes.FurnaceTimes;

import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TileEntityFurnace.class) public abstract class MixinTileEntityFurnace {
    @Shadow private NonNullList<ItemStack> furnaceItemStacks;
    @Unique private ItemStack rdpl$fuel;
    @Unique private ItemStack rdpl$leaves;

    @Inject(method = "getCookTime(Lnet/minecraft/item/ItemStack;)I", at = @At("HEAD"), cancellable = true) private void rdpl$cookTime(ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        TileEntity tile = (TileEntity) (Object) this;
        World world = tile.getWorld();
        if (world != null && world.isRemote) { return; }
        int time = FurnaceTimes.of(stack);
        if (time != FurnaceTimes.VANILLA) { cir.setReturnValue(time); }
    }

    @Inject(method = "smeltItem()V", at = @At("HEAD")) private void rdpl$findConversion(CallbackInfo ci) {
        rdpl$fuel = furnaceItemStacks.get(1);
        rdpl$leaves = rdpl$fuel.isEmpty() ? null : FurnaceConversions.leaves(furnaceItemStacks.get(0), rdpl$fuel);
    }

    @Inject(method = "smeltItem()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;shrink(I)V")) private void rdpl$convertFuel(CallbackInfo ci) {
        if (rdpl$leaves != null && furnaceItemStacks.get(1) == rdpl$fuel) { furnaceItemStacks.set(1, rdpl$leaves); }
    }

    @Inject(method = "smeltItem()V", at = @At("RETURN")) private void rdpl$clearConversion(CallbackInfo ci) {
        rdpl$fuel = null;
        rdpl$leaves = null;
    }
}
