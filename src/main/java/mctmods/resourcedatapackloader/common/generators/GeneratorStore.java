package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.core.util.ContentLog;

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
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;

public final class GeneratorStore {
    public static final String PACK_NAME = "rdpl_generated";

    private static final String STARTUP_OWNER = "startup";
    private static final String RECIPES = "recipes";
    private static final Set<String> STARTUP_ONLY = Set.of(PackManager.ITEMS, PackManager.BLOCKS, PackManager.ENTITIES);
    private static final Map<GeneratorFile.Pass, Map<String, String>> FILES = new EnumMap<>(GeneratorFile.Pass.class);
    private static final Map<String, String> OWNERS = new LinkedHashMap<>();
    private static Map<String, String> startup = Collections.emptyMap();
    private static boolean dirty;

    private GeneratorStore() {}

    public static synchronized boolean put(GeneratorFile.Pass pass, String path, String json, String owner) {
        String lowered = lowered(path);
        if (lowered.contains("/" + PackManager.FOR_EACH + "/")) {
            ContentLog.LOGGER.warn("Generator {} writes {}: a generator never reads its own output, ignoring the file", owner, path);
            return false;
        }
        String first = OWNERS.get(lowered);
        if (first != null && !first.equals(owner)) {
            ContentLog.LOGGER.warn("Generators {} and {} both write {}, keeping the first", first, owner, path);
            return false;
        }
        OWNERS.put(lowered, owner);
        FILES.computeIfAbsent(pass, k -> new LinkedHashMap<>()).put(path, json);
        if (packBound(pass, path)) { dirty = true; }
        return true;
    }

    public static synchronized boolean holds(String path) { return OWNERS.containsKey(lowered(path)); }

    public static synchronized boolean takeDirty() {
        boolean was = dirty;
        dirty = false;
        return was;
    }

    public static synchronized void installInto(List<RDPLPack> packs) {
        Map<String, String> files = packFiles();
        if (files.isEmpty()) { return; }
        Set<String> held = heldPaths(packs);
        Map<String, String> kept = new LinkedHashMap<>();
        for (Map.Entry<String, String> file : files.entrySet()) {
            if (held.contains(lowered(file.getKey()))) { ContentLog.LOGGER.info("Generated file {} dropped: a hand-shipped file wins", file.getKey()); }
            else { kept.put(file.getKey(), file.getValue()); }
        }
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

    public static synchronized void clear(GeneratorFile.Pass... passes) {
        for (GeneratorFile.Pass pass : passes) {
            Map<String, String> gone = FILES.remove(pass);
            if (gone == null) { continue; }
            for (String path : gone.keySet()) { OWNERS.remove(lowered(path)); }
        }
    }

    public static synchronized void restoreStartup(Collection<String> paths) {
        for (String path : paths) {
            for (Map<String, String> files : FILES.values()) { files.remove(path); }
            OWNERS.remove(lowered(path));
            String text = startup.get(path);
            if (text != null) { put(GeneratorFile.Pass.REGISTRY, path, text, STARTUP_OWNER); }
        }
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

    @Nullable public static ResourceLocation recipeId(String path) {
        String[] parts = path.split("/", 4);
        boolean recipe = parts.length == 4 && RDPLPack.DATA.equals(parts[0]) && RECIPES.equals(parts[2]) && parts[3].endsWith(PackManager.JSON_SUFFIX);
        return recipe ? ResourceLocation.tryBuild(parts[1], parts[3].substring(0, parts[3].length() - PackManager.JSON_SUFFIX.length())) : null;
    }

    private static boolean packBound(GeneratorFile.Pass pass, String path) { return pass != GeneratorFile.Pass.TAGS && pass != GeneratorFile.Pass.RECIPES || recipeId(path) == null; }

    private static Set<String> heldPaths(List<RDPLPack> packs) {
        Set<String> held = new HashSet<>();
        for (RDPLPack pack : packs) {
            for (PackType type : PackType.values()) {
                for (String namespace : pack.getNamespaces(type)) {
                    for (String path : pack.getPaths(type, namespace)) { held.add(lowered(RDPLPack.key(type, namespace, path))); }
                }
            }
        }
        return held;
    }

    private static Set<ResourceLocation> keysOf(Collection<String> paths) {
        Set<ResourceLocation> keys = new HashSet<>();
        for (String path : paths) {
            ResourceLocation id = recipeId(path);
            if (id != null) { keys.add(id); }
        }
        return keys;
    }

    private static Map<String, String> all() {
        Map<String, String> all = new LinkedHashMap<>();
        for (GeneratorFile.Pass pass : GeneratorFile.Pass.values()) { all.putAll(FILES.getOrDefault(pass, Collections.emptyMap())); }
        return all;
    }

    private static Map<String, String> packFiles() {
        Map<String, String> files = new LinkedHashMap<>();
        for (Map.Entry<GeneratorFile.Pass, Map<String, String>> pass : FILES.entrySet()) {
            for (Map.Entry<String, String> file : pass.getValue().entrySet()) {
                if (packBound(pass.getKey(), file.getKey())) { files.put(file.getKey(), file.getValue()); }
            }
        }
        return files;
    }

    private static String folder(String path) {
        String[] parts = path.split("/");
        return parts.length > 2 && RDPLPack.DATA.equals(parts[0]) ? parts[2] : "";
    }

    private static String lowered(String path) { return path.toLowerCase(Locale.ROOT); }
}
