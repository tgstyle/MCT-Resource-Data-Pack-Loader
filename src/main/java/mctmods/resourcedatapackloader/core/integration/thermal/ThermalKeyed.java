package mctmods.resourcedatapackloader.core.integration.thermal;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraftforge.fluids.FluidStack;

final class ThermalKeyed implements ThermalMachine {
    private final ThermalSpec spec;
    private final ThermalIssued issued = new ThermalIssued();

    ThermalKeyed(ThermalSpec spec) { this.spec = spec; }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        Class<?> type = ThermalReflect.manager(spec.manager);
        List<ThermalEntry> fresh = new ArrayList<>();
        for (Object key : ThermalTables.keys(ThermalReflect.field(type, spec.tables[0]))) {
            Object[] values = new Object[spec.tables.length];
            for (int i = 0; i < values.length; i++) { values[i] = ThermalTables.get(ThermalReflect.field(type, spec.tables[i]), key); }
            fresh.add(new ThermalEntry(key, values));
        }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(spec.kind.leaf(((ThermalEntry) entry).key)); }

    @Override public List<Object> outputs(Object entry) {
        List<Object> out = new ArrayList<>();
        if (!spec.fluidValue) { return out; }
        for (Object value : ((ThermalEntry) entry).values) {
            if (value instanceof FluidStack) { out.add(value); }
        }
        return out;
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        Object key = ((ThermalEntry) entry).key;
        Class<?> type = ThermalReflect.manager(spec.manager);
        if (!ThermalTables.has(ThermalReflect.field(type, spec.tables[0]), key)) { return -1; }
        if (spec.remove != null) { ThermalReflect.invoke(null, type, spec.remove, spec.kind == ThermalKind.FLUID ? key : spec.kind.leaf(key)); }
        else {
            for (String table : spec.tables) { ThermalTables.remove(ThermalReflect.field(type, table), key); }
        }
        return ThermalTables.has(ThermalReflect.field(type, spec.tables[0]), key) ? -1 : 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        ThermalEntry kept = (ThermalEntry) entry;
        Class<?> type = ThermalReflect.manager(spec.manager);
        for (int i = 0; i < spec.tables.length; i++) { ThermalTables.put(ThermalReflect.field(type, spec.tables[i]), kept.key, kept.values[i]); }
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Object[] args = new Object[spec.members.length + 1];
        args[0] = spec.kind == ThermalKind.FLUID ? ThermalJson.fluidName(entry, where) : ThermalJson.item(entry, "input", where);
        for (int i = 0; i < spec.members.length; i++) { args[i + 1] = spec.fluidValue ? ThermalJson.fluid(entry, spec.members[i], where) : ThermalJson.number(entry, spec.members[i], where); }
        for (Object arg : args) {
            if (arg == null) { return; }
        }
        Object result = ThermalReflect.invoke(null, ThermalReflect.manager(spec.manager), spec.add, args);
        if (Boolean.FALSE.equals(result)) { ThermalJson.fail(where, "Thermal Expansion refused the entry"); }
    }
}
