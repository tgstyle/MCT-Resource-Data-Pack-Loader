package mctmods.resourcedatapackloader.mixin.block;

import mctmods.resourcedatapackloader.common.blocks.PistonConversions;
import mctmods.resourcedatapackloader.common.util.worldgen.GenHeights;
import mctmods.resourcedatapackloader.core.integration.CompatHandler;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Group;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockPistonBase.class) public class MixinBlockPistonBaseHeightFix {
    @Group(min = 4, max = 4) @Redirect(method = "canPush", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/BlockPos;getY()I")) private static int rdpl$getBlockYRedirect(BlockPos posArg, IBlockState blockStateIn, World worldIn, BlockPos pos, EnumFacing facing,
                                         boolean destroyBlocks, EnumFacing p_185646_5_) {
        if (!GenHeights.rubic(worldIn)) { return posArg.getY(); }
        int floor = GenHeights.floor(worldIn, 0);
        int top = GenHeights.ceiling(worldIn, CompatHandler.VANILLA_HEIGHT) - 1;
        if (posArg.getY() < floor) { return -1; }
        if (posArg.getY() > top) { return worldIn.getHeight(); }
        if (posArg.getY() == floor) { return 0; }
        if (posArg.getY() == top) { return worldIn.getHeight() - 1; }
        return 1;
    }

    @ModifyArg(method = "doMove(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;Z)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/block/BlockPistonMoving;createTilePiston(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/EnumFacing;ZZ)Lnet/minecraft/tileentity/TileEntity;", ordinal = 0), index = 0) private IBlockState rdpl$convertPushed(IBlockState state, @Local(argsOnly = true) World world, @Local(argsOnly = true) boolean extending, @Local(ordinal = 1) BlockPos moved) { return extending ? PistonConversions.pushed(world, state, moved) : state; }

    @Inject(method = "doMove(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;Z)Z", at = @At("HEAD")) private void rdpl$beginMove(World worldIn, BlockPos pos, EnumFacing direction, boolean extending, CallbackInfoReturnable<Boolean> cir) { if (!worldIn.isRemote) { PistonConversions.beginMove(); } }
}
