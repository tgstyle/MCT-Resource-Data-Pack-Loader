package mctmods.resourcedatapackloader.core.integration.draconic;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class DraconicNativeAdapter {
    private static final String ID = "draconicevolution_native";
    private static final String FUSION = "fusion";

    private DraconicNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (!FUSION.equals(machine)) {
            ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}]", ID, machine, FUSION);
            return null;
        }
        return new GuardedAdapter(ID, machine, new DraconicFusion());
    }
}
