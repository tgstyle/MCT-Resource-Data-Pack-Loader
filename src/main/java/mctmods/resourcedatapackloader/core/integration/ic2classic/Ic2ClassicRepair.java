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
import java.util.Map;
import java.util.Objects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Tuple;

final class Ic2ClassicRepair implements AdapterTarget {
    private static final String REGISTRY = "ic2.core.block.machine.recipes.managers.CanningMachineRegistry";
    private static final String DAMAGE_ITEM = "ic2.api.item.ICustomDamageItem";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("item", "meta", "input", "amount", "effect"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Map<Object, List<Object>> repairs(Object registry) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(REGISTRY), "repairMap").get(registry)); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<Object, List<Object>> item : repairs(Ic2ClassicNativeAdapter.registry()).entrySet()) {
            for (Object tuple : item.getValue()) { fresh.add(new AdapterEntry(tuple, item.getKey())); }
        }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        Tuple<?, ?> tuple = (Tuple<?, ?>) held.key;
        List<Object> found = new ArrayList<>();
        found.add(new ItemStack((Item) held.values[0], 1, (Integer) tuple.getFirst()));
        Tuple<?, ?> material = (Tuple<?, ?>) tuple.getSecond();
        List<Object> options = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(material.getFirst(), "getInputs")));
        found.addAll(options);
        return found;
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        Map<Object, List<Object>> map = repairs(Ic2ClassicNativeAdapter.registry());
        List<Object> list = map.get(held.values[0]);
        int index = list == null ? -1 : list.indexOf(held.key);
        if (index < 0) { return -1; }
        list.remove(index);
        if (list.isEmpty()) { map.remove(held.values[0]); }
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        List<Object> list = repairs(Ic2ClassicNativeAdapter.registry()).computeIfAbsent(held.values[0], key -> new ArrayList<>());
        list.add(Math.min(index, list.size()), held.key);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        ItemStack item = AdapterJson.item(entry, "item", where);
        Integer meta = AdapterJson.wholeOr(entry, "meta", where, 0, 32767, 32767);
        Integer effect = AdapterJson.whole(entry, "effect", where, 1, 1000000);
        Object input = Ic2ClassicCanner.input(entry, where);
        if (item == null || meta == null || effect == null || input == null) { return; }
        if (!AdapterReflect.type(DAMAGE_ITEM).isInstance(item.getItem())) { AdapterJson.fail(where, "item must be an IC2 Classic damageable item"); return; }
        AdapterReflect.call(Ic2ClassicNativeAdapter.registry(), "addRepairRecipe", item.getItem(), meta, input, effect);
    }
}
