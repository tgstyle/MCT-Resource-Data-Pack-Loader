package mctmods.resourcedatapackloader.core.integration.ic2;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class Ic2NativeAdapter {
    private static final String ID = "ic2_native";
    private static final String SCRAPBOX = "scrapbox";
    private static final String ELECTROLYZER = "electrolyzer";
    private static final String FERMENTER = "fermenter";
    private static final String MARKER = "ic2.core.recipe.ScrapboxRecipeManager";

    private Ic2NativeAdapter() {}

    public static boolean present() {
        try {
            Class.forName(MARKER, false, Ic2NativeAdapter.class.getClassLoader());
            return true;
        }
        catch (ClassNotFoundException ex) { return false; }
    }

    @Nullable public static BridgeAdapter open(String machine) {
        if (SCRAPBOX.equals(machine)) { return new GuardedAdapter(ID, machine, new Ic2Scrapbox()); }
        if (ELECTROLYZER.equals(machine)) { return new GuardedAdapter(ID, machine, new Ic2Electrolyzer()); }
        if (FERMENTER.equals(machine)) { return new GuardedAdapter(ID, machine, new Ic2Fermenter()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}, {}]", ID, machine, SCRAPBOX, ELECTROLYZER, FERMENTER);
        return null;
    }
}
