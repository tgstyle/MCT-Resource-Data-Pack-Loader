package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.core.util.PackMarks;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public final class GeneratorFiles {
    @Nullable private static List<GeneratorFile> cached;

    private GeneratorFiles() {}

    public static synchronized void reset() { cached = null; }

    public static synchronized List<GeneratorFile> read() {
        if (cached == null) { cached = parsed(); }
        return cached;
    }

    private static List<GeneratorFile> parsed() {
        Map<ResourceLocation, JsonObject> held = new LinkedHashMap<>();
        Map<ResourceLocation, String> sources = new HashMap<>();
        Json.eachObject(PackManager.FOR_EACH, "generator file", (key, json) -> {
            held.put(key, json);
            sources.put(key, PackMarks.current());
        });
        List<GeneratorFile> files = new ArrayList<>();
        for (Map.Entry<ResourceLocation, JsonObject> entry : held.entrySet()) {
            if (!ContentRegistry.available(entry.getValue(), entry.getKey())) { continue; }
            GeneratorFile file = GeneratorFile.parse(entry.getKey(), entry.getValue(), sources.get(entry.getKey()));
            if (file != null) { files.add(file); }
        }
        return Collections.unmodifiableList(files);
    }
}
