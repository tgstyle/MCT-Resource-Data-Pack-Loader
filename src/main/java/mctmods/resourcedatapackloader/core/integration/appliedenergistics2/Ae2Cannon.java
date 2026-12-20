package mctmods.resourcedatapackloader.core.integration.appliedenergistics2;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.minecraft.item.ItemStack;

final class Ae2Cannon implements AdapterTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("item", "weight"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Map<ItemStack, Double> ammo() throws ReflectiveOperationException {
        return Ae2Access.map(Ae2Access.registry("matterCannon", "appeng.api.features.IMatterCannonAmmoRegistry"), "DamageModifiers");
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<ItemStack, Double> held : ammo().entrySet()) { fresh.add(new AdapterEntry(held.getKey(), held.getValue())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) { return AdapterEntry.keyList(entry); }

    @Override public List<Object> outputs(Object entry) { return AdapterEntry.valueList(entry); }

    @Override public int remove(Object entry) throws ReflectiveOperationException { return ammo().remove((ItemStack) ((AdapterEntry) entry).key) == null ? -1 : 0; }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        ammo().put((ItemStack) held.key, (Double) held.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack stack = AdapterJson.item(entry, "item", where);
        Double weight = weight(entry.get("weight"), where);
        if (stack == null || weight == null) { return; }
        ItemStack key = stack.copy();
        key.setCount(1);
        Map<ItemStack, Double> held = ammo();
        held.keySet().removeIf(old -> ItemStack.areItemsEqual(old, key));
        held.put(key, weight);
    }

    private static Double weight(JsonElement value, String where) {
        boolean number = value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber();
        double weight = number ? value.getAsDouble() : -1.0;
        return weight >= 0.0 && !Double.isInfinite(weight) ? Double.valueOf(weight) : AdapterJson.<Double>fail(where, "weight must be a number of zero or more");
    }
}
