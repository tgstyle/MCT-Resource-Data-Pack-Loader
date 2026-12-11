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
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.FMLCommonHandler;

public final class DerivedCalls {
    private static final Map<String, Call[]> STORE = new HashMap<>();
    private static final Set<String> LOGGED = ConcurrentHashMap.newKeySet();
    private static final Object FAILED = new Object();

    private DerivedCalls() {}

    public static final class Call {
        public final Method method;
        public final ScriptRef script;
        final String name;

        public Call(Method method, ScriptRef script, String name) {
            this.method = method;
            this.script = script;
            this.name = name;
        }
    }

    public static void put(String owner, Call[] calls) { STORE.put(owner, calls); }

    public static Object invoke(String owner, int slot, Object self, Object[] args) {
        Call[] calls = STORE.get(owner);
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (calls == null || slot < 0 || slot >= calls.length || calls[slot] == null || server == null || !server.isCallingFromMinecraftThread()) { return DerivedConstants.MISSING; }
        Call call = calls[slot];
        Object result = ScriptEngine.result(call.script, bindings(server, self, args), FAILED);
        return convert(owner, call, result);
    }

    private static Map<String, Object> bindings(MinecraftServer server, Object self, Object[] args) {
        WorldServer world = null;
        EntityPlayer player = null;
        for (Object arg : args) {
            if (world == null && arg instanceof WorldServer) { world = (WorldServer) arg; }
            if (player == null && arg instanceof EntityPlayer) { player = (EntityPlayer) arg; }
        }
        Map<String, Object> bindings = ScriptEvents.bind(world == null ? server.getWorld(0) : world, player);
        bindings.put("self", self);
        bindings.put("args", args);
        return bindings;
    }

    private static Object convert(String owner, Call call, Object result) {
        if (result == FAILED) {
            logOnce(owner, call, "its script failed");
            return DerivedConstants.MISSING;
        }
        Class<?> type = call.method.getReturnType();
        if (type == void.class) { return null; }
        Object value = result instanceof Wrapper ? ((Wrapper) result).unwrap() : result;
        if (Undefined.isUndefined(value)) { return DerivedConstants.MISSING; }
        Object converted = value == null && !type.isPrimitive() ? null : toType(owner, call, value, type);
        if (converted == null && (value != null || type.isPrimitive())) {
            logOnce(owner, call, "its script returned " + value + ", which is not a " + type.getSimpleName());
            return DerivedConstants.MISSING;
        }
        return converted;
    }

    private static Object toType(String owner, Call call, Object value, Class<?> type) {
        if (Primitives.wrap(type).isInstance(value)) { return value; }
        if (value instanceof CharSequence && type != String.class && !type.isPrimitive()) {
            ValueCoercer.Result found = ValueCoercer.coerce(new JsonPrimitive(value.toString()), type, call.method.getGenericReturnType(), new ResourceLocation(owner));
            return found.value;
        }
        if (value == null) { return null; }
        try { return ScriptEngine.toJava(value, type); }
        catch (RhinoException | IllegalArgumentException e) { return null; }
    }

    private static void logOnce(String owner, Call call, String why) {
        if (LOGGED.add(owner + "#" + call.name)) { ContentLog.LOGGER.error("Derived {} {} calls a script for {}, but {}, so the base behavior runs", DerivedLog.kind(owner), owner, call.name, why); }
    }
}
