package mctmods.resourcedatapackloader.core.integration.magneticraft;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class MagneticraftNativeAdapter {
    private static final String ID = "magneticraft_native";

    private MagneticraftNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        return GuardedAdapter.open(ID, machine, target(machine), "[crushing_table, gasification_unit, grinder, hydraulic_press, oil_heater, refinery, sieve, sluice_box, thermopile]");
    }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case "crushing_table": return new MagneticraftCrushing();
            case "gasification_unit": return new MagneticraftGasification();
            case "grinder": return new MagneticraftGrinder();
            case "hydraulic_press": return new MagneticraftPress();
            case "oil_heater": return new MagneticraftOilHeater();
            case "refinery": return new MagneticraftRefinery();
            case "sieve": return new MagneticraftSieve();
            case "sluice_box": return new MagneticraftSluiceBox();
            case "thermopile": return new MagneticraftThermopile();
            default: return null;
        }
    }
}
