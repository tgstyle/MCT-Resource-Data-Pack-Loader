package mctmods.resourcedatapackloader.common.scripts.engine;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.RdplApi;
import mctmods.resourcedatapackloader.common.scripts.ScriptData;
import mctmods.resourcedatapackloader.common.scripts.ScriptMemory;
import mctmods.resourcedatapackloader.common.scripts.ScriptValues;
import mctmods.resourcedatapackloader.common.util.PackErrors;
import mctmods.resourcedatapackloader.core.rhino.Context;
import mctmods.resourcedatapackloader.core.rhino.Function;
import mctmods.resourcedatapackloader.core.rhino.NativeJavaClass;
import mctmods.resourcedatapackloader.core.rhino.Scriptable;
import mctmods.resourcedatapackloader.core.rhino.ScriptableObject;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Map;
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
    static final Object FAILED_CALL = new Object();

    private ScriptEngine() {}

    static void warm(Context cx, ScriptableObject scope) {
        ScriptMemory.reset();
        Context.javaToJS(ItemStack.EMPTY, scope);
        Context.javaToJS(new CompoundTag(), scope);
        Context.javaToJS(new RdplApi(null, null), scope);
        ScriptValues.fromTag(StringTag.valueOf(""));
        Context.javaToJS(new ScriptData().world(), scope);
        Context.javaToJS(ScriptMemory.shared(), scope);
        new NativeJavaClass(scope, ServerPlayer.class);
        new NativeJavaClass(scope, ServerLevel.class);
        if (ServerLifecycleHooks.getCurrentServer() != null) { ScriptValues.fromTag(ScriptValues.toTag("warm", new ItemStack(Items.STONE))); }
        ScriptValues.fromTag(ScriptValues.toTag("warm", cx.newArray(scope, new Object[] {1.0D, "a"})));
    }

    public static void reload() { ScriptHost.SERVER.reload(); }

    public static String sourceName(ScriptRef ref) { return ref.path != null ? ref.namespace + ":" + ref.path : ref.key(); }

    public static void logHeldBack(ScriptRef ref, @Nullable String entry) {
        String name = sourceName(ref);
        PackErrors.markNamespace(ref.namespace);
        if (!mayLog(name)) { return; }
        if (entry == null) { ContentLog.LOGGER.error("The when script {} failed, so the entry it gates is held back", name); }
        else { ContentLog.LOGGER.error("Entry {} is held back: its when script {} failed", entry, name); }
    }

    public static void prepare() { ScriptHost.SERVER.prepare(); }

    @Nullable public static String run(@Nullable ScriptRef ref, Map<String, Object> bindings) { return ScriptHost.SERVER.run(ref, bindings, false, null); }

    @Nullable public static String run(@Nullable ScriptRef ref, Map<String, Object> bindings, boolean disableOnError) { return ScriptHost.SERVER.run(ref, bindings, disableOnError, null); }

    @Nullable public static String run(@Nullable ScriptRef ref, Map<String, Object> bindings, boolean disableOnError, @Nullable String entry) { return ScriptHost.SERVER.run(ref, bindings, disableOnError, entry); }

    public static boolean failed(@Nullable ScriptRef ref, Map<String, Object> bindings) { return ScriptHost.SERVER.failed(ref, bindings); }

    @Nullable public static ItemStack stack(@Nullable ScriptRef ref, Map<String, Object> bindings) { return ScriptHost.SERVER.stack(ref, bindings); }

    @Nullable public static Object result(ScriptRef ref, Map<String, Object> bindings, Object failure) { return ScriptHost.SERVER.result(ref, bindings, failure); }

    @Nullable public static String text(@Nullable ScriptRef ref, Map<String, Object> bindings) { return ScriptHost.SERVER.text(ref, bindings); }

    public static String current() { return ScriptHost.SERVER.current(); }

    public static void tickStart() { ScriptHost.SERVER.tickStart(); }

    public static boolean overBudget() { return ScriptHost.SERVER.overBudget(); }

    @Nullable public static Scriptable scope() { return ScriptHost.SERVER.scope(); }

    static boolean mayLog(String name) { return ScriptHost.SERVER.mayLog(name); }

    public record Called(@Nullable String text, @Nullable String failure) {}

    public static Called callWith(ScriptRef ref, String argument) { return ScriptHost.SERVER.callWith(ref, argument); }

    @Nullable public static String call(@Nullable Function fn, Scriptable scope, Object[] args, String script) { return ScriptHost.SERVER.call(fn, scope, args, script); }

    @Nullable public static Object toJava(Object value, Class<?> type) { return ScriptHost.SERVER.toJava(value, type); }
}
