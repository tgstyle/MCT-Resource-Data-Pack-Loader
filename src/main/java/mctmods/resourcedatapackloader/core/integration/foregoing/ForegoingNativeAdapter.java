package mctmods.resourcedatapackloader.core.integration.foregoing;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class ForegoingNativeAdapter {
    private static final String ID = "industrialforegoing_native";
    private static final String LASER_DRILL = "laser_drill";
    private static final String BIO_REACTOR = "bio_reactor";
    private static final String PROTEIN_REACTOR = "protein_reactor";
    private static final String API = "com.buuz135.industrial.api.recipe.";

    private ForegoingNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        AdapterTarget target = null;
        if (LASER_DRILL.equals(machine)) { target = new ForegoingLaserDrill(); }
        else if (BIO_REACTOR.equals(machine)) { target = new ForegoingReactor(API + "BioReactorEntry", "BIO_REACTOR_ENTRIES"); }
        else if (PROTEIN_REACTOR.equals(machine)) { target = new ForegoingReactor(API + "ProteinReactorEntry", "PROTEIN_REACTOR_ENTRIES"); }
        return GuardedAdapter.open(ID, machine, target, "[" + LASER_DRILL + ", " + BIO_REACTOR + ", " + PROTEIN_REACTOR + "]");
    }
}
