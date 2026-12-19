package mctmods.resourcedatapackloader.core.integration.woot;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.InPlaceSnapshot;

import java.util.ArrayList;
import java.util.List;

final class WootRecords {
    private final InPlaceSnapshot snapshot = new InPlaceSnapshot();
    private final List<AdapterEntry> records = new ArrayList<>();

    void keep(String key, InPlaceSnapshot.Undo restore) {
        snapshot.keep(key, restore);
        records.add(new AdapterEntry(new Object(), key));
    }

    List<AdapterEntry> all() { return new ArrayList<>(records); }

    boolean holds(Object entry) {
        for (AdapterEntry each : records) {
            if (each == entry) { return true; }
        }
        return false;
    }

    void revert(Object entry) throws ReflectiveOperationException {
        records.removeIf(each -> each == entry);
        snapshot.revert(((AdapterEntry) entry).values);
    }
}
