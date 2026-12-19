package mctmods.resourcedatapackloader.core.integration.factorytech;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeEntityPredicate;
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
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

final class FactoryTechDisassembler implements AdapterTarget {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("entity", "outputs"));

    private static Map<Class<?>, List<ItemStack>> map() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(FactoryTechNativeAdapter.RECIPES), "DISASSEMBLER"))); }

    private final AdapterIssued issued = new AdapterIssued();

    private static AdapterEntry held(Object entry) { return (AdapterEntry) entry; }

    private static Class<?> entity(AdapterEntry entry) { return (Class<?>) entry.key; }

    private static List<ItemStack> drops(AdapterEntry entry) { return ReflectionUtil.cast(entry.values[0]); }

    @Nullable private static Class<?> entity(JsonObject entry, String where) {
        String text = Json.text(entry.get("entity"));
        Class<?> found = text == null ? null : BridgeEntityPredicate.entityClass(text);
        if (found == null || !EntityLiving.class.isAssignableFrom(found)) { return AdapterJson.fail(where, "entity must be the registry name of a living entity"); }
        return found;
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<Class<?>, List<ItemStack>> each : map().entrySet()) { fresh.add(new AdapterEntry(each.getKey(), each.getValue())); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) {
        ResourceLocation id = EntityList.getKey(ReflectionUtil.<Class<? extends Entity>>cast(entity(held(entry))));
        return id == null ? Collections.emptyList() : Collections.singletonList(id.toString());
    }

    @Override public List<Object> outputs(Object entry) { return new ArrayList<>(drops(held(entry))); }

    @Override public int remove(Object entry) throws ReflectiveOperationException { return map().remove(entity(held(entry))) == null ? -1 : 0; }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { map().put(entity(held(entry)), drops(held(entry))); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Class<?> entity = entity(entry, where);
        List<ItemStack> drops = AdapterJson.outputItems(entry, where);
        if (entity == null || drops == null) { return; }
        map().put(entity, drops);
    }
}
