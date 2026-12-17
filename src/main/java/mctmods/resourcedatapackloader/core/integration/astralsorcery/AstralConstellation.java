package mctmods.resourcedatapackloader.core.integration.astralsorcery;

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
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.item.ItemStack;

final class AstralConstellation implements AdapterTarget {
    private static final List<String> EXTEND_KEYS = Collections.unmodifiableList(Arrays.asList("constellation", "signature"));
    private final AdapterIssued issued = new AdapterIssued();
    private final Map<Object, int[]> taken = new IdentityHashMap<>();
    private final AstralConstellationRecipes recipes = new AstralConstellationRecipes();

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object each : AstralConstellationLists.all()) {
            fresh.add(new AdapterEntry(each));
            for (Object handle : AstralConstellationLists.signature(each)) { fresh.add(new AdapterEntry(each, handle)); }
        }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        String name = (String) AdapterReflect.call(held.key, "getUnlocalizedName");
        if (held.values.length == 0) { return Collections.singletonList(name); }
        List<ItemStack> applicable = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(held.values[0], "getApplicableItems")));
        List<Object> inputs = new ArrayList<>(applicable);
        inputs.add(name + ".signature");
        return inputs;
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        return held.values.length == 0 ? dropConstellation(held) : dropHandle(held);
    }

    private int dropConstellation(AdapterEntry held) throws ReflectiveOperationException {
        if (!AstralConstellationLists.all().contains(held.key)) { return -1; }
        recipes.hold(held.key);
        int[] at = AstralConstellationLists.take(held.key);
        taken.put(held, at);
        recipes.drop(held.key);
        AstralConstellationLists.resetSky();
        return at[0];
    }

    private int dropHandle(AdapterEntry held) throws ReflectiveOperationException {
        List<Object> own = AstralConstellationLists.signature(held.key);
        int index = own.indexOf(held.values[0]);
        if (index < 0) { return -1; }
        recipes.hold(held.key);
        own.remove(index);
        recipes.refresh(held.key);
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        if (held.values.length > 0) {
            List<Object> own = AstralConstellationLists.signature(held.key);
            own.add(Math.min(index, own.size()), held.values[0]);
            recipes.refresh(held.key);
            return;
        }
        int[] at = taken.remove(held);
        if (at == null) { return; }
        AstralConstellationLists.put(held.key, at);
        recipes.refresh(held.key);
        AstralConstellationLists.resetSky();
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        if (entry.has("type") == entry.has("constellation")) {
            AdapterJson.fail(where, "an entry has either type to define a constellation or constellation to add signature items to one");
            return;
        }
        if (entry.has("type")) { define(entry, where); }
        else { extend(entry, where); }
    }

    private void define(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, AstralConstellationBuilder.KEYS);
        Object made = AstralConstellationBuilder.build(entry, where);
        List<Object> handles = AstralConstellationBuilder.signature(entry, where);
        if (made == null || handles == null) { return; }
        recipes.hold(made);
        try {
            AdapterReflect.invoke(null, AdapterReflect.type(AstralConstellationLists.REGISTRY), "registerConstellation", made);
            AstralConstellationLists.signature(made).addAll(handles);
            recipes.refresh(made);
        }
        catch (ReflectiveOperationException | RuntimeException ex) {
            AstralConstellationLists.take(made);
            recipes.drop(made);
            throw ex;
        }
        AstralConstellationLists.resetSky();
    }

    private void extend(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, EXTEND_KEYS);
        String name = Json.text(entry, "constellation", "");
        Object held = AstralConstellationLists.byName(name);
        if (held == null) {
            AdapterJson.fail(where, "constellation " + name + " is unknown, use its unlocalized name such as astralsorcery.constellation.discidia");
            return;
        }
        List<Object> handles = AstralConstellationBuilder.signature(entry, where);
        if (handles == null) { return; }
        if (handles.isEmpty()) {
            AdapterJson.fail(where, "signature lists no items");
            return;
        }
        recipes.hold(held);
        List<Object> own = AstralConstellationLists.signature(held);
        own.addAll(handles);
        try { recipes.refresh(held); }
        catch (ReflectiveOperationException | RuntimeException ex) {
            own.removeAll(handles);
            recipes.refresh(held);
            throw ex;
        }
    }
}
