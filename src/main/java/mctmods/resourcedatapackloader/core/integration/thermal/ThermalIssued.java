package mctmods.resourcedatapackloader.core.integration.thermal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class ThermalIssued {
    private Map<ThermalEntry, ThermalEntry> issued = new HashMap<>();

    List<Object> stable(List<ThermalEntry> fresh) {
        Map<ThermalEntry, ThermalEntry> next = new HashMap<>();
        List<Object> out = new ArrayList<>();
        for (ThermalEntry entry : fresh) {
            ThermalEntry known = issued.get(entry);
            ThermalEntry use = known == null ? entry : known;
            next.put(use, use);
            out.add(use);
        }
        issued = next;
        return out;
    }
}
