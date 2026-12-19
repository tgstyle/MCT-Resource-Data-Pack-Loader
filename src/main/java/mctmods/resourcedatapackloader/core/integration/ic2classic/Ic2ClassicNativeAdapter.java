package mctmods.resourcedatapackloader.core.integration.ic2classic;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class Ic2ClassicNativeAdapter {
    private static final String ID = "ic2classic_native";
    private static final String CANNING = "canning";
    private static final String FUEL = "fuel";
    private static final String AMPLIFIER = "amplifier";
    private static final String REPAIR = "repair";
    private static final String MARKER = "ic2.api.classic.recipe.machine.ICannerRegistry";
    private static final String RECIPES = "ic2.api.classic.recipe.ClassicRecipes";

    private Ic2ClassicNativeAdapter() {}

    public static boolean present() {
        try {
            Class.forName(MARKER, false, Ic2ClassicNativeAdapter.class.getClassLoader());
            return true;
        }
        catch (ClassNotFoundException ex) { return false; }
    }

    static Object classic(String field) throws ReflectiveOperationException {
        Object value = AdapterReflect.field(AdapterReflect.type(RECIPES), field);
        if (value == null) { throw new IllegalStateException("the IC2 Classic " + field + " store is not built yet"); }
        return value;
    }

    static Object registry() throws ReflectiveOperationException { return classic("canningMachine"); }

    @Nullable public static BridgeAdapter open(String machine) {
        if (CANNING.equals(machine)) { return new GuardedAdapter(ID, machine, new Ic2ClassicCanner()); }
        if (FUEL.equals(machine)) { return new GuardedAdapter(ID, machine, new Ic2ClassicFuel()); }
        if (AMPLIFIER.equals(machine)) { return new GuardedAdapter(ID, machine, new Ic2ClassicAmplifier()); }
        if (REPAIR.equals(machine)) { return new GuardedAdapter(ID, machine, new Ic2ClassicRepair()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}, {}, {}]", ID, machine, CANNING, FUEL, AMPLIFIER, REPAIR);
        return null;
    }
}
