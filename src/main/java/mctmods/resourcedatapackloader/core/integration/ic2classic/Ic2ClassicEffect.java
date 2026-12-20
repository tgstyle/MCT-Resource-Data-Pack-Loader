package mctmods.resourcedatapackloader.core.integration.ic2classic;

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
import java.util.Map;
import net.minecraft.item.ItemStack;

final class Ic2ClassicEffect implements AdapterTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("item", "effect"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Map<Object, Integer> itemsToIds() throws ReflectiveOperationException { return Ic2ClassicNativeAdapter.registryField("itemsToIDs"); }

    private static Map<Integer, List<Object>> idToItems() throws ReflectiveOperationException { return Ic2ClassicNativeAdapter.registryField("IdToItems"); }

    private static void register(int effect, ItemStack stack) throws ReflectiveOperationException { AdapterReflect.call(Ic2ClassicNativeAdapter.registry(), "registerItemsForEffect", effect, new ItemStack[] {stack}); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<Object, Integer> item : itemsToIds().entrySet()) { fresh.add(new AdapterEntry(item.getKey(), item.getValue())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return AdapterReflect.single(((AdapterEntry) entry).key, "toStack"); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        if (itemsToIds().remove(held.key) == null) { return -1; }
        Map<Integer, List<Object>> byId = idToItems();
        Integer effect = (Integer) held.values[0];
        List<Object> items = byId.get(effect);
        if (items != null) {
            items.remove(held.key);
            if (items.isEmpty()) { byId.remove(effect); }
        }
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        register((Integer) held.values[0], (ItemStack) AdapterReflect.call(held.key, "toStack"));
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack item = AdapterJson.item(entry, "item", where);
        Integer effect = AdapterJson.whole(entry, "effect", where, 1, 1023);
        if (item == null || effect == null) { return; }
        register(effect, item);
    }
}
