package mctmods.resourcedatapackloader.core.integration.prodigytech;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class ProdigyTechNativeAdapter {
    private static final String ID = "prodigytech_native";
    private static final String ROTARY_GRINDER = "rotary_grinder";
    private static final String MAGNETIC_REASSEMBLER = "magnetic_reassembler";
    private static final String ORE_REFINERY = "ore_refinery";
    private static final String HEAT_SAWMILL = "heat_sawmill";
    private static final String ATOMIC_RESHAPER = "atomic_reshaper";
    private static final String EXPLOSION_FURNACE = "explosion_furnace";
    private static final String EXPLOSIVE = "explosive";
    private static final String DAMPENER = "dampener";
    private static final String PRIMORDIALIS_REACTOR = "primordialis_reactor";
    private static final String SOLDERER = "solderer";
    private static final String ZORRA_SWORD = "zorra_sword";
    private static final String ZORRA_BOW = "zorra_bow";

    private ProdigyTechNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        AdapterTarget target = target(machine);
        if (target != null) { return new GuardedAdapter(ID, machine, target); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}, {}, {}, {}, {}, {}, {}, {}, {}, {}, {}]", ID, machine, ROTARY_GRINDER, MAGNETIC_REASSEMBLER, ORE_REFINERY, HEAT_SAWMILL, ATOMIC_RESHAPER, EXPLOSION_FURNACE, EXPLOSIVE, DAMPENER, PRIMORDIALIS_REACTOR, SOLDERER, ZORRA_SWORD, ZORRA_BOW);
        return null;
    }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case ROTARY_GRINDER: return new ProdigyTechSimple("RotaryGrinderManager", "rotaryGrinderProcessTime", false);
            case MAGNETIC_REASSEMBLER: return new ProdigyTechSimple("MagneticReassemblerManager", "magneticReassemblerProcessTime", false);
            case ORE_REFINERY: return new ProdigyTechSimple("OreRefineryManager", "oreRefineryProcessTime", true);
            case HEAT_SAWMILL: return new ProdigyTechSimple("HeatSawmillManager", "heatSawmillProcessTime", true);
            case ATOMIC_RESHAPER: return new ProdigyTechReshaper();
            case EXPLOSION_FURNACE: return new ProdigyTechExplosionFurnace();
            case EXPLOSIVE: return new ProdigyTechAdditives("EXPLOSIVES", "addExplosive");
            case DAMPENER: return new ProdigyTechAdditives("DAMPENERS", "addDampener");
            case PRIMORDIALIS_REACTOR: return new ProdigyTechReactor();
            case SOLDERER: return new ProdigyTechSolderer();
            case ZORRA_SWORD: return new ProdigyTechZorra("SWORD");
            case ZORRA_BOW: return new ProdigyTechZorra("BOW");
            default: return null;
        }
    }
}
