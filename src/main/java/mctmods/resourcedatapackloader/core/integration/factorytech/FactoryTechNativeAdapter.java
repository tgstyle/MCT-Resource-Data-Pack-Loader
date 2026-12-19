package mctmods.resourcedatapackloader.core.integration.factorytech;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class FactoryTechNativeAdapter {
    static final String RECIPES = "dalapo.factech.auxiliary.MachineRecipes";
    static final String RECIPE = "dalapo.factech.auxiliary.MachineRecipes$MachineRecipe";
    private static final String ID = "factorytech_native";
    private static final String CENTRIFUGE = "centrifuge";
    private static final String MAGNET_CENTRIFUGE = "magnet_centrifuge";
    private static final String DEEP_DRILL = "deep_drill";
    private static final String RIVER_GRATE = "river_grate";
    private static final String DISASSEMBLER = "disassembler";

    private FactoryTechNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        AdapterTarget target = target(machine);
        if (target != null) { return new GuardedAdapter(ID, machine, target); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}, {}, {}, {}]", ID, machine, CENTRIFUGE, MAGNET_CENTRIFUGE, DEEP_DRILL, RIVER_GRATE, DISASSEMBLER);
        return null;
    }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case CENTRIFUGE: return new FactoryTechArrayRecipes("CENTRIFUGE");
            case MAGNET_CENTRIFUGE: return new FactoryTechArrayRecipes("MAGNET_CENTRIFUGE");
            case DEEP_DRILL: return new FactoryTechDrillWeights();
            case RIVER_GRATE: return new FactoryTechRiverGrate();
            case DISASSEMBLER: return new FactoryTechDisassembler();
            default: return null;
        }
    }
}
