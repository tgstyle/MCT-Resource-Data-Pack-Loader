package mctmods.resourcedatapackloader.core.integration.emi;

import mctmods.resourcedatapackloader.common.viewer.ViewerResolve;

import com.google.gson.JsonArray;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

final class EMIIndex {
    private record Hidden(ViewerResolve.Kind kind, String text, boolean filter, String payload) {}

    private final Map<String, Hidden> hidden = new LinkedHashMap<>();

    void hide(ViewerResolve.Kind kind, String text, boolean filter, String payload) { hidden.put((filter ? "f:" : "r:") + payload, new Hidden(kind, text, filter, payload)); }

    void hideEntries(ViewerResolve.Kind kind, List<String> entries) {
        for (String entry : entries) {
            if (entry.indexOf('*') >= 0) { hide(kind, entry, true, "/^" + ViewerResolve.regex(entry) + "$/"); }
            else { hide(kind, entry, false, (kind == ViewerResolve.Kind.FLUID ? "fluid:" : "item:") + entry); }
        }
    }

    void restore(ViewerResolve.Kind kind, List<String> entries) {
        Predicate<String> ids = ViewerResolve.matcher(entries);
        hidden.values().removeIf(each -> each.kind() == kind && (entries.contains(each.text()) || ids.test(each.text())));
    }

    JsonArray removed() { return payloads(false); }

    JsonArray filters() { return payloads(true); }

    private JsonArray payloads(boolean filter) {
        JsonArray array = new JsonArray();
        for (Hidden each : hidden.values()) {
            if (each.filter() == filter) { array.add(each.payload()); }
        }
        return array;
    }
}
