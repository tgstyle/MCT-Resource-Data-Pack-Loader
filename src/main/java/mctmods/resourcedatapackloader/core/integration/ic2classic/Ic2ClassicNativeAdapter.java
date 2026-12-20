package mctmods.resourcedatapackloader.core.integration.ic2classic;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeAdapters.BridgeAdapter;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.GuardedAdapter;

import javax.annotation.Nullable;

public final class Ic2ClassicNativeAdapter {
    private static final String ID = "ic2classic_native";
    private static final String CANNING = "canning";
    private static final String FUEL = "fuel";
    private static final String AMPLIFIER = "amplifier";
    private static final String REPAIR = "repair";
    private static final String EFFECT = "effect";
    private static final String BOTH = "both";
    private static final String MARKER = "ic2.api.classic.recipe.machine.ICannerRegistry";
    private static final String REGISTRY = "ic2.core.block.machine.recipes.managers.CanningMachineRegistry";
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

    static <T> T registryField(String name) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(REGISTRY), name).get(registry())); }

    @Nullable public static BridgeAdapter open(String machine) {
        if (CANNING.equals(machine)) { return new GuardedAdapter(ID, machine, new Ic2ClassicCanner()); }
        if (FUEL.equals(machine)) { return new GuardedAdapter(ID, machine, new Ic2ClassicFuel()); }
        if (AMPLIFIER.equals(machine)) { return new GuardedAdapter(ID, machine, new Ic2ClassicAmplifier()); }
        if (REPAIR.equals(machine)) { return new GuardedAdapter(ID, machine, new Ic2ClassicRepair()); }
        if (EFFECT.equals(machine)) { return new GuardedAdapter(ID, machine, new Ic2ClassicEffect()); }
        if (BOTH.equals(machine)) { return new GuardedAdapter(ID, machine, new Ic2ClassicElectrolyzerBoth()); }
        ContentLog.LOGGER.error("The {} adapter has no machine {}, it knows [{}, {}, {}, {}, {}, {}]", ID, machine, CANNING, FUEL, AMPLIFIER, REPAIR, EFFECT, BOTH);
        return null;
    }
}
