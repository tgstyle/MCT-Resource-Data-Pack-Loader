package mctmods.resourcedatapackloader.mixin.world.item;

import mctmods.resourcedatapackloader.common.blocks.ContentOverrides;
import mctmods.resourcedatapackloader.common.items.RarityRules;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemTraitsDef;

import java.util.Objects;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.serialization.DataResult;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.Unit;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemStack.class) public abstract class ItemStackMixin {
    @WrapOperation(method = "validateStrict", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;validateComponents(Lnet/minecraft/core/component/DataComponentMap;)Lcom/mojang/serialization/DataResult;")) private static DataResult<Unit> rdpl$stackDamageable(DataComponentMap components, Operation<DataResult<Unit>> original, @Local(argsOnly = true) ItemStack stack) { return original.call(ContentOverrides.validating(stack.getItem(), components)); }

    @ModifyReturnValue(method = "getRarity()Lnet/minecraft/world/item/Rarity;", at = @At("RETURN")) private Rarity rdpl$rarityWhen(Rarity rarity) {
        ItemStack stack = (ItemStack) (Object) this;
        ItemTraitsDef.RarityRule rule = RarityRules.matched(stack);
        if (rule != null) { return rule.rarity(); }
        return RarityRules.plain(stack.getItem()) ? stack.getOrDefault(DataComponents.RARITY, Rarity.COMMON) : rarity;
    }

    @ModifyReturnValue(method = "getHoverName()Lnet/minecraft/network/chat/Component;", at = @At("RETURN")) private Component rdpl$rarityColor(Component name) {
        ItemStack stack = (ItemStack) (Object) this;
        TextColor color = RarityRules.color(stack);
        if (color == null || name.getStyle().getColor() != null && (stack.has(DataComponents.CUSTOM_NAME) || Objects.nonNull(stack.getComponentsPatch().get(DataComponents.ITEM_NAME)))) { return name; }
        return name.copy().withStyle(style -> style.withColor(color));
    }
}
