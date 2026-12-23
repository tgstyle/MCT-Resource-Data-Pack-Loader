package mctmods.resourcedatapackloader.common.pack.definitions;

import mctmods.resourcedatapackloader.common.pack.loading.ModPacks;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.common.collect.Iterables;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.util.GsonHelper;
import net.minecraftforge.fml.ModList;

public final class PackOptions {
    private static final String NOTE = "_note";
    private static final String HIDE = "hide";
    private static final Map<String, Map<String, Boolean>> VALUES = new LinkedHashMap<>();
    private static final Map<String, Map<String, Boolean>> LOADED = new LinkedHashMap<>();
    private static final Set<String> GATING = new LinkedHashSet<>();
    private static final List<String> WORLD_CHANGED = new ArrayList<>();
    private static final Map<String, Map<String, Boolean>> HIDDEN = new LinkedHashMap<>();
    private static final Map<String, Map<String, String>> ABOUT = new LinkedHashMap<>();
    private static final List<String> OPTION_KEYS = List.of("default", "description", "hide");
    private static final String STAGES = "stages";
    private static final List<String> STAGE_KEYS = List.of("provider");
    private static final List<String> PROVIDERS = List.of("gamestages", "tags");
    @Nullable private static String stagesProvider;
    @Nullable private static Path home;

    private PackOptions() {}

    public static void reload(Path packRoot, Iterable<RDPLPack> packs) {
        VALUES.clear();
        LOADED.clear();
        HIDDEN.clear();
        ABOUT.clear();
        stagesProvider = null;
        Path held = packRoot.resolve(PackManager.CONFIG);
        home = held;
        for (RDPLPack pack : packs) {
            if (PackManager.ROOT_PACK.equals(pack.getName())) { continue; }
            JsonObject defaults = new JsonObject();
            Map<String, String> about = new LinkedHashMap<>();
            Set<String> shy = new HashSet<>();
            for (String fileName : pack.packFiles(PackManager.CONFIG, PackManager.JSON)) {
                JsonObject read = booleansOf(pack, fileName, about, shy);
                if (read == null) { continue; }
                for (Map.Entry<String, JsonElement> entry : read.entrySet()) {
                    if (defaults.has(entry.getKey())) { ContentLog.LOGGER.warn("Pack '{}' defines option '{}' more than once across its config files, keeping the value from {}", pack.getName(), entry.getKey(), fileName); }
                    defaults.add(entry.getKey(), entry.getValue());
                }
            }
            if (defaults.entrySet().isEmpty()) { continue; }
            String key = pack.getName();
            if (defaults.has(HIDE) && defaults.get(HIDE).getAsBoolean()) {
                defaults.remove(HIDE);
                for (Map.Entry<String, JsonElement> entry : defaults.entrySet()) { shy.add(entry.getKey()); }
            }
            defaults.remove(HIDE);
            Map<String, Boolean> unseen = new HashMap<>();
            JsonObject shown = new JsonObject();
            for (Map.Entry<String, JsonElement> entry : defaults.entrySet()) {
                if (shy.contains(entry.getKey())) { unseen.put(entry.getKey(), entry.getValue().getAsBoolean()); }
                else { shown.add(entry.getKey(), entry.getValue()); }
            }
            if (!unseen.isEmpty()) { HIDDEN.put(key, unseen); }
            if (shown.entrySet().isEmpty()) { continue; }
            try {
                Files.createDirectories(held);
                JsonObject merged = merge(shown, held.resolve(key + PackManager.JSON_SUFFIX), key);
                Map<String, Boolean> options = new HashMap<>();
                for (Map.Entry<String, JsonElement> entry : merged.entrySet()) {
                    if (entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isBoolean()) { options.put(entry.getKey(), entry.getValue().getAsBoolean()); }
                }
                VALUES.put(key, options);
                ABOUT.put(key, about);
            }
            catch (IOException ex) { ContentLog.LOGGER.error("Could not write the options file for pack '{}'", key, ex); }
        }
        for (Map.Entry<String, Map<String, Boolean>> entry : VALUES.entrySet()) { LOADED.put(entry.getKey(), new LinkedHashMap<>(entry.getValue())); }
        if (!VALUES.isEmpty()) { ContentLog.LOGGER.info("Loaded {} pack option file(s) from {}", VALUES.size(), held); }
        List<String> stale = orphans();
        if (!stale.isEmpty()) { ContentLog.LOGGER.info("{} option file(s) in {} belong to no installed pack, left alone: {}. Use /rdpl config prune, or /rdplserver config prune on a dedicated server, to remove them", stale.size(), held, String.join(", ", stale)); }
    }

    public static List<String> orphans() {
        List<String> stale = new ArrayList<>();
        Path held = home;
        if (held == null || !Files.isDirectory(held)) { return stale; }
        try (Stream<Path> files = Files.list(held)) {
            files.filter(Files::isRegularFile)
                    .map(one -> one.getFileName().toString())
                    .filter(one -> one.endsWith(PackManager.JSON_SUFFIX))
                    .map(one -> PackManager.stripJson(one, 0))
                    .filter(one -> !VALUES.containsKey(one) && !ModPacks.CONTROL_STEM.equals(one))
                    .sorted()
                    .forEach(stale::add);
        }
        catch (IOException ex) { ContentLog.LOGGER.warn("Could not look through {} for unused option files", held, ex); }
        return stale;
    }

    public static int prune() {
        Path held = home;
        if (held == null) { return 0; }
        int gone = 0;
        for (String one : orphans()) {
            try {
                Files.delete(held.resolve(one + PackManager.JSON_SUFFIX));
                ContentLog.LOGGER.debug("Removed unused option file '{}.json'", one);
                gone++;
            }
            catch (IOException ex) { ContentLog.LOGGER.error("Could not remove '{}.json'", one, ex); }
        }
        return gone;
    }

    @Nullable private static JsonObject booleansOf(RDPLPack pack, String fileName, Map<String, String> about, Set<String> shy) {
        try {
            String text = pack.readPackFile(PackManager.CONFIG + "/" + fileName);
            if (text == null) { return null; }
            JsonObject read = JsonParser.parseString(text).getAsJsonObject();
            JsonObject defaults = new JsonObject();
            for (Map.Entry<String, JsonElement> entry : read.entrySet()) {
                JsonElement held = entry.getValue();
                if (STAGES.equals(entry.getKey()) && held.isJsonObject()) { readStages(pack, fileName, held.getAsJsonObject()); }
                else if (held.isJsonPrimitive() && held.getAsJsonPrimitive().isBoolean()) { defaults.add(entry.getKey(), held); }
                else if (held.isJsonObject() && GsonHelper.isBooleanValue(held.getAsJsonObject(), "default")) {
                    Json.within("Pack options file", pack.getName() + "/" + PackManager.CONFIG + "/" + fileName, () -> {
                        Json.unknownKeys(held.getAsJsonObject(), entry.getKey(), OPTION_KEYS);
                        return null;
                    });
                    defaults.add(entry.getKey(), held.getAsJsonObject().get("default"));
                    if (held.getAsJsonObject().has("description")) { about.put(entry.getKey(), held.getAsJsonObject().get("description").getAsString()); }
                    if (held.getAsJsonObject().has(HIDE) && held.getAsJsonObject().get(HIDE).getAsBoolean()) { shy.add(entry.getKey()); }
                }
                else { ContentLog.LOGGER.warn("Pack '{}' option '{}' in {} is not true or false, or an object with a true/false 'default', so it is ignored", pack.getName(), entry.getKey(), fileName); }
            }
            return defaults;
        }
        catch (IOException | RuntimeException ex) {
            ContentLog.LOGGER.error("Pack '{}' has a {}/{} that is not a JSON object of true/false options, so it is ignored", pack.getName(), PackManager.CONFIG, fileName, ex);
            return null;
        }
    }

    private static void readStages(RDPLPack pack, String fileName, JsonObject stages) {
        Json.within("Pack options file", pack.getName() + "/" + PackManager.CONFIG + "/" + fileName, () -> {
            Json.unknownKeys(stages, STAGES, STAGE_KEYS);
            return null;
        });
        String named = Json.getString(stages, "provider", "").trim();
        if (!PROVIDERS.contains(named)) {
            ContentLog.LOGGER.warn("Pack '{}' sets stages provider '{}' in {}/{}, which is not gamestages or tags, so it is ignored", pack.getName(), named, PackManager.CONFIG, fileName);
            return;
        }
        if (stagesProvider == null) {
            stagesProvider = named;
            if ("gamestages".equals(named) && !ModList.get().isLoaded("gamestages")) { ContentLog.LOGGER.warn("Pack '{}' sets stages provider 'gamestages' in {}/{}, but GameStages is not installed, so stages fall back to player tags", pack.getName(), PackManager.CONFIG, fileName); }
        }
        else if (!stagesProvider.equals(named)) { ContentLog.LOGGER.warn("Pack '{}' sets stages provider '{}' in {}/{}, but an earlier pack set '{}', which stays", pack.getName(), named, PackManager.CONFIG, fileName, stagesProvider); }
    }

    @Nullable public static String stagesProvider() { return stagesProvider; }

    private static String note(String fileKey) { return "Options for " + fileKey + ". Changes apply on the next game start."; }

    private static JsonObject merge(JsonObject defaults, Path held, String fileKey) throws IOException {
        JsonObject kept = new JsonObject();
        if (Files.isRegularFile(held)) {
            try { kept = JsonParser.parseString(Files.readString(held)).getAsJsonObject(); }
            catch (IOException | RuntimeException ex) {
                Path backup = held.resolveSibling(held.getFileName() + ".bak");
                Files.copy(held, backup, StandardCopyOption.REPLACE_EXISTING);
                ContentLog.LOGGER.error("{} is not valid JSON, so it is rewritten with the pack's defaults, the old file is kept as {}", held, backup.getFileName(), ex);
            }
        }
        JsonObject merged = new JsonObject();
        merged.addProperty(NOTE, note(fileKey));
        boolean differs = false;
        for (Map.Entry<String, JsonElement> entry : defaults.entrySet()) {
            JsonElement mine = kept.get(entry.getKey());
            if (mine != null && mine.isJsonPrimitive() && mine.getAsJsonPrimitive().isBoolean()) { merged.add(entry.getKey(), mine); }
            else {
                merged.add(entry.getKey(), entry.getValue());
                differs = true;
            }
        }
        for (Map.Entry<String, JsonElement> entry : kept.entrySet()) {
            if (!NOTE.equals(entry.getKey()) && !defaults.has(entry.getKey())) {
                ContentLog.LOGGER.debug("Option '{}' in {} is no longer defined by the pack, so it is dropped", entry.getKey(), held.getFileName());
                differs = true;
            }
        }
        if (differs || !Files.isRegularFile(held)) { Files.writeString(held, gsonPretty(merged)); }
        return merged;
    }

    private static String gsonPretty(JsonObject held) { return Json.PRETTY.toJson(held); }

    @Nullable public static Boolean option(String fileKey, String name) {
        Map<String, Boolean> options = VALUES.get(fileKey);
        Boolean held = options == null ? null : options.get(name);
        if (held != null) { return held; }
        Map<String, Boolean> unseen = HIDDEN.get(fileKey);
        return unseen == null ? null : unseen.get(name);
    }

    public static List<String> files() { return new ArrayList<>(VALUES.keySet()); }

    public static Map<String, Boolean> optionsOf(String fileKey) {
        Map<String, Boolean> held = VALUES.get(fileKey);
        return held == null ? new LinkedHashMap<>() : new LinkedHashMap<>(held);
    }

    public static Map<String, Boolean> loadedOptionsOf(String fileKey) {
        Map<String, Boolean> held = LOADED.get(fileKey);
        return held == null ? new LinkedHashMap<>() : new LinkedHashMap<>(held);
    }

    public static boolean applied() { return !differs(VALUES, LOADED); }

    public static boolean differs(Map<String, Map<String, Boolean>> current, Map<String, Map<String, Boolean>> loaded) {
        for (Map.Entry<String, Map<String, Boolean>> entry : current.entrySet()) {
            Map<String, Boolean> was = loaded.get(entry.getKey());
            if (was == null) { continue; }
            for (Map.Entry<String, Boolean> option : entry.getValue().entrySet()) {
                if (!gates(entry.getKey(), option.getKey())) { continue; }
                if (!option.getValue().equals(was.get(option.getKey()))) { return true; }
            }
        }
        return false;
    }

    public static void gating(String asked) { GATING.add(asked); }

    public static Map<String, Boolean> gatingValues() {
        Map<String, Boolean> found = new LinkedHashMap<>();
        for (Map.Entry<String, Map<String, Boolean>> entry : VALUES.entrySet()) {
            for (Map.Entry<String, Boolean> option : entry.getValue().entrySet()) {
                if (gates(entry.getKey(), option.getKey())) { found.put(entry.getKey() + ":" + option.getKey(), option.getValue()); }
            }
        }
        return found;
    }

    public static void worldChanged(List<String> changed) {
        WORLD_CHANGED.clear();
        WORLD_CHANGED.addAll(changed);
    }

    public static List<String> worldChanged() { return WORLD_CHANGED; }

    public static void worldTold() { WORLD_CHANGED.clear(); }

    private static boolean gates(String fileKey, String name) { return GATING.contains(name) || GATING.contains(fileKey + ":" + name); }

    public static void save(String fileKey, Map<String, Boolean> options) {
        Map<String, Boolean> held = VALUES.get(fileKey);
        Path folder = home;
        if (held == null || folder == null) { return; }
        held.clear();
        held.putAll(options);
        JsonObject out = new JsonObject();
        out.addProperty(NOTE, note(fileKey));
        for (Map.Entry<String, Boolean> entry : options.entrySet()) { out.addProperty(entry.getKey(), entry.getValue()); }
        try { Files.writeString(folder.resolve(fileKey + PackManager.JSON_SUFFIX), gsonPretty(out)); }
        catch (IOException ex) { ContentLog.LOGGER.error("Could not save {}", fileKey, ex); }
    }

    @Nullable public static String about(String fileKey, String name) {
        Map<String, String> held = ABOUT.get(fileKey);
        return held == null ? null : held.get(name);
    }

    @Nullable public static Boolean anywhere(String name) {
        Boolean found = null;
        for (Map<String, Boolean> options : Iterables.concat(VALUES.values(), HIDDEN.values())) {
            Boolean held = options.get(name);
            if (held == null) { continue; }
            if (!held) { return false; }
            found = true;
        }
        return found;
    }
}
