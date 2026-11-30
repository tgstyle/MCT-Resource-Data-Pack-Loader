package mctmods.resourcedatapackloader.mixin.world.entity.animal;

import mctmods.resourcedatapackloader.common.entities.ContentBreeding;

import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.Fox;
import net.minecraft.world.entity.animal.Ocelot;
import net.minecraft.world.entity.animal.Panda;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.animal.PolarBear;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.animal.Turtle;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.animal.armadillo.Armadillo;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.animal.horse.Llama;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import net.minecraft.world.entity.monster.Strider;
import net.minecraft.world.entity.monster.hoglin.Hoglin;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Armadillo.class, Axolotl.class, Bee.class, Camel.class, Cat.class, Chicken.class, Cow.class, Fox.class, Frog.class, Goat.class, AbstractHorse.class, Llama.class, Ocelot.class, Panda.class, Pig.class, PolarBear.class, Rabbit.class, Sheep.class, Sniffer.class, Turtle.class, Wolf.class, Hoglin.class, Strider.class}) public abstract class AnimalMixin {
    @Inject(method = "isFood(Lnet/minecraft/world/item/ItemStack;)Z", at = @At("RETURN"), cancellable = true) private void rdpl$food(ItemStack stack, CallbackInfoReturnable<Boolean> cir) { if (ContentBreeding.accepts((Animal) (Object) this, stack)) { cir.setReturnValue(true); } }
}
