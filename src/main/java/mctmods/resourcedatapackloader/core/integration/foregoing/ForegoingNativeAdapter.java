package mctmods.resourcedatapackloader.core.integration.foregoing;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class ForegoingNativeAdapter {
    private static final String ID = "industrialforegoing_native";
    private static final String LASER_DRILL = "laser_drill";

    private ForegoingNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (!LASER_DRILL.equals(machine)) {
            ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}]", ID, machine, LASER_DRILL);
            return null;
        }
        return new GuardedAdapter(ID, machine, new ForegoingLaserDrill());
    }
}
