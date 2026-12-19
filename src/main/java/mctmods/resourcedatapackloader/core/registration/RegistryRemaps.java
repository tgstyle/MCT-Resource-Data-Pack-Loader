package mctmods.resourcedatapackloader.core.registration;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class RegistryRemaps {
    private static final String REGISTRY = "registry";
    private static final String MAPPING = "mapping";
    private static final List<String> REMAP_KEYS = List.of(REGISTRY, MAPPING);
    private static final Map<String, String> LEGACY_REGISTRIES = Map.of("minecraft:blocks", "minecraft:block", "minecraft:items", "minecraft:item", "minecraft:biomes", "minecraft:worldgen/biome", "minecraft:enchantments", "minecraft:enchantment", "minecraft:potions", "minecraft:mob_effect", "minecraft:potiontypes", "minecraft:potion", "minecraft:soundevents", "minecraft:sound_event", "minecraft:entities", "minecraft:entity_type", "minecraft:villagerprofessions", "minecraft:villager_profession");
    private static final Map<Identifier, Map<Identifier, Identifier>> REMAPS = new HashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private RegistryRemaps() {}

    public static void reload() {
        int[] count = new int[1];
        GENERATION.load(!Config.data.registryRemapsOff(), REMAPS::clear, PackManager.REGISTRY_REMAP, "registry remap", (_, json) -> count[0] += read(json), () -> {
            if (count[0] > 0) { Summary.info("remaps", "Loaded " + count[0] + " registry rename(s) across " + REMAPS.size() + " registry/registries"); }
        });
    }

    private static int read(JsonObject json) {
        Json.unknownKeys(json, "the top level", REMAP_KEYS);
        String named = Json.getString(json, REGISTRY);
        Identifier registry = Identifier.parse(LEGACY_REGISTRIES.getOrDefault(named, named));
        JsonObject mapping = Json.getJsonObject(json, MAPPING);
        Map<Identifier, Identifier> target = REMAPS.computeIfAbsent(registry, _ -> new HashMap<>());
        int count = 0;
        for (Map.Entry<String, JsonElement> entry : mapping.entrySet()) {
            target.put(Identifier.parse(entry.getKey()), Identifier.parse(entry.getValue().getAsString()));
            count++;
        }
        return count;
    }

    @Nullable public static Identifier renamed(Identifier registry, Identifier from) {
        if (Config.data.registryRemapsOff()) { return null; }
        if (GENERATION.stale()) { reload(); }
        Map<Identifier, Identifier> target = REMAPS.get(registry);
        return target == null ? null : follow(target, from);
    }

    @Nullable private static Identifier follow(Map<Identifier, Identifier> target, Identifier from) {
        Identifier current = target.get(from);
        if (current == null) { return null; }
        Set<Identifier> seen = new HashSet<>();
        seen.add(from);
        while (seen.add(current)) {
            Identifier next = target.get(current);
            if (next == null) { return current; }
            current = next;
        }
        ContentLog.LOGGER.error("Registry remap chain from {} loops back on itself, so it is ignored", from);
        return null;
    }

    public static void applyAliases() {
        if (Config.data.registryRemapsOff()) { return; }
        if (GENERATION.stale()) { reload(); }
        for (Map.Entry<Identifier, Map<Identifier, Identifier>> entry : REMAPS.entrySet()) {
            Registry<?> registry = BuiltInRegistries.REGISTRY.getValue(entry.getKey());
            if (registry == null) {
                ContentLog.LOGGER.warn("Registry remaps name the registry {}, which does not exist, so they are ignored", entry.getKey());
                continue;
            }
            aliasAll(registry, entry.getKey(), entry.getValue());
        }
    }

    public static void applyAliases(Registry<?> registry) {
        if (Config.data.registryRemapsOff()) { return; }
        if (GENERATION.stale()) { reload(); }
        Identifier name = registry.key().identifier();
        Map<Identifier, Identifier> target = REMAPS.get(name);
        if (target != null) { aliasAll(registry, name, target); }
    }

    private static void aliasAll(Registry<?> registry, Identifier name, Map<Identifier, Identifier> target) {
        for (Identifier from : target.keySet()) { alias(registry, name, target, from); }
    }

    private static void alias(Registry<?> registry, Identifier name, Map<Identifier, Identifier> target, Identifier from) {
        Identifier renamed = follow(target, from);
        if (renamed == null) { return; }
        if (renamed.equals(registry.resolve(from))) { return; }
        if (!registry.containsKey(renamed)) {
            ContentLog.LOGGER.warn("Registry remap sends {} to {} in {}, but nothing is registered under that name", from, renamed, name);
            return;
        }
        try {
            registry.addAlias(from, renamed);
            ContentLog.LOGGER.debug("Remapped {} to {} in {}", from, renamed, name);
        }
        catch (IllegalArgumentException clash) { ContentLog.LOGGER.error("Could not remap {} to {} in {}: {}", from, renamed, name, clash.getMessage()); }
    }
}
