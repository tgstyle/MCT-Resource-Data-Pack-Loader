package mctmods.resourcedatapackloader.core.integration.thaumcraft;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class ThaumcraftNativeAdapter {
    private static final String ID = "thaumcraft_native";
    private static final String CRUCIBLE = "crucible";
    private static final String INFUSION = "infusion";

    private ThaumcraftNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        return GuardedAdapter.open(ID, machine, target(machine), "[crucible, infusion, arcane_shaped, arcane_shapeless, object_aspects, entity_aspects, scannable, smelting_bonus, warp, research_category, aspect]");
    }

    @Nullable private static AdapterTarget target(String machine) {
        switch (machine) {
            case CRUCIBLE: return new ThaumcraftCrucible();
            case INFUSION: return new ThaumcraftInfusion();
            case "arcane_shaped": return new ThaumcraftArcaneShaped();
            case "arcane_shapeless": return new ThaumcraftArcaneShapeless();
            case "object_aspects": return new ThaumcraftObjectAspects();
            case "entity_aspects": return new ThaumcraftEntityAspects();
            case "scannable": return new ThaumcraftScannable();
            case "smelting_bonus": return new ThaumcraftSmeltingBonus();
            case "warp": return new ThaumcraftWarp();
            case "research_category": return new ThaumcraftResearchCategory();
            case "aspect": return new ThaumcraftAspectRegistry();
            default: return null;
        }
    }
}
