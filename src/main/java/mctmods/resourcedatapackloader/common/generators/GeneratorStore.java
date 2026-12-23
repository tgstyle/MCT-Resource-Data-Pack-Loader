package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;

public final class GeneratorStore {
    private static final String DATA_PREFIX = RDPLPack.DATA + "/";
    private static final String RECIPE_MARKER = "/recipe/";
    private static final Set<String> STARTUP_ONLY = new HashSet<>(Arrays.asList(PackManager.ITEMS, PackManager.BLOCKS, PackManager.ENTITIES, PackManager.FLUIDS, PackManager.MATERIALS, PackManager.TABS, PackManager.POTIONS, PackManager.POTION_TYPES,
            PackManager.ENCHANTMENTS, PackManager.VILLAGERS, PackManager.BIOMES, PackManager.DIMENSIONS, PackManager.SOUNDS, PackManager.CURIOSLOTS));
    private static final Map<GeneratorFile.Pass, Map<String, String>> FILES = new EnumMap<>(GeneratorFile.Pass.class);
    private static final Map<String, Owner> OWNERS = new LinkedHashMap<>();
    private static final Owner STARTUP_OWNER = new Owner("startup", null);
    private static Map<String, String> startup = Collections.emptyMap();
    private static Map<String, Owner> startupOwners = Collections.emptyMap();

    private record Owner(String generator, @Nullable String pack) {}

    private GeneratorStore() {}

    public static synchronized void put(GeneratorFile.Pass pass, String path, String json, String generator, @Nullable String pack) { put(pass, path, json, new Owner(generator, pack)); }

    private static void put(GeneratorFile.Pass pass, String path, String json, Owner owner) {
        String lowered = lowered(path);
        if (lowered.contains("/" + PackManager.FOR_EACH + "/")) {
            ContentLog.LOGGER.warn("Generator {} writes {}: a generator never reads its own output, ignoring the file", owner.generator(), path);
            return;
        }
        Owner first = OWNERS.get(lowered);
        if (first != null && !first.generator().equals(owner.generator())) {
            ContentLog.LOGGER.warn("Generators {} and {} both write {}, keeping the first", first.generator(), owner.generator(), path);
            return;
        }
        OWNERS.put(lowered, owner);
        FILES.computeIfAbsent(pass, _ -> new LinkedHashMap<>()).put(path, json);
    }

    @Nullable public static synchronized String source(String path) {
        Owner owner = OWNERS.get(lowered(path));
        return owner == null ? null : owner.pack();
    }

    public static synchronized boolean clear(GeneratorFile.Pass pass) {
        Map<String, String> held = FILES.remove(pass);
        if (held == null || held.isEmpty()) { return false; }
        for (String path : held.keySet()) { OWNERS.remove(lowered(path)); }
        return true;
    }

    public static synchronized Map<String, String> installable() {
        Map<String, String> out = new LinkedHashMap<>();
        for (GeneratorFile.Pass pass : GeneratorFile.Pass.values()) {
            boolean direct = pass == GeneratorFile.Pass.TAGS || pass == GeneratorFile.Pass.RECIPES;
            for (Map.Entry<String, String> file : FILES.getOrDefault(pass, Collections.emptyMap()).entrySet()) {
                if (!direct || !isRecipe(file.getKey())) { out.put(file.getKey(), file.getValue()); }
            }
        }
        return out;
    }

    public static synchronized Map<Identifier, String> recipeOutputs() {
        Map<Identifier, String> out = new LinkedHashMap<>();
        for (GeneratorFile.Pass pass : new GeneratorFile.Pass[] {GeneratorFile.Pass.TAGS, GeneratorFile.Pass.RECIPES}) {
            for (Map.Entry<String, String> file : FILES.getOrDefault(pass, Collections.emptyMap()).entrySet()) {
                Identifier id = recipeId(file.getKey());
                if (id != null) { out.put(id, file.getValue()); }
            }
        }
        return out;
    }

    public static synchronized Set<Identifier> recipeKeys() {
        Set<Identifier> keys = new HashSet<>();
        for (String path : all().keySet()) { addKey(keys, path); }
        for (String path : startup.keySet()) { addKey(keys, path); }
        return keys;
    }

    public static synchronized Map<String, String> files() { return Collections.unmodifiableMap(all()); }

    public static synchronized void snapshotStartup() {
        startup = all();
        startupOwners = new HashMap<>(OWNERS);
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
        changed.removeIf(path -> !path.startsWith(DATA_PREFIX) || !STARTUP_ONLY.contains(folder(path)));
        return changed;
    }

    public static synchronized void restoreStartup(Collection<String> paths) {
        for (String path : paths) {
            for (Map<String, String> files : FILES.values()) { files.remove(path); }
            OWNERS.remove(lowered(path));
            String text = startup.get(path);
            if (text != null) { put(GeneratorFile.Pass.REGISTRY, path, text, startupOwners.getOrDefault(lowered(path), STARTUP_OWNER)); }
        }
    }

    private static void addKey(Set<Identifier> keys, String path) {
        Identifier id = recipeId(path);
        if (id != null) { keys.add(id); }
    }

    private static boolean isRecipe(String path) { return recipeId(path) != null; }

    @Nullable private static Identifier recipeId(String path) {
        int at = path.indexOf(RECIPE_MARKER);
        if (!path.startsWith(DATA_PREFIX) || at < 0 || !path.endsWith(PackManager.JSON_SUFFIX)) { return null; }
        return Identifier.tryBuild(path.substring(DATA_PREFIX.length(), at), path.substring(at + RECIPE_MARKER.length(), path.length() - PackManager.JSON_SUFFIX.length()));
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
