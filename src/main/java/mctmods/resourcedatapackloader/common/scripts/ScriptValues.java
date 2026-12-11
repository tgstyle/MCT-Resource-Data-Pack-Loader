package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.core.rhino.Context;
import mctmods.resourcedatapackloader.core.rhino.Function;
import mctmods.resourcedatapackloader.core.rhino.NativeArray;
import mctmods.resourcedatapackloader.core.rhino.NativeObject;
import mctmods.resourcedatapackloader.core.rhino.Scriptable;
import mctmods.resourcedatapackloader.core.rhino.ScriptableObject;
import mctmods.resourcedatapackloader.core.rhino.Undefined;
import mctmods.resourcedatapackloader.core.rhino.Wrapper;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.nbt.ByteTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.DoubleTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.RegistryOps;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class ScriptValues {
    private static final String TYPE = "rdpl_type";
    private static final String ARRAY = "array";
    private static final String STACK = "stack";
    private static final String NBT = "nbt";
    private static final String LENGTH = "n";
    private static final String SLOT = "v";
    private static final int MAX_DEPTH = 16;
    private static final int MAX_BYTES = 64 * 1024;

    private ScriptValues() {}

    public static Tag toTag(String key, Object value) {
        Tag tag = encode(key, value, 0, Collections.newSetFromMap(new IdentityHashMap<>()));
        if (tag == null) { throw refuse(key, "is null or undefined"); }
        if (size(key, tag) > MAX_BYTES) { throw refuse(key, "is larger than 64 KB"); }
        return tag;
    }

    @Nullable public static Object fromTag(Tag tag) {
        return switch (tag) {
            case StringTag(String text) -> text;
            case DoubleTag(double number) -> number;
            case ByteTag(byte flag) -> flag != 0;
            case CompoundTag compound -> decode(compound);
            default -> null;
        };
    }

    public static ItemStack readStack(CompoundTag saved) { return ItemStack.OPTIONAL_CODEC.parse(ops(), saved).result().orElse(ItemStack.EMPTY); }

    private static RegistryOps<Tag> ops() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) { throw new IllegalStateException("Script data reads and writes item stacks only while a server is running"); }
        return server.registryAccess().createSerializationContext(NbtOps.INSTANCE);
    }

    private static IllegalArgumentException refuse(String where, String why) {
        return new IllegalArgumentException("Script data " + where + " " + why + ", so nothing is stored and the old value stays");
    }

    private static int size(String key, Tag tag) {
        CompoundTag holder = new CompoundTag();
        holder.put(SLOT, tag);
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try { NbtIo.write(holder, new DataOutputStream(bytes)); }
        catch (IOException bad) { throw refuse(key, "cannot be measured: " + bad.getMessage()); }
        return bytes.size();
    }

    private static boolean absent(@Nullable Object value) {
        return value == null || value == Scriptable.NOT_FOUND || Undefined.isUndefined(value);
    }

    @Nullable private static Tag encode(String where, @Nullable Object value, int depth, Set<Object> path) {
        Object given = value instanceof Wrapper wrapper ? wrapper.unwrap() : value;
        if (absent(given)) { return null; }
        if (depth > MAX_DEPTH) { throw refuse(where, "is nested deeper than " + MAX_DEPTH + " levels"); }
        switch (given) {
            case CharSequence text -> { return StringTag.valueOf(text.toString()); }
            case Number number -> { return DoubleTag.valueOf(number.doubleValue()); }
            case Boolean flag -> { return ByteTag.valueOf(flag); }
            case ItemStack stack -> { return typed(STACK, STACK, saveStack(where, stack)); }
            case CompoundTag compound -> { return typed(NBT, NBT, compound.copy()); }
            case Function _ -> throw refuse(where, "holds a function");
            default -> { }
        }
        if (given instanceof Map || given instanceof List) {
            if (!path.add(given)) { throw refuse(where, "holds a value that contains itself"); }
            try { return container(where, given, depth, path); }
            finally { path.remove(given); }
        }
        throw refuse(where, "holds a " + given.getClass().getSimpleName() + ", and script data holds text, numbers, true/false, objects, arrays, item stacks and nbt only");
    }

    public static Tag saveStack(String where, ItemStack stack) {
        Tag saved = ItemStack.OPTIONAL_CODEC.encodeStart(ops(), stack).result().orElse(null);
        if (saved == null) { throw refuse(where, "holds an item stack that cannot be saved"); }
        return saved;
    }

    private static CompoundTag typed(String type, String slot, Tag held) {
        CompoundTag tag = new CompoundTag();
        tag.putString(TYPE, type);
        tag.put(slot, held);
        return tag;
    }

    private static CompoundTag container(String where, Object given, int depth, Set<Object> path) {
        if (given instanceof NativeArray source) { return array(where, elements(source), depth, path); }
        if (given instanceof NativeObject source) { return object(where, source, depth, path); }
        if (given instanceof Map<?, ?> source) { return map(where, source, depth, path); }
        return array(where, (List<?>) given, depth, path);
    }

    private static List<Object> elements(NativeArray source) {
        long length = source.getLength();
        if (length > MAX_BYTES) { throw refuse("array", "has " + length + " elements, more than fit in 64 KB"); }
        List<Object> found = new ArrayList<>();
        for (int i = 0; i < length; i++) { found.add(ScriptableObject.getProperty(source, i)); }
        return found;
    }

    private static CompoundTag array(String where, List<?> items, int depth, Set<Object> path) {
        CompoundTag tag = new CompoundTag();
        tag.putString(TYPE, ARRAY);
        tag.putDouble(LENGTH, items.size());
        for (int i = 0; i < items.size(); i++) {
            Tag element = encode(where + "[" + i + "]", items.get(i), depth + 1, path);
            if (element != null) { tag.put(Integer.toString(i), element); }
        }
        return tag;
    }

    private static CompoundTag object(String where, NativeObject source, int depth, Set<Object> path) {
        CompoundTag tag = new CompoundTag();
        for (Object id : source.getIds()) {
            String name = id.toString();
            Object member = id instanceof Integer index ? ScriptableObject.getProperty(source, index) : ScriptableObject.getProperty(source, name);
            put(tag, where, name, member, depth, path);
        }
        return tag;
    }

    private static CompoundTag map(String where, Map<?, ?> source, int depth, Set<Object> path) {
        CompoundTag tag = new CompoundTag();
        for (Map.Entry<?, ?> entry : source.entrySet()) { put(tag, where, String.valueOf(entry.getKey()), entry.getValue(), depth, path); }
        return tag;
    }

    private static void put(CompoundTag into, String where, String name, @Nullable Object member, int depth, Set<Object> path) {
        if (TYPE.equals(name)) { throw refuse(where, "uses the reserved key " + TYPE); }
        Tag element = encode(where + "." + name, member, depth + 1, path);
        if (element != null) { into.put(name, element); }
    }

    @Nullable private static Object decode(CompoundTag tag) {
        String type = tag.getStringOr(TYPE, "");
        if (STACK.equals(type)) { return readStack(tag.getCompoundOrEmpty(STACK)); }
        if (NBT.equals(type)) { return tag.getCompoundOrEmpty(NBT).copy(); }
        Scriptable scope = ScriptEngine.scope();
        Context cx = Context.getCurrentContext();
        if (!type.isEmpty() && !ARRAY.equals(type)) { return null; }
        if (scope == null || cx == null) { return tag.toString(); }
        return ARRAY.equals(type) ? rebuildArray(tag, cx, scope) : rebuildObject(tag, cx, scope);
    }

    private static Scriptable rebuildArray(CompoundTag tag, Context cx, Scriptable scope) {
        Object[] items = new Object[(int) tag.getDoubleOr(LENGTH, 0.0D)];
        for (int i = 0; i < items.length; i++) {
            Tag held = tag.get(Integer.toString(i));
            items[i] = held == null ? Undefined.instance : Context.javaToJS(fromTag(held), scope);
        }
        return cx.newArray(scope, items);
    }

    private static Scriptable rebuildObject(CompoundTag tag, Context cx, Scriptable scope) {
        Scriptable object = cx.newObject(scope);
        for (Map.Entry<String, Tag> entry : tag.entrySet()) {
            Object member = fromTag(entry.getValue());
            if (member != null) { ScriptableObject.putProperty(object, entry.getKey(), Context.javaToJS(member, scope)); }
        }
        return object;
    }
}
