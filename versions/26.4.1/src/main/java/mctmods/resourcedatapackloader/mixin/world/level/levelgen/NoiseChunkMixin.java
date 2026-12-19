package mctmods.resourcedatapackloader.mixin.world.level.levelgen;

import mctmods.resourcedatapackloader.common.worldgen.structure.city.CityDeckBeard;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import javax.annotation.Nullable;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.densityfunction.DensityVolume;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(NoiseChunk.class) public abstract class NoiseChunkMixin {
    @Unique @Nullable private CityDeckBeard rdpl$city;

    @Inject(method = "<init>", at = @At("RETURN")) private void rdpl$keepCity(RandomState randomState, DensityVolume volume, ContextMap samplerFields, DensityFunction finalDensity, Aquifer.Config aquifer, Aquifer.FluidPicker globalFluidPicker, CallbackInfo ci) { rdpl$city = samplerFields.get(Beardifier.CONTEXT_KEY) instanceof CityDeckBeard city ? city : null; }

    @WrapOperation(method = "prepareColumn", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/Aquifer;computeSubstance(IIID)Lnet/minecraft/world/level/block/state/BlockState;")) private BlockState rdpl$dryCityCut(Aquifer aquifer, int x, int y, int z, double density, Operation<BlockState> original) {
        BlockState held = original.call(aquifer, x, y, z, density);
        if (held == null || held.getFluidState().isEmpty() || !(aquifer instanceof Aquifer.NoiseBasedAquifer)) { return held; }
        return rdpl$city != null && rdpl$city.dug(x, y, z, density) ? Blocks.AIR.defaultBlockState() : held;
    }
}
