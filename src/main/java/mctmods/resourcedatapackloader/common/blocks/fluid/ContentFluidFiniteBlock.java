package mctmods.resourcedatapackloader.common.blocks.fluid;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidDef;

import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.BlockFluidFinite;
import net.minecraftforge.fluids.Fluid;

public class ContentFluidFiniteBlock extends BlockFluidFinite implements PotionFluidBlock {
    private List<PotionEffect> effects;

    public ContentFluidFiniteBlock(Fluid fluid, FluidDef def) {
        super(fluid, def.material);
        setRegistryName(def.registryName);
        setTranslationKey(def.registryName.toString());
        if (def.quantaPerBlock > 0) { setQuantaPerBlock(def.quantaPerBlock); }
        if (def.behavior.flowTicks > 0) { setTickRate(def.behavior.flowTicks); }
    }

    @Override public void setEffects(List<PotionEffect> effects) { this.effects = effects; }

    @Override public void onEntityCollision(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state, @Nonnull Entity entity) {
        if (world.isRemote || effects == null || !(entity instanceof EntityLivingBase)) { return; }
        for (PotionEffect effect : effects) {
            if (effect != null) { ((EntityLivingBase) entity).addPotionEffect(new PotionEffect(effect)); }
        }
    }
}
