package mctmods.resourcedatapackloader.common.hud;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.clientevents.WhenReach;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.syncdata.DataCheck;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public record HudShow(List<DataCheck> data, List<String> stages, List<String> notStages, @Nullable ItemMatch holds, String screen, @Nullable CardWhen when) {
    public static final String SCREEN_NONE = "none";
    public static final String SCREEN_ANY = "any";
    private static final List<String> KEYS = List.of("synced", "above", "below", "is", "isNot", "atLeast", "atMost", "set", "data", "stage", "notStage", "holds", "screen", "when");
    private static final List<String> SYNCED_KEYS = List.of("above", "below", "is", "isNot", "atLeast", "atMost", "set");
    public static final HudShow ALWAYS = new HudShow(List.of(), List.of(), List.of(), null, "", null);

    public static HudShow read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "show", KEYS);
        List<DataCheck> data = new ArrayList<>();
        if (json.has("data")) { data.addAll(DataCheck.parse(json.get("data"), "A HUD element", "show", key)); }
        if (json.has("synced")) {
            JsonObject check = new JsonObject();
            check.addProperty("name", Json.text(json, "synced", ""));
            for (Map.Entry<String, JsonElement> each : json.entrySet()) {
                if (SYNCED_KEYS.contains(each.getKey())) { check.add(each.getKey(), each.getValue()); }
            }
            data.addAll(DataCheck.parse(check, "A HUD element", "show", key));
        }
        ItemMatch holds = json.has("holds") ? ItemMatch.parse(key, Json.text(json, "holds", "")) : null;
        if (json.has("holds") && holds == null) { ContentLog.LOGGER.error("A HUD element {} has a show holds that is not an item, ignoring it", key); }
        String screen = Json.getString(json, "screen", "").trim().toLowerCase(Locale.ROOT);
        CardWhen when = json.has("when") ? CardParser.when(Json.object(json, "when"), key, "A HUD element") : null;
        List<String> unreadable = when == null ? List.of() : WhenReach.serverOnly(when);
        if (!unreadable.isEmpty()) { ContentLog.LOGGER.error("A HUD element {} has show when keys {}, which are only testable on the server, ignoring those keys", key, unreadable); }
        return new HudShow(data, Json.names(json, "stage"), Json.names(json, "notStage"), holds, screen, when);
    }

    public boolean needsStages() { return !stages.isEmpty() || !notStages.isEmpty() || when != null && (!when.tag.isEmpty() || !when.noTag.isEmpty()); }
}
