package mctmods.resourcedatapackloader.core.integration.pyrotech;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;
import net.minecraftforge.fml.common.Loader;

public final class PyrotechNativeAdapter {
    private static final String ID = "pyrotech_native";
    private static final String STAGES = "stages";
    private static final String LISTS = "lists";
    private static final String BIOME_SPEED = "biome_speed";
    private static final String FUEL_MODIFIER = "fuel_modifier";

    private PyrotechNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        AdapterTarget target = target(machine);
        return target == null ? null : new GuardedAdapter(ID, machine, target);
    }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case STAGES:
                if (Loader.isModLoaded("gamestages")) { return new PyrotechStagesTarget(); }
                ContentLog.LOGGER.error("The {} machine {} needs Game Stages, which is not loaded", ID, machine);
                return null;
            case LISTS: return new PyrotechListsTarget();
            case BIOME_SPEED: return new PyrotechBiomeSpeedTarget();
            case FUEL_MODIFIER: return new PyrotechFuelModifierTarget();
            default:
                ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}, {}, {}]", ID, machine, STAGES, LISTS, BIOME_SPEED, FUEL_MODIFIER);
                return null;
        }
    }
}
