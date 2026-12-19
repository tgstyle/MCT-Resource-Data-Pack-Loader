package mctmods.resourcedatapackloader.core.integration.thermal;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class ThermalReactants extends ThermalRecipes {
    private static final String[] SETS = {"validFluids", "validFluidsElemental"};
    private final Map<Object, List<String>> recorded = new IdentityHashMap<>();

    ThermalReactants(ThermalAdd adder) { super("dynamo.ReactantManager", new String[] {"reactionMap"}, new String[0], new String[] {"getReactant"}, new String[0], adder); }

    private static Set<String> names(String set) throws ReflectiveOperationException { return ReflectionUtil.cast(ThermalReflect.field(ThermalReflect.manager("dynamo.ReactantManager"), set)); }

    private static String fluidName(Object reaction) throws ReflectiveOperationException { return (String) ThermalReflect.call(reaction, "getFluidName"); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Map<String, Set<String>> before = new HashMap<>();
        for (String set : SETS) { before.put(set, new HashSet<>(names(set))); }
        for (Object reaction : added(entry, where)) {
            String name = fluidName(reaction);
            List<String> put = new ArrayList<>();
            for (String set : SETS) {
                if (!before.get(set).contains(name) && names(set).contains(name)) { put.add(set); }
            }
            recorded.put(reaction, put);
        }
    }

    @Override void removed(Object reaction) throws ReflectiveOperationException {
        List<String> put = recorded.get(reaction);
        if (put == null) { return; }
        String name = fluidName(reaction);
        for (Object other : entries()) {
            if (name.equals(fluidName(other))) { return; }
        }
        for (String set : put) { names(set).remove(name); }
    }

    @Override void restored(Object reaction) throws ReflectiveOperationException {
        List<String> put = recorded.get(reaction);
        if (put == null) { return; }
        String name = fluidName(reaction);
        for (String set : put) { names(set).add(name); }
    }
}
