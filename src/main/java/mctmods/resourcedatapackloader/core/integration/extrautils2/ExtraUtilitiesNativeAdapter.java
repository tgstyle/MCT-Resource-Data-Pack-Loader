package mctmods.resourcedatapackloader.core.integration.extrautils2;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class ExtraUtilitiesNativeAdapter {
    private static final String ID = "extrautils2_native";

    private ExtraUtilitiesNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (Exu2Generators.knows(machine)) { return new GuardedAdapter(ID, machine, new Exu2Generators(machine)); }
        if (Exu2Machines.knows(machine)) { return new GuardedAdapter(ID, machine, new Exu2Machines(machine)); }
        if (Exu2Resonator.MACHINE.equals(machine)) { return new GuardedAdapter(ID, machine, new Exu2Resonator()); }
        if (Exu2GridPower.MACHINE.equals(machine)) { return new GuardedAdapter(ID, machine, new Exu2GridPower()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}", ID, machine);
        return null;
    }
}
