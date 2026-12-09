package mctmods.resourcedatapackloader.mixin.world.storage.loot;

import mctmods.resourcedatapackloader.common.loot.LootRemovals;
import mctmods.resourcedatapackloader.common.loot.NamedLootTable;
import mctmods.resourcedatapackloader.common.scripts.ScriptLootRoll;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;

import java.util.List;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootTable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LootTable.class) public abstract class MixinLootTable implements NamedLootTable {
    @Unique @Nullable private ResourceLocation rdpl$id;

    @Inject(method = "generateLootForPools", at = @At("RETURN")) private void rdpl$stripDisabled(Random rand, LootContext context, CallbackInfoReturnable<List<ItemStack>> cir) {
        List<ItemStack> drops = cir.getReturnValue();
        drops.removeIf(ContentDisabled::disabled);
        LootRemovals.stripRolled((LootTable) (Object) this, drops);
        ScriptLootRoll.fire(rdpl$id, context, drops);
    }

    @Override public void rdpl$setName(ResourceLocation name) { rdpl$id = name; }
}
