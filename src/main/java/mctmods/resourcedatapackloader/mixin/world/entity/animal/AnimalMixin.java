package mctmods.resourcedatapackloader.mixin.world.entity.animal;

import mctmods.resourcedatapackloader.common.entities.ContentBreeding;

import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.armadillo.Armadillo;
import net.minecraft.world.entity.animal.axolotl.Axolotl;
import net.minecraft.world.entity.animal.bee.Bee;
import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.entity.animal.camel.CamelHusk;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.entity.animal.cow.AbstractCow;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.equine.ZombieHorse;
import net.minecraft.world.entity.animal.feline.Cat;
import net.minecraft.world.entity.animal.feline.Ocelot;
import net.minecraft.world.entity.animal.fox.Fox;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.animal.happyghast.HappyGhast;
import net.minecraft.world.entity.animal.nautilus.AbstractNautilus;
import net.minecraft.world.entity.animal.panda.Panda;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.animal.polarbear.PolarBear;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import net.minecraft.world.entity.animal.turtle.Turtle;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.Strider;
import net.minecraft.world.entity.monster.hoglin.Hoglin;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({AbstractCow.class, AbstractHorse.class, AbstractNautilus.class, Armadillo.class, Axolotl.class, Bee.class, Camel.class, CamelHusk.class, Cat.class, Chicken.class, Fox.class, Frog.class, Goat.class, HappyGhast.class, Llama.class, Ocelot.class, Panda.class, Pig.class, PolarBear.class, Rabbit.class, Sheep.class, Sniffer.class, Turtle.class, Wolf.class, ZombieHorse.class, Hoglin.class, Strider.class}) public abstract class AnimalMixin {
    @Inject(method = "isFood(Lnet/minecraft/world/item/ItemStack;)Z", at = @At("RETURN"), cancellable = true) private void rdpl$food(ItemStack itemStack, CallbackInfoReturnable<Boolean> cir) { if (ContentBreeding.accepts((Animal) (Object) this, itemStack)) { cir.setReturnValue(true); } }
}
