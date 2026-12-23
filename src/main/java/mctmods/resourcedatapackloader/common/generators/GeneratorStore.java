package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.common.generated.ContentFormats;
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
    private static final String DATA_PREFIX = RDPLPack.DATA + "/";
    private static final String RECIPE_MARKER = "/" + ContentFormats.RECIPE_FOLDER + "/";
    private static final String FOR_EACH_MARKER = "/" + PackManager.FOR_EACH + "/";
    private static final String JSON_SUFFIX = PackManager.JSON_SUFFIX;
    private static final Set<String> STARTUP_ONLY = Set.of(PackManager.ITEMS, PackManager.BLOCKS, PackManager.ENTITIES, PackManager.FLUIDS, PackManager.MATERIALS, PackManager.TABS, PackManager.POTIONS, PackManager.POTION_TYPES,
            PackManager.ENCHANTMENTS, PackManager.VILLAGERS, PackManager.BIOMES, PackManager.DIMENSIONS, PackManager.SOUNDS);
    private static final Map<GeneratorFile.Pass, Map<String, String>> FILES = new EnumMap<>(GeneratorFile.Pass.class);
    private static final Map<String, String> OWNERS = new LinkedHashMap<>();
    private static final Map<String, String> PACKS = new HashMap<>();
    private static Map<String, String> startup = Collections.emptyMap();
    private static Map<String, String> startupOwners = Collections.emptyMap();
    private static Map<String, String> startupPacks = Collections.emptyMap();

    private GeneratorStore() {}

    public static synchronized void put(GeneratorFile.Pass pass, String path, String json, String owner, @Nullable String pack) {
        String lowered = lowered(path);
        if (lowered.contains(FOR_EACH_MARKER)) {
            ContentLog.LOGGER.warn("Generator {} writes {}: a generator never reads its own output, ignoring the file", owner, path);
            return;
        }
        String first = OWNERS.get(lowered);
        if (first != null && !first.equals(owner)) {
            ContentLog.LOGGER.warn("Generators {} and {} both write {}, keeping the first", first, owner, path);
            return;
        }
        OWNERS.put(lowered, owner);
        if (pack != null) { PACKS.put(lowered, pack); }
        FILES.computeIfAbsent(pass, k -> new LinkedHashMap<>()).put(path, json);
    }

    public static synchronized void installInto(List<RDPLPack> packs) {
        GeneratorFiles.reset();
        install(packs);
    }

    private static void install(List<RDPLPack> packs) {
        Map<String, String> all = all();
        if (all.isEmpty()) { return; }
        Set<String> held = new HashSet<>();
        for (RDPLPack pack : packs) {
            for (PackType type : PackType.values()) {
                for (String namespace : pack.getNamespaces(type)) {
                    for (String path : pack.getPaths(type, namespace)) { held.add(lowered(RDPLPack.key(type, namespace, path))); }
                }
            }
        }
        Map<String, String> kept = new LinkedHashMap<>();
        Map<String, String> marks = new HashMap<>();
        for (Map.Entry<String, String> file : all.entrySet()) {
            if (recipeKey(file.getKey()) != null) { continue; }
            if (held.contains(lowered(file.getKey()))) { ContentLog.LOGGER.info("Generated file {} dropped: a hand-shipped file wins", file.getKey()); }
            else {
                kept.put(file.getKey(), file.getValue());
                String source = PACKS.get(lowered(file.getKey()));
                if (source != null) { marks.put(file.getKey(), source); }
            }
        }
        if (!kept.isEmpty()) { packs.addFirst(RDPLPack.generated(PACK_NAME, kept, marks)); }
    }

    public static synchronized void refresh(List<RDPLPack> packs) {
        packs.removeIf(pack -> PACK_NAME.equals(pack.getName()));
        install(packs);
    }

    public static synchronized void clear(GeneratorFile.Pass pass) {
        Map<String, String> files = FILES.remove(pass);
        if (files == null) { return; }
        for (String path : files.keySet()) {
            OWNERS.remove(lowered(path));
            PACKS.remove(lowered(path));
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

    public static synchronized Map<ResourceLocation, String> recipes() {
        Map<ResourceLocation, String> recipes = new LinkedHashMap<>();
        for (Map.Entry<String, String> file : all().entrySet()) {
            ResourceLocation key = recipeKey(file.getKey());
            if (key != null) { recipes.put(key, file.getValue()); }
        }
        return recipes;
    }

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

    @Nullable private static ResourceLocation recipeKey(String path) {
        int at = path.indexOf(RECIPE_MARKER);
        if (!path.startsWith(DATA_PREFIX) || at < 0 || !path.endsWith(JSON_SUFFIX)) { return null; }
        return ResourceLocation.tryBuild(path.substring(DATA_PREFIX.length(), at), path.substring(at + RECIPE_MARKER.length(), path.length() - JSON_SUFFIX.length()));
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
