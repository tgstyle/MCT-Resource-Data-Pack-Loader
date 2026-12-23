package mctmods.resourcedatapackloader.common.pack.loading;

import mctmods.resourcedatapackloader.common.generators.GeneratorFiles;
import mctmods.resourcedatapackloader.common.generators.GeneratorStore;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.server.packs.PackType;

public final class GeneratorPack {
    public static final String NAME = "rdpl_generated";

    private static Map<String, String> installed = Collections.emptyMap();

    private GeneratorPack() {}

    static void install(List<RDPLPack> packs) {
        GeneratorFiles.reset();
        replace(packs, kept(packs));
    }

    static boolean refresh(List<RDPLPack> packs) {
        Map<String, String> kept = kept(packs);
        if (kept.equals(installed)) { return false; }
        replace(packs, kept);
        return true;
    }

    private static void replace(List<RDPLPack> packs, Map<String, String> kept) {
        packs.removeIf(pack -> NAME.equals(pack.getName()));
        installed = kept;
        if (!kept.isEmpty()) { packs.addFirst(RDPLPack.generated(kept, sources(kept))); }
    }

    private static Map<String, String> sources(Map<String, String> kept) {
        Map<String, String> sources = new HashMap<>();
        for (String path : kept.keySet()) {
            String source = GeneratorStore.source(path);
            if (source != null) { sources.put(path, source); }
        }
        return sources;
    }

    private static Map<String, String> kept(List<RDPLPack> packs) {
        Map<String, String> all = GeneratorStore.installable();
        if (all.isEmpty()) { return Collections.emptyMap(); }
        Set<String> held = new HashSet<>();
        for (RDPLPack pack : packs) {
            if (NAME.equals(pack.getName())) { continue; }
            for (PackType type : PackType.values()) {
                for (String namespace : pack.getNamespaces(type)) {
                    for (String path : pack.getPaths(type, namespace)) { held.add(RDPLPack.key(type, namespace, path).toLowerCase(Locale.ROOT)); }
                }
            }
        }
        Map<String, String> kept = new LinkedHashMap<>();
        for (Map.Entry<String, String> file : all.entrySet()) {
            if (held.contains(file.getKey().toLowerCase(Locale.ROOT))) { ContentLog.LOGGER.info("Generated file {} dropped: a hand-shipped file wins", file.getKey()); }
            else { kept.put(file.getKey(), file.getValue()); }
        }
        return kept;
    }
}
