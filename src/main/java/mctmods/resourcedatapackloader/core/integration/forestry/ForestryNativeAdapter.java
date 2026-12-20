package mctmods.resourcedatapackloader.core.integration.forestry;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class ForestryNativeAdapter {
    private static final String ID = "forestry_native";
    private static final String BEE_PRODUCT = "bee_product";
    private static final String BEE_SPECIALTY = "bee_specialty";
    private static final String BEE_MUTATION = "bee_mutation";

    private ForestryNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) { return GuardedAdapter.open(ID, machine, target(machine), "[" + BEE_PRODUCT + ", " + BEE_SPECIALTY + ", " + BEE_MUTATION + "]"); }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case BEE_PRODUCT: return new ForestryBeeProducts(false);
            case BEE_SPECIALTY: return new ForestryBeeProducts(true);
            case BEE_MUTATION: return new ForestryBeeMutations();
            default: return null;
        }
    }
}
