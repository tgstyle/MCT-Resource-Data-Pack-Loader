package mctmods.resourcedatapackloader.core.integration.pyrotech;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

final class PyrotechStagesTarget extends PyrotechTarget {
    private static final String PREFIX = "STAGES_";
    private static final String CRUDE_FIELD = "drying_rack_crude";
    private static final String CRUDE_TARGET = "crude_drying_rack";
    private static final String BASE = "com.codetaylor.mc.pyrotech.modules.";
    private static final List<String> CONFIGS = Collections.unmodifiableList(Arrays.asList(
            BASE + "storage.ModuleStorageConfig",
            BASE + "hunting.ModuleHuntingConfig",
            BASE + "ignition.ModuleIgnitionConfig",
            BASE + "tech.basic.ModuleTechBasicConfig",
            BASE + "tech.bloomery.ModuleTechBloomeryConfig",
            BASE + "tech.machine.ModuleTechMachineConfig"));
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList(TARGET, "stages"));
    private Map<String, Field> fields;

    private Map<String, Field> fields() throws ReflectiveOperationException {
        if (fields != null) { return fields; }
        Class<?> stages = AdapterReflect.type(PyrotechStagesTree.STAGES);
        Map<String, Field> found = new LinkedHashMap<>();
        for (String config : CONFIGS) {
            for (Field field : AdapterReflect.type(config).getDeclaredFields()) {
                if (!field.getName().startsWith(PREFIX) || !Modifier.isStatic(field.getModifiers()) || field.getType() != stages) { continue; }
                field.setAccessible(true);
                String name = field.getName().substring(PREFIX.length()).toLowerCase(Locale.ROOT);
                found.put(CRUDE_FIELD.equals(name) ? CRUDE_TARGET : name, field);
            }
        }
        fields = found;
        return found;
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<String, Field> each : fields().entrySet()) {
            Object value = each.getValue().get(null);
            if (value != null) { fresh.add(new AdapterEntry(each.getKey(), value)); }
        }
        return stable(fresh);
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        Field field = fields().get((String) held.key);
        if (field == null || field.get(null) != held.values[0]) { return -1; }
        field.set(null, null);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        fields().get((String) held.key).set(null, held.values[0]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Field field = pick(fields(), entry, where);
        if (field == null) { return; }
        if (!entry.has("stages")) {
            AdapterJson.fail(where, "stages is missing");
            return;
        }
        Object built = PyrotechStagesTree.build(entry.get("stages"), where);
        if (built != null) { field.set(null, built); }
    }
}
