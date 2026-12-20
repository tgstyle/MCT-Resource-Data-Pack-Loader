package mctmods.resourcedatapackloader.core.integration.draconic;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class DraconicNativeAdapter {
    private static final String ID = "draconicevolution_native";
    private static final String FUSION = "fusion";
    private static final String ENERGY_CORE = "energy_core";

    private DraconicNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (FUSION.equals(machine)) { return new GuardedAdapter(ID, machine, new DraconicFusion()); }
        if (ENERGY_CORE.equals(machine)) { return new GuardedAdapter(ID, machine, new DraconicEnergyCore()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}]", ID, machine, FUSION, ENERGY_CORE);
        return null;
    }
}
