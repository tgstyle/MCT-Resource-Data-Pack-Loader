package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public final class GeneratorFiles {
    private GeneratorFiles() {}

    public static List<GeneratorFile> read() {
        Map<ResourceLocation, JsonObject> held = new LinkedHashMap<>();
        Json.eachObject(PackManager.FOR_EACH, "generator file", held::put);
        List<GeneratorFile> files = new ArrayList<>();
        for (Map.Entry<ResourceLocation, JsonObject> entry : held.entrySet()) {
            if (!ContentRegistry.available(entry.getValue(), entry.getKey())) { continue; }
            GeneratorFile file = GeneratorFile.parse(entry.getKey(), entry.getValue());
            if (file != null) { files.add(file); }
        }
        return files;
    }
}
