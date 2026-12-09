package mctmods.resourcedatapackloader.mixin.world.storage.loot.conditions;

import mctmods.resourcedatapackloader.common.util.loot.LootOrigins;

import java.util.Random;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.conditions.EntityHasProperty;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityHasProperty.class) public abstract class MixinEntityHasProperty {
    @Inject(method = "testCondition(Ljava/util/Random;Lnet/minecraft/world/storage/loot/LootContext;)Z", at = @At("HEAD")) private void rdpl$enterLoot(Random rand, LootContext context, CallbackInfoReturnable<Boolean> cir) { LootOrigins.enter(context); }

    @Inject(method = "testCondition(Ljava/util/Random;Lnet/minecraft/world/storage/loot/LootContext;)Z", at = @At("RETURN")) private void rdpl$leaveLoot(Random rand, LootContext context, CallbackInfoReturnable<Boolean> cir) { LootOrigins.leave(); }
}
