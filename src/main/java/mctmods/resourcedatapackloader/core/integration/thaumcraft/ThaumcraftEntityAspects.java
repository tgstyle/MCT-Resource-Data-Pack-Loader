package mctmods.resourcedatapackloader.core.integration.thaumcraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.bridge.TableLists;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.EntityEntry;

final class ThaumcraftEntityAspects implements AdapterTarget {
    private static final String TAGS = "thaumcraft.api.ThaumcraftApi$EntityTags";
    private static final String TAGS_NBT = "thaumcraft.api.ThaumcraftApi$EntityTagsNBT";
    private static final String LIST = "thaumcraft.api.aspects.AspectList";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("entity", "strip", "aspects"));
    private final AdapterIssued issued = new AdapterIssued();

    private static List<Object> scanned() throws ReflectiveOperationException { return ThaumcraftAspects.internal("scanEntities"); }

    private static Object member(Object tags, String name) throws ReflectiveOperationException { return AdapterReflect.access(AdapterReflect.type(TAGS), name).get(tags); }

    private static Object tagged(String name, Object aspects, Object nbts) throws ReflectiveOperationException {
        Class<?>[] params = {String.class, AdapterReflect.type(LIST), Array.newInstance(AdapterReflect.type(TAGS_NBT), 0).getClass()};
        return AdapterReflect.createExact(AdapterReflect.type(TAGS), params, name, aspects, nbts);
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object tags : scanned()) { fresh.add(new AdapterEntry(member(tags, "entityName"), tags)); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) {
        Object name = ((AdapterEntry) entry).key;
        List<Object> found = new ArrayList<>();
        found.add(name);
        for (EntityEntry each : ForgeRegistries.ENTITIES) {
            if (each.getName().equals(name) && each.getRegistryName() != null) { found.add(each.getRegistryName().toString()); }
        }
        return found;
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException { return TableLists.remove(scanned(), ((AdapterEntry) entry).values[0]); }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { TableLists.restore(scanned(), ((AdapterEntry) entry).values[0], index); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String text = Json.text(entry.get("entity"));
        EntityEntry found = text == null ? null : ForgeRegistries.ENTITIES.getValue(new ResourceLocation(text.trim()));
        if (found == null) { AdapterJson.fail(where, "entity must be a registered entity id"); return; }
        String name = found.getName();
        List<Object> scanned = scanned();
        boolean replaced = false;
        for (int i = 0; i < scanned.size(); i++) {
            Object old = scanned.get(i);
            if (!name.equals(member(old, "entityName"))) { continue; }
            Object merged = ThaumcraftAspects.merged(member(old, "aspects"), entry, where);
            if (merged == null) { return; }
            scanned.set(i, tagged(name, merged, member(old, "nbts")));
            replaced = true;
        }
        if (replaced) { return; }
        if (ThaumcraftAspects.merged(null, entry, where) == null || !entry.has("aspects")) { return; }
        Object zeroed = ThaumcraftAspects.build(entry.getAsJsonObject("aspects"), where + ".aspects", 0);
        if (zeroed != null) { scanned.add(tagged(name, zeroed, Array.newInstance(AdapterReflect.type(TAGS_NBT), 0))); }
    }
}
