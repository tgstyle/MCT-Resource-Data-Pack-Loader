package mctmods.resourcedatapackloader.core.integration.chisel;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class ChiselCarving implements AdapterTarget {
    private static final String UTILS = "team.chisel.api.carving.CarvingUtils";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("group", "output", "order"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Object registry() throws ReflectiveOperationException {
        Object registry = AdapterReflect.field(AdapterReflect.type(UTILS), "chisel");
        if (registry == null) { throw new IllegalStateException("the Chisel carving registry is not built yet"); }
        return registry;
    }

    private static List<String> names() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.call(registry(), "getSortedGroupNames")); }

    private static List<Object> variations(Object group) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.call(group, "getVariations")); }

    private static String nameOf(Object group) throws ReflectiveOperationException { return (String) AdapterReflect.call(group, "getName"); }

    private static ItemStack stackOf(Object variation) throws ReflectiveOperationException { return (ItemStack) AdapterReflect.call(variation, "getStack"); }

    private static boolean isGroup(AdapterEntry entry) { return entry.values.length == 0; }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        Object registry = registry();
        List<AdapterEntry> fresh = new ArrayList<>();
        for (String name : names()) {
            Object group = AdapterReflect.call(registry, "getGroup", name);
            if (group == null) { continue; }
            fresh.add(new AdapterEntry(group));
            for (Object variation : variations(group)) { fresh.add(new AdapterEntry(variation, name)); }
        }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        return isGroup(held) ? Collections.singletonList(nameOf(held.key)) : Collections.emptyList();
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        return isGroup(held) ? Collections.emptyList() : Collections.singletonList(stackOf(held.key));
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        Object registry = registry();
        if (isGroup(held)) {
            String name = nameOf(held.key);
            int index = names().indexOf(name);
            return AdapterReflect.call(registry, "removeGroup", name) == null ? -1 : index;
        }
        String name = (String) held.values[0];
        Object group = AdapterReflect.call(registry, "getGroup", name);
        if (group == null) { return -1; }
        int index = variations(group).indexOf(held.key);
        return AdapterReflect.call(registry, "removeVariation", stackOf(held.key), name) == null ? -1 : Math.max(index, 0);
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        if (isGroup(held)) { AdapterReflect.call(registry(), "addGroup", held.key); }
        else { AdapterReflect.call(registry(), "addVariation", held.values[0], held.key); }
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String name = Json.text(entry.get("group"));
        if (name == null || name.trim().isEmpty()) {
            AdapterJson.fail(where, "group must be a group name");
            return;
        }
        name = name.trim();
        Object registry = registry();
        Object group = AdapterReflect.call(registry, "getGroup", name);
        if (!entry.has("output")) {
            if (group != null) { AdapterJson.fail(where, "group " + name + " already exists"); }
            else { AdapterReflect.call(registry, "addGroup", AdapterReflect.invoke(null, AdapterReflect.type(UTILS), "getDefaultGroupFor", name)); }
            return;
        }
        ItemStack stack = AdapterJson.item(entry, "output", where);
        Integer order = stack == null ? null : AdapterJson.wholeOr(entry, "order", where, -1000000, 1000000, next(group));
        if (stack == null || order == null) { return; }
        if (holds(group, stack)) {
            AdapterJson.fail(where, "group " + name + " already holds " + stack.getItem().getRegistryName());
            return;
        }
        Object variation = AdapterReflect.invoke(null, AdapterReflect.type(UTILS), "variationFor", stack, order);
        AdapterReflect.call(registry, "addVariation", name, variation);
    }

    private static int next(@Nullable Object group) throws ReflectiveOperationException {
        int next = 0;
        if (group == null) { return next; }
        for (Object variation : variations(group)) { next = Math.max(next, (Integer) AdapterReflect.call(variation, "getOrder") + 1); }
        return next;
    }

    private static boolean holds(@Nullable Object group, ItemStack stack) throws ReflectiveOperationException {
        if (group == null) { return false; }
        for (Object variation : variations(group)) {
            ItemStack held = stackOf(variation);
            if (ItemStack.areItemsEqual(held, stack) && ItemStack.areItemStackTagsEqual(held, stack)) { return true; }
        }
        return false;
    }
}
