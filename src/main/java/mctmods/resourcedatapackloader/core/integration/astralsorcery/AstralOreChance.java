package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.ContentLog;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

final class AstralOreChance implements AdapterTarget {
    private static final String TYPES = "hellfirepvp.astralsorcery.common.base.OreTypes";
    private static final String ENTRY = "hellfirepvp.astralsorcery.common.base.sets.OreEntry";
    private static final Map<String, String> INSTANCES = new LinkedHashMap<>();
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("ore", "weight"));

    static {
        INSTANCES.put("mineralis_ritual", "RITUAL_MINERALIS");
        INSTANCES.put("aevitas_ore_perk", "AEVITAS_ORE_PERK");
        INSTANCES.put("treasure_shrine", "TREASURE_SHRINE_GEN");
        INSTANCES.put("perk_void_trash_replacement", "PERK_VOID_TRASH_REPLACEMENT");
    }

    private final String field;
    private final AdapterIssued issued = new AdapterIssued();

    private AstralOreChance(String field) { this.field = field; }

    @Nullable static AstralOreChance of(String machine) {
        String field = INSTANCES.get(machine);
        return field == null ? null : new AstralOreChance(field);
    }

    static String names() { return INSTANCES.keySet().toString(); }

    private Object instance() throws ReflectiveOperationException { return AdapterReflect.field(AdapterReflect.type(TYPES), field); }

    private List<Object> list() throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(TYPES), "oreDictWeights").get(instance())); }

    private void retotal(List<Object> weights) throws ReflectiveOperationException {
        double total = 0.0;
        for (Object entry : weights) { total += AdapterReflect.access(AdapterReflect.type(ENTRY), "weight").getInt(entry); }
        AdapterReflect.access(AdapterReflect.type(TYPES), "totalWeight").setDouble(instance(), total);
    }

    private static String nameOf(Object entry) throws ReflectiveOperationException { return (String) AdapterReflect.access(AdapterReflect.type(ENTRY), "oreName").get(entry); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object entry : list()) { fresh.add(new AdapterEntry(entry)); }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(nameOf(((AdapterEntry) entry).key)); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        Object held = ((AdapterEntry) entry).key;
        List<Object> weights = list();
        int index = weights.indexOf(held);
        if (index < 0) { return -1; }
        if (weights.size() == 1) {
            ContentLog.LOGGER.error("Astral {}: removing {} would empty the list the game rolls from, keeping it", field, nameOf(held));
            return -1;
        }
        weights.remove(index);
        retotal(weights);
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        List<Object> weights = list();
        weights.add(Math.min(index, weights.size()), ((AdapterEntry) entry).key);
        retotal(weights);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String ore = Json.text(entry.get("ore"));
        Integer weight = AdapterJson.whole(entry, "weight", where, 1, 1000000);
        if (ore == null || ore.trim().isEmpty()) { AdapterJson.fail(where, "ore must be an ore dictionary name"); return; }
        if (weight == null) { return; }
        Object made = AdapterReflect.create(AdapterReflect.type(ENTRY), ore.trim(), weight);
        AdapterReflect.invoke(instance(), AdapterReflect.type(TYPES), "appendOreEntry", made);
    }
}
