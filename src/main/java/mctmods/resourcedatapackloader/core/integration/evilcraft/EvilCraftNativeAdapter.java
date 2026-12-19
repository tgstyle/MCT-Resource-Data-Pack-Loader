package mctmods.resourcedatapackloader.core.integration.evilcraft;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class EvilCraftNativeAdapter {
    private static final String ID = "evilcraft_native";
    private static final String BLOOD_INFUSER = "blood_infuser";
    private static final String ENVIRONMENTAL_ACCUMULATOR = "environmental_accumulator";

    private EvilCraftNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        AdapterTarget target = BLOOD_INFUSER.equals(machine) ? new EvilCraftBloodInfuser() : ENVIRONMENTAL_ACCUMULATOR.equals(machine) ? new EvilCraftEnvironmentalAccumulator() : null;
        if (target != null) { return new GuardedAdapter(ID, machine, target); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}]", ID, machine, BLOOD_INFUSER, ENVIRONMENTAL_ACCUMULATOR);
        return null;
    }
}
