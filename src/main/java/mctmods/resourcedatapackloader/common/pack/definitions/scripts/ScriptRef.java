package mctmods.resourcedatapackloader.common.pack.definitions.scripts;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class ScriptRef {
    public static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("script", "scriptFile", "args", "include"));
    public final String path;
    public final String inline;
    public final String namespace;
    @Nullable public final String args;
    public final List<ScriptRef> includes;
    private final String key;

    private ScriptRef(ResourceLocation owner, String path, String inline, @Nullable String args, List<ScriptRef> includes) {
        this.path = path;
        this.inline = inline;
        this.namespace = owner.getNamespace();
        this.args = args;
        this.includes = includes;
        this.key = path != null ? namespace + ":" + path : owner + "#" + Integer.toHexString(inline.hashCode());
    }

    public static ScriptRef read(ResourceLocation owner, JsonObject json) {
        String args = objectText(json);
        if (args == null && json.has("args")) { ContentLog.LOGGER.error("{}: args must be a JSON object, ignoring it", owner); }
        return build(owner, json, args);
    }

    public static ScriptRef readCommand(ResourceLocation owner, JsonObject json) { return build(owner, json, objectText(json)); }

    @Nullable private static String objectText(JsonObject json) { return json.has("args") && json.get("args").isJsonObject() ? json.get("args").toString() : null; }

    @Nullable private static ScriptRef build(ResourceLocation owner, JsonObject json, @Nullable String args) {
        boolean hasFile = json.has("scriptFile");
        boolean hasInline = json.has("script");
        if (!hasFile && !hasInline) return null;
        if (hasFile && hasInline) {
            ContentLog.LOGGER.error("{}: use either scriptFile or script, not both", owner);
            return null;
        }
        List<ScriptRef> includes = includes(owner, json);
        if (includes == null) { return null; }
        if (hasFile) {
            String path = Json.text(json, "scriptFile");
            if (badPath(path)) {
                ContentLog.LOGGER.error("{}: scriptFile '{}' must be under scripts/, end in .js and hold no '..'", owner, path);
                return null;
            }
            return new ScriptRef(owner, path, null, args, includes);
        }
        String inline = Json.text(json, "script");
        if (inline.isEmpty()) {
            ContentLog.LOGGER.error("{}: script is empty", owner);
            return null;
        }
        return new ScriptRef(owner, null, inline, args, includes);
    }

    private static boolean badPath(String path) { return !path.startsWith("scripts/") || !path.endsWith(".js") || path.contains(".."); }

    @Nullable private static List<ScriptRef> includes(ResourceLocation owner, JsonObject json) {
        if (!json.has("include")) { return Collections.emptyList(); }
        JsonElement value = json.get("include");
        List<JsonElement> listed = new ArrayList<>();
        if (value.isJsonArray()) { value.getAsJsonArray().forEach(listed::add); }
        else { listed.add(value); }
        List<ScriptRef> found = new ArrayList<>();
        for (JsonElement element : listed) {
            String path = Json.text(element);
            if (path == null || badPath(path)) {
                ContentLog.LOGGER.error("{}: include {} must be a file under scripts/, end in .js and hold no '..'", owner, element);
                return null;
            }
            found.add(new ScriptRef(owner, path, null, null, Collections.emptyList()));
        }
        return found;
    }

    public String key() {
        return key;
    }
}
