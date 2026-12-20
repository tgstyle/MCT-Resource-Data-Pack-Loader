package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;

import com.google.common.collect.Multimap;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraftforge.registries.ForgeRegistry;

public final class BridgeStore {
    private static final String LIST = "list";
    private static final String MAP = "map";
    private static final String MULTIMAP = "multimap";
    private static final String SET = "set";
    private static final String ARRAY = "array";
    private static final String KEYMAP = "keymap";
    private static final String REGISTRY = "registry";
    private final RecipeBridge bridge;
    private final String kind;
    private final Class<?> owner;
    private final String field;
    private final RecipeBridge.ListSpec list;
    @Nullable private final BridgeRegistry registry;
    private Object raw;
    private boolean warned;

    private BridgeStore(RecipeBridge bridge, String kind, Class<?> owner, String field, Object raw, RecipeBridge.ListSpec list, @Nullable BridgeRegistry registry) {
        this.bridge = bridge;
        this.kind = kind;
        this.owner = owner;
        this.field = field;
        this.raw = raw;
        this.list = list;
        this.registry = registry;
    }

    @Nullable public static BridgeStore open(RecipeBridge bridge) {
        Class<?> owner = bridge.owner();
        RecipeBridge.ListSpec list = bridge.list();
        if (owner == null || list == null) { return null; }
        Object found = locate(bridge, owner, list);
        if (found == null) { return null; }
        String get = list.get();
        String kind = kindOf(found, list);
        if (kind == null) {
            complain(bridge, list, found);
            return null;
        }
        BridgeRegistry registry = null;
        if (REGISTRY.equals(kind)) {
            registry = BridgeRegistry.open(bridge, (ForgeRegistry<?>) found);
            if (registry == null) { return null; }
            found = registry.view();
        }
        String field = get == null && list.field().indexOf('.') < 0 ? list.field() : "";
        return new BridgeStore(bridge, kind, owner, field, found, list, registry);
    }

    private static void complain(RecipeBridge bridge, RecipeBridge.ListSpec list, Object found) {
        String type = found.getClass().getName();
        if (list.registry()) { ContentLog.LOGGER.error("Recipe bridge {}: list.kind forge_registry needs list.field to resolve to a Forge registry, but it resolves to {}, ignoring it", bridge.id(), type); }
        else if (list.keyed()) { ContentLog.LOGGER.error("Recipe bridge {}: list.by key needs list.field to resolve to a Map, but it resolves to {}, ignoring it", bridge.id(), type); }
        else { ContentLog.LOGGER.error("Recipe bridge {}: list.field resolves to {}, which is not a List, Set, Map, Multimap or array, ignoring it", bridge.id(), type); }
    }

    @Nullable private static Object locate(RecipeBridge bridge, Class<?> owner, RecipeBridge.ListSpec list) {
        Object found = BridgePath.resolve(owner, list.field(), "Recipe bridge " + bridge.id());
        String get = list.get();
        if (found == null || get == null) { return found; }
        found = BridgePath.walk(found, get + "()");
        if (found == BridgePath.MISSING || found == null) {
            ContentLog.LOGGER.error("Recipe bridge {}: list path {} stops at {} (no such method), ignoring it", bridge.id(), list.field(), get);
            return null;
        }
        return found;
    }

    public void rebind() {
        if (registry != null) { return; }
        Object live = locate(bridge, owner, list);
        if (live != null && live != raw && kind.equals(kindOf(live, list))) { raw = live; }
    }

    @Nullable private static String kindOf(Object found, RecipeBridge.ListSpec list) {
        if (list.registry()) { return found instanceof ForgeRegistry ? REGISTRY : null; }
        if (list.keyed()) { return found instanceof Map ? KEYMAP : null; }
        if (found instanceof List) { return LIST; }
        if (found instanceof Map) { return MAP; }
        if (found instanceof Multimap) { return MULTIMAP; }
        if (found instanceof Set) { return SET; }
        if (found instanceof Object[]) { return ARRAY; }
        return null;
    }

    public RecipeBridge bridge() { return bridge; }

    public String kind() { return REGISTRY.equals(kind) ? LIST : kind; }

    public Object raw() { return raw; }

    @Nullable List<Object> sortable() { return LIST.equals(kind) ? asList() : null; }

    public List<Object> entries() {
        List<Object> out = new ArrayList<>();
        if (registry != null) { out.addAll(registry.entries()); }
        else if (LIST.equals(kind)) { out.addAll(asList()); }
        else if (KEYMAP.equals(kind)) { out.addAll(asMap().keySet()); }
        else if (MAP.equals(kind)) { out.addAll(asMap().values()); }
        else if (MULTIMAP.equals(kind)) {
            for (Collection<Object> values : asMultimap().asMap().values()) { out.addAll(values); }
        }
        else if (SET.equals(kind)) { out.addAll(asSet()); }
        else { out.addAll(Arrays.asList(asArray())); }
        return out;
    }

    public Set<Object> identities() {
        Set<Object> set = Collections.newSetFromMap(new IdentityHashMap<>());
        set.addAll(entries());
        return set;
    }

    public Map<Object, Object> pairs() {
        if (!KEYMAP.equals(kind)) { return Collections.emptyMap(); }
        return new IdentityHashMap<>(asMap());
    }

    @Nullable Object valueOf(Object key) { return KEYMAP.equals(kind) ? asMap().get(key) : null; }

    public List<BridgeLedger.Removed> removeAll(List<Object> hits) {
        List<Object> remaining = new ArrayList<>(hits);
        if (registry != null) { return registry.removeAll(remaining); }
        if (LIST.equals(kind)) { return removeFromList(remaining); }
        if (KEYMAP.equals(kind)) { return removeFromKeys(remaining); }
        if (MAP.equals(kind)) { return removeFromMap(remaining); }
        if (MULTIMAP.equals(kind)) { return removeFromMultimap(remaining); }
        if (SET.equals(kind)) { return removeFromSet(remaining); }
        return removeFromArray(remaining);
    }

    public boolean remove(Object entry) { return !removeAll(Collections.singletonList(entry)).isEmpty(); }

    <T> T thawed(Supplier<T> work) { return registry == null ? work.get() : registry.thawed(work); }

    @Nullable public BridgeLedger.Added located(Object entry) {
        if (registry != null) { return registry.located(entry); }
        if (KEYMAP.equals(kind)) {
            for (Map.Entry<Object, Object> slot : asMap().entrySet()) {
                if (slot.getKey() == entry) { return new BridgeLedger.Added(entry, slot.getValue(), 0); }
            }
            return null;
        }
        if (LIST.equals(kind)) {
            int index = indexOf(asList(), entry);
            return index < 0 ? null : new BridgeLedger.Added(entry, null, index);
        }
        if (MAP.equals(kind)) {
            for (Map.Entry<Object, Object> slot : asMap().entrySet()) {
                if (slot.getValue() == entry) { return new BridgeLedger.Added(entry, slot.getKey(), 0); }
            }
            return null;
        }
        if (MULTIMAP.equals(kind)) {
            for (Map.Entry<Object, Collection<Object>> slot : asMultimap().asMap().entrySet()) {
                int index = indexOf(slot.getValue(), entry);
                if (index >= 0) { return new BridgeLedger.Added(entry, slot.getKey(), index); }
            }
            return null;
        }
        if (SET.equals(kind)) { return indexOf(asSet(), entry) < 0 ? null : new BridgeLedger.Added(entry, null, 0); }
        int index = indexOf(Arrays.asList(asArray()), entry);
        return index < 0 ? null : new BridgeLedger.Added(entry, null, index);
    }

    public void putBack(BridgeLedger.Removed removed) {
        Object entry = removed.entry();
        if (registry != null) { registry.putBack(removed); }
        else if (KEYMAP.equals(kind)) { asMap().put(entry, removed.key()); }
        else if (LIST.equals(kind)) {
            List<Object> live = asList();
            live.add(clamp(removed.index(), live.size()), entry);
        }
        else if (MAP.equals(kind)) { asMap().put(removed.key(), entry); }
        else if (MULTIMAP.equals(kind)) {
            Multimap<Object, Object> store = asMultimap();
            Collection<Object> values = store.get(removed.key());
            if (values instanceof List) { ReflectionUtil.<List<Object>>cast(values).add(clamp(removed.index(), values.size()), entry); }
            else { store.put(removed.key(), entry); }
        }
        else if (SET.equals(kind)) { asSet().add(entry); }
        else {
            Object[] old = asArray();
            int at = clamp(removed.index(), old.length);
            Object[] grown = newArray(old, old.length + 1);
            System.arraycopy(old, 0, grown, 0, at);
            grown[at] = entry;
            System.arraycopy(old, at, grown, at + 1, old.length - at);
            replaceArray(grown);
        }
    }

    private List<BridgeLedger.Removed> removeFromList(List<Object> remaining) {
        List<Object> live = asList();
        List<Integer> positions = positions(live, remaining);
        List<BridgeLedger.Removed> out = new ArrayList<>();
        for (int i = positions.size() - 1; i >= 0; i--) {
            int index = positions.get(i);
            out.add(new BridgeLedger.Removed(live.remove(index), null, index));
        }
        return out;
    }

    private List<BridgeLedger.Removed> removeFromSet(List<Object> remaining) {
        List<BridgeLedger.Removed> out = new ArrayList<>();
        Iterator<Object> it = asSet().iterator();
        while (it.hasNext()) {
            Object entry = it.next();
            if (!take(remaining, entry)) { continue; }
            out.add(new BridgeLedger.Removed(entry, null, 0));
            it.remove();
        }
        return out;
    }

    private List<BridgeLedger.Removed> removeFromKeys(List<Object> remaining) {
        List<BridgeLedger.Removed> out = new ArrayList<>();
        Iterator<Map.Entry<Object, Object>> it = asMap().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Object, Object> slot = it.next();
            if (!take(remaining, slot.getKey())) { continue; }
            out.add(new BridgeLedger.Removed(slot.getKey(), slot.getValue(), 0));
            it.remove();
        }
        return out;
    }

    private List<BridgeLedger.Removed> removeFromMap(List<Object> remaining) {
        List<BridgeLedger.Removed> out = new ArrayList<>();
        Iterator<Map.Entry<Object, Object>> it = asMap().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Object, Object> slot = it.next();
            if (!take(remaining, slot.getValue())) { continue; }
            out.add(new BridgeLedger.Removed(slot.getValue(), slot.getKey(), 0));
            it.remove();
        }
        return out;
    }

    private List<BridgeLedger.Removed> removeFromMultimap(List<Object> remaining) {
        Multimap<Object, Object> store = asMultimap();
        List<BridgeLedger.Removed> out = new ArrayList<>();
        for (Object key : new ArrayList<>(store.keySet())) {
            if (remaining.isEmpty()) { break; }
            Collection<Object> values = store.get(key);
            List<Integer> positions = positions(values, remaining);
            if (positions.isEmpty()) { continue; }
            List<Object> snapshot = new ArrayList<>(values);
            if (values instanceof List) {
                List<Object> live = ReflectionUtil.cast(values);
                for (int i = positions.size() - 1; i >= 0; i--) {
                    int index = positions.get(i);
                    out.add(new BridgeLedger.Removed(live.remove(index), key, index));
                }
            }
            else {
                for (int index : positions) {
                    Object entry = snapshot.get(index);
                    store.remove(key, entry);
                    out.add(new BridgeLedger.Removed(entry, key, 0));
                }
            }
        }
        return out;
    }

    private List<BridgeLedger.Removed> removeFromArray(List<Object> remaining) {
        Object[] old = asArray();
        List<Integer> positions = positions(Arrays.asList(old), remaining);
        if (positions.isEmpty()) { return Collections.emptyList(); }
        Object[] shrunk = newArray(old, old.length - positions.size());
        int next = 0;
        int skip = 0;
        for (int i = 0; i < old.length; i++) {
            if (skip < positions.size() && positions.get(skip) == i) { skip++; }
            else { shrunk[next++] = old[i]; }
        }
        if (!replaceArray(shrunk)) {
            if (!warned) {
                warned = true;
                ContentLog.LOGGER.error("Recipe bridge {}: an array store cannot shrink, ignoring the removal", bridge.id());
            }
            return Collections.emptyList();
        }
        List<BridgeLedger.Removed> out = new ArrayList<>();
        for (int i = positions.size() - 1; i >= 0; i--) {
            int index = positions.get(i);
            out.add(new BridgeLedger.Removed(old[index], null, index));
        }
        return out;
    }

    private boolean replaceArray(Object[] replacement) {
        if (field.isEmpty() || !BridgePath.setStatic(owner, field, replacement)) { return false; }
        raw = replacement;
        return true;
    }

    private static Object[] newArray(Object[] like, int length) {
        return (Object[]) Array.newInstance(like.getClass().getComponentType(), length);
    }

    private static List<Integer> positions(Iterable<Object> source, List<Object> remaining) {
        List<Integer> found = new ArrayList<>();
        int index = 0;
        for (Object candidate : source) {
            if (take(remaining, candidate)) { found.add(index); }
            index++;
        }
        return found;
    }

    static boolean take(List<Object> remaining, Object candidate) {
        int at = indexOf(remaining, candidate);
        if (at < 0) { return false; }
        remaining.remove(at);
        return true;
    }

    private static int indexOf(Iterable<Object> source, Object entry) {
        int index = 0;
        for (Object candidate : source) {
            if (candidate == entry) { return index; }
            index++;
        }
        return -1;
    }

    private static int clamp(int index, int size) { return Math.max(0, Math.min(index, size)); }

    private List<Object> asList() { return ReflectionUtil.cast(raw); }

    private Set<Object> asSet() { return ReflectionUtil.cast(raw); }

    private Map<Object, Object> asMap() { return ReflectionUtil.cast(raw); }

    private Multimap<Object, Object> asMultimap() { return ReflectionUtil.cast(raw); }

    private Object[] asArray() { return (Object[]) raw; }
}
