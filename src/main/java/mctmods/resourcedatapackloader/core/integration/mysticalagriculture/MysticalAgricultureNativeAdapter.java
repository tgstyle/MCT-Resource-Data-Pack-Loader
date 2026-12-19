package mctmods.resourcedatapackloader.core.integration.mysticalagriculture;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class MysticalAgricultureNativeAdapter {
    private static final String ID = "mysticalagriculture_native";
    private static final String REPROCESSOR = "reprocessor";

    private MysticalAgricultureNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (REPROCESSOR.equals(machine)) { return new GuardedAdapter(ID, machine, new MysticalAgricultureReprocessor()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}]", ID, machine, REPROCESSOR);
        return null;
    }
}
