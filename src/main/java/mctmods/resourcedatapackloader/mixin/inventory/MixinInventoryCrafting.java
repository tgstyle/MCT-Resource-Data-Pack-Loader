package mctmods.resourcedatapackloader.mixin.inventory;

import mctmods.resourcedatapackloader.common.recipes.CraftRules;

import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(InventoryCrafting.class) public abstract class MixinInventoryCrafting {
    @Shadow @Final private Container eventHandler;
    @Unique private int rdpl$judged;

    @Inject(method = "setInventorySlotContents", at = @At(value = "INVOKE", target = "Lnet/minecraft/inventory/Container;onCraftMatrixChanged(Lnet/minecraft/inventory/IInventory;)V"), require = 1) private void rdpl$noteSet(int index, ItemStack stack, CallbackInfo ci) {
        if (CraftRules.judgesInputs()) { rdpl$judged = rdpl$counts(); }
    }

    @Inject(method = "decrStackSize", at = @At(value = "INVOKE", target = "Lnet/minecraft/inventory/Container;onCraftMatrixChanged(Lnet/minecraft/inventory/IInventory;)V"), require = 1) private void rdpl$noteTake(int index, int count, CallbackInfoReturnable<ItemStack> cir) {
        if (CraftRules.judgesInputs()) { rdpl$judged = rdpl$counts(); }
    }

    @Inject(method = "markDirty", at = @At("HEAD"), require = 1) private void rdpl$judgeResized(CallbackInfo ci) {
        if (!CraftRules.judgesInputs() || eventHandler == null) { return; }
        int counts = rdpl$counts();
        if (counts == rdpl$judged) { return; }
        rdpl$judged = counts;
        eventHandler.onCraftMatrixChanged((InventoryCrafting) (Object) this);
    }

    @Unique private int rdpl$counts() {
        InventoryCrafting grid = (InventoryCrafting) (Object) this;
        int counts = 1;
        for (int slot = 0; slot < grid.getSizeInventory(); slot++) { counts = 31 * counts + grid.getStackInSlot(slot).getCount(); }
        return counts;
    }
}
