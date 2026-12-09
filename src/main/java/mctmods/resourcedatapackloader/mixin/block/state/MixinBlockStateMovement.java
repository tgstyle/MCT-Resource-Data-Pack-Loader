package mctmods.resourcedatapackloader.mixin.block.state;

import mctmods.resourcedatapackloader.common.blocks.BlockMovement;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockStateContainer.StateImplementation.class) public abstract class MixinBlockStateMovement {
    @Inject(method = "getCollisionBoundingBox(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/AxisAlignedBB;", at = @At("HEAD"), cancellable = true) private void rdpl$collisionBox(IBlockAccess worldIn, BlockPos pos, CallbackInfoReturnable<AxisAlignedBB> cir) {
        AxisAlignedBB collision = BlockMovement.collision(((IBlockState) this).getBlock());
        if (collision != null) { cir.setReturnValue(BlockMovement.boundingBox(collision)); }
    }

    @Inject(method = "addCollisionBoxToList(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/AxisAlignedBB;Ljava/util/List;Lnet/minecraft/entity/Entity;Z)V", at = @At("HEAD"), cancellable = true) private void rdpl$collisionBoxes(World worldIn, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> collidingBoxes, @Nullable Entity entityIn, boolean p_185908_6_, CallbackInfo ci) {
        AxisAlignedBB collision = BlockMovement.collision(((IBlockState) this).getBlock());
        if (collision == null) { return; }
        BlockMovement.addCollision(collision, pos, entityBox, collidingBoxes);
        ci.cancel();
    }

    @Inject(method = "causesSuffocation()Z", at = @At("HEAD"), cancellable = true) private void rdpl$noSuffocation(CallbackInfoReturnable<Boolean> cir) {
        if (BlockMovement.passable(((IBlockState) this).getBlock())) { cir.setReturnValue(false); }
    }
}
