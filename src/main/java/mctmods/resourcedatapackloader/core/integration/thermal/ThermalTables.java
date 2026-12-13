package mctmods.resourcedatapackloader.core.integration.thermal;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

final class ThermalTables {
    private ThermalTables() {}

    static List<Object> keys(Object table) throws ReflectiveOperationException {
        Collection<Object> keys = ReflectionUtil.cast(table instanceof Map ? ((Map<?, ?>) table).keySet() : ThermalReflect.call(table, "keySet"));
        return new ArrayList<>(keys);
    }

    static boolean has(Object table, Object key) throws ReflectiveOperationException {
        return table instanceof Map ? ((Map<?, ?>) table).containsKey(key) : Boolean.TRUE.equals(ThermalReflect.call(table, "containsKey", key));
    }

    static Object get(Object table, Object key) throws ReflectiveOperationException {
        return table instanceof Map ? ((Map<?, ?>) table).get(key) : ThermalReflect.call(table, "get", key);
    }

    static void put(Object table, Object key, Object value) throws ReflectiveOperationException {
        if (table instanceof Map) { ReflectionUtil.<Map<Object, Object>>cast(table).put(key, value); }
        else { ThermalReflect.call(table, "put", key, value); }
    }

    static void remove(Object table, Object key) throws ReflectiveOperationException {
        if (table instanceof Map) { ((Map<?, ?>) table).remove(key); }
        else { ThermalReflect.call(table, "remove", key); }
    }
}
