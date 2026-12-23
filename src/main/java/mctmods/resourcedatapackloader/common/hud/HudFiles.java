package mctmods.resourcedatapackloader.common.hud;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.util.ResourceLocation;

public final class HudFiles {
    public static final List<String> ANCHORS = Collections.unmodifiableList(Arrays.asList("top_left", "top", "top_right", "left", "center", "right", "bottom_left", "bottom", "bottom_right"));
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("requires", "anchor", "offset", "show", "parts"));
    private static final List<HudDef> DEFS = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private HudFiles() {}

    public static synchronized List<HudDef> all() {
        if (GENERATION.stale()) {
            if (Config.content.vanillaClients) { DEFS.clear(); }
            else { PackGeneration.reload(DEFS, PackManager.HUD, "HUD file", "hud", "HUD element(s)", HudFiles::read); }
        }
        return DEFS;
    }

    public static boolean anyWhen(Predicate<CardWhen> test) {
        for (HudDef def : all()) {
            if (def.show.when != null && test.test(def.show.when)) { return true; }
        }
        return false;
    }

    public static boolean needsStages() {
        for (HudDef def : all()) {
            if (def.show.needsStages()) { return true; }
        }
        return false;
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String anchor = Json.getLowerString(json, "anchor", "top_left");
        if (!ANCHORS.contains(anchor)) {
            ContentLog.LOGGER.error("HUD file {} has the anchor '{}', which is not one of {}, ignoring it", key, anchor, ANCHORS);
            return;
        }
        JsonArray offset = Json.getJsonArray(json, "offset", new JsonArray());
        if (offset.size() != 0 && offset.size() != 2) {
            ContentLog.LOGGER.error("HUD file {} has an offset that is not two numbers, ignoring it", key);
            return;
        }
        List<HudPart> parts = new ArrayList<>();
        for (JsonObject each : Json.objectsOrSkip(Json.getJsonArray(json, "parts", new JsonArray()), "A part in {} is not an object, skipping it", key)) {
            HudPart part = HudPart.read(key, each);
            if (part != null) { parts.add(part); }
        }
        if (parts.isEmpty()) {
            ContentLog.LOGGER.error("HUD file {} has no usable parts, ignoring it", key);
            return;
        }
        int x = offset.size() == 2 ? offset.get(0).getAsInt() : 0;
        int y = offset.size() == 2 ? offset.get(1).getAsInt() : 0;
        DEFS.add(new HudDef(key.toString(), anchor, x, y, json.has("show") ? HudShow.read(key, Json.object(json, "show")) : HudShow.ALWAYS, parts));
    }
}
