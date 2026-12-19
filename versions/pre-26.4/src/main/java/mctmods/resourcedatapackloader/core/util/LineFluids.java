package mctmods.resourcedatapackloader.core.util;

import mctmods.resourcedatapackloader.common.blocks.fluid.ContentFluids;
import mctmods.resourcedatapackloader.common.blocks.fluid.FluidMade;

import java.util.List;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;

public final class LineFluids {
    private LineFluids() {}

    public static void register(RegisterEvent event) {
        event.register(NeoForgeRegistries.Keys.FLUID_TYPES, helper -> { for (FluidMade made : ContentFluids.made()) { helper.register(made.def.id(), made.type); } });
        event.register(Registries.FLUID, helper -> { for (FluidMade made : ContentFluids.made()) { made.registerFluids(helper::register); } });
    }

    public static Fluid sourceOf(Fluid fluid) { return fluid instanceof FlowingFluid flowing ? flowing.getSource() : fluid; }

    public static Component description(Fluid fluid) { return fluid.getFluidType().getDescription(); }

    public static boolean hasFlowing() { return true; }

    public static TagKey<Fluid> water() { return FluidTags.WATER; }

    public static TagKey<Fluid> lava() { return FluidTags.LAVA; }

    @SuppressWarnings("unused") public static List<Identifier> swimmable(Identifier id) { return List.of(); }
}
