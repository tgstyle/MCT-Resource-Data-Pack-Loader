package mctmods.resourcedatapackloader.common.pack.definitions.scripts;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public record ScriptHookDef(String className, @Nullable String field, String method) {
    private static final List<String> KEYS = List.of("class", "field", "method");

    public String key() { return className + "." + (field == null ? "" : field) + "#" + method; }

    @Nullable static ScriptHookDef read(ResourceLocation owner, JsonObject json) {
        Json.unknownKeys(json, "the hook", KEYS);
        String className = Json.text(json, "class", "");
        String method = Json.text(json, "method", "");
        if (className.isEmpty() || method.isEmpty()) {
            ContentLog.LOGGER.error("{}: a hook needs a class and a method, ignoring it", owner);
            return null;
        }
        String field = Json.text(json, "field", "");
        return new ScriptHookDef(className, field.isEmpty() ? null : field, method);
    }
}
