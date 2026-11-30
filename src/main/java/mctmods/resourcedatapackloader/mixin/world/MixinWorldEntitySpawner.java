package mctmods.resourcedatapackloader.mixin.world;

import mctmods.resourcedatapackloader.common.rubic.world.interfaces.IWorldEntitySpawner;
import mctmods.resourcedatapackloader.common.rules.ContentSpawnSwitch;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldEntitySpawner;
import net.minecraft.world.WorldServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WorldEntitySpawner.class) public class MixinWorldEntitySpawner implements IWorldEntitySpawner.IHandler {
    @Unique @Nullable private IWorldEntitySpawner rdpl$customSpawner;

    @Override public void rdpl$setEntitySpawner(@Nullable IWorldEntitySpawner spawner) { this.rdpl$customSpawner = spawner; }

    @Inject(method = "findChunksForSpawning", cancellable = true, at = @At("HEAD")) private void rdpl$onSpawnMobs(WorldServer worldServerIn, boolean spawnHostileMobs, boolean spawnPeacefulMobs, boolean spawnOnSetTickRate, CallbackInfoReturnable<Integer> cir) {
        if (this.rdpl$customSpawner != null) {
            int ret = this.rdpl$customSpawner.findChunksForSpawning(worldServerIn, spawnHostileMobs, spawnPeacefulMobs, spawnOnSetTickRate);
            cir.setReturnValue(ret);
        }
    }

    @WrapOperation(method = "findChunksForSpawning", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/WorldServer;isAnyPlayerWithinRangeAt(DDDD)Z")) private boolean rdpl$minDistance(WorldServer world, double x, double y, double z, double range, Operation<Boolean> original) { return original.call(world, x, y, z, ContentSpawnSwitch.minDistance(world, new BlockPos(x, y, z), range)); }
}
