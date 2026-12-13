package mctmods.resourcedatapackloader.core.integration.thermal;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;

import com.google.common.collect.Multimap;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.minecraft.block.state.IBlockState;

final class ThermalLeaves implements ThermalMachine {
    private static final String MANAGER = "device.TapperManager";
    private static final String TABLE = "leafMap";
    private final ThermalIssued issued = new ThermalIssued();

    private static Multimap<Object, Object> table() throws ReflectiveOperationException { return ReflectionUtil.cast(ThermalReflect.field(ThermalReflect.manager(MANAGER), TABLE)); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<ThermalEntry> fresh = new ArrayList<>();
        for (Map.Entry<Object, Object> pair : table().entries()) { fresh.add(new ThermalEntry(pair.getKey(), pair.getValue())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(ThermalKind.BLOCK.leaf(((ThermalEntry) entry).key)); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(ThermalKind.BLOCK.leaf(((ThermalEntry) entry).values[0])); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        ThermalEntry pair = (ThermalEntry) entry;
        Multimap<Object, Object> table = table();
        if (table.size() == 1 && table.containsEntry(pair.key, pair.values[0])) {
            ContentLog.LOGGER.error("Recipe bridge machine {} (thermalexpansion_native): keeping its last entry, since Thermal Expansion crashes without one", "tapper_tree");
            return -1;
        }
        return table.remove(pair.key, pair.values[0]) ? 0 : -1;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        ThermalEntry pair = (ThermalEntry) entry;
        table().put(pair.key, pair.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        IBlockState log = ThermalJson.state(entry, "log", where);
        IBlockState leaf = ThermalJson.state(entry, "leaf", where);
        if (log == null || leaf == null) { return; }
        Object result = ThermalReflect.invoke(null, ThermalReflect.manager(MANAGER), "addLeafMapping", log, leaf);
        if (Boolean.FALSE.equals(result)) { ThermalJson.fail(where, "Thermal Expansion refused the entry"); }
    }
}
