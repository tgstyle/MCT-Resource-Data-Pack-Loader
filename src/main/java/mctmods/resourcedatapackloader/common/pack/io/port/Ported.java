package mctmods.resourcedatapackloader.common.pack.io.port;

import mctmods.resourcedatapackloader.common.pack.io.port.commands.Commands;
import mctmods.resourcedatapackloader.common.pack.io.port.convert.Convert;
import mctmods.resourcedatapackloader.common.pack.io.port.convert.ConvertAdvancements;
import mctmods.resourcedatapackloader.common.pack.io.port.convert.ConvertAssets;
import mctmods.resourcedatapackloader.common.pack.io.port.convert.ConvertLoot;
import mctmods.resourcedatapackloader.common.pack.io.port.convert.ConvertRecipes;
import mctmods.resourcedatapackloader.common.pack.io.port.modern.Modern;
import mctmods.resourcedatapackloader.common.pack.io.port.modern.ModernAssets;
import static mctmods.resourcedatapackloader.common.pack.loading.RDPLPack.key;
import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.pack.definitions.PackMeta;
import mctmods.resourcedatapackloader.common.pack.definitions.items.TabDef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.PackPaths;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.common.worldgen.biome.ContentBiomes;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.util.GsonHelper;

public final class Ported extends PortBase<Ported.Source> {
    public static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    private static final List<String> PRIMARY_TEXTURES = List.of("all", "cross", "texture", "side", "pane", "torch", "crop", "particle", "layer0", "wall", "top", "end");
    private static final List<String> ROTATIONS = List.of("0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15");
    private static final List<String> FACINGS = List.of("north", "south", "west", "east");
    private final Set<String> namespaces = new LinkedHashSet<>();
    private final Map<String, Variants> blockFiles = new LinkedHashMap<>();
    private final Map<String, Variants> itemFiles = new LinkedHashMap<>();
    private final Map<String, String> blockVariants = new LinkedHashMap<>();
    private final Map<String, String> itemVariants = new LinkedHashMap<>();
    private final Map<String, String> banners = new LinkedHashMap<>();
    private final Set<String> taken = new LinkedHashSet<>();
    private final Map<String, Map<String, String>> renamed = new LinkedHashMap<>();
    private final Set<String> ticking = new LinkedHashSet<>();
    private final Map<String, String> dimensionIds = new LinkedHashMap<>();
    private final Map<String, Integer> dimensionFloors = new LinkedHashMap<>();
    private final List<Integer> templateFloors = new ArrayList<>();
    private final Set<String> plots = new LinkedHashSet<>();
    private final Map<String, String> tabs = new LinkedHashMap<>();
    private int moved;
    private int dropped;

    public Ported(String name, Path root, PackPaths places) { super(name, root, places); }

    private record Variants(String main, Map<Integer, String> byMeta) {}

    public record Source(Path real, Port.Kind kind) implements IServed {}

    private record Banner(String name, String property, List<String> values, String layer) {}

    @Override public String origin() { return "1.12.2"; }

    @Override public boolean reads(PackType type) { return type == PackType.CLIENT_RESOURCES; }

    public String mainNamespace() { return namespaces.isEmpty() ? "minecraft" : namespaces.iterator().next(); }

    public String tab(String label) { return tabs.getOrDefault(label, mainNamespace() + ":" + label.toLowerCase(Locale.ROOT)); }

    public boolean ownsNamespace(String namespace) { return !"minecraft".equals(namespace) && namespaces.contains(namespace); }

    public boolean owns(String id) {
        int colon = id.indexOf(':');
        return colon > 0 && ownsNamespace(id.substring(0, colon));
    }

    @Nullable public String ownBlock(String id, int meta) { return own(blockFiles, blockVariants, id, meta); }

    @Nullable public String ownItem(String id, int meta) { return own(itemFiles, itemVariants, id, meta); }

    @Nullable private static String own(Map<String, Variants> files, Map<String, String> variants, String id, int meta) {
        Variants held = files.get(id);
        if (held != null) {
            String named = held.byMeta().get(meta);
            if (named == null && held.byMeta().size() == 1) { named = held.byMeta().values().iterator().next(); }
            if (named == null) { named = held.main(); }
            return IdNames.namespace(id) + ":" + named;
        }
        return variants.containsKey(id) ? id : null;
    }

    public List<String> ownItems(String id) { return variantNames(itemFiles.containsKey(id) ? itemFiles.get(id) : blockFiles.get(id), id); }

    public List<String> ownBlocks(String id) { return variantNames(blockFiles.containsKey(id) ? blockFiles.get(id) : itemFiles.get(id), id); }

    @Nullable public String item(String id, int meta) {
        String own = ownItem(id, meta);
        return own != null ? own : ownBlock(id, meta);
    }

    @Nullable public String block(String id, int meta) {
        String own = ownBlock(id, meta);
        return own != null ? own : ownItem(id, meta);
    }

    public List<String> variants(String id, boolean blocks) {
        if (owns(id)) { return blocks ? ownBlocks(id) : ownItems(id); }
        return Ids.isModded(id) ? List.of(id) : blocks ? Ids.blocks(id) : Ids.items(id);
    }

    private static List<String> variantNames(@Nullable Variants held, String id) {
        if (held == null) { return List.of(id); }
        Set<String> names = new LinkedHashSet<>();
        for (String named : held.byMeta().values()) { names.add(IdNames.namespace(id) + ":" + named); }
        return List.copyOf(names);
    }

    @Nullable public String mainVariantOfBlockFile(String namespace, String file) {
        Variants held = blockFiles.get(namespace + ":" + file);
        return held == null ? null : held.main();
    }

    @Nullable public String mainVariantOfItemFile(String namespace, String file) {
        Variants held = itemFiles.get(namespace + ":" + file);
        return held == null ? null : held.main();
    }

    public void rewrote() { rewritten++; }

    public Map<String, String> renamedIn(String namespace, String folder, String file) { return renamed.getOrDefault(namespace + ":" + folder + "/" + file, Map.of()); }

    @Override public void index(PackType type, String namespace, List<String> realPaths) {
        namespaces.add(namespace);
        Path home = root.resolve("assets").resolve(namespace);
        for (String path : realPaths) {
            if (path.startsWith("blocks/") && path.endsWith(PackManager.JSON_SUFFIX)) { learn(home, namespace, path, "blocks", blockFiles, blockVariants); }
            else if (path.startsWith("items/") && path.endsWith(PackManager.JSON_SUFFIX)) { learn(home, namespace, path, "items", itemFiles, itemVariants); }
            else if (path.startsWith("dimensions/") && path.endsWith(PackManager.JSON_SUFFIX)) {
                dimensionId(home, namespace, path);
                dimensionFloor(home, namespace, path);
            }
            else if (path.startsWith("worldtemplates/") && path.endsWith(PackManager.JSON_SUFFIX)) { templateFloor(home, path); }
            else if (path.startsWith("villages/") && path.endsWith(PackManager.JSON_SUFFIX)) { plots.add(namespace + ":" + PackManager.stripJson(path, "villages/".length())); }
            else if (path.startsWith("tabs/") && path.endsWith(PackManager.JSON_SUFFIX)) { learnTab(home, namespace, path); }
        }
        for (String path : realPaths) {
            Port.Mapped mapped = Port.map(path);
            Path real = places.real(home.resolve(path));
            switch (mapped.kind()) {
                case DROPPED -> {
                    dropped++;
                    note("'" + path + "' has no twin on this version and is left out");
                }
                case OREDICT -> expandOreDict(namespace, real, path);
                case BLOCKSTATE -> {
                    Banner banner = banner(namespace, path);
                    if (banner != null) { bannerState(namespace, real, path, banner); }
                    else { aliases(home, namespace, real, path, realPaths); }
                }
                default -> {
                    if (generatedModel(namespace, path, realPaths)) {
                        dropped++;
                        note("'" + path + "' shares its name with a block whose models are generated, so it is left out and the generated model is used");
                        continue;
                    }
                    if (path.startsWith("gamerules/") && path.endsWith(PackManager.JSON_SUFFIX)) { gameLoop(real, path); }
                    if (mapped.type() == PackType.SERVER_DATA) { moved++; }
                    for (String exposedPath : overrideTargets(mapped.path())) { expose(mapped.type(), namespace, exposedPath, new Source(real, mapped.kind())); }
                }
            }
        }
    }

    private boolean generatedModel(String namespace, String path, List<String> realPaths) {
        if (!path.startsWith("models/block/") || !path.endsWith(PackManager.JSON_SUFFIX)) { return false; }
        String name = PackManager.stripJson(path, "models/block/".length());
        String file = blockVariants.get(namespace + ":" + name);
        if (file == null) { return false; }
        return !banners.containsKey(namespace + ":" + file) || !realPaths.contains("blockstates/" + file + PackManager.JSON_SUFFIX);
    }

    @Nullable private Banner banner(String namespace, String path) {
        String file = PackManager.stripJson(path, "blockstates/".length());
        boolean wall = file.endsWith(ContentTypes.WALL_SUFFIX) && !banners.containsKey(namespace + ":" + file);
        String standing = wall ? file.substring(0, file.length() - ContentTypes.WALL_SUFFIX.length()) : file;
        String layer = banners.get(namespace + ":" + standing);
        Variants held = blockFiles.get(namespace + ":" + standing);
        if (layer == null || held == null) { return null; }
        return wall ? new Banner(held.main() + ContentTypes.WALL_SUFFIX, "facing", FACINGS, layer) : new Banner(held.main(), "rotation", ROTATIONS, layer);
    }

    private void bannerState(String namespace, Path real, String path, Banner banner) {
        JsonObject json = readJson(real);
        if (json == null) { return; }
        Map<String, JsonObject> made = bannerFiles(namespace, json, banner);
        if (made.isEmpty()) {
            dropped++;
            note("'" + path + "' names no model for any " + banner.property() + ", so it is left out and the banner is drawn from its texture");
            return;
        }
        made.forEach((to, served) -> serve(namespace, to, real, served));
        note("'" + path + "' is a 1.12.2 banner blockstate: it became blockstates/" + banner.name() + ".json and " + (made.size() - 1) + " model(s) turning the pack's own banner model");
    }

    @Nullable public Map<String, JsonObject> generatedBanner(String namespace, String path, JsonObject json) {
        Banner banner = banner(namespace, path);
        return banner == null ? null : bannerFiles(namespace, json, banner);
    }

    public boolean modelsGenerated(String namespace, String path) {
        String file = path.startsWith("models/block/") && path.endsWith(PackManager.JSON_SUFFIX) ? blockVariants.get(namespace + ":" + PackManager.stripJson(path, "models/block/".length())) : null;
        return file != null && !banners.containsKey(namespace + ":" + file);
    }

    private Map<String, JsonObject> bannerFiles(String namespace, JsonObject json, Banner banner) {
        Map<String, JsonObject> made = new LinkedHashMap<>();
        JsonObject defaults = GsonHelper.isObjectNode(json, "defaults") ? json.getAsJsonObject("defaults") : new JsonObject();
        JsonObject variants = GsonHelper.isObjectNode(json, "variants") ? json.getAsJsonObject("variants") : new JsonObject();
        JsonObject byValue = GsonHelper.isObjectNode(variants, banner.property()) ? variants.getAsJsonObject(banner.property()) : null;
        JsonObject states = new JsonObject();
        for (String value : banner.values()) {
            JsonObject entry = merged(defaults, firstEntry(byValue != null ? byValue.get(value) : variants.get(banner.property() + "=" + value)));
            if (!GsonHelper.isValidPrimitive(entry, "model")) { continue; }
            String model = entry.get("model").getAsString();
            JsonObject child = new JsonObject();
            child.addProperty("parent", IdNames.namespace(model) + ":block/" + IdNames.path(model));
            if (GsonHelper.isObjectNode(entry, "textures")) {
                JsonObject textures = new JsonObject();
                for (Map.Entry<String, JsonElement> texture : entry.getAsJsonObject("textures").entrySet()) {
                    String held = texture.getValue().isJsonPrimitive() ? texture.getValue().getAsString() : null;
                    if (held != null) { textures.addProperty(texture.getKey(), held.startsWith("#") ? held : ConvertAssets.texturePath(held)); }
                }
                child.add("textures", textures);
            }
            if (GsonHelper.isObjectNode(entry, "transform")) {
                JsonObject transform = entry.getAsJsonObject("transform").deepCopy();
                if (!transform.has("origin")) { transform.addProperty("origin", "center"); }
                child.add("transform", transform);
            }
            if (!banner.layer().isEmpty() && !"solid".equals(banner.layer())) { child.addProperty("render_type", "minecraft:" + banner.layer()); }
            String childName = banner.name() + "_" + banner.property() + "_" + value;
            made.put("models/block/" + childName + PackManager.JSON_SUFFIX, child);
            JsonObject state = new JsonObject();
            state.addProperty("model", namespace + ":block/" + childName);
            for (String turn : new String[] {"x", "y", "uvlock"}) {
                if (entry.has(turn)) { state.add(turn, entry.get(turn)); }
            }
            states.add(banner.property() + "=" + value, state);
        }
        if (states.isEmpty()) { return Map.of(); }
        JsonObject out = new JsonObject();
        out.add("variants", states);
        made.put("blockstates/" + banner.name() + PackManager.JSON_SUFFIX, out);
        return made;
    }

    private static JsonObject merged(JsonObject defaults, @Nullable JsonObject variant) {
        JsonObject out = defaults.deepCopy();
        if (variant == null) { return out; }
        for (Map.Entry<String, JsonElement> field : variant.entrySet()) {
            if ("textures".equals(field.getKey()) && field.getValue().isJsonObject() && GsonHelper.isObjectNode(out, "textures")) {
                for (Map.Entry<String, JsonElement> texture : field.getValue().getAsJsonObject().entrySet()) { out.getAsJsonObject("textures").add(texture.getKey(), texture.getValue()); }
            }
            else { out.add(field.getKey(), field.getValue().deepCopy()); }
        }
        return out;
    }

    @Nullable private static JsonObject firstEntry(@Nullable JsonElement held) {
        if (held == null) { return null; }
        if (held.isJsonArray()) { return !held.getAsJsonArray().isEmpty() && held.getAsJsonArray().get(0).isJsonObject() ? held.getAsJsonArray().get(0).getAsJsonObject() : null; }
        return held.isJsonObject() ? held.getAsJsonObject() : null;
    }

    private void serve(String namespace, String path, Path real, JsonObject json) {
        if (Modern.active()) { ModernAssets.model(json); }
        cache.put(key(PackType.CLIENT_RESOURCES, namespace, path), GSON.toJson(json).getBytes(StandardCharsets.UTF_8));
        expose(PackType.CLIENT_RESOURCES, namespace, path, new Source(real, Port.Kind.BLOCKSTATE));
    }

    public List<String> overrideTargets(String path) {
        if (!path.startsWith("overrides/") || !path.endsWith(PackManager.JSON_SUFFIX)) { return List.of(path); }
        String[] parts = PackManager.stripJson(path, "overrides/".length()).split("/", 2);
        if (parts.length != 2 || !"minecraft".equals(parts[0])) { return List.of(path); }
        String target = "minecraft:" + parts[1];
        List<String> blocks = Ids.blocks(target);
        List<String> mapped = blocks.equals(List.of(target)) ? Ids.items(target) : blocks;
        if (mapped.equals(List.of(target))) { return List.of(path); }
        List<String> paths = new ArrayList<>();
        for (String name : mapped) { paths.add("overrides/" + name.replace(':', '/') + PackManager.JSON_SUFFIX); }
        note("'" + path + "' changes " + target + ", which is " + String.join(", ", mapped) + " now, so it is read as the override of each");
        return paths;
    }

    private void dimensionId(Path home, String namespace, String path) {
        JsonObject json = readJson(places.real(home.resolve(path)));
        if (json == null) { return; }
        if (!GsonHelper.isNumberValue(json, "id")) { return; }
        String named = namespace + ":" + PackManager.stripJson(path, "dimensions/".length());
        dimensionIds.put(String.valueOf(json.get("id").getAsInt()), named);
        note("'" + path + "' was dimension " + json.get("id").getAsInt() + ", so that number is read as " + named + " wherever the pack names it");
    }

    private void dimensionFloor(Path home, String namespace, String path) {
        JsonObject json = readJson(places.real(home.resolve(path)));
        JsonObject terrain = json != null && json.has("terrain") && json.get("terrain").isJsonObject() ? json.getAsJsonObject("terrain") : new JsonObject();
        if (!GsonHelper.isValidPrimitive(terrain, "type") || !Convert.FLAT.equalsIgnoreCase(terrain.get("type").getAsString().trim())) { return; }
        boolean floored = GsonHelper.isNumberValue(terrain, "minHeight");
        dimensionFloors.put(namespace + ":" + PackManager.stripJson(path, "dimensions/".length()), floored ? terrain.get("minHeight").getAsInt() : Convert.FLAT_FLOOR);
    }

    private void templateFloor(Path home, String path) {
        JsonObject json = readJson(places.real(home.resolve(path)));
        templateFloors.add(json != null && json.has("settings") && json.get("settings").isJsonObject() ? Convert.flatShift(json.getAsJsonObject("settings")) : 0);
    }

    public List<String> plots() { return List.copyOf(plots); }

    public int overworldShift() {
        if (templateFloors.isEmpty()) { return 0; }
        int first = templateFloors.getFirst();
        for (int floor : templateFloors) {
            if (floor != first) { return 0; }
        }
        return first;
    }

    public int shiftIn(String named) {
        String id = dimension(named);
        return ContentBiomes.OVERWORLD.equals(id) ? overworldShift() : dimensionFloors.getOrDefault(id, 0);
    }

    public String dimension(String named) {
        String own = dimensionIds.get(named.trim());
        return own != null ? own : Ids.dimension(named);
    }

    private void learn(Path home, String namespace, String path, String folder, Map<String, Variants> files, Map<String, String> variants) {
        String file = PackManager.stripJson(path, folder.length() + 1);
        JsonObject json = readJson(places.real(home.resolve(path)));
        if (json == null || !json.has("variants") || !json.get("variants").isJsonObject()) { return; }
        Map<Integer, String> byMeta = new LinkedHashMap<>();
        String main = null;
        for (Map.Entry<String, JsonElement> variant : json.getAsJsonObject("variants").entrySet()) {
            int meta = metaOf(variant.getValue(), byMeta.size());
            String named = variant.getKey();
            if (!taken.add(namespace + ":" + named)) {
                String plain = file.substring(file.lastIndexOf('/') + 1);
                named = plain + "_" + named;
                taken.add(namespace + ":" + named);
                renamed.computeIfAbsent(namespace + ":" + folder + "/" + file, _ -> new LinkedHashMap<>()).put(variant.getKey(), named);
                note("'" + path + "' names the variant '" + variant.getKey() + "', which another file already claims, so it is registered as '" + named + "'");
            }
            byMeta.putIfAbsent(meta, named);
            if (main == null || meta == 0) { main = named; }
            variants.put(namespace + ":" + named, file);
        }
        if (main != null) { files.put(namespace + ":" + file, new Variants(main, byMeta)); }
        if (main != null && "blocks".equals(folder) && GsonHelper.isValidPrimitive(json, "type") && "banner".equals(json.get("type").getAsString())) {
            String layer = GsonHelper.isValidPrimitive(json, "renderLayer") ? Settings.lower(json.get("renderLayer").getAsString()) : "";
            banners.put(namespace + ":" + file, layer);
        }
    }

    private void learnTab(Path home, String namespace, String path) {
        JsonObject json = readJson(places.real(home.resolve(path)));
        Identifier key = Identifier.tryBuild(namespace, PackManager.stripJson(path, "tabs/".length()));
        if (json == null || key == null) { return; }
        TabDef def = new TabDef(key, GsonHelper.isValidPrimitive(json, "label") ? json.get("label").getAsString().trim() : key.getPath(), "", List.of());
        tabs.putIfAbsent(def.label(), def.id().toString());
    }

    private void gameLoop(Path real, String path) {
        JsonObject json = readJson(real);
        if (json == null) { return; }
        int before = ticking.size();
        for (Map.Entry<String, JsonElement> dimension : json.entrySet()) {
            if (!dimension.getValue().isJsonObject() || !dimension.getValue().getAsJsonObject().has(Convert.GAME_LOOP)) { continue; }
            String function = dimension.getValue().getAsJsonObject().get(Convert.GAME_LOOP).getAsString().trim();
            if (!function.isEmpty()) { ticking.add(IdNames.namespaced(function)); }
        }
        if (ticking.size() == before) { return; }
        JsonObject tag = new JsonObject();
        JsonArray values = new JsonArray();
        ticking.forEach(values::add);
        tag.add("values", values);
        String tagPath = ContentFormats.FUNCTION_TAGS + "/tick.json";
        cache.put(key(PackType.SERVER_DATA, "minecraft", tagPath), GSON.toJson(tag).getBytes(StandardCharsets.UTF_8));
        expose(PackType.SERVER_DATA, "minecraft", tagPath, new Source(real, Port.Kind.DEFINITION));
        note("'" + path + "' runs a gameLoopFunction, which is the #minecraft:tick function tag now, so it became " + tagPath + " under minecraft");
    }

    private void expandOreDict(String namespace, Path real, String path) {
        JsonObject json = readJson(real);
        if (json == null) { return; }
        if (json.has("tag") && json.get("tag").isJsonPrimitive()) {
            for (String member : List.of("tag", "from")) {
                if (json.has(member) && json.get(member).isJsonPrimitive()) {
                    String named = json.get(member).getAsString().trim();
                    json.addProperty(member, named.indexOf(':') < 0 ? Ids.oreDictTag(named) : named);
                }
            }
            String copyPath = PackManager.TAG_COPIES + "/item/" + path.substring(path.indexOf('/') + 1);
            cache.put(key(PackType.SERVER_DATA, namespace, copyPath), GSON.toJson(json).getBytes(StandardCharsets.UTF_8));
            expose(PackType.SERVER_DATA, namespace, copyPath, new Source(real, Port.Kind.OREDICT));
            moved++;
            note("'" + path + "' became " + copyPath + " under " + namespace);
            rewrote();
            return;
        }
        Map<String, JsonObject> tags = ConvertRecipes.oreDict(json, this);
        for (Map.Entry<String, JsonObject> tag : tags.entrySet()) {
            String id = tag.getKey();
            String tagSpace = IdNames.namespace(id);
            String tagPath = ContentFormats.ITEM_TAGS + "/" + IdNames.path(id) + PackManager.JSON_SUFFIX;
            cache.put(key(PackType.SERVER_DATA, tagSpace, tagPath), GSON.toJson(tag.getValue()).getBytes(StandardCharsets.UTF_8));
            expose(PackType.SERVER_DATA, tagSpace, tagPath, new Source(real, Port.Kind.OREDICT));
            moved++;
        }
        note("'" + path + "' became " + tags.size() + " item tag file(s)");
    }

    private void aliases(Path home, String namespace, Path real, String path, List<String> realPaths) {
        JsonObject json = readJson(real);
        String file = PackManager.stripJson(path, "blockstates/".length());
        Variants held = blockFiles.get(namespace + ":" + file);
        if (json == null || held == null) { return; }
        JsonObject defaults = GsonHelper.isObjectNode(json, "defaults") ? json.getAsJsonObject("defaults") : new JsonObject();
        JsonObject variants = GsonHelper.isObjectNode(json, "variants") ? json.getAsJsonObject("variants") : new JsonObject();
        JsonObject blocks = GsonHelper.isObjectNode(variants, "blocks") ? variants.getAsJsonObject("blocks") : new JsonObject();
        Map<String, String> original = new LinkedHashMap<>();
        for (Map.Entry<String, String> rename : renamedIn(namespace, "blocks", file).entrySet()) { original.put(rename.getValue(), rename.getKey()); }
        Map<String, String> modeled = new LinkedHashMap<>();
        Map<Integer, String> stages = new LinkedHashMap<>();
        if (!json.has("forge_marker")) { gatherModels(home, json, modeled, stages); }
        int made = 0;
        for (String variant : new LinkedHashSet<>(held.byMeta().values())) {
            String key = original.getOrDefault(variant, variant);
            Map<String, String> textures = new LinkedHashMap<>();
            gather(defaults, textures);
            if (GsonHelper.isObjectNode(blocks, key)) { gather(blocks.getAsJsonObject(key), textures); }
            textures.putAll(modeled);
            for (Map.Entry<Integer, String> stage : stages.entrySet()) {
                if (alias(namespace, realPaths, home, "textures/block/" + variant + "_stage" + stage.getKey(), stage.getValue())) { made++; }
            }
            String primary = null;
            for (String candidate : PRIMARY_TEXTURES) {
                if (textures.containsKey(candidate)) {
                    primary = textures.get(candidate);
                    break;
                }
            }
            if (primary != null && alias(namespace, realPaths, home, "textures/block/" + variant, primary)) { made++; }
            String top = textures.getOrDefault("end", textures.get("top"));
            if (top != null && alias(namespace, realPaths, home, "textures/block/" + variant + "_top", top)) { made++; }
            if (textures.containsKey("bottom") && alias(namespace, realPaths, home, "textures/block/" + variant + "_bottom", textures.get("bottom"))) { made++; }
            JsonObject inventory = GsonHelper.isArrayNode(variants, "inventory") && !variants.getAsJsonArray("inventory").isEmpty() && variants.getAsJsonArray("inventory").get(0).isJsonObject() ? variants.getAsJsonArray("inventory").get(0).getAsJsonObject() : new JsonObject();
            if (GsonHelper.isObjectNode(inventory, "textures") && GsonHelper.isValidPrimitive(inventory.getAsJsonObject("textures"), "layer0")) {
                if (alias(namespace, realPaths, home, "textures/item/" + variant, inventory.getAsJsonObject("textures").get("layer0").getAsString())) { made++; }
            }
        }
        dropped++;
        note("'" + path + "' is a 1.12.2 blockstate: it is not served, " + made + " texture name(s) were taken from it and the blockstate and models are generated");
    }

    private void gatherModels(Path home, JsonObject json, Map<String, String> textures, Map<Integer, String> stages) {
        if (GsonHelper.isObjectNode(json, "variants")) {
            for (Map.Entry<String, JsonElement> variant : json.getAsJsonObject("variants").entrySet()) {
                Map<String, String> found = new LinkedHashMap<>();
                gatherModel(home, variant.getValue(), found);
                textures.putAll(found);
                if (variant.getKey().startsWith("age=") && found.containsKey("crop")) {
                    try { stages.put(Integer.parseInt(variant.getKey().substring("age=".length())), found.get("crop")); }
                    catch (NumberFormatException ignored) { note("A crop blockstate names the variant '" + variant.getKey() + "', whose age is not a number"); }
                }
            }
        }
        if (GsonHelper.isArrayNode(json, "multipart")) {
            for (JsonElement part : json.getAsJsonArray("multipart")) {
                if (part.isJsonObject() && part.getAsJsonObject().has("apply")) { gatherModel(home, part.getAsJsonObject().get("apply"), textures); }
            }
        }
    }

    private static int metaOf(JsonElement variant, int fallback) {
        if (!variant.isJsonObject()) { return fallback; }
        JsonElement given = variant.getAsJsonObject().get("meta");
        return given != null && given.isJsonPrimitive() && given.getAsJsonPrimitive().isNumber() ? given.getAsInt() : fallback;
    }

    private void gatherModel(Path home, JsonElement normal, Map<String, String> textures) {
        JsonObject entry = normal.isJsonArray() && !normal.getAsJsonArray().isEmpty() && normal.getAsJsonArray().get(0).isJsonObject() ? normal.getAsJsonArray().get(0).getAsJsonObject() : normal.isJsonObject() ? normal.getAsJsonObject() : new JsonObject();
        if (!GsonHelper.isValidPrimitive(entry, "model")) { return; }
        String model = entry.get("model").getAsString();
        String rest = IdNames.path(model);
        JsonObject json = readJson(places.real(home.resolve("models/block/" + rest + PackManager.JSON_SUFFIX)));
        if (json != null) { gather(json, textures); }
    }

    private static void gather(JsonObject holder, Map<String, String> textures) {
        if (!GsonHelper.isObjectNode(holder, "textures")) { return; }
        for (Map.Entry<String, JsonElement> texture : holder.getAsJsonObject("textures").entrySet()) {
            if (texture.getValue().isJsonPrimitive() && !texture.getValue().getAsString().startsWith("#")) { textures.put(texture.getKey(), texture.getValue().getAsString()); }
        }
    }

    private boolean alias(String namespace, List<String> realPaths, Path home, String exposedPath, String texture) {
        String textureNamespace = IdNames.namespace(texture);
        if (!textureNamespace.equals(namespace)) { return false; }
        String rest = IdNames.path(texture);
        String legacy = "textures/" + rest;
        String png = legacy + ".png";
        String map = legacy + ".png.json";
        if (realPaths.contains(png)) {
            expose(PackType.CLIENT_RESOURCES, namespace, exposedPath + ".png", new Source(places.real(home.resolve(png)), Port.Kind.RAW));
            return true;
        }
        if (realPaths.contains(map)) {
            expose(PackType.CLIENT_RESOURCES, namespace, exposedPath + ".png.json", new Source(places.real(home.resolve(map)), Port.Kind.PIXELMAP));
            return true;
        }
        return false;
    }

    @Override public byte[] convert(Source source, String namespace, String path) throws IOException { return convert(source.kind(), Files.readString(source.real(), StandardCharsets.UTF_8), namespace, path).getBytes(StandardCharsets.UTF_8); }

    public String convert(Port.Kind kind, String contents, String namespace, String path) {
        try {
            String out = switch (kind) {
                case LANG -> ConvertAssets.lang(contents, this);
                case FUNCTION -> path.endsWith(".mcfunction") ? Commands.function(contents, path, this) : contents;
                case DEFINITION -> Convert.definition(JsonParser.parseString(contents).getAsJsonObject(), path.substring(0, path.indexOf('/')), namespace, PackManager.stripJson(path, path.indexOf('/') + 1), this);
                case MODEL -> ConvertAssets.model(JsonParser.parseString(contents).getAsJsonObject(), this);
                case PIXELMAP -> ConvertAssets.pixelMap(JsonParser.parseString(contents).getAsJsonObject(), this);
                case RECIPE -> ConvertRecipes.recipe(JsonParser.parseString(contents).getAsJsonObject(), namespace, this);
                case LOOT -> ConvertLoot.loot(JsonParser.parseString(contents).getAsJsonObject(), namespace, this);
                case ADVANCEMENT -> ConvertAdvancements.advancement(JsonParser.parseString(contents).getAsJsonObject(), this);
                default -> contents;
            };
            return Modern.active() ? Modern.ported(kind, out, path, this::note) : out;
        }
        catch (RuntimeException failed) {
            note("'" + path + "' could not be ported and is served as written: " + failed);
            return contents;
        }
    }

    @Override public void report() {
        reported = true;
        ContentLog.LOGGER.info("Pack '{}' is written for 1.12.2 and is read through the forward port: {} file(s) moved under data, {} left out, ids and keys rewritten as they are read", name, moved, dropped);
        listNotes();
    }

    @Override public void writeVersion(ZipOutputStream out, String prefix) throws IOException {
        int written = 0;
        for (Map.Entry<PackType, Map<String, Map<String, Source>>> type : exposed.entrySet()) {
            for (Map.Entry<String, Map<String, Source>> namespace : type.getValue().entrySet()) {
                for (Map.Entry<String, Source> path : namespace.getValue().entrySet()) {
                    if (carried(type.getKey(), namespace.getKey(), path.getKey(), path.getValue())) { continue; }
                    try (InputStream in = open(type.getKey(), namespace.getKey(), path.getKey())) {
                        if (in == null) { continue; }
                        out.putNextEntry(new ZipEntry(prefix + type.getKey().getDirectory() + "/" + namespace.getKey() + "/" + path.getKey()));
                        in.transferTo(out);
                        out.closeEntry();
                        written++;
                    }
                }
            }
        }
        Path metaFile = root.resolve(PackManager.PACK_META);
        JsonObject pack = packOf(Files.isRegularFile(metaFile) ? readJson(metaFile) : null);
        PackMeta.formats(pack, PackType.SERVER_DATA);
        writeMeta(out, prefix, pack);
        note("written into " + prefix + ", " + written + " file(s) this version reads differently; the rest is read from the root as it is");
    }

    private boolean carried(PackType type, String namespace, String path, Source source) { return type == PackType.CLIENT_RESOURCES && source.kind() == Port.Kind.RAW && Port.unchanged(path) && source.real().equals(root.resolve("assets").resolve(namespace).resolve(path)); }

    @Override public void closing() { if (rewritten > 0) { ContentLog.LOGGER.info("Pack '{}': the forward port rewrote {} id(s) and key(s) while the pack was read", name, rewritten); } }
}
