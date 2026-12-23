package mctmods.resourcedatapackloader.common.hud;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.clientevents.WhenReach;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.syncdata.DataCheck;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class HudShow {
    public static final String SCREEN_NONE = "none";
    public static final String SCREEN_ANY = "any";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("synced", "above", "below", "is", "isNot", "atLeast", "atMost", "set", "data", "stage", "notStage", "holds", "screen", "when"));
    private static final List<String> SYNCED_KEYS = Collections.unmodifiableList(Arrays.asList("above", "below", "is", "isNot", "atLeast", "atMost", "set"));
    public static final HudShow ALWAYS = new HudShow(Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, "", null);
    public final List<DataCheck> data;
    @Nullable public final CardWhen when;
    public final List<String> stages;
    public final List<String> notStages;
    @Nullable public final ItemMatch holds;
    public final String screen;

    private HudShow(List<DataCheck> data, List<String> stages, List<String> notStages, @Nullable ItemMatch holds, String screen, @Nullable CardWhen when) {
        this.when = when;
        this.data = data;
        this.stages = stages;
        this.notStages = notStages;
        this.holds = holds;
        this.screen = screen;
    }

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
        String screen = Json.getLowerString(json, "screen", "");
        CardWhen when = json.has("when") ? CardParser.when(Json.getJsonObject(json, "when"), key, "A HUD element") : null;
        List<String> unreadable = when == null ? Collections.emptyList() : WhenReach.serverOnly(when);
        if (!unreadable.isEmpty()) { ContentLog.LOGGER.error("A HUD element {} has show when keys {}, which are only testable on the server, ignoring those keys", key, unreadable); }
        return new HudShow(data, Standing.names(json, "stage"), Standing.names(json, "notStage"), holds, screen, when);
    }

    public boolean needsStages() { return !stages.isEmpty() || !notStages.isEmpty() || when != null && (!when.tag.isEmpty() || !when.noTag.isEmpty()); }
}
