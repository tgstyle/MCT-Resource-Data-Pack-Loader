package mctmods.resourcedatapackloader.core.integration.thermal;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.item.ItemStack;

class ThermalRecipes implements ThermalMachine {
    private final String manager;
    private final String[] own;
    private final String[] tables;
    private final String[] inputs;
    private final String[] outputs;
    private final ThermalAdd adder;
    private final Set<Object> foreign = Collections.newSetFromMap(new IdentityHashMap<>());
    private final Map<Object, Home> homes = new IdentityHashMap<>();

    ThermalRecipes(String manager, String[] own, String[] others, String[] inputs, String[] outputs, ThermalAdd adder) {
        this.manager = manager;
        this.own = own;
        this.tables = new String[own.length + others.length];
        System.arraycopy(own, 0, tables, 0, own.length);
        System.arraycopy(others, 0, tables, own.length, others.length);
        this.inputs = inputs;
        this.outputs = outputs;
        this.adder = adder;
    }

    private Object table(String name) throws ReflectiveOperationException { return ThermalReflect.field(ThermalReflect.manager(manager), name); }

    private Map<Object, Home> locate(String[] names) throws ReflectiveOperationException {
        Map<Object, Home> found = new IdentityHashMap<>();
        for (String name : names) {
            Object table = table(name);
            for (Object key : ThermalTables.keys(table)) { found.putIfAbsent(ThermalTables.get(table, key), new Home(name, key)); }
        }
        return found;
    }

    private void refresh() throws ReflectiveOperationException { ThermalReflect.invoke(null, ThermalReflect.manager(manager), "refresh"); }

    private boolean owns(String name) {
        for (String table : own) {
            if (table.equals(name)) { return true; }
        }
        return false;
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        Set<Object> mine = locate(own).keySet();
        List<Object> out = new ArrayList<>(mine);
        if (foreign.isEmpty()) { return out; }
        for (Object recipe : locate(tables).keySet()) {
            if (foreign.contains(recipe) && !mine.contains(recipe)) { out.add(recipe); }
        }
        return out;
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return leaves(entry, inputs); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return leaves(entry, outputs); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        Home home = locate(tables).get(entry);
        if (home == null) { return -1; }
        ThermalTables.remove(table(home.table), home.key);
        homes.put(entry, home);
        foreign.remove(entry);
        removed(entry);
        refresh();
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        Home home = homes.remove(entry);
        if (home == null) { return; }
        ThermalTables.put(table(home.table), home.key, entry);
        if (!owns(home.table)) { foreign.add(entry); }
        restored(entry);
        refresh();
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException { added(entry, where); }

    List<Object> added(JsonObject entry, String where) throws ReflectiveOperationException {
        Map<Object, Home> before = locate(tables);
        adder.add(entry, where);
        Map<Object, Home> after = locate(tables);
        List<Object> fresh = new ArrayList<>();
        for (Object recipe : after.keySet()) {
            if (!before.containsKey(recipe)) { fresh.add(recipe); }
        }
        boolean displaced = false;
        for (Map.Entry<Object, Home> gone : before.entrySet()) {
            if (after.containsKey(gone.getKey())) { continue; }
            homes.put(gone.getKey(), gone.getValue());
            foreign.remove(gone.getKey());
            displaced = true;
        }
        if (fresh.isEmpty() && !displaced) { return fresh; }
        refresh();
        Set<Object> mine = locate(own).keySet();
        for (Object recipe : fresh) {
            if (!mine.contains(recipe)) { foreign.add(recipe); }
        }
        return fresh;
    }

    void removed(Object recipe) throws ReflectiveOperationException {}

    void restored(Object recipe) throws ReflectiveOperationException {}

    private static List<Object> leaves(Object recipe, String[] getters) throws ReflectiveOperationException {
        List<Object> out = new ArrayList<>();
        for (String getter : getters) {
            Object value = ThermalReflect.call(recipe, getter);
            if (value instanceof Iterable) {
                for (Object each : (Iterable<?>) value) { keep(out, each); }
            }
            else { keep(out, value); }
        }
        return out;
    }

    private static void keep(List<Object> out, Object value) {
        if (value != null && !(value instanceof ItemStack && ((ItemStack) value).isEmpty())) { out.add(value); }
    }

    private static final class Home {
        final String table;
        final Object key;

        Home(String table, Object key) {
            this.table = table;
            this.key = key;
        }
    }
}
