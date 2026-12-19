package mctmods.resourcedatapackloader.core.integration.thermal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

final class ThermalRecipeMachines {
    private static final String[] COMPACTOR = {"recipeMapAll", "recipeMapPlate", "recipeMapCoin", "recipeMapGear"};
    private static final String[] NONE = {};

    private ThermalRecipeMachines() {}

    private static String[] without(String table) {
        List<String> rest = new ArrayList<>(Arrays.asList(COMPACTOR));
        rest.remove(table);
        return rest.toArray(new String[0]);
    }

    static ThermalMachine compactor(String table, String mode) {
        return new ThermalRecipes("machine.CompactorManager", new String[] {table}, without(table), new String[] {"getInput"}, new String[] {"getOutput"}, ThermalAdders.compactor(mode));
    }

    static ThermalMachine factorizer(String table, String other, boolean reverse) {
        return new ThermalRecipes("device.FactorizerManager", new String[] {table}, new String[] {other}, new String[] {"getInput"}, new String[] {"getOutput"}, ThermalAdders.factorizer(reverse));
    }

    static ThermalMachine transposerFill() {
        return new ThermalRecipes("machine.TransposerManager", new String[] {"recipeMapFill"}, new String[] {"recipeMapExtract"}, new String[] {"getInput", "getFluid"}, new String[] {"getOutput"}, ThermalAdders.transposerFill());
    }

    static ThermalMachine transposerExtract() {
        return new ThermalRecipes("machine.TransposerManager", new String[] {"recipeMapExtract"}, new String[] {"recipeMapFill"}, new String[] {"getInput"}, new String[] {"getOutput", "getFluid"}, ThermalAdders.transposerExtract());
    }

    static ThermalMachine insolator() {
        return new ThermalRecipes("machine.InsolatorManager", new String[] {"recipeMap"}, NONE, new String[] {"getPrimaryInput", "getSecondaryInput"}, new String[] {"getPrimaryOutput", "getSecondaryOutput"}, ThermalAdders.insolator());
    }

    static ThermalMachine refineryPotion() {
        return new ThermalRecipes("machine.RefineryManager", new String[] {"recipeMapPotion"}, NONE, new String[] {"getInput"}, new String[] {"getOutputFluid", "getOutputItem"}, ThermalAdders.refineryPotion());
    }

    static ThermalMachine reactant(boolean elemental) { return new ThermalReactants(ThermalAdders.reactant(elemental)); }

    static ThermalMachine centrifuge(String table, String other, String method, boolean chanceRequired) {
        return new ThermalRecipes("machine.CentrifugeManager", new String[] {table}, new String[] {other}, new String[] {"getInput"}, new String[] {"getOutput", "getFluid"}, ThermalAdders.centrifuge(method, chanceRequired));
    }
}
