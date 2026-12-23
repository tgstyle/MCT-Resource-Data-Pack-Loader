package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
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
    private static final Set<String> STARTUP_ONLY = Set.of(PackManager.ITEMS, PackManager.BLOCKS, PackManager.ENTITIES, PackManager.FLUIDS, PackManager.MATERIALS, PackManager.TABS, PackManager.POTIONS, PackManager.POTION_TYPES,
            PackManager.ENCHANTMENTS, PackManager.VILLAGERS, PackManager.BIOMES, PackManager.DIMENSIONS, PackManager.SOUNDS, PackManager.CURIOSLOTS);
    private static final Map<GeneratorFile.Pass, Map<String, String>> FILES = new EnumMap<>(GeneratorFile.Pass.class);
    private static final Map<String, String> OWNERS = new LinkedHashMap<>();
    private static final Map<String, String> PACKS = new HashMap<>();
    private static Map<String, String> startup = Collections.emptyMap();
    private static Map<String, String> startupOwners = Collections.emptyMap();
    private static Map<String, String> startupPacks = Collections.emptyMap();
    private static boolean dirty;

    private GeneratorStore() {}

    public static synchronized boolean put(GeneratorFile.Pass pass, String path, String json, String owner, @Nullable String pack) {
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
        if (pack != null) { PACKS.put(lowered, pack); }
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
        GeneratorFiles.reset();
        install(packs);
    }

    private static void install(List<RDPLPack> packs) {
        Map<String, String> files = packFiles();
        if (files.isEmpty()) { return; }
        Set<String> held = heldPaths(packs);
        Map<String, String> kept = new LinkedHashMap<>();
        Map<String, String> marks = new HashMap<>();
        for (Map.Entry<String, String> file : files.entrySet()) {
            if (held.contains(lowered(file.getKey()))) { ContentLog.LOGGER.info("Generated file {} dropped: a hand-shipped file wins", file.getKey()); }
            else {
                kept.put(file.getKey(), file.getValue());
                String source = PACKS.get(lowered(file.getKey()));
                if (source != null) { marks.put(file.getKey(), source); }
            }
        }
        if (!kept.isEmpty()) { packs.add(0, RDPLPack.generated(PACK_NAME, kept, marks)); }
    }

    public static synchronized void refresh(List<RDPLPack> packs) {
        packs.removeIf(pack -> PACK_NAME.equals(pack.getName()));
        install(packs);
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
            for (String path : gone.keySet()) {
                OWNERS.remove(lowered(path));
                PACKS.remove(lowered(path));
            }
        }
    }

    public static synchronized void restoreStartup(Collection<String> paths) {
        for (String path : paths) {
            for (Map<String, String> files : FILES.values()) { files.remove(path); }
            OWNERS.remove(lowered(path));
            PACKS.remove(lowered(path));
            String text = startup.get(path);
            if (text != null) { put(GeneratorFile.Pass.REGISTRY, path, text, startupOwners.getOrDefault(lowered(path), STARTUP_OWNER), startupPacks.get(lowered(path))); }
        }
    }

    public static synchronized Map<String, String> files() { return Collections.unmodifiableMap(all()); }

    public static synchronized void snapshotStartup() {
        startup = all();
        startupOwners = new HashMap<>(OWNERS);
        startupPacks = new HashMap<>(PACKS);
    }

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
