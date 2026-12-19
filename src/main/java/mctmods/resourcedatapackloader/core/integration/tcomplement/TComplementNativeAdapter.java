package mctmods.resourcedatapackloader.core.integration.tcomplement;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class TComplementNativeAdapter {
    private static final String ID = "tcomplement_native";
    private static final String MELTER = "melter";
    private static final String MELTER_BLACKLIST = "melter_blacklist";
    private static final String HIGH_OVEN = "high_oven";
    private static final String HIGH_OVEN_FUEL = "high_oven_fuel";
    private static final String HIGH_OVEN_MIXING = "high_oven_mixing";
    private static final String HIGH_OVEN_HEATING = "high_oven_heating";

    private TComplementNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        AdapterTarget target = target(machine);
        if (target != null) { return new GuardedAdapter(ID, machine, target); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}, {}, {}, {}, {}]", ID, machine, MELTER, MELTER_BLACKLIST, HIGH_OVEN, HIGH_OVEN_FUEL, HIGH_OVEN_MIXING, HIGH_OVEN_HEATING);
        return null;
    }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case MELTER: return new TComplementMelting("meltingOverrides");
            case MELTER_BLACKLIST: return new TComplementBlacklist();
            case HIGH_OVEN: return new TComplementMelting("highOvenOverrides");
            case HIGH_OVEN_HEATING: return new TComplementHeating();
            case HIGH_OVEN_FUEL: return new TComplementFuel();
            case HIGH_OVEN_MIXING: return new TComplementMixing();
            default: return null;
        }
    }
}
