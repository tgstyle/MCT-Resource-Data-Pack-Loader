package mctmods.resourcedatapackloader.core.util.bridge;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdapterIssued {
    private Map<AdapterEntry, AdapterEntry> issued = new HashMap<>();

    public List<Object> stable(List<AdapterEntry> fresh) {
        Map<AdapterEntry, AdapterEntry> next = new HashMap<>();
        List<Object> out = new ArrayList<>();
        for (AdapterEntry entry : fresh) {
            AdapterEntry known = issued.get(entry);
            AdapterEntry use = known == null ? entry : known;
            next.put(use, use);
            out.add(use);
        }
        issued = next;
        return out;
    }
}
