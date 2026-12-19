package mctmods.resourcedatapackloader.core.integration.silentgems;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class SilentGemsNativeAdapter {
    private static final String ID = "silentgems_native";
    private static final String CHAOS_ALTAR = "chaos_altar";

    private SilentGemsNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (CHAOS_ALTAR.equals(machine)) { return new GuardedAdapter(ID, machine, new SilentGemsChaosAltar()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}]", ID, machine, CHAOS_ALTAR);
        return null;
    }
}
