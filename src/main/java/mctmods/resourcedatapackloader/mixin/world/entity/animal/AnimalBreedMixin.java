package mctmods.resourcedatapackloader.mixin.world.entity.animal;

import mctmods.resourcedatapackloader.common.entities.ContentBreeding;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Animal.class) public abstract class AnimalBreedMixin {
    @WrapOperation(method = "mobInteract(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/Animal;isFood(Lnet/minecraft/world/item/ItemStack;)Z")) private boolean rdpl$packFood(Animal animal, ItemStack stack, Operation<Boolean> original) {
        return original.call(animal, stack) || ContentBreeding.accepts(animal, stack);
    }
}
