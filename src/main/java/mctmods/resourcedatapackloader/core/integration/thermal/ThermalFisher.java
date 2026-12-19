package mctmods.resourcedatapackloader.core.integration.thermal;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;

final class ThermalFisher implements ThermalMachine {
    private static final String MANAGER = "device.FisherManager";
    private final ThermalIssued issued = new ThermalIssued();

    private static List<Object> list(String name) throws ReflectiveOperationException { return ReflectionUtil.cast(ThermalReflect.field(ThermalReflect.manager(MANAGER), name)); }

    private static List<Object> fish() throws ReflectiveOperationException { return list("fishList"); }

    private static List<Object> weights() throws ReflectiveOperationException { return list("weightList"); }

    private static Field total() throws ReflectiveOperationException { return AdapterReflect.access(ThermalReflect.manager(MANAGER), "totalWeight"); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<Object> fish = fish();
        List<Object> weights = weights();
        List<ThermalEntry> fresh = new ArrayList<>();
        for (int i = 0; i < fish.size() && i < weights.size(); i++) { fresh.add(new ThermalEntry(fish.get(i), weights.get(i))); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) { return Collections.emptyList(); }

    @Override public List<Object> outputs(Object entry) { return Collections.singletonList(((ThermalEntry) entry).key); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        ThermalEntry kept = (ThermalEntry) entry;
        List<Object> fish = fish();
        for (int i = 0; i < fish.size(); i++) {
            if (fish.get(i) != kept.key) { continue; }
            if (fish.size() == 1) {
                ContentLog.LOGGER.error("Recipe bridge machine {} (thermalexpansion_native): keeping its last entry, since Thermal Expansion crashes without one", "fisher");
                return -1;
            }
            fish.remove(i);
            weights().remove(i);
            Field total = total();
            total.setInt(null, total.getInt(null) - (Integer) kept.values[0]);
            return i;
        }
        return -1;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        ThermalEntry kept = (ThermalEntry) entry;
        List<Object> fish = fish();
        int at = Math.max(0, Math.min(index, Math.min(fish.size(), weights().size())));
        fish.add(at, kept.key);
        weights().add(at, kept.values[0]);
        Field total = total();
        total.setInt(null, total.getInt(null) + (Integer) kept.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        ItemStack fish = ThermalJson.item(entry, "output", where);
        Integer weight = ThermalJson.number(entry, "weight", where);
        if (fish == null || weight == null) { return; }
        if (Boolean.FALSE.equals(ThermalReflect.invoke(null, ThermalReflect.manager(MANAGER), "addFish", fish, weight))) { ThermalJson.fail(where, "Thermal Expansion refused the entry"); }
    }
}
