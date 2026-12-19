package mctmods.resourcedatapackloader.common.pack.io.port.cross;

import mctmods.resourcedatapackloader.common.pack.io.port.Port;
import mctmods.resourcedatapackloader.common.pack.io.port.PortBase;
import mctmods.resourcedatapackloader.common.pack.io.port.Ported;
import mctmods.resourcedatapackloader.common.pack.io.port.commands.CrossCommands;
import mctmods.resourcedatapackloader.common.pack.io.port.modern.Modern;
import mctmods.resourcedatapackloader.common.pack.io.port.modern.ModernAssets;
import static mctmods.resourcedatapackloader.common.pack.loading.RDPLPack.key;
import mctmods.resourcedatapackloader.common.pack.definitions.PackMeta;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.PackPaths;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ILineNote;
import mctmods.resourcedatapackloader.core.util.LinePort;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javax.annotation.Nullable;
import net.minecraft.server.packs.PackType;

public final class Crossed extends PortBase<Crossed.Source> {
    private static final String TAGS = "tags/";
    private static final String BIOME_MODIFIERS = "/biome_modifier/";
    private static final String LOOT_MODIFIERS = "loot_modifiers/";
    private final Port.Line from;
    @Nullable private final Port.Line to;
    private final boolean modern;
    private final boolean lined;
    private final Map<String, List<Path>> joined = new HashMap<>();
    private int moved;

    public Crossed(String name, Path root, Port.Line from, PackPaths places) {
        super(name, root, places);
        this.from = from;
        this.to = step(from);
        this.modern = Modern.active() && from.ordinal() < Port.Line.V26.ordinal();
        this.lined = from.acrossSplit();
    }

    public record Source(Path real, String file, Port.Kind kind, boolean same, String before) implements IServed {}

    private record Target(String namespace, String path) {}

    public Port.Line to() { return to == null ? from : to; }

    @Override public String origin() { return from.title(); }

    @Override public boolean reads(PackType type) { return type == PackType.SERVER_DATA || (modern || lined) && type == PackType.CLIENT_RESOURCES; }

    @Nullable private static Port.Line step(Port.Line from) {
        Port.Line running = Port.Line.running();
        if (from == Port.Line.V1_20) { return running == Port.Line.V1_20 ? null : Port.Line.V1_21; }
        return running == Port.Line.V1_20 ? Port.Line.V1_20 : null;
    }

    public static boolean keepsPlace(String namespace, String path, Port.Line from) {
        boolean stepped = step(from) != null;
        if (!stepped && !from.acrossSplit()) { return true; }
        Target target = stepped ? target(namespace, path, from, null) : new Target(namespace, path);
        String exposed = from.acrossSplit() ? LinePort.path(from, target.path()) : target.path();
        return target.namespace().equals(namespace) && exposed.equals(path);
    }

    private static Target target(String namespace, String path, Port.Line from, @Nullable Crossed pack) {
        String folder = from == Port.Line.V1_20 ? Port.singular(path) : Port.plural(path);
        String moved = folder == null ? path : folder;
        String loaderFrom = from == Port.Line.V1_20 ? CrossIds.FORGE : CrossIds.NEOFORGE;
        String loaderTo = from == Port.Line.V1_20 ? CrossIds.NEOFORGE : CrossIds.FORGE;
        if (moved.startsWith(loaderFrom + BIOME_MODIFIERS)) { return new Target(namespace, loaderTo + moved.substring(loaderFrom.length())); }
        if (loaderFrom.equals(namespace) && moved.startsWith(LOOT_MODIFIERS)) { return new Target(loaderTo, moved); }
        String singular = from == Port.Line.V1_20 ? moved : path;
        String registry = CrossIds.registry(singular);
        if (registry == null || !moved.endsWith(PackManager.JSON_SUFFIX)) { return new Target(namespace, moved); }
        String rest = singular.substring((TAGS + registry + "/").length(), singular.length() - PackManager.JSON_SUFFIX.length());
        String prefix = moved.substring(0, moved.length() - rest.length() - PackManager.JSON_SUFFIX.length());
        Port.Line to = from == Port.Line.V1_20 ? Port.Line.V1_21 : Port.Line.V1_20;
        String converted = CrossIds.tag(registry, namespace + ":" + rest, to);
        if (converted.contains(CrossIds.BOTH)) {
            if (pack != null) { pack.note("the tag file " + namespace + ":" + rest + " is " + converted.replace(CrossIds.BOTH, " and ") + " together on " + to.title() + ", so it is written as " + CrossIds.COMMON + ":" + rest + "; name the tags it belongs in by hand"); }
            converted = CrossIds.COMMON + ":" + rest;
        }
        int colon = converted.indexOf(':');
        return new Target(converted.substring(0, colon), prefix + converted.substring(colon + 1) + PackManager.JSON_SUFFIX);
    }

    private Port.Kind kind(String path) {
        String singular = layout(path);
        if (singular.startsWith("function/")) { return singular.endsWith(".mcfunction") ? Port.Kind.FUNCTION : Port.Kind.RAW; }
        if (!singular.endsWith(PackManager.JSON_SUFFIX)) { return Port.Kind.RAW; }
        if (singular.startsWith("recipe/")) { return Port.Kind.RECIPE; }
        if (singular.startsWith("loot_table/") || singular.startsWith("predicate/") || singular.startsWith("item_modifier/") || singular.startsWith(LOOT_MODIFIERS)) { return Port.Kind.LOOT; }
        return singular.startsWith("advancement/") ? Port.Kind.ADVANCEMENT : Port.Kind.DEFINITION;
    }

    @Override public void index(PackType type, String namespace, List<String> realPaths) {
        Path home = root.resolve(type.getDirectory()).resolve(namespace);
        if (type == PackType.CLIENT_RESOURCES) {
            assets(home, namespace, realPaths);
            return;
        }
        for (String path : realPaths) {
            Target target = to == null ? new Target(namespace, path) : target(namespace, path, from, this);
            List<String> exposures = lined ? LinePort.paths(from, target.path()) : List.of(target.path());
            Path real = places.real(home.resolve(path));
            String file = RDPLPack.DATA + "/" + namespace + "/" + path;
            if (exposures.isEmpty()) {
                note("'" + file + "' has no reader on " + Port.Line.running().title() + ", so it is dropped");
                continue;
            }
            String exposed = exposures.getFirst();
            if (lined && join(target.namespace(), exposed, real, file)) { continue; }
            boolean same = target.namespace().equals(namespace) && exposed.equals(path);
            if (!same) { moved++; }
            expose(type, target.namespace(), exposed, new Source(real, file, kind(target.path()), same, target.path()));
            for (String extra : exposures.subList(1, exposures.size())) {
                expose(type, target.namespace(), extra, new Source(real, file, kind(target.path()), false, target.path()));
                moved++;
            }
        }
    }

    private boolean join(String namespace, String exposedPath, Path real, String file) {
        Source first = exposed.getOrDefault(PackType.SERVER_DATA, Map.of()).getOrDefault(namespace, Map.of()).get(exposedPath);
        if (first == null || !exposedPath.startsWith(TAGS)) { return false; }
        joined.computeIfAbsent(namespace + ":" + exposedPath, _ -> new ArrayList<>()).add(real);
        note("'" + first.file() + "' and '" + file + "' are read as one tag on " + Port.Line.running().title() + ", which cannot tell them apart, so their values are merged into " + namespace + ":" + exposedPath);
        moved++;
        return true;
    }

    private JsonElement merged(JsonElement json, String namespace, String path) {
        List<Path> others = joined.get(namespace + ":" + path);
        if (others == null || !json.isJsonObject()) { return json; }
        JsonObject out = json.deepCopy().getAsJsonObject();
        JsonArray values = out.get("values") instanceof JsonArray held ? held : new JsonArray();
        for (Path other : others) {
            JsonObject more = readJson(other);
            if (more == null) { continue; }
            if (more.get("values") instanceof JsonArray extra) { extra.forEach(value -> { if (!values.contains(value)) { values.add(value); } }); }
            if (more.has("replace") && more.get("replace").equals(new JsonPrimitive(true))) { out.addProperty("replace", true); }
        }
        out.add("values", values);
        return out;
    }

    private void assets(Path home, String namespace, List<String> realPaths) {
        String base = RDPLPack.ASSETS + "/" + namespace + "/";
        for (String path : realPaths) {
            Path real = places.real(home.resolve(path));
            boolean model = path.startsWith("models/") && path.endsWith(PackManager.JSON_SUFFIX);
            String exposedPath = lined ? LinePort.assetPath(from, path) : path;
            if (!exposedPath.equals(path)) { moved++; }
            Port.Kind kind = model && modern ? Port.Kind.MODEL : lined && path.endsWith(PackManager.JSON_SUFFIX) ? Port.Kind.DEFINITION : Port.Kind.RAW;
            expose(PackType.CLIENT_RESOURCES, namespace, exposedPath, new Source(real, base + path, kind, exposedPath.equals(path), path));
            if (!modern) { continue; }
            String alias = ModernAssets.moved(path);
            if (alias != null && !realPaths.contains(alias)) {
                expose(PackType.CLIENT_RESOURCES, namespace, alias, new Source(real, base + path, Port.Kind.RAW, false, alias));
                moved++;
            }
            String definition = model ? ModernAssets.definitionPath(path) : null;
            if (definition == null || realPaths.contains(definition)) { continue; }
            JsonObject made;
            try { made = ModernAssets.definition(namespace, path, readJson(real), base + path, this::note); }
            catch (RuntimeException failed) {
                note("'" + base + path + "' could not be ported and is served as written: " + failed);
                continue;
            }
            if (made == null) { continue; }
            cache.put(key(PackType.CLIENT_RESOURCES, namespace, definition), Ported.GSON.toJson(made).getBytes(StandardCharsets.UTF_8));
            expose(PackType.CLIENT_RESOURCES, namespace, definition, new Source(real, base + path, Port.Kind.DEFINITION, false, definition));
            note("'" + base + path + "' switches models with overrides, which item models no longer read, so they became the item definition " + namespace + ":" + definition);
        }
    }

    @Override public byte[] convert(Source source, String namespace, String path) throws IOException {
        byte[] original = Files.readAllBytes(source.real());
        String contents = new String(original, StandardCharsets.UTF_8);
        try {
            if (source.kind() == Port.Kind.FUNCTION) {
                String out = to == null ? contents : CrossCommands.function(contents, source.file(), this);
                if (modern) { out = Modern.function(out, source.file(), this::note); }
                if (lined) { out = LinePort.function(from, out, said(source)); }
                return out.equals(contents) ? original : out.getBytes(StandardCharsets.UTF_8);
            }
            JsonElement json = JsonParser.parseString(contents);
            if (!json.isJsonObject() && !lined) { return original; }
            JsonElement before = json.deepCopy();
            boolean asset = source.file().startsWith(RDPLPack.ASSETS + "/");
            if (!asset) { json = merged(json, namespace, path); }
            if (json.isJsonObject()) { earlier(json.getAsJsonObject(), source, asset); }
            JsonElement held = !lined ? json : asset ? LinePort.asset(from, json, source.before(), said(source)) : LinePort.data(from, json, path, said(source));
            if (held.equals(before)) { return original; }
            rewritten++;
            return Ported.GSON.toJson(held).getBytes(StandardCharsets.UTF_8);
        }
        catch (RuntimeException failed) {
            note("'" + source.file() + "' could not be ported and is served as written: " + failed);
            return original;
        }
    }

    private void earlier(JsonObject held, Source source, boolean asset) {
        String path = source.before();
        if (asset) {
            if (source.kind() == Port.Kind.MODEL) { ModernAssets.model(held); }
            return;
        }
        if (to != null) {
            switch (source.kind()) {
                case RECIPE -> CrossJson.recipe(held, source.file(), this);
                case LOOT -> CrossLoot.loot(held, source.file(), this);
                case ADVANCEMENT -> CrossJson.advancement(held, source.file(), this);
                default -> CrossJson.definition(held, CrossIds.registry(layout(path)), source.file(), this);
            }
        }
        if (modern) { Modern.data(held, source.kind(), path, source.file(), from == Port.Line.V1_21, this::note); }
    }

    private ILineNote said(Source source) {
        String[] parts = source.file().split("/", 3);
        return new ILineNote() {
            @Override public void accept(String said) { note("'" + source.file() + "' " + said); }

            @Override @Nullable public JsonElement carried(String folder, String id) { return Crossed.this.carried(folder, id); }

            @Override public String namespace() { return parts.length > 1 ? parts[1] : ILineNote.super.namespace(); }
        };
    }

    @Nullable private JsonElement carried(String folder, String id) {
        int colon = id.indexOf(':');
        String namespace = colon < 0 ? "minecraft" : id.substring(0, colon);
        Source source = exposed.getOrDefault(PackType.SERVER_DATA, Map.of()).getOrDefault(namespace, Map.of()).get(folder + "/" + id.substring(colon + 1) + PackManager.JSON_SUFFIX);
        if (source == null) { return null; }
        try { return JsonParser.parseString(Files.readString(source.real(), StandardCharsets.UTF_8)); }
        catch (IOException | RuntimeException failed) { return null; }
    }

    private String layout(String path) { return to == Port.Line.V1_20 ? singular(path) : path; }

    private static String singular(String path) {
        String folder = Port.singular(path);
        return folder == null ? path : folder;
    }

    @Override public void report() {
        reported = true;
        ContentLog.LOGGER.info("Pack '{}' is written for {} and is read through the port to {}: {} file(s) moved to this version's names, ids and keys rewritten as they are read", name, from.title(), Port.Line.running().title(), moved);
        listNotes();
    }

    @Override public void writeVersion(ZipOutputStream out, String prefix) throws IOException {
        int written = 0;
        for (Map.Entry<PackType, Map<String, Map<String, Source>>> type : exposed.entrySet()) {
            for (Map.Entry<String, Map<String, Source>> namespace : type.getValue().entrySet()) {
                for (Map.Entry<String, Source> path : namespace.getValue().entrySet()) {
                    byte[] bytes;
                    try (InputStream in = open(type.getKey(), namespace.getKey(), path.getKey())) {
                        if (in == null) { continue; }
                        bytes = in.readAllBytes();
                    }
                    if (path.getValue().same() && Arrays.equals(bytes, Files.readAllBytes(path.getValue().real()))) { continue; }
                    out.putNextEntry(new ZipEntry(prefix + type.getKey().getDirectory() + "/" + namespace.getKey() + "/" + path.getKey()));
                    out.write(bytes);
                    out.closeEntry();
                    written++;
                }
            }
        }
        Path metaFile = root.resolve(PackManager.PACK_META);
        JsonObject old = null;
        if (Files.isRegularFile(metaFile)) {
            old = readJson(metaFile);
            if (old == null) { note("its pack.mcmeta could not be read, so the one written here carries the pack format alone"); }
        }
        JsonObject pack = packOf(old);
        PackMeta.formats(pack, PackType.SERVER_DATA);
        writeMeta(out, prefix, pack);
        note("written into " + prefix + ", " + written + " file(s) " + Port.Line.running().title() + " reads differently; the rest is read from the root as it is");
    }

    @Override public void closing() { if (rewritten > 0) { ContentLog.LOGGER.info("Pack '{}': the port from {} rewrote {} file(s) while the pack was read", name, from.title(), rewritten); } }
}
