package mctmods.resourcedatapackloader.core.integration.ic2classic;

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
import java.util.Objects;
import net.minecraft.item.ItemStack;

final class Ic2ClassicFuel implements AdapterTarget {
    private static final String ITEM_META = "ic2.core.util.helpers.ItemWithMeta";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("item", "amount", "multiplier"));
    private final AdapterIssued issued = new AdapterIssued();

    private static ItemStack stackOf(AdapterEntry held) throws ReflectiveOperationException { return (ItemStack) AdapterReflect.call(held.key, "toStack"); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<Object> infos = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(Ic2ClassicNativeAdapter.registry(), "getAllFuelTypes")));
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object info : infos) {
            Object key = AdapterReflect.create(AdapterReflect.type(ITEM_META), AdapterReflect.call(info, "getItem"));
            fresh.add(new AdapterEntry(key, AdapterReflect.call(info, "getAmount"), AdapterReflect.call(info, "getMultiplier")));
        }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(stackOf((AdapterEntry) entry)); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        Object registry = Ic2ClassicNativeAdapter.registry();
        ItemStack stack = stackOf((AdapterEntry) entry);
        if (AdapterReflect.call(registry, "getFuelInfo", stack) == null) { return -1; }
        AdapterReflect.call(registry, "deleteItemFuel", stack);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        Object registry = Ic2ClassicNativeAdapter.registry();
        ItemStack stack = stackOf(held);
        AdapterReflect.call(registry, "registerFuelValue", stack, held.values[0]);
        AdapterReflect.call(registry, "registerFuelMultiplier", stack, held.values[1]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack stack = AdapterJson.item(entry, "item", where);
        Integer amount = AdapterJson.whole(entry, "amount", where, 1, 1000000);
        Float multiplier = entry.has("multiplier") ? Json.number(where, "multiplier", entry.get("multiplier"), false) : Float.valueOf(0.0F);
        if (stack == null || amount == null || multiplier == null) { return; }
        Object registry = Ic2ClassicNativeAdapter.registry();
        AdapterReflect.call(registry, "registerFuelValue", stack, amount);
        if (multiplier > 0.0F) { AdapterReflect.call(registry, "registerFuelMultiplier", stack, multiplier); }
    }
}
