package mctmods.resourcedatapackloader.mixin.world.item;

import mctmods.resourcedatapackloader.common.items.ItemTraits;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class) public abstract class ItemStackMixin {
    @Inject(method = "getRarity", at = @At("HEAD"), cancellable = true) private void rdpl$rarity(CallbackInfoReturnable<Rarity> cir) {
        Rarity rarity = ItemTraits.rarity((ItemStack) (Object) this);
        if (rarity != null) { cir.setReturnValue(rarity); }
    }

    @Inject(method = "hasFoil", at = @At("RETURN"), cancellable = true) private void rdpl$glint(CallbackInfoReturnable<Boolean> cir) {
        Boolean glint = ItemTraits.glint(((ItemStack) (Object) this).getItem());
        if (glint != null) { cir.setReturnValue(glint); }
    }
}
