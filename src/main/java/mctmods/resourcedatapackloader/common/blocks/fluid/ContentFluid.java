package mctmods.resourcedatapackloader.common.blocks.fluid;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidDef;
import mctmods.resourcedatapackloader.common.tints.TintFactory;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public class ContentFluid extends Fluid {
    private final String fillName;
    private final String emptyName;
    @Nullable private SoundEvent fill;
    @Nullable private SoundEvent empty;
    private boolean fillLooked;
    private boolean emptyLooked;

    public ContentFluid(FluidDef def) {
        super(def.name, def.still, def.flowing, def.overlay, TintFactory.opaque(def.color));
        setTemperature(def.temperature);
        setDensity(def.density);
        setViscosity(def.viscosity);
        setLuminosity(def.luminosity);
        setGaseous(def.gaseous);
        setRarity(def.rarity);
        fillName = def.fillSound;
        emptyName = def.emptySound;
    }

    @Nonnull @Override public SoundEvent getFillSound() {
        if (!fillLooked) {
            fillLooked = true;
            fill = sound(fillName);
        }
        return fill == null ? super.getFillSound() : fill;
    }

    @Nonnull @Override public SoundEvent getEmptySound() {
        if (!emptyLooked) {
            emptyLooked = true;
            empty = sound(emptyName);
        }
        return empty == null ? super.getEmptySound() : empty;
    }

    @Nullable private SoundEvent sound(@Nullable String name) {
        if (name == null || name.isEmpty()) { return null; }
        SoundEvent found = Registries.find(ForgeRegistries.SOUND_EVENTS, new ResourceLocation(name));
        if (found == null) { ContentLog.LOGGER.error("Fluid {} names sound {}, which does not exist, using the default bucket sound", getName(), name); }
        return found;
    }
}
