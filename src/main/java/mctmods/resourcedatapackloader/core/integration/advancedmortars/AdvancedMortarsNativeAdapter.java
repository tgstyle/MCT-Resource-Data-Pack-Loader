package mctmods.resourcedatapackloader.core.integration.advancedmortars;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class AdvancedMortarsNativeAdapter {
    private static final String ID = "advancedmortars_native";
    private static final String MORTAR = "mortar";

    private AdvancedMortarsNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (MORTAR.equals(machine)) { return new GuardedAdapter(ID, machine, new AdvancedMortarsRecipes()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}]", ID, machine, MORTAR);
        return null;
    }
}
