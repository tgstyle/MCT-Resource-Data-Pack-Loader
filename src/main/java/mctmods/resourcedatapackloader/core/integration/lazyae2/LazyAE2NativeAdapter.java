package mctmods.resourcedatapackloader.core.integration.lazyae2;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class LazyAE2NativeAdapter {
    private static final String ID = "lazyae2_native";

    private LazyAE2NativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        LazyAE2Machine found = LazyAE2Machine.named(machine);
        if (found != null) { return new GuardedAdapter(ID, machine, new LazyAE2Recipes(found)); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [aggregator, centrifuge, energizer, etcher]", ID, machine);
        return null;
    }
}
