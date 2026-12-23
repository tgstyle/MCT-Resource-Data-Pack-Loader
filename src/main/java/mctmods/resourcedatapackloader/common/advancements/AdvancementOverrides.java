package mctmods.resourcedatapackloader.common.advancements;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonParseException;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementManager;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;

public final class AdvancementOverrides {
    private static final Map<ResourceLocation, String> CACHE = new LinkedHashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static boolean quiet;

    private AdvancementOverrides() {}

    public static void apply(Map<ResourceLocation, Advancement.Builder> map) {
        PackManager manager = PackManager.get();
        if (manager.isEmpty()) { return; }
        if (GENERATION.stale()) {
            quiet = false;
            CACHE.clear();
            manager.forEach(PackManager.ADVANCEMENTS, PackManager.JSON, (namespace, path, contents) -> LastWins.put(CACHE, "Advancement override", new ResourceLocation(namespace, path), contents));
        }
        int applied = 0;
        for (Map.Entry<ResourceLocation, String> entry : CACHE.entrySet()) {
            if (map.containsKey(entry.getKey())) { continue; }
            Advancement.Builder builder = parse(entry.getKey(), entry.getValue());
            if (builder == null) { continue; }
            map.put(entry.getKey(), builder);
            applied++;
        }
        if (!quiet && applied > 0) { ContentLog.LOGGER.debug("Applied {} advancement override(s)", applied); }
        quiet = true;
    }

    @Nullable private static Advancement.Builder parse(ResourceLocation id, String contents) {
        try {
            Advancement.Builder builder = Json.within("advancement", id, () -> JsonUtils.gsonDeserialize(AdvancementManager.GSON, contents, Advancement.Builder.class));
            if (builder == null && !quiet) { ContentLog.LOGGER.error("Advancement {} is empty or null, leaving the built-in one in place", id); }
            return builder;
        }
        catch (IllegalArgumentException | JsonParseException ex) {
            if (!quiet) {
                ContentLog.LOGGER.error("Parsing error in advancement {}, leaving the built-in one in place: {}", id, ex.getMessage());
                ContentLog.LOGGER.debug("Advancement {} could not be parsed", id, ex);
            }
            return null;
        }
    }
}
