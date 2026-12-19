package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import net.minecraft.util.ResourceLocation;

final class RootsModifiers implements AdapterTarget {
    private static final String REGISTRY = "epicsquid.roots.modifiers.ModifierRegistry";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("modifier", "spell", "disable_all"));

    private static Set<ResourceLocation> set() throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(REGISTRY), "disabledModifiers"))); }

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(set()); }

    @Override public List<Object> inputs(Object entry) { return Collections.singletonList(entry.toString()); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException { return set().remove((ResourceLocation) entry) ? 0 : -1; }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { set().add((ResourceLocation) entry); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        if (entry.size() != 1) { AdapterJson.fail(where, "exactly one of modifier, spell and disable_all is required"); return; }
        if (entry.has("disable_all")) { disableAll(entry.get("disable_all"), where); }
        else if (entry.has("spell")) { disableSpell(entry.get("spell"), where); }
        else { disableOne(entry.get("modifier"), where); }
    }

    private static void disableOne(JsonElement element, String where) throws ReflectiveOperationException {
        String name = Json.text(element);
        if (name == null) { AdapterJson.fail(where, "modifier must be a modifier id"); return; }
        ResourceLocation id = new ResourceLocation(name.contains(":") ? name : "roots:" + name);
        if (AdapterReflect.invoke(null, AdapterReflect.type(REGISTRY), "get", id) == null) { AdapterJson.fail(where, "modifier " + id + " is unknown"); return; }
        set().add(id);
    }

    private static void disableSpell(JsonElement element, String where) throws ReflectiveOperationException {
        String name = Json.text(element);
        if (name == null) { AdapterJson.fail(where, "spell must be a spell name"); return; }
        Object spell = RootsSpells.lookup(name.trim());
        if (spell == null) { AdapterJson.fail(where, "spell " + name + " is unknown"); return; }
        disable(ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(spell, "getModifiers"))));
    }

    private static void disableAll(JsonElement element, String where) throws ReflectiveOperationException {
        if (!Json.isBoolean(element)) { AdapterJson.fail(where, "disable_all must be true or false"); return; }
        if (element.getAsBoolean()) { disable(ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.invoke(null, AdapterReflect.type(REGISTRY), "getModifiers")))); }
    }

    private static void disable(Collection<?> modifiers) throws ReflectiveOperationException {
        for (Object modifier : modifiers) { set().add((ResourceLocation) Objects.requireNonNull(AdapterReflect.call(modifier, "getRegistryName"))); }
    }
}
