package mctmods.resourcedatapackloader.common.scripts.engine;

import mctmods.resourcedatapackloader.core.rhino.Function;
import mctmods.resourcedatapackloader.core.rhino.RhinoException;
import mctmods.resourcedatapackloader.core.rhino.Scriptable;
import mctmods.resourcedatapackloader.core.rhino.ScriptableObject;
import mctmods.resourcedatapackloader.core.rhino.Undefined;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.MemberNames;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.server.ServerLifecycleHooks;

public final class ScriptProxies {
    private static final Object[] NO_ARGS = new Object[0];

    private ScriptProxies() {}

    public static Object create(String name, Scriptable methods, String script) {
        Class<?> type;
        try {
            type = Class.forName(name, true, ScriptProxies.class.getClassLoader());
        }
        catch (ClassNotFoundException | LinkageError e) { throw new IllegalArgumentException("rdpl.implement: the interface " + name + " was not found"); }
        if (!type.isInterface()) { throw new IllegalArgumentException("rdpl.implement: " + name + " is not an interface"); }
        ClassLoader loader = type.getClassLoader() == null ? ScriptProxies.class.getClassLoader() : type.getClassLoader();
        return Proxy.newProxyInstance(loader, new Class<?>[] {type}, new Handler(type, methods, script));
    }

    public static Object create(Class<?> type, Call call) {
        ClassLoader loader = type.getClassLoader() == null ? ScriptProxies.class.getClassLoader() : type.getClassLoader();
        return Proxy.newProxyInstance(loader, new Class<?>[] {type}, (proxy, method, args) -> {
            Object[] given = args == null ? NO_ARGS : args;
            return method.getDeclaringClass() == Object.class ? objectMethod(type, proxy, method, given) : call.call(method, given);
        });
    }

    @Nullable public static Object zero(Class<?> type) { return type == void.class || !type.isPrimitive() ? null : Array.get(Array.newInstance(type, 1), 0); }

    private static Object objectMethod(Class<?> type, Object proxy, Method method, Object[] given) {
        return switch (method.getName()) {
            case "equals" -> proxy == given[0];
            case "hashCode" -> System.identityHashCode(proxy);
            default -> "ScriptProxy[" + type.getName() + "]";
        };
    }

    private static boolean onServerThread() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        return server != null && server.isSameThread();
    }

    public interface Call {
        @Nullable Object call(Method method, Object[] args);
    }

    private record Handler(Class<?> type, Scriptable methods, String script) implements InvocationHandler {
        @Override
        @Nullable
        public Object invoke(Object proxy, Method method, @Nullable Object[] args) {
            Object[] given = args == null ? NO_ARGS : args;
            if (method.getDeclaringClass() == Object.class) { return objectMethod(type, proxy, method, given); }
            String label = type.getName() + "." + method.getName();
            if (!onServerThread()) {
                note(label, "was called off the server thread, so it did not run");
                return zero(method.getReturnType());
            }
            Function fn = find(method);
            if (fn != null) { return run(fn, method, given, label); }
            if (method.isDefault()) { return runDefault(proxy, method, given, label); }
            note(label, "has no function in the table, so it returns " + zero(method.getReturnType()));
            return zero(method.getReturnType());
        }

        @Nullable private Function find(Method method) {
            for (String key : MemberNames.readables(method.getName())) {
                Function found = function(key);
                if (found != null) { return found; }
            }
            return function(method.getName());
        }

        @Nullable private Function function(String key) {
            Object value = ScriptableObject.getProperty(methods, key);
            return value instanceof Function fn ? fn : null;
        }

        @Nullable private Object run(Function fn, Method method, Object[] given, String label) {
            Class<?> returns = method.getReturnType();
            Object result = ScriptEngine.invoke(fn, given, script);
            if (result == ScriptEngine.FAILED_CALL || returns == void.class || result == null || Undefined.isUndefined(result)) { return zero(returns); }
            try {
                return ScriptEngine.toJava(result, returns);
            }
            catch (RhinoException e) {
                note(label, "returned a value that is not a " + returns.getName() + ": " + e.getMessage());
                return zero(returns);
            }
        }

        @Nullable private Object runDefault(Object proxy, Method method, Object[] given, String label) {
            try {
                return InvocationHandler.invokeDefault(proxy, method, given);
            }
            catch (Throwable e) {
                note(label, "default body failed: " + e);
                return zero(method.getReturnType());
            }
        }

        private void note(String label, String what) {
            if (ScriptEngine.mayLog("implement:" + label)) { ContentLog.LOGGER.error("Script {}: the implemented method {} {}", script, label, what); }
        }
    }
}
