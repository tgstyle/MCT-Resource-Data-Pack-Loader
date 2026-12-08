package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import net.minecraft.util.ResourceLocation;

public final class GeneratorStore {
    public static final String PACK_NAME = "rdpl_generated";

    private static final String ASSETS_PREFIX = RDPLPack.ASSETS + "/";
    private static final Set<String> STARTUP_ONLY = new HashSet<>(Arrays.asList(PackManager.ITEMS, PackManager.BLOCKS, PackManager.RECIPES, PackManager.FURNACE, PackManager.OREDICT));
    private static final Map<GeneratorFile.Pass, Map<String, String>> FILES = new EnumMap<>(GeneratorFile.Pass.class);
    private static final Map<String, String> OWNERS = new LinkedHashMap<>();
    private static final String STARTUP_OWNER = "startup";
    private static Map<String, String> startup = Collections.emptyMap();
    private static Set<String> installed = Collections.emptySet();

    private GeneratorStore() {}

    public static synchronized void put(GeneratorFile.Pass pass, String path, String json, String owner) {
        String lowered = lowered(path);
        if (lowered.contains("/" + PackManager.FOR_EACH + "/")) {
            ContentLog.LOGGER.warn("Generator {} writes {}: a generator never reads its own output, ignoring the file", owner, path);
            return;
        }
        String first = OWNERS.get(lowered);
        if (first != null && !first.equals(owner)) {
            ContentLog.LOGGER.warn("Generators {} and {} both write {}, keeping the first", first, owner, path);
            return;
        }
        OWNERS.put(lowered, owner);
        FILES.computeIfAbsent(pass, k -> new LinkedHashMap<>()).put(path, json);
    }

    public static synchronized void installInto(List<RDPLPack> packs) {
        Map<String, String> all = all();
        installed = Collections.emptySet();
        if (all.isEmpty()) { return; }
        Set<String> held = new HashSet<>();
        for (RDPLPack pack : packs) {
            for (String namespace : pack.getNamespaces()) {
                for (String path : pack.getPaths(namespace)) { held.add(lowered(ASSETS_PREFIX + namespace + "/" + path)); }
            }
        }
        Map<String, String> kept = new LinkedHashMap<>();
        for (Map.Entry<String, String> file : all.entrySet()) {
            if (held.contains(lowered(file.getKey()))) { ContentLog.LOGGER.info("Generated file {} dropped: a hand-shipped file wins", file.getKey()); }
            else { kept.put(file.getKey(), file.getValue()); }
        }
        installed = kept.keySet();
        if (!kept.isEmpty()) { packs.add(0, RDPLPack.generated(PACK_NAME, kept)); }
    }

    public static synchronized void refresh(List<RDPLPack> packs) {
        packs.removeIf(pack -> PACK_NAME.equals(pack.getName()));
        installInto(packs);
    }

    public static synchronized Set<ResourceLocation> recipeKeys() {
        Set<ResourceLocation> keys = keysOf(all().keySet());
        keys.addAll(keysOf(startup.keySet()));
        return keys;
    }

    public static synchronized Set<ResourceLocation> installedRecipeKeys() { return keysOf(installed); }

    public static synchronized void clear() {
        FILES.clear();
        OWNERS.clear();
    }

    public static synchronized void restoreStartup(Collection<String> paths) {
        for (String path : paths) {
            for (Map<String, String> files : FILES.values()) { files.remove(path); }
            OWNERS.remove(lowered(path));
            String text = startup.get(path);
            if (text != null) { put(GeneratorFile.Pass.REGISTRY, path, text, STARTUP_OWNER); }
        }
    }

    private static Set<ResourceLocation> keysOf(Collection<String> paths) {
        Set<ResourceLocation> keys = new HashSet<>();
        String marker = "/" + PackManager.RECIPES + "/";
        for (String path : paths) {
            int at = path.indexOf(marker);
            if (!path.startsWith(ASSETS_PREFIX) || at < 0 || !path.endsWith(".json")) { continue; }
            keys.add(new ResourceLocation(path.substring(ASSETS_PREFIX.length(), at), path.substring(at + marker.length(), path.length() - ".json".length())));
        }
        return keys;
    }

    public static synchronized Map<String, String> files() { return Collections.unmodifiableMap(all()); }

    public static synchronized void snapshotStartup() { startup = all(); }

    public static synchronized Set<String> changedSinceStartup() {
        Map<String, String> now = all();
        Set<String> changed = new TreeSet<>();
        for (Map.Entry<String, String> file : now.entrySet()) {
            if (!file.getValue().equals(startup.get(file.getKey()))) { changed.add(file.getKey()); }
        }
        for (String path : startup.keySet()) {
            if (!now.containsKey(path)) { changed.add(path); }
        }
        changed.removeIf(path -> !STARTUP_ONLY.contains(folder(path)));
        return changed;
    }

    private static Map<String, String> all() {
        Map<String, String> all = new LinkedHashMap<>();
        for (GeneratorFile.Pass pass : GeneratorFile.Pass.values()) { all.putAll(FILES.getOrDefault(pass, Collections.emptyMap())); }
        return all;
    }

    private static String folder(String path) {
        String[] parts = path.split("/");
        return parts.length > 2 ? parts[2] : "";
    }

    private static String lowered(String path) { return path.toLowerCase(Locale.ROOT); }
}
