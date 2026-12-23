package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.common.pack.io.port.Port;
import mctmods.resourcedatapackloader.common.pack.io.port.Ported;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.RDPLPack;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.server.packs.PackType;

final class GeneratorPort {
    private GeneratorPort() {}

    static String relocated(String path, @Nullable Ported ported) {
        String[] parts = path.split("/", 3);
        if (ported == null || parts.length < 3 || !RDPLPack.ASSETS.equals(parts[0])) { return path; }
        Port.Mapped mapped = Port.map(parts[2]);
        return RDPLPack.key(mapped.type(), parts[1], mapped.path());
    }

    static Map<String, String> outputs(GeneratorFile file, String path, String text) {
        Ported ported = file.layout();
        String[] parts = path.split("/", 3);
        if (ported == null || parts.length < 3 || !RDPLPack.ASSETS.equals(parts[0])) { return Map.of(path, text); }
        String namespace = parts[1];
        Port.Mapped mapped = Port.map(parts[2]);
        if (mapped.kind() == Port.Kind.DROPPED || mapped.kind() == Port.Kind.OREDICT) {
            ContentLog.LOGGER.warn("Generator {} of the 1.12.2 pack '{}' writes {}, which a generator cannot write on this version, dropping the file", file.id(), file.pack(), path);
            return Map.of();
        }
        if (mapped.kind() == Port.Kind.BLOCKSTATE) { return blockstate(file, ported, namespace, parts[2], text); }
        if (ported.modelsGenerated(namespace, parts[2])) {
            ContentLog.LOGGER.info("Generated file {} dropped: the block's models are generated", path);
            return Map.of();
        }
        String converted = ported.convert(mapped.kind(), text, namespace, mapped.path());
        Map<String, String> found = new LinkedHashMap<>();
        for (String target : ported.overrideTargets(mapped.path())) { found.put(RDPLPack.key(mapped.type(), namespace, target), converted); }
        return found;
    }

    private static Map<String, String> blockstate(GeneratorFile file, Ported ported, String namespace, String path, String text) {
        try {
            Map<String, JsonObject> made = ported.generatedBanner(namespace, path, JsonParser.parseString(text).getAsJsonObject());
            if (made == null) {
                ContentLog.LOGGER.info("Generated file {} of {} dropped: the block's blockstate and models are generated", path, namespace);
                return Map.of();
            }
            Map<String, String> found = new LinkedHashMap<>();
            made.forEach((to, json) -> found.put(RDPLPack.key(PackType.CLIENT_RESOURCES, namespace, to), Ported.GSON.toJson(json)));
            return found;
        }
        catch (RuntimeException broken) {
            ContentLog.LOGGER.error("Generator {} wrote a blockstate {}{}{} which is not a json object it can convert, dropping the file", file.id(), namespace, ":", PackManager.stripJson(path, "blockstates/".length()));
            return Map.of();
        }
    }
}
