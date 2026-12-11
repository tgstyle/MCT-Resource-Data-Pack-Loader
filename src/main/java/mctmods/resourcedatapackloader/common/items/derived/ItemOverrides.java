package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Enums;
import mctmods.resourcedatapackloader.core.util.MemberNames;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;

public final class ItemOverrides {
    private ItemOverrides() {}

    public static List<ItemClassMaker.Override> plan(Class<?> base, Identifier key, JsonObject returns, @Nullable Object source) { return plan(base, key, returns, new JsonObject(), source); }

    public static List<ItemClassMaker.Override> plan(Class<?> base, Identifier key, JsonObject returns, JsonObject calls, @Nullable Object source) {
        List<ItemClassMaker.Override> planned = new ArrayList<>();
        Map<Method, DerivedCalls.Call> scripted = DerivedCalls.plan(base, key, calls);
        Set<Method> called = scripted.keySet();
        for (Map.Entry<Method, DerivedCalls.Call> each : scripted.entrySet()) { planned.add(new ItemClassMaker.Override(each.getKey(), null, planned.size(), each.getValue())); }
        Set<Method> seen = new HashSet<>();
        for (Map.Entry<String, JsonElement> entry : returns.entrySet()) {
            if (clientOnly(base, entry.getKey())) { continue; }
            Method method = MemberNames.method(base, entry.getKey());
            if (method == null) { continue; }
            if (called.contains(method)) {
                ContentLog.LOGGER.error("Derived {} {} gives {} in both returns and calls, the calls wins", DerivedLog.kind(key), key, entry.getKey());
                continue;
            }
            if (!seen.add(method)) {
                ContentLog.LOGGER.error("Derived {} {} returns a constant for {} twice, leaving the second out", DerivedLog.kind(key), key, entry.getKey());
                continue;
            }
            String problem = refusal(method, base);
            if (problem != null) {
                DerivedLog.skip(key, "returns a constant for {}, which {}", entry.getKey(), problem);
                continue;
            }
            Object constant = constant(method, entry.getKey(), entry.getValue(), key, source);
            if (constant != null) { planned.add(new ItemClassMaker.Override(method, constant, planned.size())); }
        }
        return planned;
    }

    @Nullable public static Class<?> makeStored(Class<?> base, Identifier key, List<ItemClassMaker.Override> planned) {
        Class<?> made = ItemClassMaker.make(base, key, planned);
        if (made == null) { return null; }
        store(key, planned);
        return made;
    }

    private static void store(Identifier key, List<ItemClassMaker.Override> planned) {
        Object[] values = new Object[planned.size()];
        DerivedCalls.Call[] calls = new DerivedCalls.Call[planned.size()];
        for (ItemClassMaker.Override each : planned) {
            values[each.slot()] = each.constant();
            calls[each.slot()] = each.call();
        }
        DerivedConstants.put(key.toString(), values);
        DerivedCalls.put(key.toString(), calls);
    }

    static boolean clientOnly(Class<?> base, String key) {
        if (FMLEnvironment.getDist() != Dist.DEDICATED_SERVER) { return false; }
        int paren = key.indexOf('(');
        String name = paren < 0 ? key : key.substring(0, paren);
        return !MemberNames.hasMethod(base, name);
    }

    @Nullable private static String refusal(Method method, Class<?> base) {
        String problem = access(method, base);
        return problem == null && method.getReturnType() == void.class ? "returns nothing" : problem;
    }

    @Nullable static String access(Method method, Class<?> base) {
        int modifiers = method.getModifiers();
        Class<?> declaring = method.getDeclaringClass();
        if (Modifier.isStatic(modifiers)) { return "is static"; }
        if (Modifier.isFinal(modifiers)) { return "is final in " + declaring.getName(); }
        if (Modifier.isPrivate(modifiers)) { return "is private in " + declaring.getName(); }
        if (!Modifier.isPublic(modifiers) && !Modifier.isProtected(modifiers) && !packageOf(declaring).equals(packageOf(base))) { return "is package-private in " + declaring.getName(); }
        return null;
    }

    private static String packageOf(Class<?> type) {
        String name = type.getName();
        int dot = name.lastIndexOf('.');
        return dot < 0 ? "" : name.substring(0, dot);
    }

    @Nullable @SuppressWarnings({"unchecked", "rawtypes"}) private static Object constant(Method method, String name, JsonElement json, Identifier key, @Nullable Object source) {
        Class<?> type = method.getReturnType();
        boolean text = Json.isString(json);
        if (json.isJsonObject()) { return object(method, name, json.getAsJsonObject(), key, source); }
        if (type == ItemStack.class && text) {
            String stack = json.getAsString();
            return new DerivedConstants.Lazy(stack, () -> {
                Item found = ContentStacks.find(key, stack);
                return found == null || found == Items.AIR ? null : found;
            }, item -> new ItemStack((Item) item, 1));
        }
        if (ValueCoercer.registered(type) && text) {
            String entry = json.getAsString();
            return new DerivedConstants.Lazy(entry, () -> ValueCoercer.entryOf(type, entry));
        }
        if (type.isEnum() && text) {
            Object found = Enums.byName((Class) type, json.getAsString());
            if (found == null) { mismatch(key, name, json, "not a " + type.getSimpleName()); }
            return found;
        }
        ValueCoercer.Result result = ValueCoercer.coerce(json, type, method.getGenericReturnType(), key);
        if (result.failed()) { mismatch(key, name, json, result.problem); }
        return result.value;
    }

    @Nullable private static Object object(Method method, String name, JsonObject spec, Identifier key, @Nullable Object source) {
        if (method.getParameterCount() != 0) {
            DerivedLog.skip(key, "returns an object for {}, which takes arguments, and only methods without arguments can", name);
            return null;
        }
        if (source == null) {
            DerivedLog.skip(key, "returns an object for {}, which has no object to copy", name);
            return null;
        }
        try {
            method.setAccessible(true);
            Object current = method.invoke(source);
            if (current == null) {
                DerivedLog.skip(key, "returns an object for {}, which returns nothing to copy", name);
                return null;
            }
            return ObjectPatch.nested(current, spec, key, "returns." + name);
        }
        catch (InvocationTargetException | IllegalAccessException e) {
            ContentLog.LOGGER.error("Derived {} {} could not read {} to copy it, leaving it out: {}", DerivedLog.kind(key), key, name, e.toString());
            return null;
        }
    }

    private static void mismatch(Identifier key, String name, JsonElement json, @Nullable String problem) {
        DerivedLog.skip(key, "returns {} for {}, which is {}", json, name, problem);
    }
}
