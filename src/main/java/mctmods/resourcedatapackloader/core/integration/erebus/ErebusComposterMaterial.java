package mctmods.resourcedatapackloader.core.integration.erebus;

import mctmods.resourcedatapackloader.core.util.MemberNames;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import net.minecraft.block.material.Material;

final class ErebusComposterMaterial implements AdapterTarget {
    private static final String REGISTRY = "erebus.recipes.ComposterRegistry";
    private static final String STORE = "compostableMaterials";
    private static final List<String> KEYS = Collections.singletonList("material");
    private static final List<String> NAMES = Collections.unmodifiableList(Arrays.asList("air", "grass", "ground", "wood", "rock", "iron", "anvil", "water", "lava", "leaves", "plants", "vine", "sponge", "cloth", "fire", "sand", "circuits", "carpet", "glass", "redstone_light", "tnt", "coral", "ice", "packed_ice", "snow", "crafted_snow", "cactus", "clay", "gourd", "dragon_egg", "portal", "cake", "web", "piston", "barrier", "structure_void"));

    private static String field(String name) { return name.toUpperCase(Locale.ROOT); }

    private static Object material(String field) throws ReflectiveOperationException { return MemberNames.accessibleField(Material.class, field).get(null); }

    private static List<Object> store() throws ReflectiveOperationException {
        Field field = AdapterReflect.access(AdapterReflect.type(REGISTRY), STORE);
        List<Object> current = ReflectionUtil.cast(field.get(null));
        if (current instanceof ArrayList) { return current; }
        List<Object> copy = new ArrayList<>(current);
        field.set(null, copy);
        return copy;
    }

    @Override public List<Object> entries() throws ReflectiveOperationException { return store(); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        for (String known : NAMES) {
            if (material(field(known)) == entry) { return Collections.singletonList(known); }
        }
        return Collections.emptyList();
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        List<Object> list = store();
        int index = list.indexOf(entry);
        if (index >= 0) { list.remove(index); }
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException { store().add(index, entry); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String name = Json.text(entry.get("material"));
        String trimmed = name == null ? null : name.trim();
        if (trimmed == null || !NAMES.contains(trimmed)) {
            AdapterJson.fail(where, "material must be one of " + NAMES);
            return;
        }
        Object material = material(field(trimmed));
        List<Object> list = store();
        if (!list.contains(material)) { list.add(material); }
    }
}
