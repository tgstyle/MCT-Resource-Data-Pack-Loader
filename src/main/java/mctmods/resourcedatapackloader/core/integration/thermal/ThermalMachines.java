package mctmods.resourcedatapackloader.core.integration.thermal;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

final class ThermalMachines {
    static final List<String> NAMES = Collections.unmodifiableList(Arrays.asList("extruder_igneous", "extruder_sedimentary", "precipitator", "fisher", "steam", "enervation", "numismatic", "lapidary", "gourmand", "magmatic", "compression", "coolant", "fisher_bait", "tapper_item", "tapper_block", "tapper_fertilizer", "tapper_tree", "xp_collector", "diffuser"));
    private static final String[] ENERGY = {"energy"};
    private static final String[] HOT_COLD = {"hot", "cold"};
    private static final String[] INPUT = {"input"};

    private ThermalMachines() {}

    @Nullable static ThermalMachine of(String name) {
        switch (name) {
            case "extruder_igneous": return new ThermalOutputs("machine.ExtruderManager", "recipeMapIgneous", "outputListIgneous", "addRecipeIgneous", HOT_COLD, new String[] {"getInputHot", "getInputCold"});
            case "extruder_sedimentary": return new ThermalOutputs("machine.ExtruderManager", "recipeMapSedimentary", "outputListSedimentary", "addRecipeSedimentary", HOT_COLD, new String[] {"getInputHot", "getInputCold"});
            case "precipitator": return new ThermalOutputs("machine.PrecipitatorManager", "recipeMap", "outputList", "addRecipe", INPUT, new String[] {"getInput"});
            case "fisher": return new ThermalFisher();
            case "tapper_tree": return new ThermalLeaves();
            default: return keyed(name);
        }
    }

    @Nullable private static ThermalMachine keyed(String name) {
        ThermalSpec spec = spec(name);
        return spec == null ? null : new ThermalKeyed(spec);
    }

    @Nullable private static ThermalSpec spec(String name) {
        switch (name) {
            case "steam": return ThermalSpec.ints("dynamo.SteamManager", ThermalKind.COMPARABLE, new String[] {"fuelMap"}, ENERGY, "addFuel", "removeFuel");
            case "enervation": return ThermalSpec.ints("dynamo.EnervationManager", ThermalKind.COMPARABLE, new String[] {"fuelMap"}, ENERGY, "addFuel", "removeFuel");
            case "numismatic": return ThermalSpec.ints("dynamo.NumismaticManager", ThermalKind.COMPARABLE, new String[] {"fuelMap"}, ENERGY, "addFuel", "removeFuel");
            case "lapidary": return ThermalSpec.ints("dynamo.NumismaticManager", ThermalKind.COMPARABLE, new String[] {"gemFuelMap"}, ENERGY, "addGemFuel", "removeGemFuel");
            case "gourmand": return ThermalSpec.ints("dynamo.GourmandManager", ThermalKind.COMPARABLE, new String[] {"fuelMap"}, ENERGY, "addFuel", "removeFuel");
            case "magmatic": return ThermalSpec.ints("dynamo.MagmaticManager", ThermalKind.FLUID, new String[] {"fuelMap"}, ENERGY, "addFuel", "removeFuel");
            case "compression": return ThermalSpec.ints("dynamo.CompressionManager", ThermalKind.FLUID, new String[] {"fuelMap"}, ENERGY, "addFuel", "removeFuel");
            case "coolant": return ThermalSpec.ints("device.CoolantManager", ThermalKind.FLUID, new String[] {"coolantMap", "coolantFactorMap"}, new String[] {"rf", "factor"}, "addCoolant", "removeCoolant");
            case "fisher_bait": return ThermalSpec.ints("device.FisherManager", ThermalKind.COMPARABLE, new String[] {"baitMap"}, new String[] {"multiplier"}, "addBait", null);
            case "tapper_fertilizer": return ThermalSpec.ints("device.TapperManager", ThermalKind.COMPARABLE, new String[] {"fertilizerMap"}, new String[] {"multiplier"}, "addFertilizer", null);
            case "xp_collector": return ThermalSpec.ints("device.XpCollectorManager", ThermalKind.COMPARABLE, new String[] {"catalystMap", "catalystFactorMap"}, new String[] {"xp", "factor"}, "addCatalyst", null);
            case "diffuser": return ThermalSpec.ints("device.DiffuserManager", ThermalKind.COMPARABLE, new String[] {"reagentAmpMap", "reagentDurMap"}, new String[] {"amplifier", "duration"}, "addReagent", null);
            case "tapper_item": return ThermalSpec.tapper(ThermalKind.ITEM, "itemMap", "addItemMapping");
            case "tapper_block": return ThermalSpec.tapper(ThermalKind.BLOCK, "blockMap", "addBlockStateMapping");
            default: return null;
        }
    }
}
