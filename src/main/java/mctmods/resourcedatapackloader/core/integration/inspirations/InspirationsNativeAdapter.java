package mctmods.resourcedatapackloader.core.integration.inspirations;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class InspirationsNativeAdapter {
    static final String REGISTRY = "knightminer.inspirations.library.InspirationsRegistry";
    private static final String ID = "inspirations_native";
    private static final String ANVIL_SMASHING = "anvil_smashing";
    private static final String ANVIL_SMASHING_BLOCKS = "anvil_smashing_blocks";
    private static final String ANVIL_BREAKING = "anvil_breaking";

    private InspirationsNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        AdapterTarget target = target(machine);
        if (target != null) { return new GuardedAdapter(ID, machine, target); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}, {}]", ID, machine, ANVIL_SMASHING, ANVIL_SMASHING_BLOCKS, ANVIL_BREAKING);
        return null;
    }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case ANVIL_SMASHING: return new InspirationsAnvilMap("anvilSmashing", false);
            case ANVIL_SMASHING_BLOCKS: return new InspirationsAnvilMap("anvilSmashingBlocks", true);
            case ANVIL_BREAKING: return new InspirationsAnvilBreaking();
            default: return null;
        }
    }
}
