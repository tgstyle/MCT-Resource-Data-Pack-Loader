package mctmods.resourcedatapackloader.mixin.world.item;

import mctmods.resourcedatapackloader.common.blocks.ContentOverrides;
import mctmods.resourcedatapackloader.common.items.RarityRules;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemTraitsDef;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.serialization.DataResult;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemStack.class) public abstract class ItemStackMixin {
    @WrapOperation(method = "validateStrict(Lnet/minecraft/world/item/ItemStack;)Lcom/mojang/serialization/DataResult;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;validateComponents(Lnet/minecraft/core/component/DataComponentMap;)Lcom/mojang/serialization/DataResult;")) private static DataResult<?> rdpl$stackDamageable(DataComponentMap components, Operation<DataResult<?>> original, @Local(argsOnly = true, name = "itemStack") ItemStack itemStack) { return original.call(ContentOverrides.validating(itemStack.getItem(), components)); }

    @ModifyReturnValue(method = "getRarity()Lnet/minecraft/world/item/Rarity;", at = @At("RETURN")) private Rarity rdpl$rarityWhen(Rarity rarity) {
        ItemStack stack = (ItemStack) (Object) this;
        ItemTraitsDef.RarityRule rule = RarityRules.matched(stack);
        if (rule != null) { return rule.rarity(); }
        return RarityRules.plain(stack.getItem()) ? stack.getOrDefault(DataComponents.RARITY, Rarity.COMMON) : rarity;
    }

    @ModifyReturnValue(method = "getItemName()Lnet/minecraft/network/chat/Component;", at = @At("RETURN")) private Component rdpl$rarityColor(Component name) {
        ItemStack stack = (ItemStack) (Object) this;
        TextColor color = RarityRules.color(stack);
        return color == null || stack.hasNonDefault(DataComponents.ITEM_NAME) && name.getStyle().getColor() != null ? name : name.copy().withStyle(style -> style.withColor(color));
    }

    @ModifyReturnValue(method = "getHoverName()Lnet/minecraft/network/chat/Component;", at = @At("RETURN")) private Component rdpl$renamedColor(Component name) {
        ItemStack stack = (ItemStack) (Object) this;
        TextColor color = RarityRules.color(stack);
        return color == null || name.getStyle().getColor() != null || stack.getCustomName() == null ? name : name.copy().withStyle(style -> style.withColor(color));
    }
}
