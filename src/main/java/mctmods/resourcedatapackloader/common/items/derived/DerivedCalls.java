package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.core.rhino.RhinoException;
import mctmods.resourcedatapackloader.core.rhino.Undefined;
import mctmods.resourcedatapackloader.core.rhino.Wrapper;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.MemberNames;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.common.primitives.Primitives;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class DerivedCalls {
    private static final Map<String, Call[]> STORE = new HashMap<>();
    private static final Set<String> LOGGED = ConcurrentHashMap.newKeySet();
    private static final Object FAILED = new Object();

    private DerivedCalls() {}

    public record Call(Method method, ScriptRef script, String name) {}

    public static Map<Method, Call> plan(Class<?> base, Identifier key, JsonObject calls) {
        Map<Method, Call> planned = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : calls.entrySet()) {
            if (ItemOverrides.clientOnly(base, entry.getKey())) { continue; }
            Method method = MemberNames.method(base, entry.getKey());
            if (method == null) { continue; }
            if (planned.containsKey(method)) {
                ContentLog.LOGGER.error("Derived {} {} calls a script for {} twice, leaving the second out", DerivedLog.kind(key), key, entry.getKey());
                continue;
            }
            String problem = ItemOverrides.access(method, base);
            if (problem != null) {
                DerivedLog.skip(key, "calls a script for {}, which {}", entry.getKey(), problem);
                continue;
            }
            if (entry.getValue().isJsonObject()) { Json.unknownKeys(entry.getValue().getAsJsonObject(), "calls " + entry.getKey(), ScriptRef.KEYS); }
            ScriptRef script = entry.getValue().isJsonObject() ? ScriptRef.read(key, entry.getValue().getAsJsonObject()) : null;
            if (script == null) {
                DerivedLog.skip(key, "calls {} without a valid script or scriptFile", entry.getKey());
                continue;
            }
            planned.put(method, new Call(method, script, entry.getKey()));
        }
        return planned;
    }

    public static void put(String owner, Call[] calls) { STORE.put(owner, calls); }

    public static Object invoke(String owner, int slot, Object self, Object[] args) {
        Call[] calls = STORE.get(owner);
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (calls == null || slot < 0 || slot >= calls.length || calls[slot] == null || server == null || !server.isSameThread()) { return DerivedConstants.MISSING; }
        Call call = calls[slot];
        Object result = ScriptEngine.result(call.script(), bindings(server, self, args), FAILED);
        return convert(owner, call, result);
    }

    private static Map<String, Object> bindings(MinecraftServer server, Object self, Object[] args) {
        ServerLevel level = null;
        Player player = null;
        for (Object arg : args) {
            if (level == null && arg instanceof ServerLevel found) { level = found; }
            if (player == null && arg instanceof Player found) { player = found; }
        }
        Map<String, Object> bindings = ScriptEvents.bind(level == null ? server.overworld() : level, player);
        bindings.put("self", self);
        bindings.put("args", args);
        return bindings;
    }

    private static Object convert(String owner, Call call, @Nullable Object result) {
        if (result == FAILED) {
            logOnce(owner, call, "its script failed");
            return DerivedConstants.MISSING;
        }
        Class<?> type = call.method().getReturnType();
        if (type == void.class) { return null; }
        Object value = result instanceof Wrapper wrapper ? wrapper.unwrap() : result;
        if (Undefined.isUndefined(value)) { return DerivedConstants.MISSING; }
        Object converted = value == null && !type.isPrimitive() ? null : toType(owner, call, value, type);
        if (converted == null && (value != null || type.isPrimitive())) {
            logOnce(owner, call, "its script returned " + value + ", which is not a " + type.getSimpleName());
            return DerivedConstants.MISSING;
        }
        return converted;
    }

    @Nullable private static Object toType(String owner, Call call, @Nullable Object value, Class<?> type) {
        if (Primitives.wrap(type).isInstance(value)) { return value; }
        if (value instanceof CharSequence && type != String.class && !type.isPrimitive()) {
            return ValueCoercer.coerce(new JsonPrimitive(value.toString()), type, call.method().getGenericReturnType(), Identifier.parse(owner)).value;
        }
        if (value == null) { return null; }
        try { return ScriptEngine.toJava(value, type); }
        catch (RhinoException | IllegalArgumentException e) { return null; }
    }

    private static void logOnce(String owner, Call call, String why) {
        if (LOGGED.add(owner + "#" + call.name())) { ContentLog.LOGGER.error("Derived {} {} calls a script for {}, but {}, so the base behavior runs", DerivedLog.kind(owner), owner, call.name(), why); }
    }
}
