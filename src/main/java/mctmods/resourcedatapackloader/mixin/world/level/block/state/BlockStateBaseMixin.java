package mctmods.resourcedatapackloader.mixin.world.level.block.state;

import mctmods.resourcedatapackloader.common.blocks.BlockMovement;
import mctmods.resourcedatapackloader.common.blocks.ContentOverrides;
import mctmods.resourcedatapackloader.common.enchantments.TableLapis;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.ticks.IOwnTick;
import mctmods.resourcedatapackloader.common.worldgen.feature.tree.ContentTreeEvents;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EnchantingTableBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.BlockStateBase.class) public abstract class BlockStateBaseMixin implements IOwnTick {
    @Shadow public abstract Block getBlock();
    @Unique private boolean rdpl$ownTick;

    @Inject(method = "getLightBlock(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)I", at = @At("HEAD"), cancellable = true) private void rdpl$lightBlock(BlockGetter level, BlockPos pos, CallbackInfoReturnable<Integer> cir) {
        Integer held = rdpl$heldLight();
        if (held != null) { cir.setReturnValue(held); }
    }

    @Inject(method = "propagatesSkylightDown(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)Z", at = @At("HEAD"), cancellable = true) private void rdpl$skylight(BlockGetter level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        Integer held = rdpl$heldLight();
        if (held != null) { cir.setReturnValue(held == 0); }
    }

    @Unique @Nullable private Integer rdpl$heldLight() {
        Integer held = ContentOverrides.lightBlock(getBlock());
        return held == null ? ContentRegistry.lightBlock(getBlock()) : held;
    }

    @Inject(method = "getCollisionShape(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/phys/shapes/VoxelShape;", at = @At("HEAD"), cancellable = true) private void rdpl$collision(BlockGetter level, BlockPos pos, CallbackInfoReturnable<VoxelShape> cir) { rdpl$heldCollision(cir); }

    @Inject(method = "getCollisionShape(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/shapes/CollisionContext;)Lnet/minecraft/world/phys/shapes/VoxelShape;", at = @At("HEAD"), cancellable = true) private void rdpl$contextCollision(BlockGetter level, BlockPos pos, CollisionContext context, CallbackInfoReturnable<VoxelShape> cir) { rdpl$heldCollision(cir); }

    @Unique private void rdpl$heldCollision(CallbackInfoReturnable<VoxelShape> cir) {
        VoxelShape held = BlockMovement.collision(getBlock());
        if (held != null) { cir.setReturnValue(held); }
    }

    @Inject(method = "onRemove", at = @At("HEAD")) private void rdpl$tableLapis(Level level, BlockPos pos, BlockState newState, boolean movedByPiston, CallbackInfo ci) {
        if (getBlock() instanceof EnchantingTableBlock && !newState.is(getBlock())) { TableLapis.broken(level, pos); }
    }

    @SuppressWarnings("ConstantValue") @Inject(method = "randomTick(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/util/RandomSource;)V", at = @At("HEAD"), cancellable = true) private void rdpl$treeTick(ServerLevel level, BlockPos pos, RandomSource random, CallbackInfo ci) {
        if ((Object) this instanceof BlockState state && ContentTreeEvents.randomTick(level, pos, state, random)) { ci.cancel(); }
    }

    @WrapOperation(method = "initCache()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;isRandomlyTicking(Lnet/minecraft/world/level/block/state/BlockState;)Z")) private boolean rdpl$forceTick(Block owner, BlockState state, Operation<Boolean> original) {
        boolean own = original.call(owner, state);
        rdpl$ownTick = own;
        return own || ContentOverrides.forcesTick(owner);
    }

    @Override public boolean rdpl$ticksOnItsOwn() { return rdpl$ownTick; }
}
