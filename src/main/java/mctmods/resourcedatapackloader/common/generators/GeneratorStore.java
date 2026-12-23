package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.common.pack.io.port.Port;
import mctmods.resourcedatapackloader.common.pack.io.port.Ported;
import mctmods.resourcedatapackloader.common.pack.io.port.convert.ConvertAssets;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.PackMarks;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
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
import net.minecraft.util.ResourceLocation;

public final class GeneratorStore {
    public static final String PACK_NAME = "rdpl_generated";

    private static final String ASSETS_PREFIX = RDPLPack.ASSETS + "/";
    private static final Set<String> STARTUP_ONLY = new HashSet<>(Arrays.asList(PackManager.ITEMS, PackManager.BLOCKS, PackManager.RECIPES, PackManager.FURNACE, PackManager.OREDICT,
            PackManager.CRAFT_RULES, PackManager.RECIPE_SWAPS, PackManager.RECIPE_REMOVALS, PackManager.FLUIDS, PackManager.MATERIALS, PackManager.TABS, PackManager.POTIONS, PackManager.POTION_TYPES,
            PackManager.ENCHANTMENTS, PackManager.VILLAGERS, PackManager.ENTITIES, PackManager.BIOMES, PackManager.DIMENSIONS, PackManager.SOUNDS, PackManager.TINKER_MATERIALS, PackManager.INFUSION_TYPES));
    private static final Set<String> MODERN_WARNED = new HashSet<>();
    private static Map<String, String> startupOwners = Collections.emptyMap();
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
        GeneratorFiles.reset();
        MODERN_WARNED.clear();
        install(packs);
    }

    public static synchronized void refresh(List<RDPLPack> packs) {
        packs.removeIf(pack -> PACK_NAME.equals(pack.getName()));
        install(packs);
    }

    private static void install(List<RDPLPack> packs) {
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
        Map<String, String> marks = new HashMap<>();
        for (Map.Entry<String, String> file : all.entrySet()) {
            String owner = OWNERS.getOrDefault(lowered(file.getKey()), STARTUP_OWNER);
            RDPLPack source = ownerPack(packs, owner);
            String path = file.getKey();
            String text = file.getValue();
            String lang = langTarget(path);
            Port.Kind kind = modernKind(path, source);
            List<String> targets = null;
            if (lang != null) {
                text = langText(text, source, owner, path);
                path = lang;
            }
            else if (source != null && kind == Port.Kind.DROPPED) {
                ContentLog.LOGGER.warn("Generator {} wrote {}, which has no twin on 1.12.2, so it is dropped like the same file in the modern-layout pack '{}'", owner, path, source.getName());
                continue;
            }
            else if (source != null && kind != Port.Kind.RAW) {
                text = assetText(text, kind, source, owner, path);
                targets = assetTargets(path, kind, source.layout());
                path = targets.isEmpty() ? path : targets.get(0);
            }
            else if (source != null && source.layout() != null && path.endsWith(PackManager.JSON_SUFFIX) && MODERN_WARNED.add(owner)) { ContentLog.LOGGER.warn("Generator {} comes from the modern-layout pack '{}', and only its lang, model, blockstate and pixel map files are converted: the other generated json files are written as 1.12.2 files", owner, source.getName()); }
            if (text == null) { continue; }
            if (targets == null) { targets = Collections.singletonList(path); }
            if (targets.isEmpty()) { ContentLog.LOGGER.info("Generated file {} dropped: the modern-layout pack's own blockstate of that variant is generated in its place", path); }
            for (String target : targets) {
                if (held.contains(lowered(target))) { ContentLog.LOGGER.info("Generated file {} dropped: a hand-shipped file wins", target); }
                else {
                    kept.put(target, text);
                    if (source != null) { marks.put(target.substring(ASSETS_PREFIX.length()), source.getName()); }
                }
            }
        }
        installed = kept.keySet();
        if (!kept.isEmpty()) { packs.add(0, RDPLPack.generated(PACK_NAME, kept, marks)); }
    }

    @Nullable private static RDPLPack ownerPack(List<RDPLPack> packs, String owner) {
        int colon = owner.indexOf(':');
        if (colon < 0) { return null; }
        String namespace = owner.substring(0, colon);
        String file = PackManager.FOR_EACH + "/" + owner.substring(colon + 1) + PackManager.JSON_SUFFIX;
        RDPLPack found = null;
        for (RDPLPack pack : packs) {
            if (PACK_NAME.equals(pack.getName()) || !pack.getNamespaces().contains(namespace)) { continue; }
            if (pack.getPaths(namespace).contains(file)) { return pack; }
            if (found == null) { found = pack; }
        }
        return found;
    }

    @Nullable private static String langTarget(String path) {
        String[] parts = path.split("/", 3);
        String moved = parts.length < 3 ? null : Port.langFile(parts[2]);
        return moved == null ? null : parts[0] + "/" + parts[1] + "/" + moved;
    }

    private static Port.Kind modernKind(String path, @Nullable RDPLPack source) {
        String[] parts = path.split("/", 3);
        if (source == null || source.layout() == null || parts.length < 3) { return Port.Kind.RAW; }
        Port.Kind kind = Port.assetKind(parts[2]);
        return kind == Port.Kind.MODEL || kind == Port.Kind.BLOCKSTATE || kind == Port.Kind.PIXELMAP || kind == Port.Kind.DROPPED ? kind : Port.Kind.RAW;
    }

    private static List<String> assetTargets(String path, Port.Kind kind, @Nullable Ported ported) {
        String[] parts = path.split("/", 3);
        String prefix = parts[0] + "/" + parts[1] + "/";
        String moved = Port.assetPath(parts[2]);
        if (ported == null) { return Collections.singletonList(prefix + moved); }
        if (kind == Port.Kind.BLOCKSTATE && ported.stateOwner(parts[1], moved) != null) { return Collections.emptyList(); }
        Ported.Own held = kind == Port.Kind.MODEL ? ported.itemModelOwner(parts[1], moved) : null;
        if (held == null) { return Collections.singletonList(prefix + moved); }
        List<String> targets = new ArrayList<>();
        for (String target : ported.itemModelTargets(held, moved)) { targets.add(prefix + target); }
        return targets;
    }

    @Nullable private static String assetText(String text, Port.Kind kind, RDPLPack source, String owner, String path) {
        Ported ported = source.layout();
        return PackMarks.during(source.getName(), () -> {
            try {
                JsonObject json = Json.parse(text).getAsJsonObject();
                switch (kind) {
                    case MODEL: return ConvertAssets.model(json, ported);
                    case BLOCKSTATE: return ConvertAssets.blockstate(json);
                    default: return ConvertAssets.pixelMap(json);
                }
            }
            catch (RuntimeException broken) {
                ContentLog.LOGGER.error("Generator {} wrote {}, which is not a json object it can convert, dropping the file", owner, path);
                return null;
            }
        });
    }

    @Nullable private static String langText(String text, @Nullable RDPLPack source, String owner, String path) {
        return PackMarks.during(source == null ? null : source.getName(), () -> {
            try { return ConvertAssets.lang(Json.parse(text).getAsJsonObject(), source == null ? null : source.layout()); }
            catch (RuntimeException broken) {
                ContentLog.LOGGER.error("Generator {} wrote {}, which is not a json object of lang keys, dropping the file", owner, path);
                return null;
            }
        });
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
            if (text != null) { put(GeneratorFile.Pass.REGISTRY, path, text, startupOwners.getOrDefault(lowered(path), STARTUP_OWNER)); }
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
