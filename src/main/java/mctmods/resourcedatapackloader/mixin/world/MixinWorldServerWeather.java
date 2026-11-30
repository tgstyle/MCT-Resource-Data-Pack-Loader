package mctmods.resourcedatapackloader.mixin.world;

import mctmods.resourcedatapackloader.common.blocks.fluid.VanillaFluidRules;
import mctmods.resourcedatapackloader.common.environment.ContentWeather;

import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(WorldServer.class) public abstract class MixinWorldServerWeather {
    @Redirect(method = "updateBlocks", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/biome/Biome;canRain()Z")) private boolean rdpl$rainWhereRuled(Biome biome) {
        if (biome.canRain()) { return true; }
        return ContentWeather.rainy((World) (Object) this);
    }

    @Redirect(method = "updateBlocks", at = @At(value = "INVOKE", target = "Lnet/minecraft/block/Block;fillWithRain(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V")) private void rdpl$rainFillBelowCeiling(Block block, World worldIn, BlockPos pos) {
        if (ContentWeather.shut(worldIn, pos) || !ContentWeather.rains(worldIn, pos)) { return; }
        VanillaFluidRules.rained(worldIn, pos);
        block.fillWithRain(worldIn, pos);
    }
}
