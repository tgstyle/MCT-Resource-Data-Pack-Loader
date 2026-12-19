package mctmods.resourcedatapackloader.core.integration.calculator;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.integration.calculator.CalculatorRecipes.Kind;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;

public final class CalculatorNativeAdapter {
    private static final String ID = "calculator_native";
    private static final Map<String, CalculatorRecipes.Machine> MACHINES = new LinkedHashMap<>();

    static {
        put("calculator", "CalculatorRecipes", Kind.ITEMS, 2, 1);
        put("scientific_calculator", "ScientificRecipes", Kind.ITEMS, 2, 1);
        put("atomic_calculator", "AtomicCalculatorRecipes", Kind.ITEMS, 3, 1);
        put("flawless_calculator", "FlawlessCalculatorRecipes", Kind.ITEMS, 4, 1);
        put("algorithm_separator", "AlgorithmSeparatorRecipes", Kind.ITEMS, 1, 2);
        put("stone_separator", "StoneSeparatorRecipes", Kind.ITEMS, 1, 2);
        put("precision_chamber", "PrecisionChamberRecipes", Kind.ITEMS, 1, 2);
        put("processing_chamber", "ProcessingChamberRecipes", Kind.ITEMS, 1, 1);
        put("reassembly_chamber", "ReassemblyChamberRecipes", Kind.ITEMS, 1, 1);
        put("restoration_chamber", "RestorationChamberRecipes", Kind.ITEMS, 1, 1);
        put("extraction_chamber", "ExtractionChamberRecipes", Kind.EXTRACTION, 1, 2);
        put("analysing_chamber", "AnalysingChamberRecipes", Kind.ANALYSING, 2, 1);
        put("fabrication_chamber", "FabricationChamberRecipes", Kind.FABRICATION, 1, 1);
        put("conductor_mast", "ConductorMastRecipes", Kind.VALUE, 1, 1);
        put("glowstone_extractor", "GlowstoneExtractorRecipes", Kind.VALUE, 1, 0);
        put("health_processor", "HealthProcessorRecipes", Kind.VALUE, 1, 0);
        put("redstone_extractor", "RedstoneExtractorRecipes", Kind.VALUE, 1, 0);
        put("starch_extractor", "StarchExtractorRecipes", Kind.VALUE, 1, 0);
    }

    private CalculatorNativeAdapter() {}

    private static void put(String machine, String helper, Kind kind, int inputs, int outputs) { MACHINES.put(machine, new CalculatorRecipes.Machine(helper, kind, inputs, outputs)); }

    @Nullable public static BridgeAdapter open(String machine) {
        CalculatorRecipes.Machine found = MACHINES.get(machine);
        if (found != null) { return new GuardedAdapter(ID, machine, new CalculatorRecipes(found)); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows {}", ID, machine, MACHINES.keySet());
        return null;
    }
}
