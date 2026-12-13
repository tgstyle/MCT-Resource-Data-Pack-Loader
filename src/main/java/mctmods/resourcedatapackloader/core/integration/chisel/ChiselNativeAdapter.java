package mctmods.resourcedatapackloader.core.integration.chisel;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class ChiselNativeAdapter {
    private static final String ID = "chisel_native";
    private static final String CARVING = "carving";

    private ChiselNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (!CARVING.equals(machine)) {
            ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}]", ID, machine, CARVING);
            return null;
        }
        return new GuardedAdapter(ID, machine, new ChiselCarving());
    }
}
