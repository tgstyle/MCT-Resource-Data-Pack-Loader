package mctmods.resourcedatapackloader.mixin.block;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.GrowSwitchDef;
import mctmods.resourcedatapackloader.common.rules.ContentGrowSwitch;
import mctmods.resourcedatapackloader.common.util.worldgen.GenHeights;

import java.util.Random;
import net.minecraft.block.BlockMushroom;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockMushroom.class) public class MixinBlockMushroom {
    @ModifyConstant(method = "canBlockStay", constant = @Constant(expandZeroConditions = Constant.Condition.GREATER_THAN_OR_EQUAL_TO_ZERO)) private int rdpl$getMinHeight(int zero, World worldIn, BlockPos pos, IBlockState state) { return GenHeights.floor(worldIn, zero); }

    @ModifyConstant(method = "canBlockStay", constant = @Constant(intValue = 256)) private int rdpl$getMaxHeight(int _256, World worldIn, BlockPos pos, IBlockState state) { return GenHeights.ceiling(worldIn, _256); }

    @Inject(method = "updateTick", at = @At("HEAD"), cancellable = true) private void rdpl$growSteps(World worldIn, BlockPos pos, IBlockState state, Random rand, CallbackInfo ci) { if (ContentGrowSwitch.skips(worldIn, pos, state.getBlock(), GrowSwitchDef.MUSHROOMS, rand)) { ci.cancel(); } }
}
