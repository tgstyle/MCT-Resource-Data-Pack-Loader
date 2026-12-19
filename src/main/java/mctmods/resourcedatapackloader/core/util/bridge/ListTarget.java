package mctmods.resourcedatapackloader.core.util.bridge;

import java.util.ArrayList;
import java.util.List;

public abstract class ListTarget implements AdapterTarget {
    protected abstract List<Object> live() throws ReflectiveOperationException;

    protected void changed() throws ReflectiveOperationException {}

    @Override public List<Object> entries() throws ReflectiveOperationException { return new ArrayList<>(live()); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        int index = TableLists.remove(live(), entry);
        if (index >= 0) { changed(); }
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        TableLists.restore(live(), entry, index);
        changed();
    }
}
