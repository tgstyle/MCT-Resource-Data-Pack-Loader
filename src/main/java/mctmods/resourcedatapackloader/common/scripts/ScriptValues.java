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
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagString;
import net.minecraftforge.common.util.Constants;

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

    public static NBTBase toTag(String key, Object value) {
        NBTBase tag = encode(key, value, 0, Collections.newSetFromMap(new IdentityHashMap<>()));
        if (tag == null) { throw refuse(key, "is null or undefined"); }
        if (size(key, tag) > MAX_BYTES) { throw refuse(key, "is larger than 64 KB"); }
        return tag;
    }

    @Nullable public static Object fromTag(NBTBase tag) {
        int id = tag.getId();
        if (id == Constants.NBT.TAG_STRING) { return ((NBTTagString) tag).getString(); }
        if (id == Constants.NBT.TAG_DOUBLE) { return ((NBTTagDouble) tag).getDouble(); }
        if (id == Constants.NBT.TAG_BYTE) { return ((NBTTagByte) tag).getByte() != 0; }
        return id == Constants.NBT.TAG_COMPOUND ? decode((NBTTagCompound) tag) : null;
    }

    private static IllegalArgumentException refuse(String where, String why) {
        return new IllegalArgumentException("Script data " + where + " " + why + ", so nothing is stored and the old value stays");
    }

    private static int size(String key, NBTBase tag) {
        NBTTagCompound holder = new NBTTagCompound();
        holder.setTag(SLOT, tag);
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try { CompressedStreamTools.write(holder, new DataOutputStream(bytes)); }
        catch (IOException bad) { throw refuse(key, "cannot be measured: " + bad.getMessage()); }
        return bytes.size();
    }

    private static boolean absent(@Nullable Object value) {
        return value == null || value == Scriptable.NOT_FOUND || Undefined.isUndefined(value);
    }

    @Nullable private static NBTBase encode(String where, @Nullable Object value, int depth, Set<Object> path) {
        Object given = value instanceof Wrapper ? ((Wrapper) value).unwrap() : value;
        if (absent(given)) { return null; }
        if (depth > MAX_DEPTH) { throw refuse(where, "is nested deeper than " + MAX_DEPTH + " levels"); }
        if (given instanceof CharSequence) { return new NBTTagString(given.toString()); }
        if (given instanceof Number) { return new NBTTagDouble(((Number) given).doubleValue()); }
        if (given instanceof Boolean) { return new NBTTagByte((byte) ((Boolean) given ? 1 : 0)); }
        if (given instanceof ItemStack) { return typed(STACK, STACK, ((ItemStack) given).writeToNBT(new NBTTagCompound())); }
        if (given instanceof NBTTagCompound) { return typed(NBT, NBT, ((NBTTagCompound) given).copy()); }
        if (given instanceof Function) { throw refuse(where, "holds a function"); }
        if (given instanceof Map || given instanceof List) {
            if (!path.add(given)) { throw refuse(where, "holds a value that contains itself"); }
            try { return container(where, given, depth, path); }
            finally { path.remove(given); }
        }
        throw refuse(where, "holds a " + given.getClass().getSimpleName() + ", and script data holds text, numbers, true/false, objects, arrays, item stacks and nbt only");
    }

    private static NBTTagCompound typed(String type, String slot, NBTBase held) {
        NBTTagCompound tag = new NBTTagCompound();
        tag.setString(TYPE, type);
        tag.setTag(slot, held);
        return tag;
    }

    private static NBTTagCompound container(String where, Object given, int depth, Set<Object> path) {
        if (given instanceof NativeArray) { return array(where, elements((NativeArray) given), depth, path); }
        if (given instanceof NativeObject) { return object(where, (NativeObject) given, depth, path); }
        if (given instanceof Map) { return map(where, (Map<?, ?>) given, depth, path); }
        return array(where, (List<?>) given, depth, path);
    }

    private static List<Object> elements(NativeArray source) {
        long length = source.getLength();
        if (length > MAX_BYTES) { throw refuse("array", "has " + length + " elements, more than fit in 64 KB"); }
        List<Object> found = new ArrayList<>();
        for (int i = 0; i < length; i++) { found.add(ScriptableObject.getProperty(source, i)); }
        return found;
    }

    private static NBTTagCompound array(String where, List<?> items, int depth, Set<Object> path) {
        NBTTagCompound tag = new NBTTagCompound();
        tag.setString(TYPE, ARRAY);
        tag.setDouble(LENGTH, items.size());
        for (int i = 0; i < items.size(); i++) {
            NBTBase element = encode(where + "[" + i + "]", items.get(i), depth + 1, path);
            if (element != null) { tag.setTag(Integer.toString(i), element); }
        }
        return tag;
    }

    private static NBTTagCompound object(String where, NativeObject source, int depth, Set<Object> path) {
        NBTTagCompound tag = new NBTTagCompound();
        for (Object id : source.getIds()) {
            String name = id.toString();
            Object member = id instanceof Integer ? ScriptableObject.getProperty(source, (Integer) id) : ScriptableObject.getProperty(source, name);
            put(tag, where, name, member, depth, path);
        }
        return tag;
    }

    private static NBTTagCompound map(String where, Map<?, ?> source, int depth, Set<Object> path) {
        NBTTagCompound tag = new NBTTagCompound();
        for (Map.Entry<?, ?> entry : source.entrySet()) { put(tag, where, String.valueOf(entry.getKey()), entry.getValue(), depth, path); }
        return tag;
    }

    private static void put(NBTTagCompound into, String where, String name, @Nullable Object member, int depth, Set<Object> path) {
        if (TYPE.equals(name)) { throw refuse(where, "uses the reserved key " + TYPE); }
        NBTBase element = encode(where + "." + name, member, depth + 1, path);
        if (element != null) { into.setTag(name, element); }
    }

    @Nullable private static Object decode(NBTTagCompound tag) {
        String type = tag.hasKey(TYPE, Constants.NBT.TAG_STRING) ? tag.getString(TYPE) : "";
        if (STACK.equals(type)) { return new ItemStack(tag.getCompoundTag(STACK)); }
        if (NBT.equals(type)) { return tag.getCompoundTag(NBT).copy(); }
        Scriptable scope = ScriptEngine.scope();
        Context cx = Context.getCurrentContext();
        if (!type.isEmpty() && !ARRAY.equals(type)) { return null; }
        if (scope == null || cx == null) { return tag.toString(); }
        return ARRAY.equals(type) ? rebuildArray(tag, cx, scope) : rebuildObject(tag, cx, scope);
    }

    private static Scriptable rebuildArray(NBTTagCompound tag, Context cx, Scriptable scope) {
        Object[] items = new Object[(int) tag.getDouble(LENGTH)];
        for (int i = 0; i < items.length; i++) {
            String slot = Integer.toString(i);
            items[i] = tag.hasKey(slot) ? Context.javaToJS(fromTag(tag.getTag(slot)), scope) : Undefined.instance;
        }
        return cx.newArray(scope, items);
    }

    private static Scriptable rebuildObject(NBTTagCompound tag, Context cx, Scriptable scope) {
        Scriptable object = cx.newObject(scope);
        for (String name : tag.getKeySet()) {
            Object member = fromTag(tag.getTag(name));
            if (member != null) { ScriptableObject.putProperty(object, name, Context.javaToJS(member, scope)); }
        }
        return object;
    }
}
