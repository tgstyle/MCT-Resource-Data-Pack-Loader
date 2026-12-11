package mctmods.resourcedatapackloader.common.pack.definitions.scripts;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class ScriptHookDef {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("class", "field", "method"));

    public final String className;
    @Nullable public final String field;
    public final String method;

    private ScriptHookDef(String className, @Nullable String field, String method) {
        this.className = className;
        this.field = field;
        this.method = method;
    }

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
