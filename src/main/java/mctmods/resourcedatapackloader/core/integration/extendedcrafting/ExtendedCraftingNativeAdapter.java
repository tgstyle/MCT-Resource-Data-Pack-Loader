package mctmods.resourcedatapackloader.core.integration.extendedcrafting;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;
import mctmods.resourcedatapackloader.core.util.bridge.TableAdapter;

import javax.annotation.Nullable;

public final class ExtendedCraftingNativeAdapter {
    private static final String ID = "extendedcrafting_native";
    private static final String TABLE = "table";
    private static final String ENDER = "ender";
    private static final String TABLE_MANAGER = "com.blakebr0.extendedcrafting.crafting.table.TableRecipeManager";
    private static final String ENDER_MANAGER = "com.blakebr0.extendedcrafting.crafting.endercrafter.EnderCrafterRecipeManager";

    private ExtendedCraftingNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        if (TABLE.equals(machine)) { return new GuardedAdapter(ID, machine, new TableAdapter(new ExtendedCraftingTable(TABLE_MANAGER, 9, true, false, 0))); }
        if (ENDER.equals(machine)) { return new GuardedAdapter(ID, machine, new TableAdapter(new ExtendedCraftingTable(ENDER_MANAGER, 3, false, true, 1))); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}]", ID, machine, TABLE, ENDER);
        return null;
    }
}
