package mctmods.resourcedatapackloader.mixin.world.entity.projectile;

import mctmods.resourcedatapackloader.common.scripts.ScriptEntityEvents;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractArrow.class) public abstract class AbstractArrowMixin {
    @ModifyExpressionValue(method = "tick()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;isAir()Z")) private boolean rdpl$flyThrough(boolean air) { if (ScriptEntityEvents.passingThrough((Entity) (Object) this)) { return true; } return air; }
}
