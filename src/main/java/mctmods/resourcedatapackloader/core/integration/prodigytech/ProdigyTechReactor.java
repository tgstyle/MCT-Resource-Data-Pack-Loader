package mctmods.resourcedatapackloader.core.integration.prodigytech;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.apache.commons.lang3.tuple.Pair;

final class ProdigyTechReactor implements AdapterTarget {
    private static final String MANAGER = ProdigyTechItemMap.PACKAGE + "PrimordialisReactorManager";
    private final AdapterIssued issued = new AdapterIssued();

    private static Set<Object> set(String field) throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(MANAGER), field))); }

    private static Set<Object> holding(Object key) throws ReflectiveOperationException { return set(key instanceof String ? "inputsOre" : "inputs"); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (String field : new String[] {"inputs", "inputsOre"}) {
            for (Object key : set(field)) { fresh.add(new AdapterEntry(key)); }
        }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) {
        Object key = ((AdapterEntry) entry).key;
        if (key instanceof String) { return Collections.singletonList(key); }
        Pair<?, ?> pair = (Pair<?, ?>) key;
        return Collections.singletonList(new ItemStack((Item) pair.getLeft(), 1, (Integer) pair.getRight()));
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        holding(((AdapterEntry) entry).key).remove(((AdapterEntry) entry).key);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { holding(((AdapterEntry) entry).key).add(((AdapterEntry) entry).key); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, Collections.singletonList("input"));
        List<Object> sources = ProdigyTechIngredients.singleSources(entry, where);
        if (sources == null) { return; }
        Class<?> manager = AdapterReflect.type(MANAGER);
        for (Object source : sources) { AdapterReflect.invoke(null, manager, "addInput", source); }
    }
}
