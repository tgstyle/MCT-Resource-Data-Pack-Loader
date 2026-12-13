package mctmods.resourcedatapackloader.core.integration.betterwithmods;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;
import mctmods.resourcedatapackloader.core.util.bridge.TableAdapter;

import javax.annotation.Nullable;

public final class BetterWithModsNativeAdapter {
    private static final String ID = "betterwithmods_native";
    private static final String ANVIL = "anvil";

    private BetterWithModsNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (ANVIL.equals(machine)) { return new GuardedAdapter(ID, machine, new TableAdapter(new BetterWithModsAnvil())); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}]", ID, machine, ANVIL);
        return null;
    }
}
