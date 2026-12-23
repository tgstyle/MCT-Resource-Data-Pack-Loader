package mctmods.resourcedatapackloader.common.blocks.fluid;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidDef;

import java.util.List;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraftforge.fluids.Fluid;

public interface PotionFluidBlock {
    void setEffects(List<PotionEffect> effects);

    static BlockFluidBase create(Fluid fluid, FluidDef def) { return def.finite ? new ContentFluidFiniteBlock(fluid, def) : new ContentFluidBlock(fluid, def); }
}
