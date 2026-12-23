package mctmods.resourcedatapackloader.common.pack.loading;

import mctmods.resourcedatapackloader.common.pack.io.port.IPackPort;
import mctmods.resourcedatapackloader.common.pack.io.port.Port;
import mctmods.resourcedatapackloader.common.pack.io.port.Ported;
import mctmods.resourcedatapackloader.common.pack.io.port.cross.Crossed;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.PackMarks;

import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.BiConsumer;
import javax.annotation.Nullable;
import net.minecraft.server.packs.PackType;

public final class RDPLPack {
    public static final String ASSETS = PackType.CLIENT_RESOURCES.getDirectory();
    public static final String DATA = PackType.SERVER_DATA.getDirectory();
    private final String name;
    private final PackPaths places;
    private final int priority;
    private final boolean overriding;
    private final Path root;
    @Nullable private final Path own;
    private final boolean legacyRoot;
    @Nullable private final FileSystem owned;
    @Nullable private final Set<String> ownedNamespaces;
    private final Map<PackType, Map<String, Set<String>>> index = new EnumMap<>(PackType.class);
    private final Set<String> fromOwn = new HashSet<>();
    @Nullable private final Port.Line crossRoot;
    @Nullable private final IPackPort ported;
    private int fileCount;
    @Nullable private final Map<String, byte[]> memory;
    private final Map<String, String> marks;
    @Nullable private Ported layout;

    static String id(String namespace, String path) { return namespace + ":" + path; }

    RDPLPack(String name, int priority, boolean overriding, Path root, @Nullable FileSystem owned) { this(name, priority, overriding, root, owned, null); }

    RDPLPack(String name, int priority, boolean overriding, Path root, @Nullable FileSystem owned, @Nullable Set<String> ownedNamespaces) {
        this.places = new PackPaths(name);
        this.memory = null;
        this.marks = Map.of();
        this.name = name;
        this.priority = priority;
        this.overriding = overriding;
        this.root = root;
        this.owned = owned;
        this.ownedNamespaces = ownedNamespaces;
        this.own = ownedNamespaces == null && owned != null ? PackVersions.home(root) : null;
        boolean legacy = ownedNamespaces == null && Port.legacy(root);
        Port.Line foreign = ownedNamespaces == null && !legacy ? Port.foreign(root) : null;
        this.legacyRoot = own != null && legacy;
        this.crossRoot = own != null ? foreign : null;
        this.ported = own != null ? null : legacy ? new Ported(name, root, places) : foreign != null ? new Crossed(name, root, foreign, places) : null;
        buildIndex();
        if (ported != null) { ported.report(); }
    }

    private RDPLPack(String name, Map<String, byte[]> bytes, Map<String, String> marks) {
        this.places = new PackPaths(name);
        this.memory = Collections.unmodifiableMap(bytes);
        this.marks = marks;
        this.name = name;
        this.priority = -1;
        this.overriding = false;
        this.root = Path.of("");
        this.own = null;
        this.legacyRoot = false;
        this.owned = null;
        this.ownedNamespaces = null;
        this.crossRoot = null;
        this.ported = null;
        indexMemory(bytes);
    }

    public static RDPLPack generated(String name, Map<String, String> files, Map<String, String> marks) {
        Map<String, byte[]> bytes = new TreeMap<>();
        for (Map.Entry<String, String> file : files.entrySet()) { bytes.put(file.getKey(), file.getValue().getBytes(StandardCharsets.UTF_8)); }
        return new RDPLPack(name, bytes, marks);
    }

    private void indexMemory(Map<String, byte[]> bytes) {
        for (String full : bytes.keySet()) {
            int first = full.indexOf('/');
            int second = full.indexOf('/', first + 1);
            PackType type = ASSETS.equals(full.substring(0, first)) ? PackType.CLIENT_RESOURCES : PackType.SERVER_DATA;
            index.computeIfAbsent(type, k -> new TreeMap<>()).computeIfAbsent(full.substring(first + 1, second), k -> new LinkedHashSet<>()).add(full.substring(second + 1));
            fileCount++;
        }
    }

    public static boolean lacksContent(Path root) { return !Files.isDirectory(root.resolve(ASSETS)) && !Files.isDirectory(root.resolve(DATA)); }

    public boolean isFromMod() { return ownedNamespaces != null; }

    @Nullable public IPackPort ported() { return ported; }

    @Nullable public synchronized Ported layout() {
        if (!legacyRoot) { return ported instanceof Ported held ? held : null; }
        if (layout == null) {
            layout = new Ported(name, root, places);
            PackPaths walked = new PackPaths(name);
            Path home = root.resolve(ASSETS);
            try { for (Map.Entry<String, List<Path>> held : PackPaths.namespaces(home).entrySet()) { layout.index(PackType.CLIENT_RESOURCES, held.getKey(), walked.walk(held.getValue(), home.resolve(held.getKey()))); } }
            catch (IOException | UncheckedIOException ex) { ContentLog.LOGGER.error("Pack '{}': could not index {}", name, home, ex); }
            layout.reported = true;
        }
        return layout;
    }

    public String getName() { return name; }

    public int getPriority() { return priority; }

    public boolean isOverriding() { return overriding; }

    public boolean isEmpty() { return index.isEmpty(); }

    public Set<String> getNamespaces(PackType type) { return Collections.unmodifiableSet(index.getOrDefault(type, Collections.emptyMap()).keySet()); }

    public Set<String> getPaths(PackType type, String namespace) { return index.getOrDefault(type, Collections.emptyMap()).getOrDefault(namespace, Collections.emptySet()); }

    public int getFileCount() { return fileCount; }

    public int getFileCount(PackType type) {
        int total = 0;
        for (Set<String> paths : index.getOrDefault(type, Collections.emptyMap()).values()) { total += paths.size(); }
        return total;
    }

    private void buildIndex() {
        for (PackType type : PackType.values()) {
            if (own != null) { indexHome(type, own, true); }
            indexHome(type, root, false);
        }
        if (ported == null) { return; }
        for (Map.Entry<PackType, Map<String, Set<String>>> type : ported.exposed().entrySet()) {
            for (Map.Entry<String, Set<String>> namespace : type.getValue().entrySet()) {
                Set<String> paths = index.computeIfAbsent(type.getKey(), k -> new TreeMap<>()).computeIfAbsent(namespace.getKey(), k -> new LinkedHashSet<>());
                for (String path : new TreeSet<>(namespace.getValue())) {
                    if (paths.add(path)) { fileCount++; }
                }
            }
        }
    }

    private boolean ownsNamespace(String namespace) {
        if (ownedNamespaces == null) { return true; }
        if (ownedNamespaces.contains(namespace)) { return true; }
        ContentLog.LOGGER.warn("Mod pack '{}' ships files under the namespace '{}', which it does not declare in its mods.toml, so they are ignored. A mod may only supply content for its own namespace; anything else belongs in a pack under the pack folder", name, namespace);
        return false;
    }

    private void indexHome(PackType type, Path base, boolean versioned) {
        Path home = base.resolve(type.getDirectory());
        if (!Files.isDirectory(home)) { return; }
        try { for (Map.Entry<String, List<Path>> held : PackPaths.namespaces(home).entrySet()) { if (ownsNamespace(held.getKey())) { indexNamespace(type, held.getKey(), held.getValue(), home.resolve(held.getKey()), versioned); } } }
        catch (IOException | UncheckedIOException ex) {
            ContentLog.LOGGER.error("Pack '{}': could not list namespaces under {}", name, type.getDirectory(), ex);
        }
    }

    private void indexNamespace(PackType type, String namespace, List<Path> dirs, Path home, boolean versioned) {
        Set<String> paths = new LinkedHashSet<>();
        boolean carriedOnly = legacyRoot && !versioned && type == PackType.CLIENT_RESOURCES;
        Port.Line superseded = !versioned && type == PackType.SERVER_DATA ? crossRoot : null;
        int nested = 0;
        try {
            for (String path : places.walk(dirs, home)) {
                if (path.startsWith(PackManager.ROOT_DIRECTORY + "/")) { nested++; }
                else if ((!carriedOnly || Port.unchanged(path)) && (superseded == null || Crossed.keepsPlace(namespace, path, superseded))) { paths.add(path); }
            }
        }
        catch (IOException | UncheckedIOException ex) {
            ContentLog.LOGGER.error("Pack '{}': could not index {}/{}", name, type.getDirectory(), namespace, ex);
            return;
        }
        if (nested > 0) { ContentLog.LOGGER.warn("Pack '{}': {} file(s) under '{}/{}/{}/' are ignored. Nothing reads a '{}' folder inside a namespace; content folders sit directly under the namespace", name, nested, type.getDirectory(), namespace, PackManager.ROOT_DIRECTORY, PackManager.ROOT_DIRECTORY); }
        if (paths.isEmpty()) { return; }
        if (ported != null && ported.reads(type)) {
            ported.index(type, namespace, new ArrayList<>(paths));
            return;
        }
        Set<String> held = index.computeIfAbsent(type, k -> new TreeMap<>()).computeIfAbsent(namespace, k -> new LinkedHashSet<>());
        for (String path : paths) {
            if (!held.add(path)) { continue; }
            fileCount++;
            if (versioned) { fromOwn.add(key(type, namespace, path)); }
        }
    }

    public static String key(PackType type, String namespace, String path) { return type.getDirectory() + "/" + namespace + "/" + path; }

    private static String trimSeparator(String raw) {
        if (raw.endsWith("/") || raw.endsWith("\\")) { return raw.substring(0, raw.length() - 1); }
        return raw;
    }

    private Path locate(PackType type, String namespace, String path) { return places.real((own != null && fromOwn.contains(key(type, namespace, path)) ? own : root).resolve(type.getDirectory()).resolve(namespace).resolve(path)); }

    public InputStream open(PackType type, String namespace, String path) throws IOException {
        if (memory != null) {
            byte[] held = memory.get(key(type, namespace, path));
            if (held == null) { throw new FileNotFoundException(id(namespace, path)); }
            return new ByteArrayInputStream(held);
        }
        if (ported != null) {
            InputStream held = ported.open(type, namespace, path);
            if (held != null) { return held; }
        }
        return Files.newInputStream(locate(type, namespace, path));
    }

    private String read(PackType type, String namespace, String path) throws IOException {
        try (InputStream stream = open(type, namespace, path)) { return new String(stream.readAllBytes(), StandardCharsets.UTF_8); }
    }

    private void matching(PackType type, String folder, String ext, BiConsumer<String, String> consumer) {
        String prefix = folder + "/";
        String suffix = "." + ext;
        for (Map.Entry<String, Set<String>> entry : index.getOrDefault(type, Collections.emptyMap()).entrySet()) {
            for (String path : entry.getValue()) {
                if (path.startsWith(prefix) && path.endsWith(suffix)) { consumer.accept(entry.getKey(), path.substring(prefix.length(), path.length() - suffix.length())); }
            }
        }
    }

    public List<String> files(PackType type, String folder, String ext) {
        List<String> found = new ArrayList<>();
        matching(type, folder, ext, (namespace, id) -> found.add(id(namespace, id)));
        Collections.sort(found);
        return found;
    }

    public void forEach(PackType type, String folder, String ext, IPackConsumer consumer) {
        matching(type, folder, ext, (namespace, id) -> {
            String path = folder + "/" + id + "." + ext;
            try {
                String contents = read(type, namespace, path);
                PackMarks.during(marks.getOrDefault(key(type, namespace, path), name), () -> consumer.accept(namespace, id, contents));
            }
            catch (IOException ex) { ContentLog.LOGGER.error("Pack '{}': could not read {}/{}/{}", name, type.getDirectory(), namespace, path, ex); }
        });
    }

    public List<String> packFiles(String folder, String ext) {
        if (memory != null) { return new ArrayList<>(); }
        Set<String> out = new LinkedHashSet<>();
        for (Path base : own == null ? List.of(root) : List.of(own, root)) {
            Path home = base.resolve(folder);
            if (!Files.isDirectory(home)) { continue; }
            try (DirectoryStream<Path> entries = Files.newDirectoryStream(home)) {
                for (Path entry : entries) {
                    String fileName = trimSeparator(entry.getFileName().toString());
                    if (Files.isRegularFile(entry) && fileName.endsWith("." + ext)) { out.add(fileName); }
                }
            }
            catch (IOException ex) { ContentLog.LOGGER.error("Pack '{}': could not list {}", name, folder, ex); }
        }
        return new ArrayList<>(out);
    }

    @Nullable public Path packFile(String fileName) {
        if (memory != null) { return null; }
        Path versioned = own == null ? null : own.resolve(fileName);
        if (versioned != null && Files.isRegularFile(versioned)) { return versioned; }
        Path file = root.resolve(fileName);
        return Files.isRegularFile(file) ? file : null;
    }

    @Nullable public String readPackFile(String fileName) throws IOException {
        Path file = packFile(fileName);
        return file == null ? null : Files.readString(file);
    }

    public void close() throws IOException {
        if (ported != null) { ported.closing(); }
        if (owned != null) { owned.close(); }
    }
}
