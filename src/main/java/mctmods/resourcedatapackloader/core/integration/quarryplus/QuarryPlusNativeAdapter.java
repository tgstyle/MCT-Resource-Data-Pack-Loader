package mctmods.resourcedatapackloader.core.integration.quarryplus;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class QuarryPlusNativeAdapter {
    private static final String ID = "quarryplus_native";
    private static final String WORKBENCH = "workbench";

    private QuarryPlusNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (WORKBENCH.equals(machine)) { return new GuardedAdapter(ID, machine, new QuarryPlusWorkbench()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}]", ID, machine, WORKBENCH);
        return null;
    }
}
