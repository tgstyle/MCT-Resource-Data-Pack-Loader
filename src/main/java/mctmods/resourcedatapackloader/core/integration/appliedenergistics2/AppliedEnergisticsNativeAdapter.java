package mctmods.resourcedatapackloader.core.integration.appliedenergistics2;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class AppliedEnergisticsNativeAdapter {
    private static final String ID = "appliedenergistics2_native";
    private static final String GRINDER = "grinder";
    private static final String INSCRIBER = "inscriber";

    private AppliedEnergisticsNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (GRINDER.equals(machine)) { return new GuardedAdapter(ID, machine, new Ae2Grinder()); }
        if (INSCRIBER.equals(machine)) { return new GuardedAdapter(ID, machine, new Ae2Inscriber()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}]", ID, machine, GRINDER, INSCRIBER);
        return null;
    }
}
