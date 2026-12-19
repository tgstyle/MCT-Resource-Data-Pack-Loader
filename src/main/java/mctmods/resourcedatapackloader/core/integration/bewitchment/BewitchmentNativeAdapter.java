package mctmods.resourcedatapackloader.core.integration.bewitchment;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class BewitchmentNativeAdapter {
    private static final String ID = "bewitchment_native";
    private static final String ALTAR_UPGRADE = "altar_upgrade";

    private BewitchmentNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (ALTAR_UPGRADE.equals(machine)) { return new GuardedAdapter(ID, machine, new BewitchmentAltarUpgrades()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}]", ID, machine, ALTAR_UPGRADE);
        return null;
    }
}
