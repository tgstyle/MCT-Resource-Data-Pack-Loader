package mctmods.resourcedatapackloader.common.blocks.fluid;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidOverrideDef;

import java.util.List;
import net.minecraft.world.level.material.Fluid;

final class FluidValues {
    static final List<String> FORMLESS = List.of("temperature", "density", "viscosity", "gaseous");

    private FluidValues() {}

    static Object owner(Fluid fluid) { return fluid; }

    static Runnable held(Fluid fluid) { return ((FluidShown) fluid)::rdpl$showOwn; }

    static String descriptionId(Fluid fluid) { return fluid.getDescriptionId(); }

    static void set(Fluid fluid, FluidOverrideDef values) {
        Integer luminosity = values.luminosity();
        ((FluidShown) fluid).rdpl$show(luminosity == null ? null : Math.clamp(luminosity, 0, 15), values.rarity(), values.unlocalizedName() == null ? null : "fluid." + values.unlocalizedName());
    }
}
