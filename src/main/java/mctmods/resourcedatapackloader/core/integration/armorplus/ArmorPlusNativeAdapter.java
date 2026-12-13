package mctmods.resourcedatapackloader.core.integration.armorplus;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;
import mctmods.resourcedatapackloader.core.util.bridge.TableAdapter;

import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;

public final class ArmorPlusNativeAdapter {
    private static final String ID = "armorplus_native";
    private static final Map<String, String> BENCHES = new LinkedHashMap<>();

    static {
        BENCHES.put("workbench", "WORKBENCH");
        BENCHES.put("high_tech_bench", "HIGH_TECH_BENCH");
        BENCHES.put("ulti_tech_bench", "ULT_TECH_BENCH");
        BENCHES.put("champion_bench", "CHAMPION_BENCH");
    }

    private ArmorPlusNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        String field = BENCHES.get(machine);
        if (field != null) { return new GuardedAdapter(ID, machine, new TableAdapter(new ArmorPlusBench(field))); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows {}", ID, machine, BENCHES.keySet());
        return null;
    }
}
