package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.SideUtils;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class AstralNativeAdapter {
    private static final String ID = "astralsorcery_native";
    private static final String ALTAR = "altar";
    private static final String MAP_EFFECT = "map_effect";
    private static final String RESEARCH = "research";
    private static final String CONSTELLATION = "constellation";
    private static final String PERK = "perk";

    private AstralNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        AstralOreChance ore = AstralOreChance.of(machine);
        if (ore != null) { return new GuardedAdapter(ID, machine, ore); }
        if (ALTAR.equals(machine)) { return new GuardedAdapter(ID, machine, new AstralAltar()); }
        if (MAP_EFFECT.equals(machine)) { return new GuardedAdapter(ID, machine, new AstralMapEffect()); }
        if (CONSTELLATION.equals(machine)) { return new GuardedAdapter(ID, machine, new AstralConstellation()); }
        if (RESEARCH.equals(machine)) {
            boolean client = SideUtils.isClient();
            if (!client) { ContentLog.LOGGER.info("astral research is client-only, skipped on this side"); }
            return new GuardedAdapter(ID, machine, new AstralResearch(client));
        }
        if (PERK.equals(machine)) { return new GuardedAdapter(ID, machine, new AstralPerk()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows {}, {}, {}, {}, {}, {}", ID, machine, AstralOreChance.names(), ALTAR, MAP_EFFECT, RESEARCH, CONSTELLATION, PERK);
        return null;
    }
}
