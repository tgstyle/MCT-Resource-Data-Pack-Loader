package mctmods.resourcedatapackloader.mixin.world.entity.animal;

import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Wolf.class) public abstract class WolfMixin {
    @Redirect(method = "mobInteract(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Wolf;isFood(Lnet/minecraft/world/item/ItemStack;)Z", ordinal = 1)) private boolean rdpl$healOnlyWithFood(Wolf wolf, ItemStack stack) { return wolf.isFood(stack) && stack.getFoodProperties(wolf) != null; }
}
