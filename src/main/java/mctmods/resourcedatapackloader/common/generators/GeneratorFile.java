package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.common.pack.definitions.PackRequirements;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.io.port.Port;
import mctmods.resourcedatapackloader.common.pack.io.port.Ported;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public final class GeneratorFile {
    public enum Pass { REGISTRY, TAGS, RECIPES, ASSETS }

    public enum Kind {
        ITEMS("items"), BLOCKS("blocks"), ENTITIES("entities"), VALUES("values"), RECIPES("recipes");

        final String key;

        Kind(String key) { this.key = key; }
    }

    private static final String AS = "as";
    private static final String FILES = "files";
    private static final String SCRIPT = "script";
    private static final String SCRIPT_FILE = "scriptFile";
    private static final String TAG_PREFIX = "#";
    private static final String ASSETS_PREFIX = RDPLPack.ASSETS + "/";
    private static final String DATA_PREFIX = RDPLPack.DATA + "/";
    private static final Set<String> TOP_KEYS = Set.copyOf(Lists.plus(List.of(PackManager.FOR_EACH, FILES, PackRequirements.REQUIRES), ScriptRef.KEYS));
    private static final Set<String> EACH_KEYS = Set.of("items", "blocks", "entities", "values", "recipes", AS);
    private static final Set<String> DEFINITION_FOLDERS = Set.of(PackManager.ITEMS, PackManager.BLOCKS);
    private static final String SOUNDS_FILE = PackManager.SOUNDS + PackManager.JSON_SUFFIX;
    private static final String LANG_FOLDER = "lang";
    private static final Map<String, String> RAW_SUFFIXES = Map.of(PackManager.SCRIPTS, ".js", PackManager.FUNCTIONS, ".mcfunction", "structure", ".nbt");

    private final ResourceLocation id;
    private final String alias;
    private final Kind kind;
    private final JsonElement selector;
    private final Map<String, JsonElement> files;
    private final Pass pass;
    @Nullable private final ScriptRef script;
    @Nullable private final String pack;
    @Nullable private final Ported layout;

    private GeneratorFile(ResourceLocation id, String alias, Kind kind, JsonElement selector, Map<String, JsonElement> files, @Nullable ScriptRef script, @Nullable String pack, @Nullable Ported layout) {
        this.script = script;
        this.pack = pack;
        this.layout = layout;
        this.id = id;
        this.alias = alias;
        this.kind = kind;
        this.selector = selector;
        this.files = files;
        this.pass = passOf();
    }

    public ResourceLocation id() { return id; }

    public String alias() { return alias; }

    public Kind kind() { return kind; }

    public JsonElement selector() { return selector; }

    public Map<String, JsonElement> files() { return files; }

    public Pass pass() { return pass; }

    @Nullable public ScriptRef script() { return script; }

    @Nullable String pack() { return pack; }

    @Nullable Ported layout() { return layout; }

    @Nullable private static Ported layoutOf(@Nullable String pack) {
        for (RDPLPack held : PackManager.get().getPacks()) {
            Ported found = held.getName().equals(pack) ? held.layout() : null;
            if (found != null) { return found; }
        }
        return null;
    }

    public List<String> entries() {
        List<String> out = new ArrayList<>();
        if (selector.isJsonPrimitive()) { out.add(selector.getAsString()); }
        else if (selector.isJsonArray()) {
            for (JsonElement entry : selector.getAsJsonArray()) {
                if (entry.isJsonPrimitive()) { out.add(entry.getAsString()); }
            }
        }
        return out;
    }

    @Nullable public static GeneratorFile parse(ResourceLocation id, JsonObject json, @Nullable String pack) {
        Json.unknownKeys(json, id.toString(), TOP_KEYS);
        if (!json.has(PackManager.FOR_EACH) || !json.get(PackManager.FOR_EACH).isJsonObject()) {
            ContentLog.LOGGER.error("Generator file {} has no '{}' object, skipping it", id, PackManager.FOR_EACH);
            return null;
        }
        JsonObject each = json.getAsJsonObject(PackManager.FOR_EACH);
        Json.unknownKeys(each, id + " " + PackManager.FOR_EACH, EACH_KEYS);
        Kind kind = kindOf(id, each);
        String alias = Json.getString(each, AS, "");
        if (kind == null || alias.isEmpty()) {
            if (kind != null) { ContentLog.LOGGER.error("Generator file {} has no '{}.{}' name, skipping it", id, PackManager.FOR_EACH, AS); }
            return null;
        }
        ScriptRef script = ScriptRef.read(id, json);
        boolean scripted = json.has(SCRIPT) || json.has(SCRIPT_FILE);
        if (scripted && script == null) { return null; }
        Ported layout = layoutOf(pack);
        Map<String, JsonElement> files = filesOf(id, json, scripted, layout != null);
        if (files == null) { return null; }
        GeneratorFile file = new GeneratorFile(id, alias, kind, each.get(kind.key), files, script, pack, layout);
        return file.holdsDefinitionsOnlyBeforeRegistry() ? null : file;
    }

    @Nullable private static Kind kindOf(ResourceLocation id, JsonObject each) {
        Kind found = null;
        for (Kind kind : Kind.values()) {
            if (!each.has(kind.key)) { continue; }
            if (found != null) {
                ContentLog.LOGGER.error("Generator file {} names both '{}' and '{}' under '{}', skipping it", id, found.key, kind.key, PackManager.FOR_EACH);
                return null;
            }
            found = kind;
        }
        if (found == null) { ContentLog.LOGGER.error("Generator file {} selects nothing: '{}' needs one of items, blocks, entities, values or recipes", id, PackManager.FOR_EACH); }
        return found;
    }

    @Nullable private static Map<String, JsonElement> filesOf(ResourceLocation id, JsonObject json, boolean scripted, boolean old) {
        if (scripted && !json.has(FILES)) { return Collections.emptyMap(); }
        if (!json.has(FILES) || !json.get(FILES).isJsonObject() || json.getAsJsonObject(FILES).isEmpty()) {
            ContentLog.LOGGER.error("Generator file {} has no '{}' to write, skipping it", id, FILES);
            return null;
        }
        Map<String, JsonElement> files = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : json.getAsJsonObject(FILES).entrySet()) {
            if (unwritable(entry.getKey(), entry.getValue(), old)) {
                ContentLog.LOGGER.error("Generator file {}: file path '{}' is not assets/<namespace>/<folder>/<name>.json or data/<namespace>/<folder>/<name>.json with a json value, or a text value in a folder that takes {}, skipping the file", id, entry.getKey(), RAW_SUFFIXES);
                return null;
            }
            files.put(entry.getKey(), entry.getValue());
        }
        return Collections.unmodifiableMap(files);
    }

    static boolean unwritable(String path, JsonElement value, boolean old) {
        String folder = folderOf(path);
        if (folder == null) { return true; }
        if (!raw(path)) { return false; }
        String suffix = rawSuffix(folder, old);
        return suffix == null || !path.toLowerCase(Locale.ROOT).endsWith(suffix) || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString();
    }

    @Nullable private static String rawSuffix(String folder, boolean old) {
        String single = old ? Port.singular(folder + "/") : null;
        String named = single == null ? folder : single.substring(0, single.length() - 1);
        if (LANG_FOLDER.equals(named)) { return old ? ".lang" : null; }
        return RAW_SUFFIXES.get(named);
    }

    static boolean raw(String path) { return !path.toLowerCase(Locale.ROOT).endsWith(PackManager.JSON_SUFFIX); }

    static String text(String path, JsonElement value) { return raw(path) ? value.getAsString() : Json.PRETTY.toJson(value); }

    boolean readsFolderOf(String written) {
        String path = GeneratorPort.relocated(written, layout);
        if (pass == Pass.ASSETS) { return path.startsWith(ASSETS_PREFIX); }
        if (pass == Pass.REGISTRY) { return !path.startsWith(ASSETS_PREFIX); }
        return !(path.startsWith(DATA_PREFIX) && DEFINITION_FOLDERS.contains(folderOf(path)));
    }

    @Nullable private static String folderOf(String path) {
        String[] parts = path.split("/");
        if (parts.length == 3 && RDPLPack.ASSETS.equals(parts[0]) && !parts[1].isEmpty() && SOUNDS_FILE.equals(parts[2])) { return PackManager.SOUNDS; }
        boolean rooted = parts.length >= 4 && (RDPLPack.ASSETS.equals(parts[0]) || RDPLPack.DATA.equals(parts[0]));
        return rooted && !parts[1].isEmpty() && !parts[2].isEmpty() ? parts[2] : null;
    }

    private Pass passOf() {
        if (kind == Kind.RECIPES) { return Pass.RECIPES; }
        for (String entry : entries()) {
            if (entry.startsWith(TAG_PREFIX)) { return Pass.TAGS; }
        }
        for (String path : files.keySet()) {
            if (!GeneratorPort.relocated(path, layout).startsWith(ASSETS_PREFIX)) { return Pass.REGISTRY; }
        }
        return Pass.ASSETS;
    }

    private boolean holdsDefinitionsOnlyBeforeRegistry() {
        if (pass != Pass.TAGS && pass != Pass.RECIPES) { return false; }
        for (String written : files.keySet()) {
            String path = GeneratorPort.relocated(written, layout);
            if (path.startsWith(DATA_PREFIX) && DEFINITION_FOLDERS.contains(folderOf(path))) {
                ContentLog.LOGGER.error("Generator file {} writes {} in the {} pass: item definitions exist only before registry events, skipping the file", id, path, pass);
                return true;
            }
        }
        return false;
    }
}
