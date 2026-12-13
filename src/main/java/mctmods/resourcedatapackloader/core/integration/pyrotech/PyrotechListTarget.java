package mctmods.resourcedatapackloader.core.integration.pyrotech;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

abstract class PyrotechListTarget extends PyrotechTarget {
    private Map<String, List<Object>> lists;

    abstract String[][] sources();

    abstract Collection<String> keys();

    @Nullable abstract Object element(JsonObject entry, String where);

    private Map<String, List<Object>> lists() throws ReflectiveOperationException {
        if (lists != null) { return lists; }
        Map<String, List<Object>> found = new LinkedHashMap<>();
        for (String[] source : sources()) { found.put(source[0], ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(source[1]), source[2]))); }
        lists = found;
        return found;
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<String, List<Object>> each : lists().entrySet()) {
            for (Object element : each.getValue()) { fresh.add(new AdapterEntry(each.getKey(), element)); }
        }
        return stable(fresh);
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        List<Object> list = lists().get((String) held.key);
        if (list == null) { return -1; }
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) != held.values[0]) { continue; }
            list.remove(i);
            return i;
        }
        return -1;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        List<Object> list = lists().get((String) held.key);
        list.add(Math.min(Math.max(index, 0), list.size()), held.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, keys());
        List<Object> list = pick(lists(), entry, where);
        if (list == null) { return; }
        Object element = element(entry, where);
        if (element != null) { list.add(element); }
    }
}
