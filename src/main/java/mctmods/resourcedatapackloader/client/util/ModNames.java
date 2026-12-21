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
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.forgespi.language.IModInfo;

public final class ModNames {
    private static final List<String> KEYS = List.of("requires", "mod", "name", "description");
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<String, String[]> ORIGINAL = new HashMap<>();
    private static final Map<String, JsonObject> WANTED = new HashMap<>();
    private static final List<String> ROWS = new ArrayList<>();

    private ModNames() {}

    public static void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END && GENERATION.stale()) { apply(); }
    }

    private static void apply() {
        for (Map.Entry<String, String[]> each : ORIGINAL.entrySet()) {
            IModInfo info = info(each.getKey());
            if (info != null) { write(info, each.getValue()[0], each.getValue()[1]); }
        }
        ORIGINAL.clear();
        WANTED.clear();
        if (!Config.content.vanillaClients()) { PackGeneration.reload(ROWS, PackManager.MOD_NAMES, "mod name file", "mod_names", "mod name(s)", ModNames::read); }
        for (Map.Entry<String, JsonObject> each : WANTED.entrySet()) {
            IModInfo info = info(each.getKey());
            if (info == null) { continue; }
            ORIGINAL.put(each.getKey(), new String[] {info.getDisplayName(), info.getDescription()});
            JsonObject json = each.getValue();
            write(info, json.has("name") ? Json.getString(json, "name") : info.getDisplayName(), json.has("description") ? Json.getString(json, "description") : info.getDescription());
        }
    }

    @Nullable private static IModInfo info(String mod) { return ModList.get().getModContainerById(mod).map(ModContainer::getModInfo).orElse(null); }

    private static void write(IModInfo info, String name, String description) {
        try {
            Unsafes.set(info, "displayName", name);
            Unsafes.set(info, "description", description);
        } catch (IllegalStateException e) {
            ContentLog.LOGGER.error("Could not rename the mod '{}': {}", info.getModId(), e.getMessage());
        }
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
        for (String field : List.of("name", "description")) {
            if (!json.has(field)) { continue; }
            String value = Json.getString(json, field, "");
            if (value.trim().isEmpty()) { ContentLog.LOGGER.error("Mod name file {} has an empty {}, ignoring it", key, field); }
            else { kept.addProperty(field, value); }
        }
        if (kept.size() == 0) {
            ContentLog.LOGGER.error("Mod name file {} has no name or description, ignoring it", key);
            return;
        }
        if (info(mod) == null) {
            ContentLog.LOGGER.info("Mod name file {} names the mod '{}', which is not loaded, ignoring it", key, mod);
            return;
        }
        if (WANTED.put(mod, kept) != null) { ContentLog.LOGGER.info("Mod name file {} replaces an earlier file for the mod '{}'", key, mod); }
        else { ROWS.add(mod); }
    }
}
