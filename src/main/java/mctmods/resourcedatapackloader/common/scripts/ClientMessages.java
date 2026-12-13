package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.MessageAccepts;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.common.util.PressCooldown;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.server.level.ServerPlayer;

public final class ClientMessages {
    public static final int MAX_NAME = 96;
    public static final int MAX_JSON = 2048;
    private static final int MAX_TOLD = 256;
    private static final String NO_ENTRY = "no entry";
    private static final String NOT_ACCEPTED = "not accepted";
    private static final String MALFORMED = "malformed";
    private static final Set<String> TOLD = ConcurrentHashMap.newKeySet();

    private ClientMessages() {}

    static void clear() { TOLD.clear(); }

    public static void receive(ServerPlayer player, String name, String json) {
        if (name.length() > MAX_NAME || json.getBytes(StandardCharsets.UTF_8).length > MAX_JSON) {
            drop(player, name, MALFORMED);
            return;
        }
        List<ScriptEventDef> entries = fromClient(name);
        if (entries.isEmpty()) {
            drop(player, name, NO_ENTRY);
            return;
        }
        Map<String, Object> values = parse(json);
        if (values == null) {
            drop(player, name, MALFORMED);
            return;
        }
        List<ScriptEventDef> accepting = new ArrayList<>();
        for (ScriptEventDef entry : entries) {
            MessageAccepts accepts = entry.accepts();
            if (accepts != null && accepts.check(values)) { accepting.add(entry); }
        }
        if (accepting.isEmpty()) {
            drop(player, name, NOT_ACCEPTED);
            return;
        }
        List<ScriptEventDef> ready = new ArrayList<>();
        for (ScriptEventDef entry : accepting) {
            if (!PressCooldown.cooling(player, "msg:" + name + "@" + entry.id(), entry.every())) { ready.add(entry); }
        }
        if (!ready.isEmpty()) { ScriptEvents.fireMessage(player, ready, values); }
    }

    private static List<ScriptEventDef> fromClient(String name) {
        List<ScriptEventDef> found = new ArrayList<>();
        for (ScriptEventDef entry : ScriptEvents.entries(ScriptEventDef.PACK_PREFIX + name)) {
            if (entry.fromClient()) { found.add(entry); }
        }
        return found;
    }

    @Nullable private static Map<String, Object> parse(String json) {
        JsonElement root;
        try { root = JsonParser.parseString(json); }
        catch (JsonParseException ex) { return null; }
        if (!root.isJsonObject()) { return null; }
        Map<String, Object> values = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : root.getAsJsonObject().entrySet()) {
            Object value = entry.getValue().isJsonPrimitive() ? MessageAccepts.plain(entry.getValue().getAsJsonPrimitive()) : null;
            if (value == null) { return null; }
            values.put(entry.getKey(), value);
        }
        return values;
    }

    private static void drop(ServerPlayer player, String name, String reason) {
        if (TOLD.size() >= MAX_TOLD) { return; }
        String shown = name.length() > MAX_NAME ? name.substring(0, MAX_NAME) : name;
        ContentLog.LOGGER.errorOnce(TOLD, reason + " " + shown, "Client message '{}' from {} dropped: {}", shown, player.getGameProfile().getName(), reason);
    }
}
