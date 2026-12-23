package mctmods.resourcedatapackloader.mixin.world.level.material;

import mctmods.resourcedatapackloader.common.blocks.fluid.FluidShown;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.extensions.IFluidExtension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Fluid.class) public abstract class FluidMixin implements IFluidExtension, FluidShown {
    @Unique @Nullable private Integer rdpl$light;
    @Unique @Nullable private Rarity rdpl$rarity;
    @Unique @Nullable private String rdpl$description;

    @Override public void rdpl$show(@Nullable Integer light, @Nullable Rarity rarity, @Nullable String description) {
        if (light != null) { rdpl$light = light; }
        if (rarity != null) { rdpl$rarity = rarity; }
        if (description != null) { rdpl$description = description; }
    }

    @Override public void rdpl$showOwn() {
        rdpl$light = null;
        rdpl$rarity = null;
        rdpl$description = null;
    }

    @Override public int getLightEmission() {
        Integer shown = rdpl$light;
        return shown != null ? shown : IFluidExtension.super.getLightEmission();
    }

    @Override @Nonnull public Rarity getRarity() {
        Rarity shown = rdpl$rarity;
        return shown != null ? shown : IFluidExtension.super.getRarity();
    }

    @Override @Nonnull public String getDescriptionId() {
        String shown = rdpl$description;
        return shown != null ? shown : IFluidExtension.super.getDescriptionId();
    }
}
