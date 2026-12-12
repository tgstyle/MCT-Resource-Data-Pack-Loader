package mctmods.resourcedatapackloader.mixin.world.entity.projectile;

import mctmods.resourcedatapackloader.common.scripts.ScriptEntityEvents;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ThrowableProjectile.class) public abstract class ThrowableProjectileMixin {
    @WrapOperation(method = "tick()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/projectile/ThrowableProjectile;hitTargetOrDeflectSelf(Lnet/minecraft/world/phys/HitResult;)Lnet/minecraft/world/entity/projectile/ProjectileDeflection;")) private ProjectileDeflection rdpl$flyOn(ThrowableProjectile projectile, HitResult result, Operation<ProjectileDeflection> original) { return ScriptEntityEvents.canceledHit(projectile, result) ? ProjectileDeflection.NONE : original.call(projectile, result); }
}
