package mctmods.resourcedatapackloader.core.integration.woot;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class WootNativeAdapter {
    private static final String ID = "woot_native";

    private WootNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        AdapterTarget target = target(machine);
        if (target != null) { return new GuardedAdapter(ID, machine, target); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [anvil, drops, mob_config, policy, spawning]", ID, machine);
        return null;
    }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case "anvil": return new WootAnvil();
            case "drops": return new WootDrops();
            case "mob_config": return new WootMobConfig();
            case "policy": return new WootPolicy();
            case "spawning": return new WootSpawning();
            default: return null;
        }
    }
}
