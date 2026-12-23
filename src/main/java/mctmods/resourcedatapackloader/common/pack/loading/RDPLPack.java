package mctmods.resourcedatapackloader.common.pack.loading;

import mctmods.resourcedatapackloader.common.pack.io.port.Port;
import mctmods.resourcedatapackloader.common.pack.io.port.Ported;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.PackMarks;
import mctmods.resourcedatapackloader.core.util.json.Json;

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
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.annotation.Nullable;
import org.apache.commons.io.IOUtils;

public final class RDPLPack {
    public static final String ASSETS = "assets";

    static String id(String namespace, String path) { return namespace + ":" + path; }

    private final String name;
    private final int priority;
    private final boolean overriding;
    private final Path root;
    @Nullable private final Path own;
    private final boolean modernRoot;
    @Nullable private final FileSystem owned;
    @Nullable private final Path archiveFile;
    @Nullable private final Set<String> ownedNamespaces;
    @Nullable private final Ported ported;
    private final PackPaths places;
    private final Map<String, Set<String>> index = new TreeMap<>();
    private final Set<String> fromOwn = new HashSet<>();
    @Nullable private final Map<String, byte[]> memory;
    private final Map<String, String> marks;
    private int fileCount;
    @Nullable private ZipFile archive;
    private boolean archiveTried;
    @Nullable private Ported layout;

    RDPLPack(String name, int priority, boolean overriding, Path root, @Nullable FileSystem owned, @Nullable Path archiveFile) { this(name, priority, overriding, root, owned, archiveFile, null); }

    RDPLPack(String name, int priority, boolean overriding, Path root, @Nullable FileSystem owned, @Nullable Path archiveFile, @Nullable Set<String> ownedNamespaces) {
        this.places = new PackPaths(name);
        this.memory = null;
        this.marks = Collections.emptyMap();
        this.name = name;
        this.priority = priority;
        this.overriding = overriding;
        this.root = root;
        this.owned = owned;
        this.archiveFile = archiveFile;
        this.ownedNamespaces = ownedNamespaces;
        this.own = ownedNamespaces == null && owned != null ? PackVersions.home(root) : null;
        boolean modern = ownedNamespaces == null && Port.modern(root);
        this.modernRoot = own != null && modern;
        this.ported = own == null && modern ? new Ported(name, root, places) : null;
        if (ported == null) { buildIndex(); }
        else { buildPortedIndex(ported); }
    }

    private RDPLPack(String name, Map<String, byte[]> bytes, Map<String, String> marks) {
        Map<String, byte[]> memory = new TreeMap<>(bytes);
        this.places = new PackPaths(name);
        this.memory = memory;
        this.marks = marks;
        this.name = name;
        this.priority = -1;
        this.overriding = false;
        this.root = Paths.get("");
        this.own = null;
        this.modernRoot = false;
        this.owned = null;
        this.archiveFile = null;
        this.ownedNamespaces = null;
        this.ported = null;
        this.fileCount = memory.size();
        for (String key : memory.keySet()) { index.computeIfAbsent(key.substring(0, key.indexOf('/')), k -> new LinkedHashSet<>()).add(key.substring(key.indexOf('/') + 1)); }
    }

    public static RDPLPack generated(String name, Map<String, String> files, Map<String, String> marks) {
        Map<String, byte[]> bytes = new TreeMap<>();
        for (Map.Entry<String, String> file : files.entrySet()) { bytes.put(file.getKey().substring(ASSETS.length() + 1), file.getValue().getBytes(StandardCharsets.UTF_8)); }
        return new RDPLPack(name, bytes, marks);
    }

    @Nullable public Ported ported() { return ported; }

    @Nullable public synchronized Ported layout() {
        if (!modernRoot) { return ported; }
        if (layout == null) {
            layout = new Ported(name, root, places);
            layout.build(realPaths(root.resolve(ASSETS), new PackPaths(name)), realPaths(root.resolve(Port.DATA), places));
            layout.quiet();
        }
        return layout;
    }

    public boolean isFromMod() { return ownedNamespaces != null; }

    public String getName() { return name; }

    public int getPriority() { return priority; }

    public boolean isOverriding() { return overriding; }

    public Set<String> getNamespaces() { return Collections.unmodifiableSet(index.keySet()); }

    public Set<String> getPaths(String namespace) { return index.getOrDefault(namespace, Collections.emptySet()); }

    public int getFileCount() { return fileCount; }

    private void buildIndex() {
        if (own != null) { indexHome(own, true); }
        indexHome(root, false);
    }

    private void indexHome(Path base, boolean versioned) {
        Path assets = base.resolve(ASSETS);
        if (!Files.isDirectory(assets)) { return; }
        try {
            for (Map.Entry<String, List<Path>> held : PackPaths.namespaces(assets).entrySet()) {
                if (ownsNamespace(held.getKey())) { indexNamespace(held.getKey(), held.getValue(), assets.resolve(held.getKey()), versioned); }
            }
        }
        catch (IOException | UncheckedIOException ex) {
            ContentLog.LOGGER.error("Pack '{}': could not list namespaces", name, ex);
        }
    }

    private void buildPortedIndex(Ported port) {
        Map<String, List<String>> assets = realPaths(root.resolve(ASSETS), places);
        Map<String, List<String>> data = realPaths(root.resolve(Port.DATA), places);
        for (Map.Entry<String, Set<String>> namespace : port.build(assets, data).entrySet()) {
            if (namespace.getValue().isEmpty()) { continue; }
            index.put(namespace.getKey(), namespace.getValue());
            fileCount += namespace.getValue().size();
        }
        port.report();
    }

    private Map<String, List<String>> realPaths(Path home, PackPaths walked) {
        Map<String, List<String>> out = new TreeMap<>();
        if (!Files.isDirectory(home)) { return out; }
        try {
            for (Map.Entry<String, List<Path>> held : PackPaths.namespaces(home).entrySet()) {
                List<String> paths = walked.walk(held.getValue(), home.resolve(held.getKey()));
                Collections.sort(paths);
                out.put(held.getKey(), paths);
            }
        }
        catch (IOException | UncheckedIOException ex) { ContentLog.LOGGER.error("Pack '{}': could not index {}", name, home, ex); }
        return out;
    }

    private boolean ownsNamespace(String namespace) {
        if (ownedNamespaces == null) { return true; }
        if (ownedNamespaces.contains(namespace)) { return true; }
        ContentLog.LOGGER.warn("Mod pack '{}' ships files under the namespace '{}', which it does not declare in its mcmod.info, so they are ignored. A mod may only supply content for its own namespace; anything else belongs in a pack under the pack folder", name, namespace);
        return false;
    }

    private void indexNamespace(String namespace, List<Path> dirs, Path home, boolean versioned) {
        Set<String> paths = new LinkedHashSet<>();
        boolean carriedOnly = modernRoot && !versioned;
        int nested = 0;
        try {
            for (String path : places.walk(dirs, home)) {
                if (path.startsWith(PackManager.ROOT_DIRECTORY + "/")) { nested++; }
                else if (!carriedOnly || Port.unchanged(path)) { paths.add(path); }
            }
        }
        catch (IOException | UncheckedIOException ex) {
            ContentLog.LOGGER.error("Pack '{}': could not index namespace {}", name, namespace, ex);
            return;
        }
        if (nested > 0) { ContentLog.LOGGER.warn("Pack '{}': {} file(s) under '{}/{}/' are ignored. Nothing reads a '{}' folder inside a namespace; content folders sit directly under the namespace", name, nested, namespace, PackManager.ROOT_DIRECTORY, PackManager.ROOT_DIRECTORY); }
        if (paths.isEmpty()) { return; }
        Set<String> held = index.computeIfAbsent(namespace, k -> new LinkedHashSet<>());
        for (String path : paths) {
            if (!held.add(path)) { continue; }
            fileCount++;
            if (versioned) { fromOwn.add(namespace + "/" + path); }
        }
    }

    private Path locate(String namespace, String path) { return places.real((own != null && fromOwn.contains(namespace + "/" + path) ? own : root).resolve(ASSETS).resolve(namespace).resolve(path)); }

    @SuppressWarnings("resource") public InputStream open(String namespace, String path) throws IOException {
        if (memory != null) {
            byte[] held = memory.get(namespace + "/" + path);
            if (held == null) { throw new FileNotFoundException(id(namespace, path)); }
            return new ByteArrayInputStream(held);
        }
        if (ported != null) {
            InputStream converted = ported.open(namespace, path);
            if (converted == null) { throw new FileNotFoundException(id(namespace, path)); }
            return converted;
        }
        Path located = locate(namespace, path);
        ZipFile zip = archive();
        if (zip == null) { return Files.newInputStream(located); }
        String inside = located.toString();
        ZipEntry entry = zip.getEntry(inside.startsWith("/") ? inside.substring(1) : inside);
        if (entry == null) { throw new FileNotFoundException(id(namespace, path)); }
        return zip.getInputStream(entry);
    }

    public String read(String namespace, String path) throws IOException {
        try (InputStream stream = open(namespace, path)) { return new String(IOUtils.toByteArray(stream), StandardCharsets.UTF_8); }
    }

    @Nullable private synchronized ZipFile archive() {
        if (owned == null || archiveFile == null || archiveTried) { return archive; }
        archiveTried = true;
        try { archive = new ZipFile(archiveFile.toFile()); }
        catch (IOException | RuntimeException unopened) { ContentLog.LOGGER.warn("Pack '{}' could not be reopened as a plain zip, so its files are read through the interruptible channel", name, unopened); }
        return archive;
    }

    public List<String> packFiles(String folder, String ext) {
        Set<String> out = new LinkedHashSet<>();
        if (memory != null) { return new ArrayList<>(out); }
        for (Path base : own == null ? Collections.singletonList(root) : Arrays.asList(own, root)) {
            Path home = base.resolve(folder);
            if (!Files.isDirectory(home)) { continue; }
            try (DirectoryStream<Path> entries = Files.newDirectoryStream(home)) {
                for (Path entry : entries) {
                    String name = entry.getFileName().toString();
                    if (name.endsWith("/")) { name = name.substring(0, name.length() - 1); }
                    if (Files.isRegularFile(entry) && name.endsWith("." + ext)) { out.add(name); }
                }
            }
            catch (IOException ex) { ContentLog.LOGGER.error("Pack '{}': could not list {}", this.name, folder, ex); }
        }
        return new ArrayList<>(out);
    }

    @Nullable private Path packFile(String fileName) {
        if (memory != null) { return null; }
        Path versioned = own == null ? null : own.resolve(fileName);
        if (versioned != null && Files.isRegularFile(versioned)) { return versioned; }
        Path file = root.resolve(fileName);
        return Files.isRegularFile(file) ? file : null;
    }

    @Nullable public String readPackFile(String fileName) throws IOException {
        Path file = packFile(fileName);
        return file == null ? null : Json.readText(file);
    }

    @Nullable public InputStream openPackFile(String fileName) throws IOException {
        Path file = packFile(fileName);
        return file == null ? null : Files.newInputStream(file);
    }

    public void forEach(String type, String ext, IPackConsumer consumer) {
        String prefix = type + "/";
        String suffix = "." + ext;
        for (Map.Entry<String, Set<String>> entry : index.entrySet()) {
            String namespace = entry.getKey();
            for (String path : entry.getValue()) {
                if (!path.startsWith(prefix) || !path.endsWith(suffix)) { continue; }
                String id = path.substring(prefix.length(), path.length() - suffix.length());
                try {
                    String contents = read(namespace, path);
                    PackMarks.during(marks.getOrDefault(namespace + "/" + path, name), () -> consumer.accept(namespace, id, contents));
                }
                catch (IOException ex) { ContentLog.LOGGER.error("Pack '{}': could not read {}", name, id(namespace, path), ex); }
            }
        }
    }

    public int count(String type, String ext) { return files(type, ext).size(); }

    public List<String> files(String type, String ext) {
        String prefix = type + "/";
        String suffix = "." + ext;
        List<String> names = new ArrayList<>();
        for (Map.Entry<String, Set<String>> entry : index.entrySet()) {
            for (String path : entry.getValue()) {
                if (path.startsWith(prefix) && path.endsWith(suffix)) { names.add(id(entry.getKey(), path.substring(prefix.length(), path.length() - suffix.length()))); }
            }
        }
        Collections.sort(names);
        return names;
    }

    public synchronized void close() throws IOException {
        if (ported != null) { ported.closing(); }
        ZipFile closing = archive;
        archive = null;
        archiveTried = false;
        try { if (closing != null) { closing.close(); } }
        finally { if (owned != null) { owned.close(); } }
    }
}
