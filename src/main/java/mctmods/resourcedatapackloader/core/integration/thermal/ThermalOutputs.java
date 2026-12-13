package mctmods.resourcedatapackloader.core.integration.thermal;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class ThermalOutputs implements ThermalMachine {
    private static final String WRAPPER = "cofh.core.util.ItemWrapper";
    private static final String HELPER = "cofh.core.util.helpers.ItemHelper";
    private final String manager;
    private final String mapField;
    private final String listField;
    private final String add;
    private final String[] fluids;
    private final String[] getters;

    ThermalOutputs(String manager, String mapField, String listField, String add, String[] fluids, String[] getters) {
        this.manager = manager;
        this.mapField = mapField;
        this.listField = listField;
        this.add = add;
        this.fluids = fluids;
        this.getters = getters;
    }

    private Map<Object, Object> map() throws ReflectiveOperationException { return ReflectionUtil.cast(ThermalReflect.field(ThermalReflect.manager(manager), mapField)); }

    private List<Object> list() throws ReflectiveOperationException { return ReflectionUtil.cast(ThermalReflect.field(ThermalReflect.manager(manager), listField)); }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(map().values()); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        List<Object> out = new ArrayList<>();
        for (String getter : getters) { out.add(ThermalReflect.call(entry, getter)); }
        return out;
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(ThermalReflect.call(entry, "getOutput")); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        boolean gone = false;
        for (Iterator<Object> it = map().values().iterator(); it.hasNext() && !gone;) {
            if (it.next() != entry) { continue; }
            it.remove();
            gone = true;
        }
        if (!gone) { return -1; }
        int index = indexOf(list(), ThermalReflect.call(entry, "getOutput"));
        prune();
        return Math.max(0, index);
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        Object output = ThermalReflect.call(entry, "getOutput");
        map().put(ThermalReflect.create(WRAPPER, output), entry);
        List<Object> list = list();
        if (indexOf(list, output) < 0) { list.add(Math.max(0, Math.min(index, list.size())), output); }
        prune();
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Object[] args = new Object[fluids.length + 2];
        args[0] = ThermalJson.number(entry, "energy", where);
        args[1] = ThermalJson.item(entry, "output", where);
        for (int i = 0; i < fluids.length; i++) { args[i + 2] = ThermalJson.fluid(entry, fluids[i], where); }
        for (Object arg : args) {
            if (arg == null) { return; }
        }
        if (ThermalReflect.invoke(null, ThermalReflect.manager(manager), add, args) == null) { ThermalJson.fail(where, "Thermal Expansion refused the entry"); }
    }

    private void prune() throws ReflectiveOperationException {
        List<Object> list = list();
        List<Object> recipes = entries();
        for (int i = list.size() - 1; i >= 0; i--) {
            boolean keyed = false;
            for (Object recipe : recipes) { keyed |= identical(list.get(i), ThermalReflect.call(recipe, "getOutput")); }
            if (!keyed) { list.remove(i); }
        }
    }

    private static int indexOf(List<Object> list, Object stack) throws ReflectiveOperationException {
        for (int i = 0; i < list.size(); i++) {
            if (identical(stack, list.get(i))) { return i; }
        }
        return -1;
    }

    private static boolean identical(Object first, Object second) throws ReflectiveOperationException {
        return Boolean.TRUE.equals(ThermalReflect.invoke(null, ThermalReflect.type(HELPER), "itemsIdentical", first, second));
    }
}
