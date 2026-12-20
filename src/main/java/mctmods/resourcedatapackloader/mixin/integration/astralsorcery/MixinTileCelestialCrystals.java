package mctmods.resourcedatapackloader.mixin.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.integration.astralsorcery.AstralStarmetal;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo @Mixin(targets = "hellfirepvp.astralsorcery.common.tile.TileCelestialCrystals", remap = false) public abstract class MixinTileCelestialCrystals {
    @Dynamic @WrapOperation(method = {"update", "func_73660_a"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/block/Block;getDefaultState()Lnet/minecraft/block/state/IBlockState;", remap = true)) private IBlockState rdpl$starmetalDowngrade(Block block, Operation<IBlockState> original) {
        IBlockState state = AstralStarmetal.state();
        return state == null ? original.call(block) : state;
    }
}
