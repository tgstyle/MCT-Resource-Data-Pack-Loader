package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;

import com.google.common.collect.Multimap;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

final class BridgeCall {
    private static final String FIELD_KEY = "field:";
    private static final String INPUT_KEY = "input";

    private BridgeCall() {}

    static void add(RecipeBridge bridge, BridgeStore store, BridgeLedger ledger, JsonObject entry, ResourceLocation file, int index) {
        CallSpec call = bridge.add();
        RecipeBridge.ListSpec list = bridge.list();
        Class<?> owner = bridge.owner();
        if (call == null || list == null || owner == null) { return; }
        if (call.isNew() && cannotGrow(bridge, store, list)) { return; }
        Set<Object> before = store.identities();
        Map<Object, Object> priorPairs = store.pairs();
        Object result;
        try {
            result = invoke(bridge, call, owner, entry);
            if (call.isNew()) { put(bridge, store, list, result); }
        }
        catch (Failed ex) {
            if (ex.getMessage() != null) { ContentLog.LOGGER.error("Recipe bridge {}: adding entry {} of {} failed: {}", bridge.id(), index, file, ex.getMessage()); }
            rollBack(store, before);
            return;
        }
        Object fresh = null;
        for (Object now : store.identities()) {
            if (before.contains(now)) { continue; }
            if (fresh == null) { fresh = now; }
            BridgeLedger.Added added = store.located(now);
            if (added != null) { ledger.record(added); }
        }
        recordOverwrites(store, ledger, priorPairs);
        Object addResult = result != null ? result : fresh;
        if (addResult != null) { BridgeInherit.run(bridge, addResult, entry); }
    }

    static boolean insert(RecipeBridge bridge, BridgeStore store, Object result) {
        RecipeBridge.ListSpec list = bridge.list();
        if (list == null || cannotGrow(bridge, store, list)) { return false; }
        try { put(bridge, store, list, result); }
        catch (Failed ex) {
            if (ex.getMessage() != null) { ContentLog.LOGGER.error("Recipe bridge {}: adding an inherited recipe failed: {}", bridge.id(), ex.getMessage()); }
            return false;
        }
        return true;
    }

    private static void recordOverwrites(BridgeStore store, BridgeLedger ledger, Map<Object, Object> priorPairs) {
        if (priorPairs.isEmpty()) { return; }
        Map<Object, Object> now = store.pairs();
        for (Map.Entry<Object, Object> old : priorPairs.entrySet()) {
            if (now.containsKey(old.getKey()) && now.get(old.getKey()) != old.getValue()) { ledger.record(new BridgeLedger.Removed(old.getKey(), old.getValue(), 0)); }
        }
    }

    static void callRefresh(RecipeBridge bridge) {
        Class<?> owner = bridge.owner();
        if (owner == null) { return; }
        for (CallSpec call : bridge.refresh()) {
            try {
                if (call.each() == null) { invoke(bridge, call, owner, bridge.refreshWith()); }
                else { invokeEach(bridge, call, owner); }
            }
            catch (Failed ex) {
                if (ex.getMessage() != null) { ContentLog.LOGGER.error("Recipe bridge {}: refresh failed: {}", bridge.id(), ex.getMessage()); }
            }
        }
    }

    private static void invokeEach(RecipeBridge bridge, CallSpec call, Class<?> owner) throws Failed {
        String where = "Recipe bridge " + bridge.id();
        Object source = BridgePath.resolve(owner, String.valueOf(call.each()), where);
        if (source == null) { throw new Failed(null); }
        if (!(source instanceof Iterable)) { throw new Failed(call.each() + " is not a collection"); }
        String target = call.target();
        int hash = target.indexOf('#');
        Object instance = hash < 0 ? null : BridgePath.resolve(owner, target.substring(0, hash), where);
        if (hash >= 0 && instance == null) { throw new Failed(null); }
        String name = target.substring(hash + 1);
        Executable picked = BridgeArgs.pick(methods(instance == null ? owner : instance.getClass(), name), name, call.args(), where);
        if (picked == null) { throw new Failed(null); }
        List<Object> elements = new ArrayList<>();
        for (Object element : (Iterable<?>) source) { elements.add(element); }
        for (Object element : elements) {
            Object[] built = new Object[call.args().size()];
            for (int i = 0; i < built.length; i++) {
                String path = call.args().get(i).lookup();
                Object value = path == null ? element : BridgePath.walk(element, path);
                if (value == null || value == BridgePath.MISSING) { throw new Failed("each element has no " + path); }
                built[i] = value;
            }
            try {
                picked.setAccessible(true);
                ((Method) picked).invoke(instance, built);
            }
            catch (InvocationTargetException e) { throw new Failed(String.valueOf(e.getCause() == null ? e : e.getCause())); }
            catch (ReflectiveOperationException | RuntimeException e) { throw new Failed(String.valueOf(e)); }
        }
    }

    private static boolean cannotGrow(RecipeBridge bridge, BridgeStore store, RecipeBridge.ListSpec list) {
        String kind = store.kind();
        if ("array".equals(kind)) {
            ContentLog.LOGGER.error("Recipe bridge {}: an array store cannot grow, ignoring the add", bridge.id());
            return true;
        }
        if (("map".equals(kind) || "multimap".equals(kind)) && list.key() == null) {
            ContentLog.LOGGER.error("Recipe bridge {}: a map store with new needs list.key, ignoring it", bridge.id());
            return true;
        }
        return false;
    }

    private static Object invoke(RecipeBridge bridge, CallSpec call, Class<?> owner, JsonObject entry) throws Failed {
        String where = "Recipe bridge " + bridge.id();
        if (call.isNew()) {
            Class<?> type = load(call.target());
            List<ArgSpec> args = BridgeArgs.present(call, entry);
            Executable picked = BridgeArgs.pick(Arrays.asList(type.getDeclaredConstructors()), type.getName(), args, where);
            Object result = run(picked, null, args, entry, where);
            chain(call, result, entry, where);
            return result;
        }
        String target = call.target();
        int hash = target.indexOf('#');
        if (hash < 0) { return step(owner, null, target, call, entry, where); }
        Object instance = BridgePath.resolve(owner, target.substring(0, hash), where);
        if (instance == null) { throw new Failed(null); }
        return step(instance.getClass(), instance, target.substring(hash + 1), call, entry, where);
    }

    private static Object step(Class<?> type, @Nullable Object instance, String name, CallSpec call, JsonObject entry, String where) throws Failed {
        List<ArgSpec> args = BridgeArgs.present(call, entry);
        Executable picked = BridgeArgs.pick(methods(type, name), name, args, where);
        Object result = run(picked, instance, args, entry, where);
        chain(call, result, entry, where);
        return result;
    }

    private static void chain(CallSpec call, @Nullable Object result, JsonObject entry, String where) throws Failed {
        for (CallSpec next : call.then()) {
            if (!next.args().isEmpty() && BridgeArgs.present(next, entry).isEmpty()) { continue; }
            if (result == null) { throw new Failed("there is no object to call " + next.target() + " on"); }
            if (next.assigns()) {
                assign(result, next, entry, where);
                continue;
            }
            step(result.getClass(), result, next.target(), next, entry, where);
        }
    }

    private static void assign(Object result, CallSpec set, JsonObject entry, String where) throws Failed {
        BridgePath.Slot slot = BridgePath.fieldSlot(result, set.target());
        Class<?> type = slot == null ? null : slot.type();
        if (type == null) { throw new Failed("there is no field " + set.target() + " on " + result.getClass().getName()); }
        ArgSpec spec = set.args().get(0);
        JsonElement given = entry.has(spec.name()) ? entry.get(spec.name()) : spec.fallback();
        Object value = given == null ? null : BridgeArgs.build(spec, given, type, where);
        if (value == null || !slot.set(value)) { throw new Failed(null); }
    }

    private static Class<?> load(String name) throws Failed {
        try { return Class.forName(name, true, RecipeBridge.class.getClassLoader()); }
        catch (ClassNotFoundException e) { throw new Failed("the class " + name + " was not found"); }
        catch (LinkageError e) { throw new Failed("the class " + name + " cannot be used on this side: " + e); }
    }

    private static List<Method> methods(Class<?> type, String name) {
        Map<String, Method> found = new LinkedHashMap<>();
        Set<Class<?>> levels = new LinkedHashSet<>();
        collect(type, levels);
        for (Class<?> level : levels) {
            for (Method method : level.getDeclaredMethods()) { keep(found, method, name); }
        }
        return new ArrayList<>(found.values());
    }

    private static void collect(@Nullable Class<?> level, Set<Class<?>> levels) {
        if (level == null || !levels.add(level)) { return; }
        collect(level.getSuperclass(), levels);
        for (Class<?> face : level.getInterfaces()) { collect(face, levels); }
    }

    private static void keep(Map<String, Method> found, Method method, String name) {
        if (!method.getName().equals(name) || method.isBridge()) { return; }
        found.putIfAbsent(Arrays.toString(method.getParameterTypes()), method);
    }

    private static Object run(@Nullable Executable picked, @Nullable Object instance, List<ArgSpec> args, JsonObject entry, String where) throws Failed {
        if (picked == null) { throw new Failed(null); }
        Object[] built = BridgeArgs.buildAll(args, entry, picked, where);
        if (built == null) { throw new Failed(null); }
        try {
            picked.setAccessible(true);
            if (picked instanceof Constructor) { return ((Constructor<?>) picked).newInstance(built); }
            return ((Method) picked).invoke(instance, built);
        }
        catch (InvocationTargetException e) { throw new Failed(String.valueOf(e.getCause() == null ? e : e.getCause())); }
        catch (ReflectiveOperationException | RuntimeException e) { throw new Failed(String.valueOf(e)); }
    }

    private static void put(RecipeBridge bridge, BridgeStore store, RecipeBridge.ListSpec list, @Nullable Object result) throws Failed {
        if (result == null) { throw new Failed("the constructor gave no object"); }
        if (store.identities().contains(result)) { return; }
        String kind = store.kind();
        if ("list".equals(kind)) {
            ReflectionUtil.<List<Object>>cast(store.raw()).add(result);
            return;
        }
        Object key = keyOf(list, result);
        if (key == null) {
            ContentLog.LOGGER.error("Recipe bridge {}: a map store with new needs list.key, ignoring it", bridge.id());
            throw new Failed(null);
        }
        if ("map".equals(kind)) { ReflectionUtil.<Map<Object, Object>>cast(store.raw()).put(key, result); }
        else { ReflectionUtil.<Multimap<Object, Object>>cast(store.raw()).put(key, result); }
    }

    @Nullable private static Object keyOf(RecipeBridge.ListSpec list, Object result) {
        String spec = list.key();
        if (spec == null) { return null; }
        Object key;
        if (INPUT_KEY.equals(spec)) { key = list.input().isEmpty() ? null : BridgePath.walk(result, list.input().get(0)); }
        else { key = BridgePath.walk(result, spec.substring(FIELD_KEY.length()).trim()); }
        return key == BridgePath.MISSING ? null : key;
    }

    private static void rollBack(BridgeStore store, Set<Object> before) {
        for (Object now : store.identities()) {
            if (!before.contains(now)) { store.remove(now); }
        }
    }

    private static final class Failed extends Exception {
        private static final long serialVersionUID = 1L;

        Failed(@Nullable String message) { super(message); }
    }
}
