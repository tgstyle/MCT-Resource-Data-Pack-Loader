package mctmods.resourcedatapackloader.mixin.client.item;

import mctmods.resourcedatapackloader.common.items.ItemTraits;

import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class) public abstract class MixinItemStack {
    @Inject(method = "hasEffect()Z", at = @At("HEAD"), cancellable = true) private void rdpl$glint(CallbackInfoReturnable<Boolean> cir) {
        Boolean glint = ItemTraits.glint(((ItemStack) (Object) this).getItem());
        if (glint != null) { cir.setReturnValue(glint); }
    }
}
