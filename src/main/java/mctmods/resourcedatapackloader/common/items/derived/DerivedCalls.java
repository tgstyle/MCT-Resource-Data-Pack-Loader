package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.core.rhino.RhinoException;
import mctmods.resourcedatapackloader.core.rhino.Undefined;
import mctmods.resourcedatapackloader.core.rhino.Wrapper;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.common.primitives.Primitives;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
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

    public static void put(String owner, Call[] calls) { STORE.put(owner, calls); }

    @Nullable public static Call call(String owner, int slot) {
        Call[] calls = STORE.get(owner);
        return calls == null || slot < 0 || slot >= calls.length ? null : calls[slot];
    }

    public static void fail(ResourceLocation owner, Call call, String why) {
        if (LOGGED.add(owner + "#" + call.name())) { ContentLog.LOGGER.error("Derived {} {} calls a script for {}, but {}, so the base behavior runs", DerivedLog.kind(owner), owner, call.name(), why); }
    }

    @Nullable public static Object invoke(String owner, int slot, Object self, Object[] args) {
        Call call = call(owner, slot);
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (call == null || server == null || !server.isSameThread()) { return DerivedConstants.MISSING; }
        Object result = ScriptEngine.result(call.script(), bindings(server, self, args), FAILED);
        return convert(ResourceLocation.parse(owner), call, result);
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

    @Nullable private static Object convert(ResourceLocation owner, Call call, @Nullable Object result) {
        if (result == FAILED) {
            fail(owner, call, "its script failed");
            return DerivedConstants.MISSING;
        }
        Class<?> type = call.method().getReturnType();
        if (type == void.class) { return null; }
        Object value = result instanceof Wrapper wrapper ? wrapper.unwrap() : result;
        if (Undefined.isUndefined(value)) { return DerivedConstants.MISSING; }
        Object converted = value == null && !type.isPrimitive() ? null : toType(owner, call, value, type);
        if (converted == null && (value != null || type.isPrimitive())) {
            fail(owner, call, "its script returned " + value + ", which is not a " + type.getSimpleName());
            return DerivedConstants.MISSING;
        }
        return converted;
    }

    @Nullable private static Object toType(ResourceLocation owner, Call call, @Nullable Object value, Class<?> type) {
        if (Primitives.wrap(type).isInstance(value)) { return value; }
        if (value instanceof CharSequence && type != String.class && !type.isPrimitive()) { return ValueCoercer.coerce(new JsonPrimitive(value.toString()), type, call.method().getGenericReturnType(), owner).value; }
        if (value == null) { return null; }
        try { return ScriptEngine.toJava(value, type); }
        catch (RhinoException | IllegalArgumentException e) { return null; }
    }
}
