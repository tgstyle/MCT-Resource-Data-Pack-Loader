package mctmods.resourcedatapackloader.core.integration.erebus;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class ErebusNativeAdapter {
    private static final String ID = "erebus_native";
    private static final String COMPOSTER_MATERIAL = "composter_material";

    private ErebusNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (COMPOSTER_MATERIAL.equals(machine)) { return new GuardedAdapter(ID, machine, new ErebusComposterMaterial()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}]", ID, machine, COMPOSTER_MATERIAL);
        return null;
    }
}
