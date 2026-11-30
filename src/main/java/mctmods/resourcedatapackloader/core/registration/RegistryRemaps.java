package mctmods.resourcedatapackloader.core.registration;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;

public final class RegistryRemaps {
    private static final String REGISTRY = "registry";
    private static final String MAPPING = "mapping";
    private static final List<String> REMAP_KEYS = Collections.unmodifiableList(Arrays.asList(REGISTRY, MAPPING));
    private static final Map<ResourceLocation, Map<ResourceLocation, ResourceLocation>> REMAPS = new HashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private RegistryRemaps() {}

    public static void reload() {
        int[] count = new int[1];
        GENERATION.load(Config.data.registryRemaps, REMAPS::clear, PackManager.REGISTRY_REMAP, "registry remap", (key, json) -> count[0] += read(json), () -> {
            if (count[0] > 0) { Summary.info("remaps", "Loaded " + count[0] + " registry rename(s) across " + REMAPS.size() + " registry/registries"); }
        });
    }

    private static int read(JsonObject json) {
        Json.unknownKeys(json, "the top level", REMAP_KEYS);
        ResourceLocation registry = new ResourceLocation(Json.getString(json, REGISTRY));
        JsonObject mapping = Json.getJsonObject(json, MAPPING);
        Map<ResourceLocation, ResourceLocation> target = REMAPS.computeIfAbsent(registry, k -> new HashMap<>());
        int count = 0;
        for (Map.Entry<String, JsonElement> entry : mapping.entrySet()) {
            target.put(new ResourceLocation(entry.getKey()), new ResourceLocation(entry.getValue().getAsString()));
            count++;
        }
        return count;
    }

    @Nullable public static ResourceLocation renamed(ResourceLocation registry, ResourceLocation from) {
        if (!Config.data.registryRemaps) { return null; }
        if (GENERATION.stale()) { reload(); }
        Map<ResourceLocation, ResourceLocation> target = REMAPS.get(registry);
        return target == null ? null : follow(target, from);
    }

    @Nullable private static ResourceLocation follow(Map<ResourceLocation, ResourceLocation> target, ResourceLocation from) {
        ResourceLocation current = target.get(from);
        if (current == null) { return null; }
        Set<ResourceLocation> seen = new HashSet<>();
        seen.add(from);
        while (seen.add(current)) {
            ResourceLocation next = target.get(current);
            if (next == null) { return current; }
            current = next;
        }
        ContentLog.LOGGER.error("Registry remap chain from {} loops back on itself, so it is ignored", from);
        return null;
    }

    @SuppressWarnings({"rawtypes", "unchecked"}) @SubscribeEvent public static void onMissingMappings(RegistryEvent.MissingMappings event) {
        if (!Config.data.registryRemaps) { return; }
        if (GENERATION.stale()) { reload(); }
        Map<ResourceLocation, ResourceLocation> target = REMAPS.get(event.getName());
        if (target == null) { return; }
        for (Object raw : event.getAllMappings()) {
            RegistryEvent.MissingMappings.Mapping mapping = (RegistryEvent.MissingMappings.Mapping) raw;
            ResourceLocation renamed = follow(target, mapping.key);
            if (renamed == null) { continue; }
            IForgeRegistryEntry value = mapping.registry.getValue(renamed);
            if (value == null) {
                ContentLog.LOGGER.warn("Registry remap sends {} to {} in {}, but nothing is registered under that name", mapping.key, renamed, event.getName());
                continue;
            }
            mapping.remap(value);
            ContentLog.LOGGER.debug("Remapped {} to {} in {}", mapping.key, renamed, event.getName());
        }
    }
}
