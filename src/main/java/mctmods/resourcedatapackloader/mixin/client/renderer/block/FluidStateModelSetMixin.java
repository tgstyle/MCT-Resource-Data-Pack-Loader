package mctmods.resourcedatapackloader.mixin.client.renderer.block;

import mctmods.resourcedatapackloader.client.util.FluidTints;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.block.FluidStateModelSet;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FluidStateModelSet.class) public abstract class FluidStateModelSetMixin {
    @ModifyReturnValue(method = "get(Lnet/minecraft/world/level/material/FluidState;)Lnet/minecraft/client/renderer/block/FluidModel;", at = @At("RETURN")) private FluidModel rdpl$tinted(FluidModel model, FluidState state) { return FluidTints.of(state.getType(), model); }
}
