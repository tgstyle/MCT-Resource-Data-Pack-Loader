package mctmods.resourcedatapackloader.core.integration.alchemistry;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class AlchemistryNativeAdapter {
    private static final String ID = "alchemistry_native";
    private static final String ELECTROLYZER = "electrolyzer";

    private AlchemistryNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (ELECTROLYZER.equals(machine)) { return new GuardedAdapter(ID, machine, new AlchemistryElectrolyzer()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}]", ID, machine, ELECTROLYZER);
        return null;
    }
}
