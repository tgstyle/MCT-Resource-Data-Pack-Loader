package mctmods.resourcedatapackloader.mixin.world.entity.projectile.arrow;

import mctmods.resourcedatapackloader.common.scripts.ScriptEntityEvents;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractArrow.class) public abstract class AbstractArrowMixin {
    @Unique private Vec3 rdpl$movement;
    @ModifyExpressionValue(method = "tick()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;isAir()Z")) private boolean rdpl$flyThrough(boolean air, @Local(ordinal = 0) Vec3 movement) {
        rdpl$movement = movement;
        return ScriptEntityEvents.passingThrough((Entity) (Object) this) || air;
    }

    @WrapOperation(method = "stepMoveAndHit(Lnet/minecraft/world/phys/BlockHitResult;)V", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/event/EventHooks;onProjectileImpact(Lnet/minecraft/world/entity/projectile/Projectile;Lnet/minecraft/world/phys/HitResult;)Z"), require = 2) private boolean rdpl$flyOn(Projectile projectile, HitResult ray, Operation<Boolean> original) {
        boolean canceled = original.call(projectile, ray);
        if (canceled && ScriptEntityEvents.canceledHit(projectile, ray)) { projectile.setPos(projectile.oldPosition().add(rdpl$movement)); }
        return canceled;
    }
}
