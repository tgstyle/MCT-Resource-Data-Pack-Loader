package mctmods.resourcedatapackloader.core.integration.thermal;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class ThermalNativeAdapter {
    private ThermalNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) { return GuardedAdapter.open("thermalexpansion_native", machine, ThermalMachines.of(machine), ThermalMachines.NAMES.toString()); }
}
