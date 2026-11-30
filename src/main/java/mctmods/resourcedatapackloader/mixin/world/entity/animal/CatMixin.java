package mctmods.resourcedatapackloader.mixin.world.entity.animal;

import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Cat.class) public abstract class CatMixin {
    @Redirect(method = "mobInteract(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Cat;isFood(Lnet/minecraft/world/item/ItemStack;)Z", ordinal = 0)) private boolean rdpl$healOnlyWithFood(Cat cat, ItemStack stack) { return cat.isFood(stack) && stack.getFoodProperties(cat) != null; }
}
