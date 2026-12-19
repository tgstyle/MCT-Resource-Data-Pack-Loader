package mctmods.resourcedatapackloader.core.integration.pneumaticcraft;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class PneumaticCraftNativeAdapter {
    private static final String ID = "pneumaticcraft_native";

    private PneumaticCraftNativeAdapter() {}

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case "heat_frame_cooling": return new PneumaticCraftHeatFrameCooling();
            case "pressure_chamber": return new PneumaticCraftPressureChamber();
            case "explosion": return new PneumaticCraftExplosion();
            case "assembly_drill": return new PneumaticCraftAssembly(false);
            case "assembly_laser": return new PneumaticCraftAssembly(true);
            case "thermopneumatic": return new PneumaticCraftThermopneumatic();
            case "plastic_mixer": return new PneumaticCraftPlasticMixer();
            case "liquid_fuel": return new PneumaticCraftFluidMap(false);
            case "xp_fluid": return new PneumaticCraftFluidMap(true);
            case "amadron_static": return new PneumaticCraftAmadron(false);
            case "amadron_periodic": return new PneumaticCraftAmadron(true);
            default: return null;
        }
    }

    @Nullable public static BridgeAdapter open(String machine) {
        return GuardedAdapter.open(ID, machine, target(machine), null);
    }
}
