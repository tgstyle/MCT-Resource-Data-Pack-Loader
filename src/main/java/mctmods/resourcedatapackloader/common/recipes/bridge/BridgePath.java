package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;

public final class BridgePath {
    public static final Object MISSING = new Object();
    private static final Object ABSENT = new Object();
    private static final String CALL = "()";
    private static final String SELF = "this";
    private static final String ALTERNATES = "\\|";
    private static final Map<String, Object> FIELDS = new ConcurrentHashMap<>();
    private static final Map<String, Object> METHODS = new ConcurrentHashMap<>();

    private BridgePath() {}

    @Nullable static Object resolve(Class<?> owner, String path, String where) {
        String[] segments = path.split("\\.");
        Field first = staticField(owner, segments[0]);
        int next = 1;
        if (first == null) {
            Class<?> nested = nestedClass(owner, segments[0]);
            if (nested == null) { return stop(where, path, segments[0], "no such field"); }
            if (segments.length < 2) { return stop(where, path, segments[0], "no such field"); }
            first = staticField(nested, segments[1]);
            if (first == null) { return stop(where, path, segments[1], "no such field"); }
            next = 2;
        }
        Object current;
        try {
            current = first.get(null);
        }
        catch (IllegalAccessException | RuntimeException ex) { return stop(where, path, segments[next - 1], "cannot read"); }
        for (int i = next; i < segments.length; i++) {
            if (current == null) { return stop(where, path, segments[i], "null value"); }
            current = step(current, segments[i]);
            if (current == MISSING) { return stop(where, path, segments[i], segments[i].endsWith(CALL) ? "no such method" : "no such field"); }
        }
        return current;
    }

    @Nullable static Object walk(Object from, String path) {
        Object current = from;
        for (String segment : path.split("\\.")) {
            if (current == null) { return null; }
            current = step(current, segment);
            if (current == MISSING) { return MISSING; }
        }
        return current;
    }

    static boolean setStatic(Class<?> owner, String firstSegment, Object value) {
        Field field = staticField(owner, firstSegment);
        if (field == null || Modifier.isFinal(field.getModifiers())) { return false; }
        try {
            field.set(null, value);
            return true;
        }
        catch (IllegalAccessException | RuntimeException ex) { return false; }
    }

    static List<Slot> slots(Object from, String path) {
        String[] segments = path.split("\\.");
        Object holder = from;
        for (int i = 0; i < segments.length - 1; i++) {
            if (holder == null) { return Collections.emptyList(); }
            holder = step(holder, segments[i]);
        }
        if (holder == null || holder == MISSING) { return Collections.emptyList(); }
        String last = segments[segments.length - 1];
        Object value = step(holder, last);
        if (value == MISSING) { return Collections.emptyList(); }
        List<Slot> slots = new ArrayList<>();
        if (value instanceof List) {
            int size = ((List<?>) value).size();
            for (int i = 0; i < size; i++) { slots.add(new Slot(null, value, i)); }
        }
        else if (value != null && value.getClass().isArray()) {
            int length = Array.getLength(value);
            for (int i = 0; i < length; i++) { slots.add(new Slot(null, value, i)); }
        }
        else if (!last.endsWith(CALL)) {
            Field field = field(holder.getClass(), last);
            if (field != null) { slots.add(new Slot(field, holder, -1)); }
        }
        return slots;
    }

    @Nullable public static Slot fieldSlot(Object holder, String name) {
        Field field = field(holder.getClass(), name);
        return field == null ? null : new Slot(field, holder, -1);
    }

    @Nullable private static Object stop(String where, String path, String segment, String reason) {
        ContentLog.LOGGER.error("{}: list path {} stops at {} ({}), ignoring it", where, path, segment, reason);
        return null;
    }

    private static Object step(Object current, String segment) {
        if (SELF.equals(segment)) { return current; }
        if (segment.endsWith(CALL)) {
            Method method = method(current.getClass(), segment.substring(0, segment.length() - CALL.length()));
            if (method == null) { return MISSING; }
            try {
                return method.invoke(current);
            }
            catch (ReflectiveOperationException | RuntimeException ex) { return MISSING; }
        }
        Field field = field(current.getClass(), segment);
        if (field != null) {
            try {
                return field.get(current);
            }
            catch (IllegalAccessException | RuntimeException ex) { return MISSING; }
        }
        if (current instanceof Map) {
            for (Map.Entry<?, ?> entry : ((Map<?, ?>) current).entrySet()) {
                if (segment.equals(String.valueOf(entry.getKey()))) { return entry.getValue(); }
            }
        }
        return MISSING;
    }

    @Nullable private static Field staticField(Class<?> owner, String name) {
        Field field = field(owner, name);
        return field != null && Modifier.isStatic(field.getModifiers()) ? field : null;
    }

    @Nullable private static Class<?> nestedClass(Class<?> owner, String name) {
        for (Class<?> nested : owner.getDeclaredClasses()) {
            if (nested.getSimpleName().equals(name)) { return nested; }
        }
        return null;
    }

    @Nullable private static Field field(Class<?> type, String name) {
        String key = type.getName() + '#' + name;
        Object hit = FIELDS.get(key);
        if (hit == null) {
            hit = scanField(type, name);
            FIELDS.put(key, hit == null ? ABSENT : hit);
        }
        return hit instanceof Field ? (Field) hit : null;
    }

    @Nullable private static Field scanField(Class<?> type, String names) {
        for (String name : names.split(ALTERNATES)) {
            for (Class<?> level = type; level != null; level = level.getSuperclass()) {
                Field field = declaredFieldOrNull(level, name);
                if (field != null) { return field; }
            }
        }
        return null;
    }

    @Nullable private static Field declaredFieldOrNull(Class<?> level, String name) {
        try {
            return ReflectionUtil.fieldOrNull(level, name);
        }
        catch (LinkageError broken) { return null; }
    }

    @Nullable private static Method method(Class<?> type, String name) {
        String key = type.getName() + '#' + name;
        Object hit = METHODS.get(key);
        if (hit == null) {
            hit = scanMethod(type, name);
            METHODS.put(key, hit == null ? ABSENT : hit);
        }
        return hit instanceof Method ? (Method) hit : null;
    }

    @Nullable private static Method scanMethod(Class<?> type, String names) {
        for (String name : names.split(ALTERNATES)) {
            Method found = scanOne(type, name);
            if (found != null) { return found; }
        }
        return null;
    }

    @Nullable private static Method scanOne(Class<?> type, String name) {
        Method open = publicMethod(type, name);
        if (open != null) { return open; }
        for (Class<?> level = type; level != null; level = level.getSuperclass()) {
            Method method = declaredMethod(level, name);
            if (method != null) { return method; }
        }
        return null;
    }

    @Nullable private static Method publicMethod(Class<?> type, String name) {
        for (Method method : type.getMethods()) {
            if (method.getParameterCount() == 0 && method.getName().equals(name)) {
                method.setAccessible(true);
                return method;
            }
        }
        return null;
    }

    @Nullable private static Method declaredMethod(Class<?> level, String name) {
        try {
            Method method = level.getDeclaredMethod(name);
            method.setAccessible(true);
            return method;
        }
        catch (NoSuchMethodException missing) { return null; }
    }

    public static final class Slot {
        @Nullable private final Field field;
        private final Object target;
        private final int index;

        private Slot(@Nullable Field field, Object target, int index) {
            this.field = field;
            this.target = target;
            this.index = index;
        }

        @Nullable public Object holder() { return field != null ? target : null; }

        @Nullable public Class<?> type() { return field == null ? null : field.getType(); }

        @Nullable public Object get() {
            try {
                if (field != null) { return field.get(target); }
                if (target instanceof List) { return ((List<?>) target).get(index); }
                return Array.get(target, index);
            }
            catch (IllegalAccessException | RuntimeException ex) { return MISSING; }
        }

        public boolean set(@Nullable Object value) {
            try {
                if (field != null) { field.set(target, value); }
                else if (target instanceof List) { ReflectionUtil.<List<Object>>cast(target).set(index, value); }
                else { Array.set(target, index, value); }
                return true;
            }
            catch (IllegalAccessException | RuntimeException ex) { return false; }
        }
    }
}
