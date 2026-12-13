package mctmods.resourcedatapackloader.core.integration.avaritia;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;
import mctmods.resourcedatapackloader.core.util.bridge.TableAdapter;

import javax.annotation.Nullable;

public final class AvaritiaNativeAdapter {
    private static final String ID = "avaritia_native";
    private static final String EXTREME = "extreme_crafting";

    private AvaritiaNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (EXTREME.equals(machine)) { return new GuardedAdapter(ID, machine, new TableAdapter(new AvaritiaExtremeTable())); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}]", ID, machine, EXTREME);
        return null;
    }
}
