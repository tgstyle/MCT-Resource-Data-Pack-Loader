package mctmods.resourcedatapackloader.core.integration.integrateddynamics;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class IntegratedDynamicsNativeAdapter {
    private static final String ID = "integrateddynamics_native";

    private IntegratedDynamicsNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        return GuardedAdapter.open(ID, machine, target(machine), "[squeezer, mechanical_squeezer, drying_basin, mechanical_drying_basin]");
    }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case "squeezer": return new IntegratedDynamicsSqueezer(false);
            case "mechanical_squeezer": return new IntegratedDynamicsSqueezer(true);
            case "drying_basin": return new IntegratedDynamicsDryingBasin(false);
            case "mechanical_drying_basin": return new IntegratedDynamicsDryingBasin(true);
            default: return null;
        }
    }
}
