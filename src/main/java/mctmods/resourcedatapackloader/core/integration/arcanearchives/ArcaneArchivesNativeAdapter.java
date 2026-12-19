package mctmods.resourcedatapackloader.core.integration.arcanearchives;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class ArcaneArchivesNativeAdapter {
    private static final String ID = "arcanearchives_native";
    private static final String GEM_CUTTING_TABLE = "gem_cutting_table";

    private ArcaneArchivesNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (!GEM_CUTTING_TABLE.equals(machine)) {
            ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}]", ID, machine, GEM_CUTTING_TABLE);
            return null;
        }
        return new GuardedAdapter(ID, machine, new ArcaneArchivesGemCutting());
    }
}
