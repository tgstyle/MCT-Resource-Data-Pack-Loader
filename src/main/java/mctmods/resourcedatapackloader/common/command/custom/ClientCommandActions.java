package mctmods.resourcedatapackloader.common.command.custom;

import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class ClientCommandActions {
    static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("show", "hide", "sound", "volume", "pitch"));

    public final List<String> show;
    public final List<String> hide;
    public final String sound;
    public final float volume;
    public final float pitch;

    private ClientCommandActions(JsonObject json) {
        this.show = Standing.names(json, "show");
        this.hide = Standing.names(json, "hide");
        this.sound = Json.trimmed(json, "sound", "");
        this.volume = Json.getFloat(json, "volume", 1.0F);
        this.pitch = Json.getFloat(json, "pitch", 1.0F);
    }

    static ClientCommandActions read(JsonObject json) { return new ClientCommandActions(json); }

    static boolean present(JsonObject json) {
        for (String key : KEYS) {
            if (json.has(key)) { return true; }
        }
        return false;
    }

    boolean idle() { return show.isEmpty() && hide.isEmpty() && sound.isEmpty(); }
}
