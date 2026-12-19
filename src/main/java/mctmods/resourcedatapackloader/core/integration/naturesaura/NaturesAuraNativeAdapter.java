package mctmods.resourcedatapackloader.core.integration.naturesaura;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class NaturesAuraNativeAdapter {
    private static final String ID = "naturesaura_native";
    private static final String ALTAR = "altar";
    private static final String OFFERING = "offering";
    private static final String RITUAL = "ritual";
    private static final String SPAWNING = "spawning";

    private NaturesAuraNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        AdapterTarget target = target(machine);
        if (target != null) { return new GuardedAdapter(ID, machine, target); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}, {}, {}]", ID, machine, ALTAR, OFFERING, RITUAL, SPAWNING);
        return null;
    }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case ALTAR: return new NaturesAuraAltar();
            case OFFERING: return new NaturesAuraOffering();
            case RITUAL: return new NaturesAuraRitual();
            case SPAWNING: return new NaturesAuraSpawning();
            default: return null;
        }
    }
}
