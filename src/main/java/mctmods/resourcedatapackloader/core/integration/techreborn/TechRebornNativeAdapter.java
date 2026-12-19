package mctmods.resourcedatapackloader.core.integration.techreborn;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;
import mctmods.resourcedatapackloader.core.util.bridge.TableAdapter;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;
import javax.annotation.Nullable;

public final class TechRebornNativeAdapter {
    static final String RECIPES = "techreborn.api.recipe.Recipes";
    static final String FUELS = "techreborn.api.recipe.Fuels";
    private static final String ID = "techreborn_native";
    private static final Map<String, Supplier<AdapterTarget>> MACHINES = new LinkedHashMap<>();

    static {
        MACHINES.put("alloy_smelter", () -> new TechRebornRecipes("alloySmelter", 2, 2, 1));
        MACHINES.put("assembling_machine", () -> new TechRebornRecipes("assemblingMachine", 2, 2, 1));
        MACHINES.put("centrifuge", () -> new TechRebornRecipes("centrifuge", 1, 2, 4));
        MACHINES.put("chemical_reactor", () -> new TechRebornRecipes("chemicalReactor", 2, 2, 1));
        MACHINES.put("compressor", () -> new TechRebornRecipes("compressor", 1, 1, 1));
        MACHINES.put("extractor", () -> new TechRebornRecipes("extractor", 1, 1, 1));
        MACHINES.put("grinder", () -> new TechRebornRecipes("grinder", 1, 1, 1));
        MACHINES.put("plate_bending_machine", () -> new TechRebornRecipes("plateBendingMachine", 1, 1, 1));
        MACHINES.put("solid_canning_machine", () -> new TechRebornRecipes("solidCanningMachine", 2, 2, 1));
        MACHINES.put("wire_mill", () -> new TechRebornRecipes("wireMill", 1, 1, 1));
        MACHINES.put("blast_furnace", () -> new TechRebornOldRecipes("BLAST_FURNACE_RECIPE", "BlastFurnaceRecipe", 1, 2, 2, 128, "neededHeat"));
        MACHINES.put("distillation_tower", () -> new TechRebornOldRecipes("DISTILLATION_TOWER_RECIPE", "DistillationTowerRecipe", 1, 2, 4, 0, "oreDict"));
        MACHINES.put("implosion_compressor", () -> new TechRebornOldRecipes("IMPLOSION_COMPRESSOR_RECIPE", "ImplosionCompressorRecipe", 1, 2, 2, 0));
        MACHINES.put("industrial_electrolyzer", () -> new TechRebornOldRecipes("INDUSTRIAL_ELECTROLYZER_RECIPE", "IndustrialElectrolyzerRecipe", 1, 2, 4, 0, "oreDict"));
        MACHINES.put("industrial_grinder", () -> new TechRebornOldRecipes("INDUSTRIAL_GRINDER_RECIPE", "IndustrialGrinderRecipe", 1, 1, 4, 0, "fluidInput", "oreDict"));
        MACHINES.put("industrial_sawmill", () -> new TechRebornOldRecipes("INDUSTRIAL_SAWMILL_RECIPE", "IndustrialSawmillRecipe", 1, 1, 3, 0, "fluidInput", "oreDict"));
        MACHINES.put("scrapbox", () -> new TechRebornOldRecipes("SCRAPBOX_RECIPE", "ScrapboxRecipe", 0, 0, 1, 0));
        MACHINES.put("vacuum_freezer", () -> new TechRebornOldRecipes("VACUUM_FREEZER_RECIPE", "VacuumFreezerRecipe", 1, 1, 1, 0));
        MACHINES.put("fluid_replicator", TechRebornReplicator::new);
        MACHINES.put("fusion_reactor", TechRebornFusion::new);
        MACHINES.put("rolling_machine", () -> new TableAdapter(new TechRebornRolling()));
        MACHINES.put("fuel_diesel_generator", () -> new TechRebornFuels("dieselGenerator"));
        MACHINES.put("fuel_gas_turbine", () -> new TechRebornFuels("gasTurbine"));
        MACHINES.put("fuel_plasma_generator", () -> new TechRebornFuels("plasmaGenerator"));
        MACHINES.put("fuel_semi_fluid_generator", () -> new TechRebornFuels("semiFluidGenerator"));
        MACHINES.put("fuel_thermal_generator", () -> new TechRebornFuels("thermalGenerator"));
    }

    private TechRebornNativeAdapter() {}

    @Nullable public static BridgeAdapter open(String machine) {
        Supplier<AdapterTarget> target = MACHINES.get(machine);
        if (target != null) { return new GuardedAdapter(ID, machine, target.get()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows {}", ID, machine, MACHINES.keySet());
        return null;
    }
}
