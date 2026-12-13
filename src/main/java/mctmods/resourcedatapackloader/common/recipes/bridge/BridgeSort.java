package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

final class BridgeSort {
    private static final String DESCENDING = "-";

    private BridgeSort() {}

    static void apply(RecipeBridge bridge, BridgeStore store, BridgeLedger ledger) {
        RecipeBridge.ListSpec spec = bridge.list();
        String sort = spec == null ? null : spec.sort();
        if (sort == null) { return; }
        List<Object> live = store.sortable();
        if (live == null) {
            ContentLog.LOGGER.error("Recipe bridge {}: list.sort needs a List store, ignoring it", bridge.id());
            return;
        }
        boolean descending = sort.startsWith(DESCENDING);
        String path = descending ? sort.substring(DESCENDING.length()).trim() : sort;
        Map<Object, Double> keys = keys(bridge, live, path);
        if (keys == null) { return; }
        List<Object> before = new ArrayList<>(live);
        Comparator<Object> order = Comparator.comparingDouble(keys::get);
        live.sort(descending ? order.reversed() : order);
        if (!same(before, live)) { ledger.record(new Sorted(before)); }
    }

    static void undo(BridgeStore store, Sorted sorted) {
        List<Object> live = store.sortable();
        if (live == null || live.size() != sorted.before.size()) { return; }
        live.clear();
        live.addAll(sorted.before);
    }

    @Nullable private static Map<Object, Double> keys(RecipeBridge bridge, List<Object> live, String path) {
        Map<Object, Double> keys = new IdentityHashMap<>();
        for (Object entry : live) {
            Object value = entry == null ? null : BridgePath.walk(entry, path);
            if (!(value instanceof Number)) {
                ContentLog.LOGGER.error("Recipe bridge {}: list.sort path {} does not give a number on {}, ignoring the sort", bridge.id(), path, entry == null ? "a null entry" : entry.getClass().getName());
                return null;
            }
            keys.put(entry, ((Number) value).doubleValue());
        }
        return keys;
    }

    private static boolean same(List<Object> first, List<Object> second) {
        for (int i = 0; i < first.size(); i++) {
            if (first.get(i) != second.get(i)) { return false; }
        }
        return true;
    }

    static final class Sorted implements BridgeLedger.Record {
        private final List<Object> before;

        private Sorted(List<Object> before) { this.before = before; }
    }
}
