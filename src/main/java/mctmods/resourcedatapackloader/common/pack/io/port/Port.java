package mctmods.resourcedatapackloader.common.pack.io.port;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.util.JsonUtils;

public final class Port {
    public static final String DATA = "data";
    public static final int LEGACY_FORMAT = 3;
    private static final Set<String> VANILLA_WORLDGEN = new HashSet<>(Arrays.asList("biome", "configured_carver", "configured_feature", "placed_feature", "noise", "noise_settings", "density_function", "structure", "structure_set", "template_pool", "processor_list", "world_preset", "flat_level_generator_preset", "multi_noise_biome_source_parameter_list"));
    private static final Set<String> NO_TWIN_DATA = new HashSet<>(Arrays.asList("dimension", "dimension_type", "damage_type", "chat_type", "trim_material", "trim_pattern", "banner_pattern", "painting_variant", "jukebox_song", "enchantment", "enchantment_provider", "wolf_variant", "predicates", "predicate", "item_modifiers", "item_modifier", "forge", "neoforge", "data_maps", "instrument", "trial_spawner"));
    private static final Set<String> NO_TWIN_ASSETS = new HashSet<>(Arrays.asList("atlases", "particles", "equipment", "items", "post_effect", "waypoint_style"));
    private static final Map<String, String> SINGULAR = new HashMap<>();

    static {
        SINGULAR.put("recipe", PackManager.RECIPES);
        SINGULAR.put("loot_table", "loot_tables");
        SINGULAR.put("advancement", PackManager.ADVANCEMENTS);
        SINGULAR.put("function", "functions");
        SINGULAR.put("structure", "structures");
    }

    private Port() {}

    public enum Kind { RAW, DEFINITION, LANG, MODEL, BLOCKSTATE, PIXELMAP, RECIPE, LOOT, ADVANCEMENT, FUNCTION, STRUCTURE, ITEM_TAG, FUNCTION_TAG, DROPPED }

    public static final class Mapped {
        final String path;
        final Kind kind;
        final String why;

        Mapped(String path, Kind kind, String why) {
            this.path = path;
            this.kind = kind;
            this.why = why;
        }
    }

    public static boolean modern(Path root) {
        Path assets = root.resolve(RDPLPack.ASSETS);
        Path data = root.resolve(DATA);
        boolean hasAssets = Files.isDirectory(assets);
        boolean hasData = Files.isDirectory(data);
        if (!hasAssets && !hasData) { return false; }
        Integer format = packFormat(root);
        if (format != null) { return format > LEGACY_FORMAT; }
        if (hasData && hasNamespace(data)) { return true; }
        return hasAssets && modernAssets(assets);
    }

    public static JsonObject packMeta(Path root) {
        JsonObject meta = Ported.readJson(root.resolve(PackManager.PACK_META));
        return meta == null ? new JsonObject() : Json.object(meta, "pack");
    }

    @Nullable static Integer packFormat(Path root) {
        try {
            JsonObject pack = packMeta(root);
            if (!JsonUtils.isJsonPrimitive(pack, "pack_format")) { return null; }
            return pack.get("pack_format").getAsInt();
        }
        catch (RuntimeException unreadable) { return null; }
    }

    private static boolean hasNamespace(Path data) {
        try (DirectoryStream<Path> entries = Files.newDirectoryStream(data)) {
            for (Path entry : entries) {
                if (Files.isDirectory(entry)) { return true; }
            }
        }
        catch (IOException ignored) { }
        return false;
    }

    private static boolean modernAssets(Path assets) {
        try (DirectoryStream<Path> namespaces = Files.newDirectoryStream(assets)) {
            for (Path namespace : namespaces) {
                if (!Files.isDirectory(namespace)) { continue; }
                if (Files.isDirectory(namespace.resolve("textures").resolve("block")) && !Files.isDirectory(namespace.resolve("textures").resolve("blocks"))) { return true; }
                if (jsonLangOnly(namespace.resolve("lang"))) { return true; }
                if (jsonGatesOnly(namespace.resolve(PackManager.LANGGATES))) { return true; }
            }
        }
        catch (IOException ignored) { }
        return false;
    }

    private static boolean jsonGatesOnly(Path gates) throws IOException {
        if (!Files.isDirectory(gates)) { return false; }
        boolean json = false;
        try (DirectoryStream<Path> folders = Files.newDirectoryStream(gates)) {
            for (Path folder : folders) {
                if (!Files.isDirectory(folder)) { continue; }
                try (DirectoryStream<Path> files = Files.newDirectoryStream(folder)) {
                    for (Path file : files) {
                        String name = trim(file.getFileName().toString()).toLowerCase(Locale.ROOT);
                        if (name.endsWith(".lang")) { return false; }
                        if (name.endsWith(PackManager.JSON_SUFFIX) && !name.equals("gate.json")) { json = true; }
                    }
                }
            }
        }
        return json;
    }

    private static boolean jsonLangOnly(Path lang) throws IOException {
        if (!Files.isDirectory(lang)) { return false; }
        boolean json = false;
        try (DirectoryStream<Path> files = Files.newDirectoryStream(lang)) {
            for (Path file : files) {
                String name = trim(file.getFileName().toString());
                if (name.toLowerCase(Locale.ROOT).endsWith(".lang")) { return false; }
                if (name.endsWith(PackManager.JSON_SUFFIX)) { json = true; }
            }
        }
        return json;
    }

    static String trim(String name) { return name.endsWith("/") ? name.substring(0, name.length() - 1) : name; }

    private static Mapped noTwinFolder(String path, String head) { return new Mapped(path, Kind.DROPPED, "the '" + head + "' folder has no twin on 1.12.2"); }

    static Mapped assets(String path) {
        int slash = path.indexOf('/');
        String head = slash < 0 ? path : path.substring(0, slash);
        if (NO_TWIN_ASSETS.contains(head)) { return noTwinFolder(path, head); }
        if (path.toLowerCase(Locale.ROOT).startsWith(PackManager.LANGGATES + "/") && path.endsWith(PackManager.JSON_SUFFIX) && !path.toLowerCase(Locale.ROOT).endsWith("/gate.json")) { return new Mapped(PackManager.stripJson(path, 0).toLowerCase(Locale.ROOT) + ".lang", Kind.LANG, ""); }
        if (path.startsWith("lang/") && path.endsWith(PackManager.JSON_SUFFIX)) { return new Mapped(PackManager.stripJson(path, 0).toLowerCase(Locale.ROOT) + ".lang", Kind.LANG, ""); }
        if (path.startsWith("font/") && path.endsWith(PackManager.JSON_SUFFIX)) { return new Mapped(path, Kind.DROPPED, "a font provider file has no twin on 1.12.2"); }
        if (path.startsWith("textures/")) {
            String moved = texturePath(path);
            return new Mapped(moved, path.endsWith(PackManager.JSON_SUFFIX) ? Kind.PIXELMAP : Kind.RAW, "");
        }
        if (path.startsWith("models/") && path.endsWith(PackManager.JSON_SUFFIX)) { return new Mapped(path, Kind.MODEL, ""); }
        if (path.startsWith(PackManager.STATE_FOLDER) && path.endsWith(PackManager.JSON_SUFFIX)) { return new Mapped(path, Kind.BLOCKSTATE, ""); }
        return new Mapped(path, Kind.RAW, "");
    }

    public static Kind assetKind(String path) { return assets(path).kind; }

    public static String assetPath(String path) { return assets(path).path; }

    @Nullable public static String langFile(String path) {
        if (!path.startsWith("lang/")) { return null; }
        Mapped mapped = assets(path);
        return mapped.kind == Kind.LANG ? mapped.path : null;
    }

    public static boolean unchanged(String path) {
        Mapped mapped = assets(path);
        return mapped.kind == Kind.RAW && mapped.path.equals(path);
    }

    static String texturePath(String path) {
        if (path.startsWith("textures/block/")) { return "textures/blocks/" + path.substring("textures/block/".length()); }
        if (path.startsWith("textures/item/")) { return "textures/items/" + path.substring("textures/item/".length()); }
        return path;
    }

    static Mapped data(String path) {
        int slash = path.indexOf('/');
        String head = slash < 0 ? path : path.substring(0, slash);
        String rest = slash < 0 ? "" : path.substring(slash + 1);
        String folder = SINGULAR.getOrDefault(head, head);
        String moved = slash < 0 ? path : folder + "/" + rest;
        if (NO_TWIN_DATA.contains(head)) { return noTwinFolder(path, head); }
        switch (folder) {
            case PackManager.RECIPES: return new Mapped(moved, path.endsWith(PackManager.JSON_SUFFIX) ? Kind.RECIPE : Kind.RAW, "");
            case "loot_tables":
            case "loot_injections":
            case "loot_removals": return new Mapped(moved, path.endsWith(PackManager.JSON_SUFFIX) ? Kind.LOOT : Kind.RAW, "");
            case PackManager.ADVANCEMENTS: return new Mapped(moved, path.endsWith(PackManager.JSON_SUFFIX) ? Kind.ADVANCEMENT : Kind.RAW, "");
            case "functions": return new Mapped(moved, path.endsWith(".mcfunction") ? Kind.FUNCTION : Kind.RAW, "");
            case "structures": return new Mapped(moved, path.endsWith(".nbt") ? Kind.STRUCTURE : Kind.RAW, "");
            case "tags": return tag(path, rest);
            case "worldgen": {
                int inner = rest.indexOf('/');
                if (inner > 0 && VANILLA_WORLDGEN.contains(rest.substring(0, inner))) { return new Mapped(path, Kind.DROPPED, "vanilla's data driven '" + rest.substring(0, inner) + "' worldgen has no twin on 1.12.2"); }
            }
            default: return new Mapped(moved, path.endsWith(PackManager.JSON_SUFFIX) ? Kind.DEFINITION : Kind.RAW, "");
        }
    }

    private static Mapped tag(String path, String rest) {
        int slash = rest.indexOf('/');
        String kind = slash < 0 ? rest : rest.substring(0, slash);
        if (("items".equals(kind) || "item".equals(kind)) && path.endsWith(PackManager.JSON_SUFFIX)) { return new Mapped(path, Kind.ITEM_TAG, ""); }
        if (("functions".equals(kind) || "function".equals(kind)) && path.endsWith(PackManager.JSON_SUFFIX)) { return new Mapped(path, Kind.FUNCTION_TAG, ""); }
        return new Mapped(path, Kind.DROPPED, "a '" + kind + "' tag has no twin on 1.12.2, where only items have an ore dictionary");
    }
}
