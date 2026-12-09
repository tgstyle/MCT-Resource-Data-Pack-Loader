package mctmods.resourcedatapackloader.mixin.world.storage.loot;

import mctmods.resourcedatapackloader.common.loot.compat.CompositeEntry;

import java.util.Collection;
import java.util.List;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootPool;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LootPool.class) public abstract class MixinLootPool {
    @Shadow @Final public List<LootEntry> lootEntries;

    @Inject(method = "createLootRoll", at = @At("HEAD"), cancellable = true) private void rdpl$expandContainers(Collection<ItemStack> stacks, Random rand, LootContext context, CallbackInfo ci) {
        if (!CompositeEntry.any(lootEntries)) { return; }
        CompositeEntry.roll(lootEntries, stacks, rand, context);
        ci.cancel();
    }
}
