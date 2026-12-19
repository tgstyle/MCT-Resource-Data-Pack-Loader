package mctmods.resourcedatapackloader.core.integration.rustic;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class RusticNativeAdapter {
    private static final String ID = "rustic_native";
    private static final String ALCHEMY = "alchemy";
    private static final String CRUSHING_TUB = "crushing_tub";
    private static final String EVAPORATING_BASIN = "evaporating_basin";

    private RusticNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        AdapterTarget target = target(machine);
        if (target != null) { return new GuardedAdapter(ID, machine, target); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}, {}]", ID, machine, ALCHEMY, CRUSHING_TUB, EVAPORATING_BASIN);
        return null;
    }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case ALCHEMY: return new RusticAlchemy();
            case CRUSHING_TUB: return new RusticCrushingTub();
            case EVAPORATING_BASIN: return new RusticEvaporatingBasin();
            default: return null;
        }
    }
}
