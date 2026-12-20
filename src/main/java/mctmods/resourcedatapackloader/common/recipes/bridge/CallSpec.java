package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

public final class CallSpec {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("method", "new", "args", "then", "each"));
    private static final String REFRESH = "refresh";
    private final String target;
    private final boolean isNew;
    private final List<ArgSpec> args;
    private final List<CallSpec> then;
    @Nullable private final String each;

    private final boolean assigns;

    private CallSpec(String target, boolean isNew, List<ArgSpec> args, List<CallSpec> then, @Nullable String each) { this(target, isNew, args, then, each, false); }

    private CallSpec(String target, boolean isNew, List<ArgSpec> args, List<CallSpec> then, @Nullable String each, boolean assigns) {
        this.assigns = assigns;
        this.each = each;
        this.target = target;
        this.isNew = isNew;
        this.args = Collections.unmodifiableList(args);
        this.then = Collections.unmodifiableList(then);
    }

    static CallSpec constructing(String target, List<ArgSpec> args) { return new CallSpec(target, true, new ArrayList<>(args), new ArrayList<>(), null); }

    @Nullable private static CallSpec readAssign(String owner, JsonObject json) {
        String name = Json.text(json.get("set"));
        JsonElement args = json.get("args");
        if (name == null || name.trim().isEmpty() || json.has("method") || json.has("new") || json.has("then") || json.has("each") || args == null || !args.isJsonArray() || args.getAsJsonArray().size() != 1) {
            ContentLog.LOGGER.error("{}: a then with set needs a field name and exactly one argument, ignoring the bridge's then", owner);
            return null;
        }
        Json.unknownKeys(json, "then", Arrays.asList("set", "args"));
        ArgSpec arg = ArgSpec.read(owner, "then", 1, args.getAsJsonArray().get(0));
        return arg == null ? null : new CallSpec(name.trim(), false, Collections.singletonList(arg), new ArrayList<>(), null, true);
    }

    @Nullable public static CallSpec read(String owner, String part, JsonObject json) {
        if (json.has("set")) { return "then".equals(part) ? readAssign(owner, json) : null; }
        if (json.has("method") == json.has("new")) {
            ContentLog.LOGGER.error("{}: {} needs exactly one of method and new, ignoring it", owner, part);
            return null;
        }
        boolean isNew = json.has("new");
        String key = isNew ? "new" : "method";
        String target = Json.text(json.get(key));
        if (target == null || target.trim().isEmpty()) {
            Json.bad(owner + ": " + part, key, json.get(key), "a name");
            return null;
        }
        List<ArgSpec> args = new ArrayList<>();
        if (json.has("args")) {
            if (!json.get("args").isJsonArray()) {
                Json.bad(owner + ": " + part, "args", json.get("args"), "a list");
                return null;
            }
            JsonArray array = json.getAsJsonArray("args");
            for (int i = 0; i < array.size(); i++) {
                ArgSpec arg = ArgSpec.read(owner, part, i + 1, array.get(i));
                if (arg == null) { return null; }
                args.add(arg);
            }
        }
        List<CallSpec> then = new ArrayList<>();
        if (json.has("then")) {
            if (!json.get("then").isJsonArray()) {
                Json.bad(owner + ": " + part, "then", json.get("then"), "a list");
                return null;
            }
            for (JsonElement entry : json.getAsJsonArray("then")) {
                if (!entry.isJsonObject() || entry.getAsJsonObject().has("new") || !entry.getAsJsonObject().has("method") && !entry.getAsJsonObject().has("set")) {
                    ContentLog.LOGGER.error("{}: then needs a method, ignoring the bridge's {}", owner, part);
                    return null;
                }
                CallSpec call = read(owner, "then", entry.getAsJsonObject());
                if (call == null) { return null; }
                then.add(call);
            }
        }
        Json.unknownKeys(json, part, KEYS);
        String each = json.has("each") ? Json.text(json.get("each")) : null;
        boolean eachOk = !json.has("each") || REFRESH.equals(part) && !isNew && each != null && !each.trim().isEmpty() && then.isEmpty();
        if (!eachOk || !eachArgsFit(args, each != null)) {
            Json.bad(owner + ": " + part, "each", json.get("each"), "a path on a refresh method whose arguments are all name:each");
            return null;
        }
        return new CallSpec(target.trim(), isNew, args, then, each == null ? null : each.trim());
    }

    private static boolean eachArgsFit(List<ArgSpec> args, boolean each) {
        for (ArgSpec arg : args) {
            if ("each".equals(arg.kind()) != each) { return false; }
        }
        return true;
    }

    public boolean assigns() { return assigns; }

    @Nullable public String each() { return each; }

    public String target() { return target; }

    public boolean isNew() { return isNew; }

    public List<ArgSpec> args() { return args; }

    public List<CallSpec> then() { return then; }
}
