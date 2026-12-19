package mctmods.resourcedatapackloader.core.integration.essentialcraft;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class EssentialCraftNativeAdapter {
    private static final String ID = "essentialcraft_native";
    private static final String DEMON_TRADE = "demon_trade";
    private static final String WIND_RUNE = "wind_rune";
    private static final String MAGICIAN_TABLE = "magician_table";
    private static final String RADIATING_CHAMBER = "radiating_chamber";

    private EssentialCraftNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (DEMON_TRADE.equals(machine)) { return new GuardedAdapter(ID, machine, new EssentialCraftDemonTrade()); }
        if (WIND_RUNE.equals(machine)) { return new GuardedAdapter(ID, machine, new EssentialCraftWindRune()); }
        if (MAGICIAN_TABLE.equals(machine)) { return new GuardedAdapter(ID, machine, new EssentialCraftMagicianTable()); }
        if (RADIATING_CHAMBER.equals(machine)) { return new GuardedAdapter(ID, machine, new EssentialCraftRadiatingChamber()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}, {}, {}]", ID, machine, DEMON_TRADE, WIND_RUNE, MAGICIAN_TABLE, RADIATING_CHAMBER);
        return null;
    }
}
