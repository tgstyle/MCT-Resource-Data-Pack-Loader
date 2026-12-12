package mctmods.resourcedatapackloader.mixin.world.entity.projectile;

import mctmods.resourcedatapackloader.common.environment.ContentPhysics;
import mctmods.resourcedatapackloader.common.scripts.ScriptEntityEvents;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(AbstractArrow.class) public abstract class AbstractArrowMixin {
    @ModifyConstant(method = "tick()V", constant = @Constant(doubleValue = 0.05000000074505806D)) private double rdpl$worldGravity(double vanilla) { return vanilla * ContentPhysics.arrowGravity(((Entity) (Object) this).level()); }

    @Redirect(method = "tick()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;isAir()Z")) private boolean rdpl$flyThrough(BlockState state) { if (ScriptEntityEvents.passingThrough((Projectile) (Object) this)) { return true; } return state.isAir(); }
}
