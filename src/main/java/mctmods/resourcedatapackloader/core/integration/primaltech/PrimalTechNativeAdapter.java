package mctmods.resourcedatapackloader.core.integration.primaltech;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class PrimalTechNativeAdapter {
    private static final String ID = "primaltech_native";
    private static final String CLAY_KILN = "clay_kiln";
    private static final String STONE_ANVIL = "stone_anvil";
    private static final String WATER_SAW = "water_saw";
    private static final String WOODEN_BASIN = "wooden_basin";

    private PrimalTechNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        AdapterTarget target = target(machine);
        if (target != null) { return new GuardedAdapter(ID, machine, target); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}, {}, {}]", ID, machine, CLAY_KILN, STONE_ANVIL, WATER_SAW, WOODEN_BASIN);
        return null;
    }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case CLAY_KILN: return new PrimalTechItemRecipes("primal_tech.recipes.ClayKilnRecipes", "cookTime");
            case STONE_ANVIL: return new PrimalTechItemRecipes("primal_tech.recipes.StoneAnvilRecipes", null);
            case WATER_SAW: return new PrimalTechItemRecipes("primal_tech.recipes.WaterSawRecipes", "choppingTime");
            case WOODEN_BASIN: return new PrimalTechBasin();
            default: return null;
        }
    }
}
