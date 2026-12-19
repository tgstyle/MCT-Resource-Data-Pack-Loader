package mctmods.resourcedatapackloader.core.integration.thaumcraft;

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
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

final class ThaumcraftWarp implements AdapterTarget {
    private static final String API = "thaumcraft.api.ThaumcraftApi";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("item", "amount"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Map<Object, Integer> warps() throws ReflectiveOperationException { return ThaumcraftAspects.internal("warpMap"); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<Object, Integer> each : warps().entrySet()) { fresh.add(new AdapterEntry(each.getKey(), each.getValue())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) {
        Object key = ((AdapterEntry) entry).key;
        if (!(key instanceof List) || ((List<?>) key).size() != 2) { return Collections.emptyList(); }
        Object item = ((List<?>) key).get(0);
        Object meta = ((List<?>) key).get(1);
        return item instanceof Item && meta instanceof Integer ? Collections.singletonList(new ItemStack((Item) item, 1, (Integer) meta)) : Collections.emptyList();
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        warps().remove(((AdapterEntry) entry).key);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        warps().put(held.key, (Integer) held.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack stack = AdapterJson.item(entry, "item", where);
        Integer amount = AdapterJson.whole(entry, "amount", where, 0, Integer.MAX_VALUE);
        if (stack == null || amount == null) { return; }
        AdapterReflect.invoke(null, AdapterReflect.type(API), "addWarpToItem", stack, amount);
    }
}
