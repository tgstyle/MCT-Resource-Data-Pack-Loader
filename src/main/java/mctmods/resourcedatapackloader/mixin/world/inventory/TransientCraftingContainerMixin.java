package mctmods.resourcedatapackloader.mixin.world.inventory;

import mctmods.resourcedatapackloader.common.recipes.CraftRules;

import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.TransientCraftingContainer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TransientCraftingContainer.class) public abstract class TransientCraftingContainerMixin {
    @Shadow @Final private AbstractContainerMenu menu;
    @Unique private int rdpl$judged;

    @Inject(method = "setItem(ILnet/minecraft/world/item/ItemStack;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/AbstractContainerMenu;slotsChanged(Lnet/minecraft/world/Container;)V"), require = 1) private void rdpl$noteSet(int slot, ItemStack itemStack, CallbackInfo ci) {
        if (CraftRules.judgesInputs()) { rdpl$judged = rdpl$counts(); }
    }

    @Inject(method = "removeItem(II)Lnet/minecraft/world/item/ItemStack;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/AbstractContainerMenu;slotsChanged(Lnet/minecraft/world/Container;)V"), require = 1) private void rdpl$noteTake(int slot, int count, CallbackInfoReturnable<ItemStack> cir) {
        if (CraftRules.judgesInputs()) { rdpl$judged = rdpl$counts(); }
    }

    @Inject(method = "setChanged()V", at = @At("HEAD"), require = 1) private void rdpl$judgeResized(CallbackInfo ci) {
        if (!CraftRules.judgesInputs() || menu == null) { return; }
        int counts = rdpl$counts();
        if (counts == rdpl$judged) { return; }
        rdpl$judged = counts;
        menu.slotsChanged((TransientCraftingContainer) (Object) this);
    }

    @Unique private int rdpl$counts() {
        TransientCraftingContainer grid = (TransientCraftingContainer) (Object) this;
        int counts = 1;
        for (int slot = 0; slot < grid.getContainerSize(); slot++) { counts = 31 * counts + grid.getItem(slot).getCount(); }
        return counts;
    }
}
