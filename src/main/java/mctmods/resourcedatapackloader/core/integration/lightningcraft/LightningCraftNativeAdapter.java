package mctmods.resourcedatapackloader.core.integration.lightningcraft;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class LightningCraftNativeAdapter {
    private static final String ID = "lightningcraft_native";
    private static final String CRUSHER = "crusher";
    private static final String INFUSION = "infusion";
    private static final String TRANSFORMATION = "transformation";

    private LightningCraftNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        AdapterTarget target = target(machine);
        if (target != null) { return new GuardedAdapter(ID, machine, target); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}, {}]", ID, machine, CRUSHER, INFUSION, TRANSFORMATION);
        return null;
    }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case CRUSHER: return new LightningCraftCrusher();
            case INFUSION: return new LightningCraftInfusion();
            case TRANSFORMATION: return new LightningCraftTransformation();
            default: return null;
        }
    }
}
