package mctmods.resourcedatapackloader.common.blocks.fluid;

import mctmods.resourcedatapackloader.client.util.FluidTints;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidOverrideDef;
import mctmods.resourcedatapackloader.core.util.Fields;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.fml.loading.FMLEnvironment;

final class FluidValues {
    private static final int TICKS_PER_VISCOSITY = 200;
    private static final Field TEMPERATURE = Fields.open(FluidType.class, "temperature");
    private static final Field DENSITY = Fields.open(FluidType.class, "density");
    private static final Field VISCOSITY = Fields.open(FluidType.class, "viscosity");
    private static final Field LIGHT = Fields.open(FluidType.class, "lightLevel");
    private static final Field RARITY = Fields.open(FluidType.class, "rarity");
    private static final Field DESCRIPTION = Fields.open(FluidType.class, "descriptionId");
    private static final Field RENDER = Fields.open(FluidType.class, "renderProperties");
    private static final Field TICK_RATE = Fields.open(ForgeFlowingFluid.class, "tickRate");

    private FluidValues() {}

    static Object owner(Fluid fluid) { return fluid.getFluidType(); }

    static Runnable held(Fluid fluid) {
        FluidType type = fluid.getFluidType();
        List<Runnable> restores = new ArrayList<>();
        for (Field field : List.of(TEMPERATURE, DENSITY, VISCOSITY, LIGHT, RARITY, DESCRIPTION, RENDER)) { restores.add(kept(field, type)); }
        for (ForgeFlowingFluid flowing : paced(fluid)) { restores.add(kept(TICK_RATE, flowing)); }
        return () -> restores.forEach(Runnable::run);
    }

    private static Runnable kept(Field field, Object holder) {
        Object value = Fields.read(field, holder);
        return () -> Fields.write(field, holder, value);
    }

    static void set(Fluid fluid, FluidOverrideDef values) {
        FluidType type = fluid.getFluidType();
        Integer temperature = values.temperature();
        Integer density = values.density();
        Boolean gaseous = values.gaseous();
        Integer viscosity = values.viscosity();
        Integer luminosity = values.luminosity();
        if (temperature != null) { Fields.write(TEMPERATURE, type, temperature); }
        if (density != null || gaseous != null) {
            int weight = density != null ? density : type.getDensity();
            if (gaseous != null) { weight = gaseous ? -Math.abs(weight) : Math.abs(weight); }
            Fields.write(DENSITY, type, weight);
        }
        if (viscosity != null) {
            Fields.write(VISCOSITY, type, viscosity);
            for (ForgeFlowingFluid flowing : paced(fluid)) { Fields.write(TICK_RATE, flowing, Math.max(1, viscosity / TICKS_PER_VISCOSITY)); }
        }
        if (luminosity != null) { Fields.write(LIGHT, type, Math.max(0, Math.min(15, luminosity))); }
        if (values.rarity() != null) { Fields.write(RARITY, type, values.rarity()); }
        if (values.unlocalizedName() != null) { Fields.write(DESCRIPTION, type, "fluid." + values.unlocalizedName()); }
    }

    static void tint(Fluid fluid, int color) {
        if (FMLEnvironment.dist != Dist.CLIENT) { return; }
        FluidType type = fluid.getFluidType();
        Fields.write(RENDER, type, FluidTints.painted(type, color, fluid == Fluids.WATER || fluid == Fluids.LAVA));
    }

    private static List<ForgeFlowingFluid> paced(Fluid fluid) {
        List<ForgeFlowingFluid> found = new ArrayList<>();
        if (!(fluid instanceof ForgeFlowingFluid base) || base instanceof ContentFlowingFluid) { return found; }
        found.add(base);
        if (base.getFlowing() instanceof ForgeFlowingFluid flowing) { found.add(flowing); }
        return found;
    }
}
