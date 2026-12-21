package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Unsafes;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforgespi.language.IModInfo;

public final class ModNames {
    private static final List<String> KEYS = List.of("requires", "mod", "name", "description");
    private static final String NAME = "name";
    private static final String DESCRIPTION = "description";
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<String, String[]> ORIGINAL = new HashMap<>();
    private static final Map<String, JsonObject> WANTED = new HashMap<>();
    private static final List<String> ROWS = new ArrayList<>();

    private ModNames() {}

    public static void onTick(ClientTickEvent.Post ignoredEvent) {
        if (GENERATION.stale()) { apply(); }
    }

    private static void apply() {
        for (Map.Entry<String, String[]> each : ORIGINAL.entrySet()) {
            ModList.get().getModContainerById(each.getKey()).ifPresent(mod -> write(mod.getModInfo(), each.getValue()[0], each.getValue()[1]));
        }
        ORIGINAL.clear();
        WANTED.clear();
        if (!Config.content.vanillaClients()) { PackGeneration.reload(ROWS, PackManager.MOD_NAMES, "mod name file", "mod_names", "mod name(s)", ModNames::read); }
        for (Map.Entry<String, JsonObject> each : WANTED.entrySet()) {
            ModList.get().getModContainerById(each.getKey()).ifPresent(mod -> rename(mod.getModInfo(), each.getValue()));
        }
    }

    private static void rename(IModInfo info, JsonObject json) {
        ORIGINAL.put(info.getModId(), new String[] {info.getDisplayName(), info.getDescription()});
        write(info, json.has(NAME) ? Json.getString(json, NAME) : info.getDisplayName(), json.has(DESCRIPTION) ? Json.getString(json, DESCRIPTION) : info.getDescription());
    }

    private static void write(IModInfo info, String name, String description) {
        try {
            Unsafes.set(info, "displayName", name);
            Unsafes.set(info, "description", description);
        }
        catch (IllegalStateException ex) { ContentLog.LOGGER.error("Could not rename the mod '{}': {}", info.getModId(), ex.getMessage()); }
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String mod = Json.getLowerString(json, "mod", "");
        if (mod.isEmpty()) {
            ContentLog.LOGGER.error("Mod name file {} has no mod, ignoring it", key);
            return;
        }
        JsonObject kept = new JsonObject();
        for (String field : List.of(NAME, DESCRIPTION)) {
            if (!json.has(field)) { continue; }
            String value = Json.getString(json, field, "");
            if (value.isBlank()) { ContentLog.LOGGER.error("Mod name file {} has an empty {}, ignoring it", key, field); }
            else { kept.addProperty(field, value); }
        }
        if (kept.isEmpty()) {
            ContentLog.LOGGER.error("Mod name file {} has no name or description, ignoring it", key);
            return;
        }
        if (!ModList.get().isLoaded(mod)) {
            ContentLog.LOGGER.info("Mod name file {} names the mod '{}', which is not loaded, ignoring it", key, mod);
            return;
        }
        if (WANTED.put(mod, kept) != null) { ContentLog.LOGGER.info("Mod name file {} replaces an earlier file for the mod '{}'", key, mod); }
        else { ROWS.add(mod); }
    }
}
