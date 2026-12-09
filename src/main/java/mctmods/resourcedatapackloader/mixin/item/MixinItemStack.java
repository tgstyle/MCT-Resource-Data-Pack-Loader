package mctmods.resourcedatapackloader.mixin.item;

import mctmods.resourcedatapackloader.common.items.ItemModifiers;

import com.google.common.collect.Multimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class) public abstract class MixinItemStack {
    @Inject(method = "getAttributeModifiers", at = @At("RETURN"), cancellable = true) private void rdpl$itemAttributes(EntityEquipmentSlot equipmentSlot, CallbackInfoReturnable<Multimap<String, AttributeModifier>> cir) {
        Multimap<String, AttributeModifier> added = ItemModifiers.attributes((ItemStack) (Object) this, equipmentSlot, cir.getReturnValue());
        if (added != null) { cir.setReturnValue(added); }
    }
}
