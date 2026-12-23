package mctmods.resourcedatapackloader.mixin.world.item.enchantment;

import mctmods.resourcedatapackloader.common.enchantments.ContentEnchanting;
import mctmods.resourcedatapackloader.common.items.ItemEnchantability;

import java.util.stream.Stream;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnchantmentHelper.class) public abstract class EnchantmentHelperMixin {
    @Inject(method = "getEnchantmentCost", at = @At("HEAD"), cancellable = true) private static void rdpl$tableLevel(RandomSource random, int enchantNum, int power, ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        Integer level = ContentEnchanting.level(random, enchantNum, power, stack);
        if (level != null) { cir.setReturnValue(level); }
    }

    @ModifyVariable(method = "selectEnchantment", at = @At("STORE"), ordinal = 1) @SuppressWarnings("ModifyVariableMayUseName") private static int rdpl$selectValue(int i, RandomSource random, ItemStack stack, int level, Stream<Holder<Enchantment>> possibleEnchantments) {
        Integer set = ItemEnchantability.of(stack.getItem());
        return set != null ? set : i;
    }
}
