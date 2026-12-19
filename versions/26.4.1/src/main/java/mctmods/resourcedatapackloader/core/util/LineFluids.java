package mctmods.resourcedatapackloader.core.util;

import mctmods.resourcedatapackloader.common.blocks.fluid.ContentFluids;
import mctmods.resourcedatapackloader.common.blocks.fluid.FluidMade;

import java.util.List;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.registries.RegisterEvent;

public final class LineFluids {
    private LineFluids() {}

    public static void register(RegisterEvent event) { event.register(Registries.FLUID, helper -> { for (FluidMade made : ContentFluids.made()) { made.registerFluids(helper::register); } }); }

    public static Fluid sourceOf(Fluid fluid) { return fluid; }

    public static Component description(Fluid fluid) { return fluid.getDescription(); }

    public static boolean hasFlowing() { return false; }

    @SuppressWarnings("deprecation") public static TagKey<Fluid> water() { return FluidTags.WATER; }

    @SuppressWarnings("deprecation") public static TagKey<Fluid> lava() { return FluidTags.LAVA; }

    public static List<Identifier> swimmable(Identifier id) { return List.of(id); }
}
