package mctmods.resourcedatapackloader.core.integration.ic2;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;

final class Ic2Fluids {
    private static final String RECIPES = "ic2.api.recipe.Recipes";

    private Ic2Fluids() {}

    static Object manager(String member) throws ReflectiveOperationException {
        Object value = AdapterReflect.field(AdapterReflect.type(RECIPES), member);
        if (value == null) { throw new IllegalStateException("the IC2 " + member + " manager is not built yet"); }
        return value;
    }

    static Map<String, Object> map(Object manager) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(manager.getClass(), "fluidMap").get(manager)); }

    static List<Object> entries(AdapterIssued issued, Map<String, Object> map) {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<String, Object> held : map.entrySet()) { fresh.add(new AdapterEntry(held.getKey(), held.getValue())); }
        return issued.stable(fresh);
    }

    static List<Object> inputs(Object entry) { return Collections.singletonList(((AdapterEntry) entry).key); }

    static int remove(Map<String, Object> map, Object entry) {
        AdapterEntry held = (AdapterEntry) entry;
        return map.remove((String) held.key, held.values[0]) ? 0 : -1;
    }

    static void restore(Map<String, Object> map, Object entry) {
        AdapterEntry held = (AdapterEntry) entry;
        map.put((String) held.key, held.values[0]);
    }

    static void output(List<Object> into, String name, int amount) {
        into.add(name);
        Fluid fluid = AdapterJson.fluid(name);
        if (fluid != null) { into.add(new FluidStack(fluid, amount)); }
    }
}
