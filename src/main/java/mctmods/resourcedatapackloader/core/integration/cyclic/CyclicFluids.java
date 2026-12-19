package mctmods.resourcedatapackloader.core.integration.cyclic;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidRegistry;

@SuppressWarnings("unused")
public final class CyclicFluids {
    private CyclicFluids() {}

    @Nullable public static String known(String name) { return FluidRegistry.isFluidRegistered(name) ? name : null; }
}
