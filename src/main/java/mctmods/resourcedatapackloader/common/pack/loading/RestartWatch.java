package mctmods.resourcedatapackloader.common.pack.loading;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;
import javax.annotation.Nullable;

public final class RestartWatch {
    private static final List<Watch> WATCHES = Collections.unmodifiableList(Arrays.asList(
            new Watch("entity type", "entity types cannot be re-registered", Collections.singletonList(PackManager.ENTITIES), RestartWatch::entityType),
            new Watch("container definition", "containers are registered once", Arrays.asList(PackManager.BLOCKS, PackManager.ITEMS), RestartWatch::container)));
    private static final Map<String, String> LOADED = new HashMap<>();
    private static boolean taken;

    private RestartWatch() {}

    public static void snapshot() {
        if (taken) { return; }
        taken = true;
        for (Watch watch : WATCHES) { watch.each(LOADED::put); }
    }

    public static void warnChanged() {
        if (!taken) { return; }
        for (Watch watch : WATCHES) {
            Set<String> seen = new HashSet<>();
            watch.each((id, text) -> {
                seen.add(id);
                String before = LOADED.get(id);
                if (before == null) { ContentLog.LOGGER.warn("The {} {} was added since load; {}, restart to apply it", watch.label, id, watch.reason); }
                else if (!before.equals(text)) { ContentLog.LOGGER.warn("The {} {} changed since load; {}, restart to apply it", watch.label, id, watch.reason); }
            });
            for (String id : LOADED.keySet()) {
                if (watch.owns(id) && !seen.contains(id)) { ContentLog.LOGGER.warn("The {} {} was removed since load; {}, restart to drop it", watch.label, id, watch.reason); }
            }
        }
    }

    @Nullable private static String entityType(JsonObject json) {
        JsonElement kind = json.get("kind");
        return kind != null && kind.isJsonPrimitive() && !kind.getAsString().isEmpty() ? json.toString() : null;
    }

    @Nullable private static String container(JsonObject json) {
        JsonElement held = json.get("container");
        return held != null && held.isJsonObject() ? held.toString() : null;
    }

    private static final class Watch {
        final String label;
        final String reason;
        final List<String> folders;
        final Function<JsonObject, String> slice;

        Watch(String label, String reason, List<String> folders, Function<JsonObject, String> slice) {
            this.label = label;
            this.reason = reason;
            this.folders = folders;
            this.slice = slice;
        }

        boolean owns(String id) {
            for (String folder : folders) { if (id.startsWith(folder + "/")) { return true; } }
            return false;
        }

        void each(BiConsumer<String, String> sink) {
            for (String folder : folders) {
                PackManager.get().forEach(folder, PackManager.JSON, (namespace, path, contents) -> {
                    String text = sliced(contents);
                    if (text != null) { sink.accept(folder + "/" + namespace + ":" + path, text); }
                });
            }
        }

        @Nullable private String sliced(String contents) {
            try {
                JsonElement root = Json.parse(contents);
                return root.isJsonObject() ? slice.apply(root.getAsJsonObject()) : null;
            }
            catch (JsonParseException malformed) { return null; }
        }
    }
}
