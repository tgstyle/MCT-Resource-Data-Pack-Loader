package mctmods.resourcedatapackloader.common.command.custom;

import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.List;

public record ClientCommandActions(List<String> show, List<String> hide, String sound, float volume, float pitch) {
    static final List<String> KEYS = List.of("show", "hide", "sound", "volume", "pitch");

    static ClientCommandActions read(JsonObject json) { return new ClientCommandActions(Json.names(json, "show"), Json.names(json, "hide"), Json.text(json, "sound", ""), Json.getFloat(json, "volume", 1.0F), Json.getFloat(json, "pitch", 1.0F)); }

    static boolean present(JsonObject json) { return KEYS.stream().anyMatch(json::has); }

    boolean idle() { return show.isEmpty() && hide.isEmpty() && sound.isEmpty(); }
}
