package mctmods.resourcedatapackloader.core.integration.chisel;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.Registries;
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
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

final class ChiselCarving implements AdapterTarget {
    private static final String UTILS = "team.chisel.api.carving.CarvingUtils";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("group", "output", "order", "sound"));
    private final AdapterIssued issued = new AdapterIssued();

    private static Object registry() throws ReflectiveOperationException {
        Object registry = AdapterReflect.field(AdapterReflect.type(UTILS), "chisel");
        if (registry == null) { throw new IllegalStateException("the Chisel carving registry is not built yet"); }
        return registry;
    }

    private static List<String> names() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.call(registry(), "getSortedGroupNames")); }

    private static List<Object> variations(Object group) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.call(group, "getVariations")); }

    private static String nameOf(Object group) throws ReflectiveOperationException { return (String) AdapterReflect.call(group, "getName"); }

    private static ItemStack stackOf(Object variation) throws ReflectiveOperationException { return (ItemStack) AdapterReflect.call(variation, "getStack"); }

    private static boolean isGroup(AdapterEntry entry) { return entry.values.length == 0; }

    private static boolean isSound(AdapterEntry entry) { return entry.values.length == 1 && entry.values[0] instanceof SoundEvent; }

    @Nullable private static SoundEvent soundOf(Object group) throws ReflectiveOperationException { return (SoundEvent) AdapterReflect.call(group, "getSound"); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        Object registry = registry();
        List<AdapterEntry> fresh = new ArrayList<>();
        for (String name : names()) {
            Object group = AdapterReflect.call(registry, "getGroup", name);
            if (group == null) { continue; }
            fresh.add(new AdapterEntry(group));
            SoundEvent sound = soundOf(group);
            if (sound != null) { fresh.add(new AdapterEntry(group, sound)); }
            for (Object variation : variations(group)) { fresh.add(new AdapterEntry(variation, name)); }
        }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        return Collections.singletonList(isGroup(held) || isSound(held) ? nameOf(held.key) : held.values[0]);
    }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        return isGroup(held) || isSound(held) ? Collections.emptyList() : Collections.singletonList(stackOf(held.key));
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        Object registry = registry();
        if (isSound(held)) {
            AdapterReflect.call(held.key, "setSound", (Object) null);
            return 0;
        }
        if (isGroup(held)) {
            String name = nameOf(held.key);
            int index = names().indexOf(name);
            return AdapterReflect.call(registry, "removeGroup", name) == null ? -1 : index;
        }
        String name = (String) held.values[0];
        Object group = AdapterReflect.call(registry, "getGroup", name);
        if (group == null) { return -1; }
        int index = variations(group).indexOf(held.key);
        return AdapterReflect.call(registry, "removeVariation", stackOf(held.key), name) == null ? -1 : Math.max(index, 0);
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        if (isSound(held)) { AdapterReflect.call(held.key, "setSound", held.values[0]); }
        else if (isGroup(held)) { AdapterReflect.call(registry(), "addGroup", held.key); }
        else { AdapterReflect.call(registry(), "addVariation", held.values[0], held.key); }
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String name = Json.text(entry.get("group"));
        if (name == null || name.trim().isEmpty()) {
            AdapterJson.fail(where, "group must be a group name");
            return;
        }
        name = name.trim();
        SoundEvent sound = null;
        if (entry.has("sound")) {
            String soundName = Json.text(entry.get("sound"));
            sound = soundName == null ? null : Registries.find(ForgeRegistries.SOUND_EVENTS, soundName.trim());
            if (sound == null) {
                AdapterJson.fail(where, "sound must be a registered sound event name");
                return;
            }
        }
        Object registry = registry();
        Object group = AdapterReflect.call(registry, "getGroup", name);
        if (!entry.has("output")) {
            if (group != null && sound == null) {
                AdapterJson.fail(where, "group " + name + " already exists");
                return;
            }
            if (group == null) { AdapterReflect.call(registry, "addGroup", AdapterReflect.invoke(null, AdapterReflect.type(UTILS), "getDefaultGroupFor", name)); }
            applySound(registry, name, sound);
            return;
        }
        ItemStack stack = AdapterJson.item(entry, "output", where);
        Integer order = stack == null ? null : AdapterJson.wholeOr(entry, "order", where, -1000000, 1000000, next(group));
        if (stack == null || order == null) { return; }
        if (holds(group, stack)) {
            AdapterJson.fail(where, "group " + name + " already holds " + stack.getItem().getRegistryName());
            return;
        }
        Object owner = AdapterReflect.call(AdapterReflect.access(registry.getClass(), "groups").get(registry), "getGroup", stack);
        if (owner != null && !name.equals(nameOf(owner))) {
            AdapterJson.fail(where, "output " + stack.getItem().getRegistryName() + " already belongs to group " + nameOf(owner) + "; remove it there first");
            return;
        }
        Object variation = AdapterReflect.invoke(null, AdapterReflect.type(UTILS), "variationFor", stack, order);
        AdapterReflect.call(registry, "addVariation", name, variation);
        applySound(registry, name, sound);
    }

    private static void applySound(Object registry, String name, @Nullable SoundEvent sound) throws ReflectiveOperationException {
        if (sound != null) { AdapterReflect.call(registry, "setVariationSound", name, sound); }
    }

    private static int next(@Nullable Object group) throws ReflectiveOperationException {
        int next = 0;
        if (group == null) { return next; }
        for (Object variation : variations(group)) { next = Math.max(next, (Integer) AdapterReflect.call(variation, "getOrder") + 1); }
        return next;
    }

    private static boolean holds(@Nullable Object group, ItemStack stack) throws ReflectiveOperationException {
        if (group == null) { return false; }
        for (Object variation : variations(group)) {
            ItemStack held = stackOf(variation);
            if (ItemStack.areItemsEqual(held, stack) && ItemStack.areItemStackTagsEqual(held, stack)) { return true; }
        }
        return false;
    }
}
