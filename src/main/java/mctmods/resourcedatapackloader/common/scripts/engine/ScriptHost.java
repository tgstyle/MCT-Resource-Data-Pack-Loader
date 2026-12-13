package mctmods.resourcedatapackloader.common.scripts.engine;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.PackErrors;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.rhino.ClassCache;
import mctmods.resourcedatapackloader.core.rhino.Context;
import mctmods.resourcedatapackloader.core.rhino.Function;
import mctmods.resourcedatapackloader.core.rhino.NativeJSON;
import mctmods.resourcedatapackloader.core.rhino.RhinoException;
import mctmods.resourcedatapackloader.core.rhino.Script;
import mctmods.resourcedatapackloader.core.rhino.Scriptable;
import mctmods.resourcedatapackloader.core.rhino.ScriptableObject;
import mctmods.resourcedatapackloader.core.rhino.Undefined;
import mctmods.resourcedatapackloader.core.rhino.Wrapper;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.MemberNames;
import mctmods.resourcedatapackloader.core.util.PackMarks;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;
import net.minecraft.item.ItemStack;

public final class ScriptHost {
    public static final ScriptHost SERVER = new ScriptHost("server", () -> Config.scripts.timeLimitMs, () -> Config.scripts.tickBudgetMs, false, ScriptEngine::warm);
    private static volatile Warmup clientWarmup = (cx, scope) -> {};
    public static final ScriptHost CLIENT = new ScriptHost("client", () -> 5, () -> 0L, true, (cx, scope) -> clientWarmup.warm(cx, scope));
    private static final String ARGS = "args";
    private final String side;
    private final LongSupplier tickBudget;
    private final boolean disableAlways;
    private final Warmup warmup;
    private final ScriptFactory factory;
    private final ScriptStrikes strikes = new ScriptStrikes();
    private final Map<String, Script> compiled = new ConcurrentHashMap<>();
    private final Set<String> failedKeys = ConcurrentHashMap.newKeySet();
    private final Map<String, Integer> errors = new ConcurrentHashMap<>();
    private volatile ScriptableObject sharedScope;
    private String current = "";
    @Nullable private Scriptable running;
    private int depth;
    private long usedNanos;
    private boolean tripped;

    public interface Warmup {
        void warm(Context cx, ScriptableObject scope);
    }

    private ScriptHost(String side, IntSupplier limit, LongSupplier tickBudget, boolean disableAlways, Warmup warmup) {
        this.side = side;
        this.tickBudget = tickBudget;
        this.disableAlways = disableAlways;
        this.warmup = warmup;
        this.factory = new ScriptFactory(limit);
    }

    public static void clientWarmup(Warmup warmup) { clientWarmup = warmup; }

    public void reload() {
        MemberNames.preload();
        compiled.clear();
        failedKeys.clear();
        errors.clear();
        strikes.clear();
        try (Context cx = factory.enterContext()) {
            ScriptableObject scope = cx.initSafeStandardObjects(null, true);
            sharedScope = scope;
            ClassCache.get(scope).setMemberRemapper(ScriptNames.get());
            warmup.warm(cx, scope);
        }
    }

    public void prepare() {
        if (sharedScope == null) { reload(); }
    }

    @Nullable
    private Script compile(ScriptRef ref) {
        String key = ref.key();
        if (failedKeys.contains(key)) {
            return null;
        }
        Script cached = compiled.get(key);
        if (cached != null) {
            return cached;
        }
        String sourceName = ScriptEngine.sourceName(ref);
        String source = ref.inline;
        if (source == null) {
            source = PackManager.get().read(ref.namespace, ref.path.substring("scripts/".length(), ref.path.length() - ".js".length()), PackManager.SCRIPTS, "js");
            if (source == null) {
                PackErrors.markNamespace(ref.namespace);
                ContentLog.LOGGER.error("Script {} not found", sourceName);
                failedKeys.add(key);
                return null;
            }
        }
        try (Context cx = factory.enterContext()) {
            factory.arm(cx);
            Script script = cx.compileString(source, sourceName, 1, null);
            compiled.put(key, script);
            return script;
        } catch (RhinoException e) {
            PackErrors.markNamespace(ref.namespace);
            ContentLog.LOGGER.error("Script {} did not compile: {}", sourceName, e.getMessage());
            failedKeys.add(key);
            return null;
        }
    }

    @Nullable
    public String run(@Nullable ScriptRef ref, Map<String, Object> bindings, boolean disableOnError, @Nullable String entry) {
        return execute(ref, bindings, disableOnError, entry).verdict;
    }

    public boolean failed(@Nullable ScriptRef ref, Map<String, Object> bindings) {
        return execute(ref, bindings, false, null).failed;
    }

    @Nullable
    public ItemStack stack(@Nullable ScriptRef ref, Map<String, Object> bindings) {
        if (ref == null) { return null; }
        Outcome outcome = execute(ref, bindings, false, null);
        if (outcome.verdict != null) { return ItemStack.EMPTY; }
        Object value = outcome.result instanceof Wrapper ? ((Wrapper) outcome.result).unwrap() : outcome.result;
        if (value instanceof ItemStack) { return (ItemStack) value; }
        if (!outcome.failed && value != null && !Undefined.isUndefined(value) && mayLog(ScriptEngine.sourceName(ref))) {
            PackErrors.markNamespace(ref.namespace);
            ContentLog.LOGGER.error("Script {} returned neither an item stack nor \"cancel\", so the result is kept", ScriptEngine.sourceName(ref));
        }
        return null;
    }

    @Nullable
    public Object result(ScriptRef ref, Map<String, Object> bindings, Object failure) {
        if (overBudget()) { return failure; }
        Outcome outcome = execute(ref, bindings, false, null);
        return outcome.failed ? failure : outcome.result;
    }

    @Nullable
    public Object toJava(Object value, Class<?> type) {
        try (Context cx = factory.enterContext()) {
            factory.arm(cx);
            return Context.jsToJava(value, type);
        }
    }

    @Nullable
    public String text(@Nullable ScriptRef ref, Map<String, Object> bindings) {
        if (ref == null) { return null; }
        Outcome outcome = execute(ref, bindings, false, null);
        if (outcome.verdict != null) { return ScriptEngine.CANCEL; }
        Object value = outcome.result instanceof Wrapper ? ((Wrapper) outcome.result).unwrap() : outcome.result;
        if (value instanceof CharSequence) { return value.toString(); }
        if (!outcome.failed && value != null && !Undefined.isUndefined(value) && mayLog(ScriptEngine.sourceName(ref))) {
            PackErrors.markNamespace(ref.namespace);
            ContentLog.LOGGER.error("Script {} returned neither text nor \"cancel\", so the result is kept", ScriptEngine.sourceName(ref));
        }
        return null;
    }

    private static final class Outcome {
        @Nullable private final String verdict;
        @Nullable private final Object result;
        private final boolean failed;

        private Outcome(@Nullable Object result, boolean failed) {
            this.verdict = verdict(result);
            this.result = result;
            this.failed = failed;
        }
    }

    private Outcome execute(@Nullable ScriptRef ref, Map<String, Object> bindings, boolean disableOnError, @Nullable String entry) {
        String pack = ref == null || ref.path == null ? null : PackManager.get().getPackName(ref.namespace, ref.path);
        return PackMarks.during(pack, () -> executeIn(ref, bindings, disableOnError, entry));
    }

    private Outcome executeIn(@Nullable ScriptRef ref, Map<String, Object> bindings, boolean disableOnError, @Nullable String entry) {
        if (ref == null) {
            return new Outcome(null, false);
        }
        Script script = compile(ref);
        ScriptableObject shared = sharedScope;
        if (script == null || shared == null) {
            return new Outcome(null, true);
        }
        List<Script> included = new ArrayList<>();
        for (ScriptRef include : ref.includes) {
            Script prepared = compile(include);
            if (prepared == null) { return new Outcome(null, true); }
            included.add(prepared);
        }
        if (overBudget()) { return new Outcome(null, false); }
        String name = ScriptEngine.sourceName(ref);
        String outer = current;
        Scriptable outerScope = running;
        long started = enter(name, shared);
        try (Context cx = factory.enterContext()) {
            factory.arm(cx);
            Scriptable runScope = cx.newObject(shared);
            runScope.setPrototype(shared);
            runScope.setParentScope(null);
            running = runScope;
            for (Map.Entry<String, Object> binding : bindings.entrySet()) {
                Object bound = binding.getValue();
                ScriptableObject.putProperty(runScope, binding.getKey(), bound instanceof Object[] ? array(cx, runScope, (Object[]) bound) : Context.javaToJS(bound, runScope));
            }
            ScriptableObject.putProperty(runScope, "java", new ScriptJavaFunction());
            if (ref.args != null && !bindings.containsKey(ARGS)) { ScriptableObject.putProperty(runScope, ARGS, ScriptableObject.callMethod(cx, (Scriptable) ScriptableObject.getProperty(runScope, "JSON"), "parse", new Object[] {ref.args})); }
            for (Script prepared : included) { prepared.exec(cx, runScope, runScope); }
            Object value = script.exec(cx, runScope, runScope);
            strikes.clean(ref.key());
            return new Outcome(value, false);
        } catch (RhinoException e) {
            logFailure(name, e);
            strike(ref, disableOnError, entry, String.valueOf(e.getMessage()));
            return new Outcome(null, true);
        } catch (ScriptTimeout e) {
            logTimeout("Script " + name);
            strike(ref, disableOnError, entry, "took longer than " + factory.limitMs() + " ms");
            return new Outcome(null, true);
        } catch (LinkageError e) {
            logLinkage(name, e);
            strike(ref, disableOnError, entry, e.toString());
            return new Outcome(null, true);
        } finally {
            leave(outer, outerScope, started);
        }
    }

    private static Scriptable array(Context cx, Scriptable scope, Object[] elements) {
        Object[] wrapped = new Object[elements.length];
        for (int i = 0; i < elements.length; i++) { wrapped[i] = Context.javaToJS(elements[i], scope); }
        return cx.newArray(scope, wrapped);
    }

    public String current() { return current; }

    public void tickStart() {
        usedNanos = 0L;
        tripped = false;
    }

    public boolean overBudget() {
        long budget = tickBudget.getAsLong();
        if (budget <= 0L || usedNanos < budget * 1_000_000L) { return false; }
        if (!tripped) {
            tripped = true;
            ContentLog.LOGGER.error("Scripts used the {} ms budget of this tick, the rest wait for the next tick", budget);
        }
        return true;
    }

    @Nullable public Scriptable scope() { return running; }

    private long enter(String name, Scriptable entered) {
        current = name;
        running = entered;
        return depth++ == 0 ? System.nanoTime() : 0L;
    }

    private void leave(String outer, @Nullable Scriptable outerScope, long started) {
        current = outer;
        running = outerScope;
        if (--depth == 0) { usedNanos += System.nanoTime() - started; }
    }

    boolean mayLog(String name) {
        int limit = Config.scripts.errorLogLimit;
        if (limit <= 0) { return true; }
        int count = errors.merge(name, 1, Integer::sum);
        if (count == limit + 1) { ContentLog.LOGGER.error("Script {} has logged {} errors, its later errors are not logged until the next reload", name, limit); }
        return count <= limit;
    }

    private void logTimeout(String name) {
        PackErrors.markScript(current);
        if (mayLog(name)) { ContentLog.LOGGER.error("{} took longer than {} ms, stopped", name, factory.limitMs()); }
    }

    public ScriptEngine.Called callWith(ScriptRef ref, String argument) {
        prepare();
        Script script = compile(ref);
        ScriptableObject shared = sharedScope;
        if (script == null || shared == null) { return new ScriptEngine.Called(null, "it did not compile or was not found"); }
        try (Context cx = factory.enterContext()) {
            factory.arm(cx);
            Scriptable scope = cx.newObject(shared);
            scope.setPrototype(shared);
            scope.setParentScope(null);
            Object evaluated = script.exec(cx, scope, scope);
            if (!(evaluated instanceof Function)) { return new ScriptEngine.Called(null, "it does not evaluate to a function"); }
            Function fn = (Function) evaluated;
            return new ScriptEngine.Called(text(cx, scope, fn.call(cx, scope, scope, new Object[] {argument})), null);
        }
        catch (RhinoException e) { failedKeys.add(ref.key()); return new ScriptEngine.Called(null, e.getMessage()); }
        catch (ScriptTimeout e) { failedKeys.add(ref.key()); return new ScriptEngine.Called(null, "it took longer than " + factory.limitMs() + " ms"); }
    }

    @Nullable private static String text(Context cx, Scriptable scope, @Nullable Object result) {
        if (result == null || Undefined.isUndefined(result)) { return null; }
        if (result instanceof Scriptable && !(result instanceof Function)) { return Context.toString(NativeJSON.stringify(cx, scope, result, null, null)); }
        return Context.toString(result);
    }

    private void strike(ScriptRef ref, boolean disableOnError, @Nullable String entry, String error) {
        if (!disableAlways && !disableOnError) { return; }
        String key = ref.key();
        if (!strikes.fail(key)) { return; }
        failedKeys.add(key);
        ContentLog.LOGGER.error("Script {} ({} side) is turned off until the next reload after {} failures in a row; entry {}; last error: {}", ScriptEngine.sourceName(ref), side, ScriptStrikes.LIMIT, entry != null ? entry : "none", error);
    }

    @Nullable
    public String call(@Nullable Function fn, Scriptable scope, Object[] args, String script) {
        if (fn == null) {
            return null;
        }
        String outer = current;
        Scriptable outerScope = running;
        long started = enter(script, scope);
        try (Context cx = factory.enterContext()) {
            factory.arm(cx);
            return verdict(fn.call(cx, scope, scope, args));
        } catch (RhinoException e) {
            logFailure("scheduled function of " + script, e);
            return null;
        } catch (ScriptTimeout e) {
            logTimeout("Script scheduled function of " + script);
            return null;
        } catch (LinkageError e) {
            logLinkage("scheduled function of " + script, e);
            return null;
        } finally {
            leave(outer, outerScope, started);
        }
    }

    @Nullable
    Object invoke(Function fn, Object[] args, String script) {
        if (overBudget()) { return ScriptEngine.FAILED_CALL; }
        String outer = current;
        Scriptable outerScope = running;
        Scriptable scope = fn.getParentScope();
        long started = enter(script, scope);
        try (Context cx = factory.enterContext()) {
            factory.arm(cx);
            Object[] converted = new Object[args.length];
            for (int i = 0; i < args.length; i++) { converted[i] = Context.javaToJS(args[i], scope); }
            return fn.call(cx, scope, scope, converted);
        } catch (RhinoException e) {
            logFailure("function of " + script, e);
            return ScriptEngine.FAILED_CALL;
        } catch (ScriptTimeout e) {
            logTimeout("Script function of " + script);
            return ScriptEngine.FAILED_CALL;
        } catch (LinkageError e) {
            logLinkage("function of " + script, e);
            return ScriptEngine.FAILED_CALL;
        } finally {
            leave(outer, outerScope, started);
        }
    }

    @Nullable
    private static String verdict(Object result) {
        return ScriptEngine.CANCEL.equals(Context.toString(result)) ? ScriptEngine.CANCEL : null;
    }

    private void logLinkage(String sourceName, LinkageError e) {
        PackErrors.markScript(current);
        if (mayLog(sourceName)) { ContentLog.LOGGER.error("Script {} failed: a class it uses cannot be loaded on this side: {}", sourceName, e.toString()); }
    }

    private void logFailure(String sourceName, RhinoException e) {
        PackErrors.markScript(current);
        if (!mayLog(sourceName)) { return; }
        ContentLog.LOGGER.error("Script {} failed: {}\n{}", sourceName, e.getMessage(), e.getScriptStackTrace());
    }
}
