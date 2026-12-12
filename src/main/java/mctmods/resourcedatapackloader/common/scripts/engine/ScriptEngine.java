package mctmods.resourcedatapackloader.common.scripts.engine;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.RdplApi;
import mctmods.resourcedatapackloader.common.scripts.ScriptData;
import mctmods.resourcedatapackloader.common.scripts.ScriptMemory;
import mctmods.resourcedatapackloader.common.scripts.ScriptValues;
import mctmods.resourcedatapackloader.common.util.PackErrors;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.rhino.ClassCache;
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
import mctmods.resourcedatapackloader.core.util.MemberNames;
import mctmods.resourcedatapackloader.core.util.PackMarks;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.world.WorldServer;

public final class ScriptEngine {
    public static final String CANCEL = "cancel";
    static final Object FAILED_CALL = new Object();
    private static final String ARGS = "args";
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

    private ScriptEngine() {
    }

    public static void reload() {
        MemberNames.preload();
        COMPILED.clear();
        FAILED.clear();
        ERRORS.clear();
        try (Context cx = FACTORY.enterContext()) {
            sharedScope = cx.initSafeStandardObjects(null, true);
            ClassCache.get(sharedScope).setMemberRemapper(ScriptNames.get());
            Context.javaToJS(ItemStack.EMPTY, sharedScope);
            Context.javaToJS(new NBTTagCompound(), sharedScope);
            Context.javaToJS(new RdplApi(null, null), sharedScope);
            ScriptValues.fromTag(new NBTTagString(""));
            Context.javaToJS(new ScriptData("rdpl_warm").world(), sharedScope);
            Context.javaToJS(ScriptMemory.shared(), sharedScope);
            new NativeJavaClass(sharedScope, EntityPlayerMP.class);
            new NativeJavaClass(sharedScope, WorldServer.class);
            ScriptValues.fromTag(ScriptValues.toTag("warm", ItemStack.EMPTY));
            ScriptValues.fromTag(ScriptValues.toTag("warm", cx.newArray(sharedScope, new Object[] {1.0D, "a"})));
        }
    }

    @Nullable
    private static Script compile(ScriptRef ref) {
        String key = ref.key();
        if (FAILED.contains(key)) {
            return null;
        }
        Script cached = COMPILED.get(key);
        if (cached != null) {
            return cached;
        }
        String sourceName = sourceName(ref);
        String source = ref.inline;
        if (source == null) {
            source = PackManager.get().read(ref.namespace, ref.path.substring("scripts/".length(), ref.path.length() - ".js".length()), PackManager.SCRIPTS, "js");
            if (source == null) {
                PackErrors.markNamespace(ref.namespace);
                ContentLog.LOGGER.error("Script {} not found", sourceName);
                FAILED.add(key);
                return null;
            }
        }
        try (Context cx = FACTORY.enterContext()) {
            ScriptFactory.arm(cx);
            Script script = cx.compileString(source, sourceName, 1, null);
            COMPILED.put(key, script);
            return script;
        } catch (RhinoException e) {
            PackErrors.markNamespace(ref.namespace);
            ContentLog.LOGGER.error("Script {} did not compile: {}", sourceName, e.getMessage());
            FAILED.add(key);
            return null;
        }
    }

    public static String sourceName(ScriptRef ref) {
        return ref.path != null ? ref.namespace + ":" + ref.path : ref.key();
    }

    public static void logHeldBack(ScriptRef ref, @Nullable String entry) {
        String name = sourceName(ref);
        PackErrors.markNamespace(ref.namespace);
        if (!mayLog(name)) { return; }
        if (entry == null) { ContentLog.LOGGER.error("The when script {} failed, so the entry it gates is held back", name); } else { ContentLog.LOGGER.error("Entry {} is held back: its when script {} failed", entry, name); }
    }

    public static void prepare() {
        if (sharedScope == null) { reload(); }
    }

    @Nullable
    public static String run(@Nullable ScriptRef ref, Map<String, Object> bindings) {
        return run(ref, bindings, false);
    }

    @Nullable
    public static String run(@Nullable ScriptRef ref, Map<String, Object> bindings, boolean disableOnError) {
        return execute(ref, bindings, disableOnError).verdict;
    }

    public static boolean failed(@Nullable ScriptRef ref, Map<String, Object> bindings) {
        return execute(ref, bindings, false).failed;
    }

    @Nullable
    public static ItemStack stack(@Nullable ScriptRef ref, Map<String, Object> bindings) {
        if (ref == null) { return null; }
        Outcome outcome = execute(ref, bindings, false);
        if (outcome.verdict != null) { return ItemStack.EMPTY; }
        Object value = outcome.result instanceof Wrapper ? ((Wrapper) outcome.result).unwrap() : outcome.result;
        if (value instanceof ItemStack) { return (ItemStack) value; }
        if (!outcome.failed && value != null && !Undefined.isUndefined(value) && mayLog(sourceName(ref))) {
            PackErrors.markNamespace(ref.namespace);
            ContentLog.LOGGER.error("Script {} returned neither an item stack nor \"cancel\", so the result is kept", sourceName(ref));
        }
        return null;
    }

    @Nullable
    public static Object result(ScriptRef ref, Map<String, Object> bindings, Object failure) {
        if (overBudget()) { return failure; }
        Outcome outcome = execute(ref, bindings, false);
        return outcome.failed ? failure : outcome.result;
    }

    @Nullable
    public static Object toJava(Object value, Class<?> type) {
        try (Context cx = FACTORY.enterContext()) {
            ScriptFactory.arm(cx);
            return Context.jsToJava(value, type);
        }
    }

    @Nullable
    public static String text(@Nullable ScriptRef ref, Map<String, Object> bindings) {
        if (ref == null) { return null; }
        Outcome outcome = execute(ref, bindings, false);
        if (outcome.verdict != null) { return CANCEL; }
        Object value = outcome.result instanceof Wrapper ? ((Wrapper) outcome.result).unwrap() : outcome.result;
        if (value instanceof CharSequence) { return value.toString(); }
        if (!outcome.failed && value != null && !Undefined.isUndefined(value) && mayLog(sourceName(ref))) {
            PackErrors.markNamespace(ref.namespace);
            ContentLog.LOGGER.error("Script {} returned neither text nor \"cancel\", so the result is kept", sourceName(ref));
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

    private static Outcome execute(@Nullable ScriptRef ref, Map<String, Object> bindings, boolean disableOnError) {
        String pack = ref == null || ref.path == null ? null : PackManager.get().getPackName(ref.namespace, ref.path);
        return PackMarks.during(pack, () -> executeIn(ref, bindings, disableOnError));
    }

    private static Outcome executeIn(@Nullable ScriptRef ref, Map<String, Object> bindings, boolean disableOnError) {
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
        String name = sourceName(ref);
        String outer = current;
        Scriptable outerScope = running;
        long started = enter(name, shared);
        try (Context cx = FACTORY.enterContext()) {
            ScriptFactory.arm(cx);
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
            return new Outcome(script.exec(cx, runScope, runScope), false);
        } catch (RhinoException e) {
            logFailure(name, e);
            turnOff(ref, disableOnError);
            return new Outcome(null, true);
        } catch (ScriptTimeout e) {
            logTimeout("Script " + name);
            turnOff(ref, disableOnError);
            return new Outcome(null, true);
        } catch (LinkageError e) {
            logLinkage(name, e);
            turnOff(ref, disableOnError);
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

    public static String current() { return current; }

    public static void tickStart() {
        usedNanos = 0L;
        tripped = false;
    }

    public static boolean overBudget() {
        long budget = Config.scripts.tickBudgetMs;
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
        int limit = Config.scripts.errorLogLimit;
        if (limit <= 0) { return true; }
        int count = ERRORS.merge(name, 1, Integer::sum);
        if (count == limit + 1) { ContentLog.LOGGER.error("Script {} has logged {} errors, its later errors are not logged until the next reload", name, limit); }
        return count <= limit;
    }

    private static void logTimeout(String name) {
        PackErrors.markScript(current);
        if (mayLog(name)) { ContentLog.LOGGER.error("{} took longer than {} ms, stopped", name, ScriptFactory.limitMs()); }
    }

    public static final class Called {
        @Nullable public final String text;
        @Nullable public final String failure;

        private Called(@Nullable String text, @Nullable String failure) {
            this.text = text;
            this.failure = failure;
        }
    }

    public static Called callWith(ScriptRef ref, String argument) {
        prepare();
        Script script = compile(ref);
        ScriptableObject shared = sharedScope;
        if (script == null || shared == null) { return new Called(null, "it did not compile or was not found"); }
        try (Context cx = FACTORY.enterContext()) {
            ScriptFactory.arm(cx);
            Scriptable scope = cx.newObject(shared);
            scope.setPrototype(shared);
            scope.setParentScope(null);
            Object evaluated = script.exec(cx, scope, scope);
            if (!(evaluated instanceof Function)) { return new Called(null, "it does not evaluate to a function"); }
            Function fn = (Function) evaluated;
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

    @Nullable
    public static String call(@Nullable Function fn, Scriptable scope, Object[] args, String script) {
        if (fn == null) {
            return null;
        }
        String outer = current;
        Scriptable outerScope = running;
        long started = enter(script, scope);
        try (Context cx = FACTORY.enterContext()) {
            ScriptFactory.arm(cx);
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
    static Object invoke(Function fn, Object[] args, String script) {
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
        } catch (RhinoException e) {
            logFailure("function of " + script, e);
            return FAILED_CALL;
        } catch (ScriptTimeout e) {
            logTimeout("Script function of " + script);
            return FAILED_CALL;
        } catch (LinkageError e) {
            logLinkage("function of " + script, e);
            return FAILED_CALL;
        } finally {
            leave(outer, outerScope, started);
        }
    }

    @Nullable
    private static String verdict(Object result) {
        return CANCEL.equals(Context.toString(result)) ? CANCEL : null;
    }

    private static void logLinkage(String sourceName, LinkageError e) {
        PackErrors.markScript(current);
        if (mayLog(sourceName)) { ContentLog.LOGGER.error("Script {} failed: a class it uses cannot be loaded on this side: {}", sourceName, e.toString()); }
    }

    private static void logFailure(String sourceName, RhinoException e) {
        PackErrors.markScript(current);
        if (!mayLog(sourceName)) { return; }
        ContentLog.LOGGER.error("Script {} failed: {}\n{}", sourceName, e.getMessage(), e.getScriptStackTrace());
    }
}
