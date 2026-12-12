package mctmods.resourcedatapackloader.common.scripts.engine;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.RdplApi;
import mctmods.resourcedatapackloader.common.scripts.ScriptData;
import mctmods.resourcedatapackloader.common.scripts.ScriptMemory;
import mctmods.resourcedatapackloader.common.scripts.ScriptValues;
import mctmods.resourcedatapackloader.common.util.PackErrors;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.rhino.Context;
import mctmods.resourcedatapackloader.core.rhino.Function;
import mctmods.resourcedatapackloader.core.rhino.NativeJSON;
import mctmods.resourcedatapackloader.core.rhino.NativeJavaClass;
import mctmods.resourcedatapackloader.core.rhino.RhinoException;
import mctmods.resourcedatapackloader.core.rhino.Script;
import mctmods.resourcedatapackloader.core.rhino.Scriptable;
import mctmods.resourcedatapackloader.core.rhino.ScriptableObject;
import mctmods.resourcedatapackloader.core.rhino.Undefined;
import mctmods.resourcedatapackloader.core.rhino.Wrapper;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.PackMarks;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class ScriptEngine {
    public static final String CANCEL = "cancel";
    private static final String ARGS = "args";
    static final Object FAILED_CALL = new Object();
    private static final ScriptFactory FACTORY = new ScriptFactory();
    private static final Map<String, Script> COMPILED = new ConcurrentHashMap<>();
    private static final Set<String> FAILED = ConcurrentHashMap.newKeySet();
    private static final Map<String, Integer> ERRORS = new ConcurrentHashMap<>();
    private static volatile ScriptableObject sharedScope;
    private static String current = "";
    @Nullable private static Scriptable running;
    private static int depth;
    private static long usedNanos;
    private static boolean tripped;

    private ScriptEngine() {}

    public static void reload() {
        COMPILED.clear();
        FAILED.clear();
        ERRORS.clear();
        try (Context cx = FACTORY.enterContext()) {
            sharedScope = cx.initSafeStandardObjects(null, true);
            Context.javaToJS(ItemStack.EMPTY, sharedScope);
            Context.javaToJS(new CompoundTag(), sharedScope);
            Context.javaToJS(new RdplApi(null, null), sharedScope);
            ScriptValues.fromTag(StringTag.valueOf(""));
            Context.javaToJS(new ScriptData().world(), sharedScope);
            Context.javaToJS(ScriptMemory.shared(), sharedScope);
            new NativeJavaClass(sharedScope, ServerPlayer.class);
            new NativeJavaClass(sharedScope, ServerLevel.class);
            if (ServerLifecycleHooks.getCurrentServer() != null) { ScriptValues.fromTag(ScriptValues.toTag("warm", new ItemStack(Items.STONE))); }
            ScriptValues.fromTag(ScriptValues.toTag("warm", cx.newArray(sharedScope, new Object[] {1.0D, "a"})));
        }
    }

    @Nullable private static String read(ScriptRef ref) {
        byte[] bytes = PackManager.get().bytes(PackManager.CONTENT, ref.namespace, ref.path);
        return bytes == null ? null : new String(bytes, StandardCharsets.UTF_8);
    }

    @Nullable private static Script compile(ScriptRef ref) {
        String key = ref.key();
        if (FAILED.contains(key)) { return null; }
        Script cached = COMPILED.get(key);
        if (cached != null) { return cached; }
        String sourceName = sourceName(ref);
        String source = ref.inline;
        if (source == null) {
            source = read(ref);
            if (source == null) {
                FAILED.add(key);
                PackErrors.markNamespace(ref.namespace);
                ContentLog.LOGGER.error("Script {} not found", sourceName);
                return null;
            }
        }
        try (Context cx = FACTORY.enterContext()) {
            ScriptFactory.arm(cx);
            Script script = cx.compileString(source, sourceName, 1, null);
            COMPILED.put(key, script);
            return script;
        }
        catch (RhinoException e) {
            FAILED.add(key);
            PackErrors.markNamespace(ref.namespace);
            ContentLog.LOGGER.error("Script {} did not compile: {}", sourceName, e.getMessage());
            return null;
        }
    }

    public static String sourceName(ScriptRef ref) { return ref.path != null ? ref.namespace + ":" + ref.path : ref.key(); }

    public static void logHeldBack(ScriptRef ref, @Nullable String entry) {
        String name = sourceName(ref);
        PackErrors.markNamespace(ref.namespace);
        if (!mayLog(name)) { return; }
        if (entry == null) { ContentLog.LOGGER.error("The when script {} failed, so the entry it gates is held back", name); } else { ContentLog.LOGGER.error("Entry {} is held back: its when script {} failed", entry, name); }
    }

    public static void prepare() {
        if (sharedScope == null) { reload(); }
    }

    @Nullable public static String run(@Nullable ScriptRef ref, Map<String, Object> bindings) { return run(ref, bindings, false); }

    @Nullable public static String run(@Nullable ScriptRef ref, Map<String, Object> bindings, boolean disableOnError) { return execute(ref, bindings, disableOnError).verdict; }

    public static boolean failed(@Nullable ScriptRef ref, Map<String, Object> bindings) { return execute(ref, bindings, false).failed; }

    @Nullable public static ItemStack stack(@Nullable ScriptRef ref, Map<String, Object> bindings) {
        if (ref == null) { return null; }
        Outcome outcome = execute(ref, bindings, false);
        if (outcome.verdict() != null) { return ItemStack.EMPTY; }
        Object value = outcome.result() instanceof Wrapper wrapper ? wrapper.unwrap() : outcome.result();
        if (value instanceof ItemStack stack) { return stack; }
        if (!outcome.failed() && value != null && !Undefined.isUndefined(value) && mayLog(sourceName(ref))) {
            PackErrors.markNamespace(ref.namespace);
            ContentLog.LOGGER.error("Script {} returned neither an item stack nor \"cancel\", so the result is kept", sourceName(ref));
        }
        return null;
    }

    @Nullable public static Object result(ScriptRef ref, Map<String, Object> bindings, Object failure) {
        if (overBudget()) { return failure; }
        Outcome outcome = execute(ref, bindings, false);
        return outcome.failed() ? failure : outcome.result();
    }

    @Nullable public static String text(@Nullable ScriptRef ref, Map<String, Object> bindings) {
        if (ref == null) { return null; }
        Outcome outcome = execute(ref, bindings, false);
        if (outcome.verdict() != null) { return CANCEL; }
        Object value = outcome.result() instanceof Wrapper wrapper ? wrapper.unwrap() : outcome.result();
        if (value instanceof CharSequence) { return value.toString(); }
        if (!outcome.failed() && value != null && !Undefined.isUndefined(value) && mayLog(sourceName(ref))) {
            PackErrors.markNamespace(ref.namespace);
            ContentLog.LOGGER.error("Script {} returned neither text nor \"cancel\", so the result is kept", sourceName(ref));
        }
        return null;
    }

    private record Outcome(@Nullable String verdict, @Nullable Object result, boolean failed) {}

    private static Outcome execute(@Nullable ScriptRef ref, Map<String, Object> bindings, boolean disableOnError) {
        String pack = ref == null || ref.path == null ? null : PackManager.get().getPackName(PackManager.CONTENT, ref.namespace, ref.path);
        return PackMarks.during(pack, () -> executeIn(ref, bindings, disableOnError));
    }

    private static Outcome executeIn(@Nullable ScriptRef ref, Map<String, Object> bindings, boolean disableOnError) {
        if (ref == null) { return new Outcome(null, null, false); }
        Script script = compile(ref);
        ScriptableObject shared = sharedScope;
        if (script == null || shared == null) { return new Outcome(null, null, true); }
        List<Script> included = new ArrayList<>();
        for (ScriptRef include : ref.includes) {
            Script prepared = compile(include);
            if (prepared == null) { return new Outcome(null, null, true); }
            included.add(prepared);
        }
        if (overBudget()) { return new Outcome(null, null, false); }
        String name = sourceName(ref);
        String outer = current;
        Scriptable outerScope = running;
        long started = enter(name, shared);
        try (Context cx = FACTORY.enterContext()) {
            ScriptFactory.arm(cx);
            Scriptable scope = cx.newObject(shared);
            scope.setPrototype(shared);
            scope.setParentScope(null);
            running = scope;
            for (Map.Entry<String, Object> binding : bindings.entrySet()) {
                Object bound = binding.getValue();
                ScriptableObject.putProperty(scope, binding.getKey(), bound instanceof Object[] ? array(cx, scope, (Object[]) bound) : Context.javaToJS(bound, scope));
            }
            ScriptableObject.putProperty(scope, "java", new ScriptJavaFunction());
            if (ref.args != null && !bindings.containsKey(ARGS)) { ScriptableObject.putProperty(scope, ARGS, ScriptableObject.callMethod(cx, (Scriptable) ScriptableObject.getProperty(scope, "JSON"), "parse", new Object[] {ref.args})); }
            for (Script prepared : included) { prepared.exec(cx, scope, scope); }
            Object result = script.exec(cx, scope, scope);
            return new Outcome(verdict(result), result, false);
        }
        catch (RhinoException e) {
            logFailure(name, e);
            turnOff(ref, disableOnError);
            return new Outcome(null, null, true);
        }
        catch (ScriptTimeout e) {
            logTimeout("Script " + name);
            turnOff(ref, disableOnError);
            return new Outcome(null, null, true);
        }
        catch (LinkageError e) {
            logLinkage(name, e);
            turnOff(ref, disableOnError);
            return new Outcome(null, null, true);
        }
        finally { leave(outer, outerScope, started); }
    }

    private static Scriptable array(Context cx, Scriptable scope, Object[] elements) {
        Object[] wrapped = new Object[elements.length];
        for (int i = 0; i < elements.length; i++) { wrapped[i] = Context.javaToJS(elements[i], scope); }
        return cx.newArray(scope, wrapped);
    }

    public static String current() { return current; }

    public static void tickStart() {
        usedNanos = 0L;
        tripped = false;
    }

    public static boolean overBudget() {
        long budget = Config.scripts.tickBudgetMs();
        if (budget <= 0L || usedNanos < budget * 1_000_000L) { return false; }
        if (!tripped) {
            tripped = true;
            ContentLog.LOGGER.error("Scripts used the {} ms budget of this tick, the rest wait for the next tick", budget);
        }
        return true;
    }

    @Nullable public static Scriptable scope() { return running; }

    private static long enter(String name, Scriptable entered) {
        current = name;
        running = entered;
        return depth++ == 0 ? System.nanoTime() : 0L;
    }

    private static void leave(String outer, @Nullable Scriptable outerScope, long started) {
        current = outer;
        running = outerScope;
        if (--depth == 0) { usedNanos += System.nanoTime() - started; }
    }

    static boolean mayLog(String name) {
        int limit = Config.scripts.errorLogLimit();
        if (limit <= 0) { return true; }
        int count = ERRORS.merge(name, 1, Integer::sum);
        if (count == limit + 1) { ContentLog.LOGGER.error("Script {} has logged {} errors, its later errors are not logged until the next reload", name, limit); }
        return count <= limit;
    }

    private static void logTimeout(String name) {
        PackErrors.markScript(current);
        if (mayLog(name)) { ContentLog.LOGGER.error("{} took longer than {} ms, stopped", name, ScriptFactory.limitMs()); }
    }

    public record Called(@Nullable String text, @Nullable String failure) {}

    public static Called callWith(ScriptRef ref, String argument) {
        Script script = compile(ref);
        ScriptableObject shared = sharedScope;
        if (script == null || shared == null) { return new Called(null, "it did not compile or was not found"); }
        try (Context cx = FACTORY.enterContext()) {
            ScriptFactory.arm(cx);
            Scriptable scope = cx.newObject(shared);
            scope.setPrototype(shared);
            scope.setParentScope(null);
            if (!(script.exec(cx, scope, scope) instanceof Function fn)) { return new Called(null, "it does not evaluate to a function"); }
            return new Called(text(cx, scope, fn.call(cx, scope, scope, new Object[] {argument})), null);
        }
        catch (RhinoException e) { FAILED.add(ref.key()); return new Called(null, e.getMessage()); }
        catch (ScriptTimeout e) { FAILED.add(ref.key()); return new Called(null, "it took longer than " + ScriptFactory.limitMs() + " ms"); }
    }

    @Nullable private static String text(Context cx, Scriptable scope, @Nullable Object result) {
        if (result == null || Undefined.isUndefined(result)) { return null; }
        if (result instanceof Scriptable && !(result instanceof Function)) { return Context.toString(NativeJSON.stringify(cx, scope, result, null, null)); }
        return Context.toString(result);
    }

    private static void turnOff(ScriptRef ref, boolean disableOnError) {
        if (!disableOnError) { return; }
        FAILED.add(ref.key());
        ContentLog.LOGGER.error("Script {} is turned off until the next reload", sourceName(ref));
    }

    @Nullable public static String call(@Nullable Function fn, Scriptable scope, Object[] args, String script) {
        if (fn == null) { return null; }
        String outer = current;
        Scriptable outerScope = running;
        long started = enter(script, scope);
        try (Context cx = FACTORY.enterContext()) {
            ScriptFactory.arm(cx);
            return verdict(fn.call(cx, scope, scope, args));
        }
        catch (RhinoException e) {
            logFailure("scheduled function of " + script, e);
            return null;
        }
        catch (ScriptTimeout e) {
            logTimeout("Script scheduled function of " + script);
            return null;
        }
        catch (LinkageError e) {
            logLinkage("scheduled function of " + script, e);
            return null;
        }
        finally { leave(outer, outerScope, started); }
    }

    @Nullable static Object invoke(Function fn, Object[] args, String script) {
        if (overBudget()) { return FAILED_CALL; }
        String outer = current;
        Scriptable outerScope = running;
        Scriptable scope = fn.getParentScope();
        long started = enter(script, scope);
        try (Context cx = FACTORY.enterContext()) {
            ScriptFactory.arm(cx);
            Object[] converted = new Object[args.length];
            for (int i = 0; i < args.length; i++) { converted[i] = Context.javaToJS(args[i], scope); }
            return fn.call(cx, scope, scope, converted);
        }
        catch (RhinoException e) {
            logFailure("function of " + script, e);
            return FAILED_CALL;
        }
        catch (ScriptTimeout e) {
            logTimeout("Script function of " + script);
            return FAILED_CALL;
        }
        catch (LinkageError e) {
            logLinkage("function of " + script, e);
            return FAILED_CALL;
        }
        finally { leave(outer, outerScope, started); }
    }

    @Nullable public static Object toJava(Object value, Class<?> type) {
        try (Context cx = FACTORY.enterContext()) {
            ScriptFactory.arm(cx);
            return Context.jsToJava(value, type);
        }
    }

    @Nullable private static String verdict(Object result) { return CANCEL.equals(Context.toString(result)) ? CANCEL : null; }

    private static void logLinkage(String sourceName, LinkageError e) {
        PackErrors.markScript(current);
        if (mayLog(sourceName)) { ContentLog.LOGGER.error("Script {} failed: a class it uses cannot be loaded on this side: {}", sourceName, e.toString()); }
    }

    private static void logFailure(String sourceName, RhinoException e) {
        PackErrors.markScript(current);
        if (!mayLog(sourceName)) { return; }
        ContentLog.LOGGER.error("Script {} failed: {}\n{}", sourceName, e.getMessage(), e.getScriptStackTrace()); }
}
