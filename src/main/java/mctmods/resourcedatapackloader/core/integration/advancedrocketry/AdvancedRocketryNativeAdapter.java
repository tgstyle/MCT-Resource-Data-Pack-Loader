package mctmods.resourcedatapackloader.core.integration.advancedrocketry;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;

public final class AdvancedRocketryNativeAdapter {
    private static final String ID = "advancedrocketry_native";
    private static final String MACHINE_PACKAGE = "zmaster587.advancedRocketry.tile.multiblock.machine.";
    private static final Map<String, String> MACHINES = machines();

    private AdvancedRocketryNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        String type = MACHINES.get(machine);
        if (type != null) { return new GuardedAdapter(ID, machine, new AdvancedRocketryRecipes(machine, type)); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows {}", ID, machine, MACHINES.keySet());
        return null;
    }

    private static Map<String, String> machines() {
        Map<String, String> found = new LinkedHashMap<>();
        found.put("centrifuge", MACHINE_PACKAGE + "TileCentrifuge");
        found.put("chemical_reactor", MACHINE_PACKAGE + "TileChemicalReactor");
        found.put("crystallizer", MACHINE_PACKAGE + "TileCrystallizer");
        found.put("cutting_machine", MACHINE_PACKAGE + "TileCuttingMachine");
        found.put("arc_furnace", MACHINE_PACKAGE + "TileElectricArcFurnace");
        found.put("electrolyser", MACHINE_PACKAGE + "TileElectrolyser");
        found.put("lathe", MACHINE_PACKAGE + "TileLathe");
        found.put("precision_assembler", MACHINE_PACKAGE + "TilePrecisionAssembler");
        found.put("laser_etcher", MACHINE_PACKAGE + "TilePrecisionLaserEtcher");
        found.put("rolling_machine", MACHINE_PACKAGE + "TileRollingMachine");
        found.put("plate_press", "zmaster587.advancedRocketry.block.BlockSmallPlatePress");
        return Collections.unmodifiableMap(found);
    }
}
