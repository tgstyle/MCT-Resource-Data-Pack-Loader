package mctmods.resourcedatapackloader.core.integration.randomthings;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class RandomThingsNativeAdapter {
    private static final String ID = "randomthings_native";
    private static final String ANVIL = "anvil";
    private static final String IMBUING = "imbuing";

    private RandomThingsNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        AdapterTarget target = target(machine);
        if (target != null) { return new GuardedAdapter(ID, machine, target); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}]", ID, machine, ANVIL, IMBUING);
        return null;
    }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case ANVIL: return new RandomThingsAnvil();
            case IMBUING: return new RandomThingsImbuing();
            default: return null;
        }
    }
}
