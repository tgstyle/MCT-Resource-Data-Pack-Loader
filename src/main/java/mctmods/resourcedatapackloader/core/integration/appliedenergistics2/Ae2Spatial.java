package mctmods.resourcedatapackloader.core.integration.appliedenergistics2;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;

final class Ae2Spatial implements AdapterTarget {
    private static final String CLASS = "class";
    private final AdapterIssued issued = new AdapterIssued();

    private static Object registry() throws ReflectiveOperationException { return Ae2Access.registry("movable", "appeng.api.movable.IMovableRegistry"); }

    private static List<Class<?>> whitelist(Object registry) throws ReflectiveOperationException { return Ae2Access.held(registry, "test"); }

    private static void forget(Object registry) throws ReflectiveOperationException {
        Map<Class<?>, Object> valid = Ae2Access.held(registry, "Valid");
        valid.clear();
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Class<?> held : whitelist(registry())) { fresh.add(new AdapterEntry(held)); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) { return Collections.singletonList(((Class<?>) ((AdapterEntry) entry).key).getName()); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        Object registry = registry();
        int index = whitelist(registry).indexOf((Class<?>) ((AdapterEntry) entry).key);
        if (index < 0) { return -1; }
        whitelist(registry).remove(index);
        forget(registry);
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        Object registry = registry();
        List<Class<?>> held = whitelist(registry);
        held.add(Math.min(Math.max(index, 0), held.size()), (Class<?>) ((AdapterEntry) entry).key);
        forget(registry);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, Collections.singletonList(CLASS));
        Class<?> type = load(entry, where);
        if (type == null) { return; }
        Object registry = registry();
        if (whitelist(registry).contains(type)) {
            AdapterJson.fail(where, type.getName() + " is already on the spatial whitelist");
            return;
        }
        AdapterReflect.call(registry, "whiteListTileEntity", type);
        forget(registry);
    }

    @Nullable private static Class<?> load(JsonObject entry, String where) {
        String name = Json.text(entry.get(CLASS));
        if (name == null || name.trim().isEmpty()) { return AdapterJson.fail(where, "class must be a tile entity class name"); }
        Class<?> type;
        try { type = Class.forName(name.trim(), false, AdapterReflect.class.getClassLoader()); }
        catch (ClassNotFoundException | LinkageError ex) { return AdapterJson.fail(where, "class " + name.trim() + " is unknown"); }
        if (type == TileEntity.class || !TileEntity.class.isAssignableFrom(type)) { return AdapterJson.fail(where, "class " + type.getName() + " must be a tile entity subclass"); }
        return type;
    }
}
