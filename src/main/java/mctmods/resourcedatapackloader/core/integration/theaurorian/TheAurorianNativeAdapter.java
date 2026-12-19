package mctmods.resourcedatapackloader.core.integration.theaurorian;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class TheAurorianNativeAdapter {
    private static final String ID = "theaurorian_native";
    private static final String SCRAPPER = "scrapper";
    private static final String MOONLIGHT_FORGE = "moonlight_forge";

    private TheAurorianNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        AdapterTarget target = target(machine);
        if (target != null) { return new GuardedAdapter(ID, machine, target); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}]", ID, machine, SCRAPPER, MOONLIGHT_FORGE);
        return null;
    }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case SCRAPPER: return new TheAurorianScrapper();
            case MOONLIGHT_FORGE: return new TheAurorianMoonlightForge();
            default: return null;
        }
    }
}
