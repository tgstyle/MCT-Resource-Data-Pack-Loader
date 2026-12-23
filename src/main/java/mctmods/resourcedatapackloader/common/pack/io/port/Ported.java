package mctmods.resourcedatapackloader.common.pack.io.port;

import mctmods.resourcedatapackloader.common.blocks.shape.ContentSlabBlock;
import mctmods.resourcedatapackloader.common.pack.io.port.commands.Commands;
import mctmods.resourcedatapackloader.common.pack.io.port.convert.Convert;
import mctmods.resourcedatapackloader.common.pack.io.port.convert.ConvertAdvancements;
import mctmods.resourcedatapackloader.common.pack.io.port.convert.ConvertAssets;
import mctmods.resourcedatapackloader.common.pack.io.port.convert.ConvertLoot;
import mctmods.resourcedatapackloader.common.pack.io.port.convert.ConvertRecipes;
import mctmods.resourcedatapackloader.common.pack.io.port.down.Downed;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.PackPaths;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javax.annotation.Nullable;
import net.minecraft.util.JsonUtils;
import org.apache.commons.io.IOUtils;

public final class Ported {

    public static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    public static final String BLOCKS = "blocks";
    static final String ITEMS = "items";
    public static final String ITEM_MODELS = "models/item/";
    public static final int MODERN_FLAT_FLOOR = -64;
    private static final String CONVERTED = "converted";
    private static final String SMELTING_FILE = "furnace/" + CONVERTED + "_smelting.json";
    private static final String TAGS_FILE = "oredict/" + CONVERTED + "_tags.json";
    private static final String TICK_RULES = "gamerules/" + CONVERTED + "_tick.json";
    private static final String TICK_SOURCE = "data/minecraft/tags/functions/tick.json";
    private static final List<String> VANILLA_DIMENSIONS = Collections.unmodifiableList(Arrays.asList("minecraft:overworld", "minecraft:the_nether", "minecraft:the_end"));
    private static final int FIRST_DIMENSION = 1000;
    private static final int DIMENSION_SPAN = 9000;
    private final String name;
    private final Path root;
    private final PackPaths places;
    @Nullable private final Downed down;
    private final Set<String> namespaces = new LinkedHashSet<>();
    private final Map<String, Own> ownBlocks = new HashMap<>();
    private final Map<String, Own> ownItems = new HashMap<>();
    private final Map<String, Own> ownFiles = new HashMap<>();
    private final Set<String> ownFluids = new HashSet<>();
    private final Map<String, JsonObject> blockDefs = new LinkedHashMap<>();
    private final Map<String, JsonObject> itemDefs = new LinkedHashMap<>();
    private final Set<String> textures = new LinkedHashSet<>();
    private final Map<String, Integer> dimensionNumbers =new LinkedHashMap<>();
    private final Map<String, Integer> dimensionShifts = new HashMap<>();
    private final List<Integer> templateShifts = new ArrayList<>();
    private final Map<String, Map<String, Source>> exposed = new LinkedHashMap<>();
    private final Map<String, byte[]> cache = new ConcurrentHashMap<>();
    private final Set<String> notes = Collections.synchronizedSet(new LinkedHashSet<>());
    private final Set<String> missing = ConcurrentHashMap.newKeySet();
    private final Map<String, JsonObject> furnace =new LinkedHashMap<>();
    private volatile boolean reported;
    private int moved;
    private int converted;
    private int dropped;
    private int failed;

    public Ported(String name, Path root, PackPaths places) {
        this.name = name;
        this.root = root;
        this.places = places;
        this.down = Downed.of(root, places);
    }

    static String itemModel(String file) { return ITEM_MODELS + file + PackManager.JSON_SUFFIX; }

    static String nestedItemModel(String file, String variant) { return ITEM_MODELS + file + "/" + variant + PackManager.JSON_SUFFIX; }

    @Nullable public Own stateOwner(String namespace, String path) { return path.startsWith(PackManager.STATE_FOLDER) ? ownBlocks.get(namespace + ":" + PackManager.stripJson(path, PackManager.STATE_FOLDER.length())) : null; }

    @Nullable public Own itemModelOwner(String namespace, String path) {
        if (!path.startsWith(ITEM_MODELS) || path.indexOf('/', ITEM_MODELS.length()) >= 0) { return null; }
        String variant = PackManager.stripJson(path, ITEM_MODELS.length());
        return ownItems.getOrDefault(namespace + ":" + variant, ownBlocks.get(namespace + ":" + variant));
    }

    public List<String> itemModelTargets(Own held, String path) {
        List<String> targets = new ArrayList<>();
        targets.add(nestedItemModel(held.file, PackManager.stripJson(path, ITEM_MODELS.length())));
        if (held.variants == 1) { targets.add(itemModel(held.file)); }
        return targets;
    }

    public static final class Own {
        final String namespace;
        public final String folder;
        final String file;
        public final String variant;
        public final int meta;
        public final String type;
        public final int variants;

        Own(String namespace, String folder, String file, String variant, int meta, String type, int variants) {
            this.namespace = namespace;
            this.folder = folder;
            this.file = file;
            this.variant = variant;
            this.meta = meta;
            this.type = type;
            this.variants = variants;
        }

        public String id() { return namespace + ":" + file; }

        public String slabId(Map<String, String> properties) {
            return "slab".equals(type) && "double".equals(properties.get("type")) ? id() + ContentSlabBlock.DOUBLE_SUFFIX : id();
        }

        boolean variantProperty() { return BLOCKS.equals(folder) && !Blockstates.singleState(type); }
    }

    private static final class Source {
        @Nullable final Path real;
        final Port.Kind kind;
        final String from;
        @Nullable final byte[] made;

        Source(@Nullable Path real, Port.Kind kind, String from, @Nullable byte[] made) {
            this.real = real;
            this.kind = kind;
            this.from = from;
            this.made = made;
        }
    }

    public Map<String, Set<String>> build(Map<String, List<String>> assets, Map<String, List<String>> data) {
        for (String namespace : data.keySet()) { learn(namespace, data.get(namespace)); }
        for (String namespace : data.keySet()) {
            if (!Ids.MINECRAFT.equals(namespace) && !"forge".equals(namespace) && !"c".equals(namespace)) { namespaces.add(namespace); }
        }
        for (String namespace : assets.keySet()) {
            if (!Ids.MINECRAFT.equals(namespace)) { namespaces.add(namespace); }
            for (String path : assets.get(namespace)) {
                if (path.startsWith("textures/")) { textures.add(namespace + ":" + Port.texturePath(path)); }
            }
        }
        List<JsonObject> itemTags = new ArrayList<>();
        List<String> tagIds = new ArrayList<>();
        Map<String, List<String>> functionTags = new LinkedHashMap<>();
        for (Map.Entry<String, List<String>> namespace : assets.entrySet()) {
            for (String path : namespace.getValue()) { exposeAsset(namespace.getKey(), path); }
        }
        for (Map.Entry<String, List<String>> namespace : data.entrySet()) {
            String ns = namespace.getKey();
            Path home = root.resolve(Port.DATA).resolve(ns);
            for (String path : namespace.getValue()) {
                Port.Mapped mapped = Port.data(down == null ? path : down.path(path));
                String from = "data/" + ns + "/" + path;
                switch (mapped.kind) {
                    case DROPPED:
                        drop(from, mapped.why);
                        break;
                    case ITEM_TAG: {
                        JsonObject json = readJson(places.real(home.resolve(path)));
                        if (json == null) {
                            fail(from, "it is not a JSON object");
                            break;
                        }
                        itemTags.add(json);
                        tagIds.add(ns + ":" + PackManager.stripJson(path, path.indexOf('/', "tags/".length()) + 1));
                        break;
                    }
                    case FUNCTION_TAG: {
                        JsonObject json = readJson(places.real(home.resolve(path)));
                        String tag = PackManager.stripJson(path, path.lastIndexOf('/') + 1);
                        if (json != null && JsonUtils.isJsonArray(json, "values")) {
                            for (JsonElement value : json.getAsJsonArray("values")) {
                                String id = value.isJsonObject() && value.getAsJsonObject().has("id") ? value.getAsJsonObject().get("id").getAsString() : value.getAsString();
                                functionTags.computeIfAbsent(ns + ":" + tag, k -> new ArrayList<>()).add(id);
                            }
                        }
                        break;
                    }
                    case RECIPE:
                        recipe(ns, path, mapped, places.real(home.resolve(path)), from);
                        break;
                    default: {
                        String target = overrideTarget(mapped.path, from);
                        expose(ns, target, new Source(places.real(home.resolve(path)), mapped.kind, from, null));
                        movedLine(from, ns, target);
                    }
                }
            }
        }
        oreDictionary(itemTags, tagIds);
        functionTags(functionTags);
        furnaceFile();
        Blockstates.generate(this);
        Map<String, Set<String>> out = new LinkedHashMap<>();
        for (Map.Entry<String, Map<String, Source>> namespace : exposed.entrySet()) { out.put(namespace.getKey(), new LinkedHashSet<>(namespace.getValue().keySet())); }
        return out;
    }

    private void exposeAsset(String namespace, String written) {
        String path = down == null ? written : down.asset(this, namespace, written);
        if (path == null) { return; }
        Port.Mapped mapped = Port.assets(path);
        Path real = places.real(root.resolve(RDPLPack.ASSETS).resolve(namespace).resolve(written));
        String from = "assets/" + namespace + "/" + written;
        switch (mapped.kind) {
            case DROPPED:
                drop(from, mapped.why);
                return;
            case BLOCKSTATE: {
                Own held = stateOwner(namespace, path);
                if (held != null) {
                    drop(from, "it is the modern blockstate of the variant '" + PackManager.stripJson(path, PackManager.STATE_FOLDER.length()) + "', and 1.12.2 reads one blockstate per file, so " + held.namespace + ":" + PackManager.STATE_FOLDER + held.file + ".json is generated in its place");
                    return;
                }
                break;
            }
            case MODEL: {
                Own held = itemModelOwner(namespace, path);
                if (held != null) {
                    List<String> targets = itemModelTargets(held, path);
                    for (String target : targets) { expose(namespace, target, new Source(real, Port.Kind.MODEL, from, null)); }
                    movedLine(from, namespace, targets.get(0));
                    return;
                }
                break;
            }
            default:
                break;
        }
        expose(namespace, mapped.path, new Source(real, mapped.kind, from, null));
        if (!mapped.path.equals(written)) { movedLine(from, namespace, mapped.path); }
    }

    public void alias(String namespace, String path, Path real, String from, @Nullable byte[] made) {
        expose(namespace, path, new Source(real, made == null ? Port.Kind.RAW : Port.Kind.MODEL, from, made));
        if (made == null) { movedLine(from, namespace, path); }
    }

    private String overrideTarget(String path, String from) {
        String prefix = "overrides/minecraft/";
        if (!path.startsWith(prefix) || !path.endsWith(PackManager.JSON_SUFFIX)) { return path; }
        String modern = "minecraft:" + PackManager.stripJson(path, prefix.length());
        Ids.Legacy found = Ids.block(modern, Collections.emptyMap());
        if (found == null) { found = Ids.item(modern); }
        if (found == null || found.id.equals(modern)) { return path; }
        note(where(from) + " overrides " + modern + ", which 1.12.2 holds as " + found.id + ":" + found.meta + ", and an override changes every variant of " + found.id);
        return prefix + IdNames.path(found.id) + PackManager.JSON_SUFFIX;
    }

    private void recipe(String namespace, String path, Port.Mapped mapped, Path real, String from) {
        JsonObject json = down == null ? readJson(real) : down.json(real, from, this);
        String type = Ids.type(json);
        if (json != null && ("minecraft:smelting".equals(type))) {
            JsonObject entry = ConvertRecipes.smelting(json, this);
            if (entry == null) { return; }
            furnace.put(namespace + ":" + path, entry);
            converted++;
            note(where(from) + " is a smelting recipe, which 1.12.2 reads from the furnace folder, so it became an entry of " + mainNamespace() + ":" + SMELTING_FILE);
            return;
        }
        if (json != null && ConvertRecipes.noTwinRecipe(type)) {
            drop(from, "the recipe type '" + type + "' has no twin on 1.12.2");
            return;
        }
        expose(namespace, mapped.path, new Source(real, Port.Kind.RECIPE, from, null));
        movedLine(from, namespace, mapped.path);
    }

    private void learn(String namespace, List<String> paths) {
        Path home = root.resolve(Port.DATA).resolve(namespace);
        for (String path : paths) {
            boolean blocks = path.startsWith(BLOCKS + "/") && path.endsWith(PackManager.JSON_SUFFIX);
            boolean items = path.startsWith(ITEMS + "/") && path.endsWith(PackManager.JSON_SUFFIX);
            if (blocks || items) {
                namespaces.add(namespace);
                JsonObject json = readJson(places.real(home.resolve(path)));
                if (json == null) { continue; }
                String folder = blocks ? BLOCKS : ITEMS;
                String file = PackManager.stripJson(path, folder.length() + 1);
                String type = JsonUtils.isJsonPrimitive(json, "type") ? json.get("type").getAsString().toLowerCase(Locale.ROOT) : "";
                JsonObject variants = Json.object(json, "variants");
                (blocks ? blockDefs : itemDefs).put(namespace + ":" + file, json);
                int count = variants.size();
                int meta = 0;
                for (Map.Entry<String, JsonElement> variant : variants.entrySet()) {
                    int given = metaOf(variant.getValue(), meta);
                    Own held = new Own(namespace, folder, file, variant.getKey(), given, type, count);
                    (blocks ? ownBlocks : ownItems).putIfAbsent(namespace + ":" + variant.getKey(), held);
                    if (meta == 0) { ownFiles.putIfAbsent(folder + ":" + namespace + ":" + file, held); }
                    meta++;
                }
            }
            else if (path.startsWith("fluids/") && path.endsWith(PackManager.JSON_SUFFIX)) { ownFluids.add(namespace + ":" + PackManager.stripJson(path, "fluids/".length())); }
            else if (path.startsWith("dimensions/") && path.endsWith(PackManager.JSON_SUFFIX)) { dimension(namespace, path, readJson(places.real(home.resolve(path)))); }
            else if (path.startsWith("worldtemplates/") && path.endsWith(PackManager.JSON_SUFFIX)) {
                JsonObject json = readJson(places.real(home.resolve(path)));
                templateShifts.add(json != null && json.has("settings") && json.get("settings").isJsonObject() ? Convert.flatShift(json.getAsJsonObject("settings")) : 0);
            }
        }
    }

    private static int metaOf(JsonElement variant, int fallback) {
        if (!variant.isJsonObject()) { return fallback; }
        JsonElement given = variant.getAsJsonObject().get("meta");
        return given != null && given.isJsonPrimitive() && given.getAsJsonPrimitive().isNumber() ? given.getAsInt() : fallback;
    }

    private void dimension(String namespace, String path, @Nullable JsonObject json) {
        String id = namespace + ":" + PackManager.stripJson(path, "dimensions/".length());
        int number;
        if (json != null && JsonUtils.isJsonPrimitive(json, "id") && json.getAsJsonPrimitive("id").isNumber()) { number = json.get("id").getAsInt(); }
        else {
            number = FIRST_DIMENSION + Math.floorMod(id.hashCode(), DIMENSION_SPAN);
            while (dimensionNumbers.containsValue(number)) { number = FIRST_DIMENSION + Math.floorMod(number - FIRST_DIMENSION + 1, DIMENSION_SPAN); }
            note("Dimension " + id + " has no number, and 1.12.2 names a dimension by one, so it is dimension " + number + " wherever the pack names it");
        }
        dimensionNumbers.put(id, number);
        JsonObject terrain = json != null && json.has("terrain") && json.get("terrain").isJsonObject() ? json.getAsJsonObject("terrain") : null;
        if (terrain != null && JsonUtils.isJsonPrimitive(terrain, "type") && "flat".equalsIgnoreCase(terrain.get("type").getAsString().trim())) {
            int floor = JsonUtils.isJsonPrimitive(terrain, "minHeight") && terrain.getAsJsonPrimitive("minHeight").isNumber() ? terrain.get("minHeight").getAsInt() : MODERN_FLAT_FLOOR;
            dimensionShifts.put(id, -floor);
        }
    }

    private void oreDictionary(List<JsonObject> tags, List<String> ids) {
        if (tags.isEmpty()) { return; }
        Map<String, JsonObject> byId = new LinkedHashMap<>();
        for (int i = 0; i < tags.size(); i++) { byId.put(ids.get(i), tags.get(i)); }
        JsonObject out = new JsonObject();
        for (Map.Entry<String, JsonObject> tag : byId.entrySet()) {
            String ore = Ids.oreName(tag.getKey());
            if (ore == null) { ore = Ids.camel(tag.getKey().replace(':', '_').replace('/', '_'), false); }
            Set<String> values = new LinkedHashSet<>();
            expandTag(tag.getKey(), byId, values, new LinkedHashSet<>());
            JsonObject json = tag.getValue();
            if (JsonUtils.isJsonPrimitive(json, "replace") && json.get("replace").getAsBoolean()) {
                JsonArray all = new JsonArray();
                all.add("*");
                out.add("-" + ore, all);
            }
            if (JsonUtils.isJsonArray(json, "remove")) {
                JsonArray removed = new JsonArray();
                for (JsonElement value : json.getAsJsonArray("remove")) {
                    if (value.isJsonPrimitive() && !IdNames.isTag(value.getAsString())) { removed.add(Convert.itemString(value.getAsString(), this)); }
                }
                if (removed.size() > 0) { out.add("-" + ore, removed); }
            }
            JsonArray added = new JsonArray();
            for (String value : values) { added.add(value); }
            if (added.size() > 0) { out.add(ore, added); }
            note("The item tag " + tag.getKey() + " became the ore dictionary name '" + ore + "' in " + mainNamespace() + ":" + TAGS_FILE);
        }
        if (out.size() == 0) { return; }
        made(mainNamespace(), TAGS_FILE, GSON.toJson(out), "data/*/tags/items");
        converted++;
    }

    private void expandTag(String id, Map<String, JsonObject> byId, Set<String> values, Set<String> seen) {
        if (!seen.add(id)) { return; }
        JsonObject json = byId.get(id);
        if (json == null || !JsonUtils.isJsonArray(json, "values")) { return; }
        for (JsonElement value : json.getAsJsonArray("values")) {
            String named = value.isJsonObject() && value.getAsJsonObject().has("id") ? value.getAsJsonObject().get("id").getAsString() : value.isJsonPrimitive() ? value.getAsString() : "";
            if (named.isEmpty()) { continue; }
            if (IdNames.isTag(named)) {
                String inner = Ids.namespaced(IdNames.tagPath(named));
                if (byId.containsKey(inner)) { expandTag(inner, byId, values, seen); }
                else { note("The item tag " + id + " includes the tag " + inner + ", which this pack does not define, so its items are not carried into the ore dictionary"); }
                continue;
            }
            values.add(Convert.itemString(named, this));
        }
    }

    private void functionTags(Map<String, List<String>> tags) {
        for (Map.Entry<String, List<String>> tag : tags.entrySet()) {
            if ("minecraft:tick".equals(tag.getKey())) { tick(tag.getValue()); }
            else { note("The function tag " + tag.getKey() + " has no twin on 1.12.2, which only runs one gameLoopFunction, so " + String.join(", ", tag.getValue()) + " must be run another way"); }
        }
    }

    private void tick(List<String> functions) {
        String main = mainNamespace();
        String function = functions.get(0);
        if (functions.size() > 1) {
            StringBuilder lines = new StringBuilder();
            for (String each : functions) { lines.append("function ").append(each).append('\n'); }
            made(main, "functions/" + CONVERTED + "_tick.mcfunction", lines.toString(), TICK_SOURCE);
            function = main + ":" + CONVERTED + "_tick";
        }
        JsonObject rules = new JsonObject();
        JsonObject overworld = new JsonObject();
        overworld.addProperty("gameLoopFunction", function);
        rules.add("0", overworld);
        made(main, TICK_RULES, GSON.toJson(rules), TICK_SOURCE);
        converted++;
        note("The #minecraft:tick function tag became the overworld gameLoopFunction '" + function + "' in " + main + ":" + TICK_RULES);
    }

    private void furnaceFile() {
        if (furnace.isEmpty()) { return; }
        JsonObject json = new JsonObject();
        JsonArray add = new JsonArray();
        for (JsonObject entry : furnace.values()) { add.add(entry); }
        json.add("add", add);
        made(mainNamespace(), SMELTING_FILE, GSON.toJson(json), "data/*/recipes");
    }

    void made(String namespace, String path, String contents, String from) { made(namespace, path, contents.getBytes(StandardCharsets.UTF_8), from); }

    void made(String namespace, String path, byte[] contents, String from) { exposed.computeIfAbsent(namespace, k -> new LinkedHashMap<>()).put(path, new Source(null, Port.Kind.RAW, from, contents)); }

    private void expose(String namespace, String path, Source source) { exposed.computeIfAbsent(namespace, k -> new LinkedHashMap<>()).putIfAbsent(path, source); }

    boolean exposes(String namespace, String path) { return exposed.containsKey(namespace) && exposed.get(namespace).containsKey(path); }

    boolean hasTexture(String namespace, String legacyPath) { return textures.contains(namespace + ":" + legacyPath); }

    Map<String, JsonObject> blockDefs() { return blockDefs; }

    Map<String, JsonObject> itemDefs() { return itemDefs; }

    private void movedLine(String from, String namespace, String path) {
        moved++;
        note("moved '" + from + "' to 'assets/" + namespace + "/" + path + "'");
    }

    private void drop(String from, String why) {
        dropped++;
        note("left out '" + from + "': " + why);
    }

    private void fail(String from, String why) {
        failed++;
        note("could not carry '" + from + "': " + why);
    }

    public void dropMember(JsonObject json, String key, String message) {
        if (json.has(key)) {
            json.remove(key);
            note(message);
        }
    }

    public void note(String said) { if (notes.add(said) && reported) { ContentLog.LOGGER.info("Pack '{}': {}", name, said); } }

    public static String where(String from) { return "'" + from + "'"; }

    public void noTwin(String id, String where) { if (missing.add(id)) { note(where + " names " + id + ", which has no twin on 1.12.2, so it is left as written"); } }

    public String mainNamespace() {
        for (String namespace : namespaces) {
            if (!Ids.MINECRAFT.equals(namespace)) { return namespace; }
        }
        return Ids.MINECRAFT;
    }

    public boolean ownsNamespace(String namespace) { return namespaces.contains(namespace) && !Ids.MINECRAFT.equals(namespace); }

    @Nullable public Own ownBlock(String id) { return own(ownBlocks, BLOCKS, id); }

    @Nullable private Own own(Map<String, Own> map, String folder, String id) { return map.getOrDefault(id, ownFiles.get(folder + ":" + id)); }

    public boolean ownFluid(String id) { return ownFluids.contains(id); }

    @Nullable public Own ownItem(String id) {
        Own held = own(ownItems, ITEMS, id);
        return held != null ? held : ownBlock(id);
    }

    @Nullable public Integer dimensionNumber(String named) {
        String id = Ids.lowerId(named);
        int vanilla = VANILLA_DIMENSIONS.indexOf(id);
        if (vanilla >= 0) { return vanilla == 0 ? 0 : vanilla == 1 ? -1 : 1; }
        return dimensionNumbers.get(id);
    }

    @Nullable public Integer dimensionOrNote(String named, String where) {
        Integer number = dimensionNumber(named);
        if (number == null && named.indexOf(':') >= 0) { noTwin(named, where); }
        return number;
    }

    public int overworldShift() {
        if (templateShifts.isEmpty()) { return 0; }
        int first = templateShifts.get(0);
        for (int shift : templateShifts) {
            if (shift != first) { return 0; }
        }
        return first;
    }

    public int shiftIn(String dimension) {
        String id = Ids.namespaced(dimension.trim());
        if ("minecraft:overworld".equals(id) || "0".equals(dimension.trim())) { return overworldShift(); }
        return dimensionShifts.getOrDefault(id, 0);
    }

    public int dimensionShift(String id) { return dimensionShifts.getOrDefault(id, 0); }

    @Nullable public InputStream open(String namespace, String path) throws IOException {
        Map<String, Source> paths = exposed.get(namespace);
        Source source = paths == null ? null : paths.get(path);
        if (source == null) { return null; }
        if (source.real == null) { return new ByteArrayInputStream(source.made == null ? new byte[0] : source.made); }
        if (source.kind == Port.Kind.RAW) { return Files.newInputStream(source.real); }
        String key = namespace + "/" + path;
        byte[] held = cache.get(key);
        if (held == null) {
            held = convert(source, source.real, namespace, path);
            cache.put(key, held);
        }
        return new ByteArrayInputStream(held);
    }

    private byte[] convert(Source source, Path real, String namespace, String path) throws IOException {
        byte[] read = source.made != null ? source.made : Files.readAllBytes(real);
        byte[] raw = down == null ? read : down.read(read, source.from, this);
        String folder = path.indexOf('/') < 0 ? "" : path.substring(0, path.indexOf('/'));
        try {
            String out;
            switch (source.kind) {
                case STRUCTURE: return Structures.convert(raw, source.from, this);
                case LANG: out = ConvertAssets.lang(object(raw), this); break;
                case FUNCTION: out = Commands.function(text(raw), source.from, this); break;
                case MODEL: out = ConvertAssets.model(object(raw), this); break;
                case BLOCKSTATE: out = ConvertAssets.blockstate(object(raw)); break;
                case PIXELMAP: out = ConvertAssets.pixelMap(object(raw)); break;
                case RECIPE: out = ConvertRecipes.recipe(object(raw), source.from, this); break;
                case LOOT: out = ConvertLoot.loot(object(raw), source.from, this); break;
                case ADVANCEMENT: out = ConvertAdvancements.advancement(object(raw), source.from, this); break;
                case DEFINITION: out = Convert.definition(object(raw), folder, namespace, PackManager.stripJson(path, folder.length() + 1), this); break;
                default: return raw;
            }
            converted++;
            return out.getBytes(StandardCharsets.UTF_8);
        }
        catch (RuntimeException broken) {
            fail(source.from, "it is served as written, since " + broken);
            return raw;
        }
    }

    private static String text(byte[] raw) { return new String(raw, StandardCharsets.UTF_8); }

    private static JsonObject object(byte[] raw) { return Json.parse(text(raw)).getAsJsonObject(); }

    @Nullable public static JsonElement parseBytes(byte[] raw) {
        try { return Json.parse(text(raw)); }
        catch (RuntimeException unreadable) { return null; }
    }

    @Nullable public static JsonElement readElement(Path file) {
        try { return parseBytes(Files.readAllBytes(file)); }
        catch (IOException unreadable) { return null; }
    }

    @Nullable public static JsonObject readJson(Path file) {
        JsonElement held = readElement(file);
        return held != null && held.isJsonObject() ? held.getAsJsonObject() : null;
    }

    public void quiet() { reported = true; }

    public void report() {
        reported = true;
        ContentLog.LOGGER.info("Pack '{}' is written for {} and is read through the port to 1.12.2: {} file(s) moved, {} converted into new files, {} left out", name, down == null ? "a modern Minecraft (1.20.1 or 1.21.1)" : down.title(), moved, converted, dropped);
        List<String> said;
        synchronized (notes) { said = new ArrayList<>(notes); }
        for (String line : said) { ContentLog.LOGGER.info("  {}", line); }
    }

    public void closing() { if (failed > 0 || converted > 0) { ContentLog.LOGGER.info("Pack '{}': the port converted {} file(s) and could not carry {} while the pack was read", name, converted, failed); } }

    public void writeVersion(ZipOutputStream out, String prefix) throws IOException {
        int written = 0;
        for (Map.Entry<String, Map<String, Source>> namespace : exposed.entrySet()) {
            for (Map.Entry<String, Source> path : new TreeMap<>(namespace.getValue()).entrySet()) {
                if (carried(namespace.getKey(), path.getKey(), path.getValue())) { continue; }
                try (InputStream in = open(namespace.getKey(), path.getKey())) {
                    if (in == null) { continue; }
                    out.putNextEntry(new ZipEntry(prefix + RDPLPack.ASSETS + "/" + namespace.getKey() + "/" + path.getKey()));
                    IOUtils.copy(in, out);
                    out.closeEntry();
                    written++;
                }
            }
        }
        JsonObject pack = Port.packMeta(root);
        JsonObject meta = new JsonObject();
        JsonObject kept = new JsonObject();
        kept.addProperty("pack_format", Port.LEGACY_FORMAT);
        kept.add("description", pack.has("description") ? pack.get("description") : new JsonPrimitive(name));
        meta.add("pack", kept);
        out.putNextEntry(new ZipEntry(prefix + PackManager.PACK_META));
        out.write(GSON.toJson(meta).getBytes(StandardCharsets.UTF_8));
        out.closeEntry();
        note("written into " + prefix + ", " + written + " file(s) 1.12.2 reads differently; the rest is read from the root as it is");
    }

    private boolean carried(String namespace, String path, Source source) { return source.made == null && source.kind == Port.Kind.RAW && Port.unchanged(path) && places.real(root.resolve(RDPLPack.ASSETS).resolve(namespace).resolve(path)).equals(source.real); }
}
