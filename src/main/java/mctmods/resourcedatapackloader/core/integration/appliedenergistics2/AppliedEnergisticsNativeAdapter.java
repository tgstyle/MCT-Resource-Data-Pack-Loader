package mctmods.resourcedatapackloader.core.integration.appliedenergistics2;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class AppliedEnergisticsNativeAdapter {
    private static final String ID = "appliedenergistics2_native";
    private static final String GRINDER = "grinder";
    private static final String INSCRIBER = "inscriber";
    private static final String ATTUNEMENT = "attunement";
    private static final String CANNON = "cannon";
    private static final String SPATIAL = "spatial";

    private AppliedEnergisticsNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (GRINDER.equals(machine)) { return new GuardedAdapter(ID, machine, new Ae2Grinder()); }
        if (INSCRIBER.equals(machine)) { return new GuardedAdapter(ID, machine, new Ae2Inscriber()); }
        if (ATTUNEMENT.equals(machine)) { return new GuardedAdapter(ID, machine, new Ae2Attunement()); }
        if (CANNON.equals(machine)) { return new GuardedAdapter(ID, machine, new Ae2Cannon()); }
        if (SPATIAL.equals(machine)) { return new GuardedAdapter(ID, machine, new Ae2Spatial()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}, {}, {}, {}]", ID, machine, GRINDER, INSCRIBER, ATTUNEMENT, CANNON, SPATIAL);
        return null;
    }
}
