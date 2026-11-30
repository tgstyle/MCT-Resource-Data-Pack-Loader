package mctmods.resourcedatapackloader.mixin.client.creativetab;

import mctmods.resourcedatapackloader.common.tabs.ContentTabs;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreativeTabs.class) public abstract class MixinCreativeTabs {
    @Inject(method = "displayAllRelevantItems", at = @At("TAIL")) private void rdpl$addBuckets(NonNullList<ItemStack> p_78018_1_, CallbackInfo ci) { ContentTabs.addBuckets((CreativeTabs) (Object) this, p_78018_1_); }
}
