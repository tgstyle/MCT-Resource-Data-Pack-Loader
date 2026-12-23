package mctmods.resourcedatapackloader.common.clientevents;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.hud.HudValue;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.EventFilter;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.scripts.ModEventPriority;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.math.Colors;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.EventPriority;

public final class ClientEventDef {
    public static final String CLIENT_LOGIN = "client_login";
    public static final String CLIENT_LOGOUT = "client_logout";
    public static final String CLIENT_TICK = "client_tick";
    public static final String CLIENT_START = "client_start";
    public static final String DEBUG_TEXT = "debug_text";
    public static final String BLOCK_HIGHLIGHT = "block_highlight";
    public static final String TOOLTIP = "tooltip";
    public static final String SCREEN_OPEN = "screen_open";
    public static final String SCREEN_CLOSE = "screen_close";
    public static final String KEY_PRESS = "key_press";
    public static final String HUD_DRAW = "hud_draw";
    public static final String CLIENT_EVENT = "client_event";
    public static final List<String> KINDS = List.of(CLIENT_LOGIN, CLIENT_LOGOUT, CLIENT_TICK, CLIENT_START, DEBUG_TEXT, BLOCK_HIGHLIGHT, TOOLTIP, SCREEN_OPEN, KEY_PRESS, HUD_DRAW, CLIENT_EVENT);
    private static final String FORGE_BUS = "forge";
    private static final List<String> KEYS = keys();
    private static final Set<String> DIMENSION = Set.of(EventFilter.DIMENSION);
    private static final Set<String> BLOCK = Set.of(EventFilter.DIMENSION, EventFilter.BLOCK, EventFilter.ITEM, EventFilter.FOOD);
    private static final Set<String> ITEM = Set.of(EventFilter.DIMENSION, EventFilter.ITEM, EventFilter.FOOD);

    public final String id;
    public final String kind;
    public final String key;
    public final int every;
    public final EventFilter filter;
    @Nullable public final CardWhen when;
    public final List<String> show;
    public final List<String> hide;
    public final String sound;
    public final float volume;
    public final float pitch;
    public final String line;
    public final HudValue lineValue;
    public final boolean right;
    public final boolean tints;
    public final int color;
    public final float red;
    public final float green;
    public final float blue;
    public final float alpha;
    @Nullable public final ScriptRef script;
    @Nullable public final String className;
    @Nullable public final String busName;
    public final boolean subclasses;
    public final EventPriority priority;

    private ClientEventDef(ResourceLocation key, String kind, JsonObject json, EventFilter filter, @Nullable CardWhen when, EventPriority priority) {
        this.priority = priority;
        boolean forge = CLIENT_EVENT.equals(kind);
        this.className = forge ? Json.text(json, "class", "") : null;
        this.busName = forge ? Json.text(json, "bus", FORGE_BUS) : null;
        this.subclasses = forge && Json.getBoolean(json, "subclasses", false);
        this.id = key.toString();
        this.kind = kind;
        this.script = ScriptRef.read(key, json);
        this.every = CLIENT_TICK.equals(kind) ? Json.number(json, "every", 20) : 1;
        this.filter = filter;
        this.when = when;
        this.show = Json.names(json, "show");
        this.hide = Json.names(json, "hide");
        this.sound = Json.text(json, "sound", "");
        this.volume = Json.getFloat(json, "volume", 1.0F);
        this.pitch = Json.getFloat(json, "pitch", 1.0F);
        this.line = Json.getString(json, "line", "");
        this.lineValue = HudValue.of(line);
        this.key = Json.text(json, "key", "");
        this.right = "right".equals(Json.getString(json, "side", "left").trim().toLowerCase(Locale.ROOT));
        this.tints = json.has("color");
        this.color = ContentParser.color(Json.getString(json, "color", "#000000"), key);
        this.red = Colors.red(color) / 255.0F;
        this.green = Colors.green(color) / 255.0F;
        this.blue = Colors.blue(color) / 255.0F;
        this.alpha = Json.getFloat(json, "alpha", 0.4F);
    }

    public boolean due(long time) { return ScriptEventDef.due(every, time); }

    public boolean idle() { return show.isEmpty() && hide.isEmpty() && sound.isEmpty() && line.isEmpty() && !tints && script == null; }

    private static List<String> keys() {
        List<String> keys = new ArrayList<>(List.of("requires", ScriptEventDef.KIND, "every", "filter", "when", "show", "hide", "sound", "volume", "pitch", "line", "side", "color", "alpha", "key", "class", "bus", "subclasses", ModEventPriority.KEY));
        keys.addAll(ScriptRef.KEYS);
        return List.copyOf(keys);
    }

    @Nullable public static ClientEventDef read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return null; }
        String kind = Json.text(json, ScriptEventDef.KIND, "");
        if (!KINDS.contains(kind)) {
            ContentLog.LOGGER.error("{}: unknown or missing client event '{}', ignoring it", key, kind);
            return null;
        }
        if (SCREEN_CLOSE.equals(kind)) {
            ContentLog.LOGGER.error("{}: screen_close is not available on this version yet, ignoring the entry", key);
            return null;
        }
        if (HUD_DRAW.equals(kind)) {
            ContentLog.LOGGER.error("{}: hud_draw is not a client event file; use a part {\"type\":\"script\",\"script\":...} in a HUD file, ignoring the entry", key);
            return null;
        }
        if (json.has("every") && !CLIENT_TICK.equals(kind)) { ContentLog.LOGGER.error("{}: every only counts for client_tick, ignoring it", key); }
        if (CLIENT_TICK.equals(kind) && Json.number(json, "every", 20) < 1) {
            ContentLog.LOGGER.error("{}: every must be at least 1, ignoring it", key);
            return null;
        }
        if (json.has("line") && !DEBUG_TEXT.equals(kind) || json.has("color") && !BLOCK_HIGHLIGHT.equals(kind)) {
            ContentLog.LOGGER.error("{}: line belongs to debug_text and color to block_highlight, ignoring the entry", key);
            return null;
        }
        if (json.has("key") != KEY_PRESS.equals(kind) || KEY_PRESS.equals(kind) && Json.text(json, "key", "").isEmpty()) {
            ContentLog.LOGGER.error("{}: key (the keybind id) is needed by key_press and belongs to it only, ignoring the entry", key);
            return null;
        }
        if (!CLIENT_EVENT.equals(kind) && (json.has("class") || json.has("bus") || json.has("subclasses"))) {
            ContentLog.LOGGER.error("{}: class, bus and subclasses belong to client_event only, ignoring the entry", key);
            return null;
        }
        if (CLIENT_EVENT.equals(kind) && !FORGE_BUS.equals(Json.text(json, "bus", FORGE_BUS))) {
            ContentLog.LOGGER.error("{}: the only client event bus is forge, ignoring the entry", key);
            return null;
        }
        Set<String> allowed = BLOCK_HIGHLIGHT.equals(kind) ? BLOCK : TOOLTIP.equals(kind) ? ITEM : DIMENSION;
        EventFilter filter = EventFilter.read(key, json.has("filter") ? Json.object(json, "filter") : null, kind, allowed);
        if (filter == null) { return null; }
        CardWhen when = json.has("when") ? CardParser.when(Json.object(json, "when"), key, ScriptEventDef.KIND) : null;
        List<String> unreadable = when == null ? List.of() : WhenReach.serverOnly(when);
        if (!unreadable.isEmpty()) {
            ContentLog.LOGGER.error("{}: when keys {} are only testable on the server, so a client event cannot use them; ignoring the entry", key, unreadable);
            return null;
        }
        if (when != null && when.script != null) {
            ContentLog.LOGGER.error("{}: a client event cannot use a when script, ignoring the entry", key);
            return null;
        }
        if (json.has(ModEventPriority.KEY) && !CLIENT_EVENT.equals(kind)) {
            ContentLog.LOGGER.error("{}: priority belongs to client_event only, ignoring the entry", key);
            return null;
        }
        EventPriority priority = ModEventPriority.read(key, json);
        if (priority == null) { return null; }
        ClientEventDef def = new ClientEventDef(key, kind, json, filter, when, priority);
        if (def.idle()) {
            ContentLog.LOGGER.error("{}: needs show, hide, sound, line, color or a script, ignoring it", key);
            return null;
        }
        return def;
    }
}
