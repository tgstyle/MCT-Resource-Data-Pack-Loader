package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptHookDef;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptProxies;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.MemberNames;

import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BooleanSupplier;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class ScriptHooks {
    private static final int QUEUE_LIMIT = 256;
    private static final String ARGS = "args";
    private static final Object STATIC = new Object();
    private static final Map<String, WeakReference<Object>> REGISTERED = new HashMap<>();
    private static final Map<ScriptEventDef, ScriptHookDef> PENDING = new LinkedHashMap<>();
    private static final BlockingQueue<Queued> QUEUE = new ArrayBlockingQueue<>(QUEUE_LIMIT);
    private static final AtomicBoolean OVERFLOWED = new AtomicBoolean();
    private static volatile Map<String, List<ScriptEventDef>> entries = new HashMap<>();
    private static volatile BooleanSupplier clientThread = () -> false;
    private static volatile boolean serverStarted;

    private ScriptHooks() {}

    public static void clientThread(BooleanSupplier test) { clientThread = test; }

    public static void clear() {
        entries = new HashMap<>();
        PENDING.clear();
        QUEUE.clear();
        OVERFLOWED.set(false);
    }

    public static void accept(ResourceLocation owner, ScriptEventDef def) {
        ScriptHookDef hook = def.hook();
        if (hook != null && connect(def, hook, serverStarted) == Step.WAIT) {
            PENDING.put(def, hook);
            ContentLog.LOGGER.info("{}: mod_event hook {} is not ready yet, trying again when the server has started", owner, hook.key());
        }
    }

    public static void started() {
        serverStarted = true;
        Map<ScriptEventDef, ScriptHookDef> waiting = new LinkedHashMap<>(PENDING);
        PENDING.clear();
        for (Map.Entry<ScriptEventDef, ScriptHookDef> entry : waiting.entrySet()) { connect(entry.getKey(), entry.getValue(), true); }
    }

    public static void stopped() {
        serverStarted = false;
        QUEUE.clear();
        OVERFLOWED.set(false);
    }

    public static void drain() {
        if (ServerLifecycleHooks.getCurrentServer() == null) { return; }
        while (!ScriptEngine.overBudget()) {
            Queued call = QUEUE.poll();
            if (call == null) { break; }
            run(call.key(), call.method(), call.args());
        }
        if (QUEUE.isEmpty()) { OVERFLOWED.set(false); }
    }

    private static Step connect(ScriptEventDef def, ScriptHookDef hook, boolean last) {
        Class<?> type;
        try {
            type = Class.forName(hook.className(), true, ScriptHooks.class.getClassLoader());
        } catch (ClassNotFoundException | LinkageError e) {
            return last ? refuse(def, "hook class " + hook.className() + " was not found") : Step.WAIT;
        }
        Object target = null;
        if (hook.field() != null) {
            Field field = MemberNames.find(type, hook.field(), found -> Modifier.isStatic(found.getModifiers()));
            if (field == null) { return refuse(def, "hook field " + hook.field() + " was not found in " + hook.className()); }
            try {
                field.setAccessible(true);
                target = field.get(null);
            } catch (ReflectiveOperationException | RuntimeException e) {
                return refuse(def, "hook field " + hook.field() + " could not be read: " + e);
            }
            if (target == null) { return last ? refuse(def, "hook field " + hook.field() + " of " + hook.className() + " has no value") : Step.WAIT; }
        }
        Method method = target == null ? pick(def, hook, type) : pick(def, hook, target.getClass());
        if (method == null) { return Step.SETTLED; }
        if (target == null && !Modifier.isStatic(method.getModifiers())) { return refuse(def, "hook method " + hook.method() + " is not static and the hook names no field"); }
        Class<?>[] parameters = method.getParameterTypes();
        if (parameters.length != 1) { return refuse(def, "hook method " + hook.method() + " must take exactly one parameter, it takes " + parameters.length); }
        if (!parameters[0].isInterface()) { return refuse(def, "hook refused: " + hook.className() + "." + hook.method() + " takes " + parameters[0].getName() + ", which is not an interface"); }
        String key = hook.key();
        WeakReference<Object> registered = REGISTERED.get(key);
        if ((registered == null || registered.get() != (target == null ? STATIC : target)) && !register(def, method, target, parameters[0], key)) { return Step.SETTLED; }
        entries.computeIfAbsent(key, name -> new ArrayList<>()).add(def);
        ContentLog.LOGGER.info("{}: mod_event hook {} runs its script when the mod calls the listener", def.id(), key);
        return Step.SETTLED;
    }

    private static boolean register(ScriptEventDef def, Method method, @Nullable Object target, Class<?> listener, String key) {
        try {
            method.setAccessible(true);
            method.invoke(target, ScriptProxies.create(listener, (called, args) -> dispatch(key, called, args)));
        } catch (ReflectiveOperationException | RuntimeException e) {
            ContentLog.LOGGER.error("{}: the mod_event hook call {} failed: {}", def.id(), key, e);
            return false;
        }
        REGISTERED.put(key, new WeakReference<>(target == null ? STATIC : target));
        ContentLog.LOGGER.info("{}: mod_event hook registered one listener through {}", def.id(), key);
        return true;
    }

    @Nullable private static Method pick(ScriptEventDef def, ScriptHookDef hook, Class<?> owner) {
        String name = hook.method();
        if (name.indexOf('(') >= 0) {
            Method named = MemberNames.method(owner, name);
            if (named == null) { refuse(def, "hook method " + name + " was not found in " + owner.getName()); }
            return named;
        }
        List<Method> found = new ArrayList<>();
        for (Method method : MemberNames.methods(owner)) {
            if (method.isBridge() || method.isSynthetic() || !MemberNames.readable(method.getName()).equals(name)) { continue; }
            if (!declaredBelow(found, method)) { found.add(method); }
        }
        if (found.size() > 1) { refuse(def, "hook method " + name + " has " + found.size() + " overloads in " + owner.getName() + ", name one as " + name + "(Type)"); }
        else if (found.isEmpty()) { refuse(def, "hook method " + name + " was not found in " + owner.getName()); }
        return found.size() == 1 ? found.getFirst() : null;
    }

    private static boolean declaredBelow(List<Method> found, Method method) {
        for (Method lower : found) {
            if (lower.getName().equals(method.getName()) && Arrays.equals(lower.getParameterTypes(), method.getParameterTypes())) { return true; }
        }
        return false;
    }

    private static Step refuse(ScriptEventDef def, String what) {
        ContentLog.LOGGER.error("{}: {}, ignoring it", def.id(), what);
        return Step.SETTLED;
    }

    @Nullable private static Object dispatch(String key, Method method, Object[] args) {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) { return ScriptProxies.zero(method.getReturnType()); }
        if (server.isSameThread()) { return run(key, method, args); }
        if (clientThread.getAsBoolean()) { return ScriptProxies.zero(method.getReturnType()); }
        if (!QUEUE.offer(new Queued(key, method, args)) && OVERFLOWED.compareAndSet(false, true)) { ContentLog.LOGGER.error("Script hooks: {} calls are already waiting for the server thread, dropping the new ones", QUEUE_LIMIT); }
        return ScriptProxies.zero(method.getReturnType());
    }

    @Nullable private static Object run(String key, Method method, Object[] args) {
        Class<?> returns = method.getReturnType();
        List<ScriptEventDef> listed = entries.get(key);
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        Player player = playerIn(args);
        ServerLevel level = player != null && player.level() instanceof ServerLevel own ? own : server == null ? null : server.overworld();
        if (listed == null || level == null) { return ScriptProxies.zero(returns); }
        Map<String, Object> bindings = ScriptEvents.bind(level, player);
        bindings.put(ARGS, args.clone());
        BlockPos pos = player == null ? BlockPos.ZERO : player.blockPosition();
        ScriptEvents.complete(bindings, pos, player, ItemStack.EMPTY, player);
        long time = level.getGameTime();
        boolean cancelled = false;
        boolean disable = ScriptEventDef.disablesOnError(ScriptEventDef.MOD_EVENT);
        for (ScriptEventDef entry : listed) {
            if (!entry.due(time) || !entry.filter().matches(level, pos, null, player, ItemStack.EMPTY)) { continue; }
            if (ScriptActions.apply(entry, level, pos, bindings, disable)) {
                cancelled = true;
                if (Config.scripts.stopOnCancel() && returns == boolean.class) { break; }
            }
        }
        return returns == boolean.class ? (Object) cancelled : ScriptProxies.zero(returns);
    }

    @Nullable private static Player playerIn(Object[] args) {
        for (Object arg : args) {
            if (arg instanceof Player player) { return player; }
        }
        return null;
    }

    private enum Step { SETTLED, WAIT }

    private record Queued(String key, Method method, Object[] args) {}
}
