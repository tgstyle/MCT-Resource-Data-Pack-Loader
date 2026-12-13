package mctmods.resourcedatapackloader.core.util.bridge;

import java.util.List;

public final class TableLists {
    private TableLists() {}

    public static int remove(List<Object> list, Object recipe) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) != recipe) { continue; }
            list.remove(i);
            return i;
        }
        return -1;
    }

    public static void restore(List<Object> list, Object recipe, int index) { list.add(Math.max(0, Math.min(index, list.size())), recipe); }
}
