package mctmods.resourcedatapackloader.mixin.block;

import mctmods.resourcedatapackloader.common.enchantments.TableLapis;
import mctmods.resourcedatapackloader.common.hardness.ContentHardness;

import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEnchantmentTable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Block.class) public abstract class MixinBlock {
    @Inject(method = "getExplosionResistance(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/entity/Entity;Lnet/minecraft/world/Explosion;)F", at = @At("RETURN"), cancellable = true, remap = false) private void rdpl$blastByGroup(World world, BlockPos pos, @Nullable Entity exploder, Explosion explosion, CallbackInfoReturnable<Float> cir) {
        if (ContentHardness.idle()) { return; }
        float multiplier = ContentHardness.blastAt(world, world.getBlockState(pos), pos.getX(), pos.getY(), pos.getZ());
        if (multiplier == 1.0F) { return; }
        cir.setReturnValue(cir.getReturnValue() * multiplier);
    }

    @Inject(method = "breakBlock", at = @At("HEAD")) private void rdpl$tableLapis(World worldIn, BlockPos pos, IBlockState state, CallbackInfo ci) {
        if ((Object) this instanceof BlockEnchantmentTable) { TableLapis.broken(worldIn, pos); }
    }
}
