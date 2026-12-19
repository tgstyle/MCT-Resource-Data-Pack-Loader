package mctmods.resourcedatapackloader.core.integration.compactmachines;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class CompactMachinesNativeAdapter {
    private static final String ID = "compactmachines_native";
    private static final String MINIATURIZATION = "miniaturization";

    private CompactMachinesNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (MINIATURIZATION.equals(machine)) { return new GuardedAdapter(ID, machine, new MiniaturizationRecipes()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}]", ID, machine, MINIATURIZATION);
        return null;
    }
}
