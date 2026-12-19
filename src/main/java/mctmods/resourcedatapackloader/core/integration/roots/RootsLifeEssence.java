package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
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
import java.util.Objects;
import java.util.Set;
import net.minecraft.entity.EntityLivingBase;

final class RootsLifeEssence implements AdapterTarget {
    private final AdapterIssued issued = new AdapterIssued();

    private static Set<Class<?>> set() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.invoke(null, RootsNames.recipes(), "getLifeEssenceList"))); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Class<?> type : set()) { fresh.add(new AdapterEntry(type)); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) { return Collections.singletonList(RootsNames.entityName((Class<?>) ((AdapterEntry) entry).key)); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException { return set().remove((Class<?>) ((AdapterEntry) entry).key) ? 0 : -1; }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { set().add((Class<?>) ((AdapterEntry) entry).key); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, Collections.singletonList("entity"));
        String id = Json.text(entry.get("entity"));
        if (id == null) { AdapterJson.fail(where, "entity must be an entity id"); return; }
        Class<? extends EntityLivingBase> type = RootsNames.entityClass(id, where);
        if (type != null) { set().add(type); }
    }
}
