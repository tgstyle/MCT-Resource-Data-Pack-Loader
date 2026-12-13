package mctmods.resourcedatapackloader.core.integration.pyrotech;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

final class PyrotechBiomeSpeedTarget extends PyrotechTarget {
    private static final String BASIC = "com.codetaylor.mc.pyrotech.modules.tech.basic.ModuleTechBasicConfig$";
    private static final String MAP = "BIOME_MODIFIERS";
    private static final String BIOME = "biome";
    private static final String SPEED = "speed";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList(TARGET, BIOME, SPEED));
    private Map<String, Map<String, Float>> maps;

    private Map<String, Map<String, Float>> maps() throws ReflectiveOperationException {
        if (maps != null) { return maps; }
        Map<String, Map<String, Float>> found = new LinkedHashMap<>();
        found.put("drying_rack", ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(BASIC + "DryingRack"), MAP)));
        found.put("crude_drying_rack", ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(BASIC + "CrudeDryingRack"), MAP)));
        maps = found;
        return found;
    }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<String, Map<String, Float>> each : maps().entrySet()) {
            for (Map.Entry<String, Float> speed : each.getValue().entrySet()) { fresh.add(new AdapterEntry(each.getKey(), speed.getKey(), speed.getValue())); }
        }
        return stable(fresh);
    }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        Map<String, Float> map = maps().get((String) held.key);
        if (map == null || !held.values[1].equals(map.get((String) held.values[0]))) { return -1; }
        map.remove((String) held.values[0]);
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        maps().get((String) held.key).put((String) held.values[0], (Float) held.values[1]);
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Map<String, Float> map = pick(maps(), entry, where);
        String biome = Json.text(entry.get(BIOME));
        Double speed = map == null ? null : number(entry, SPEED, where);
        if (speed == null) { return; }
        if (biome == null || !ForgeRegistries.BIOMES.containsKey(new ResourceLocation(biome.trim()))) {
            AdapterJson.fail(where, BIOME + " must be a registered biome id");
            return;
        }
        map.put(biome.trim(), speed.floatValue());
    }
}
