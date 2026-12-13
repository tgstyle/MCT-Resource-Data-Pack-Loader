package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

final class AstralResearch implements AdapterTarget {
    private static final String PROGRESSION = "hellfirepvp.astralsorcery.common.data.research.ResearchProgression";

    private static final class Edge {
        final Object from;
        final int index;

        Edge(Object from, int index) {
            this.from = from;
            this.index = index;
        }
    }

    private final boolean client;
    private final AdapterIssued issued = new AdapterIssued();
    private final Map<Object, List<Edge>> edges = new IdentityHashMap<>();

    AstralResearch(boolean client) { this.client = client; }

    private static Object[] progressions() throws ReflectiveOperationException { return AdapterReflect.type(PROGRESSION).getEnumConstants(); }

    private static List<Object> nodes(Object progression) throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(progression, "getResearchNodes"))); }

    private static List<Object> links(Object node) throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(node, "getConnectionsTo"))); }

    private static String nameOf(Object node) throws ReflectiveOperationException { return (String) AdapterReflect.call(node, "getSimpleName"); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        if (!client) { return Collections.emptyList(); }
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object progression : progressions()) {
            for (Object node : nodes(progression)) { fresh.add(new AdapterEntry(node, progression)); }
        }
        return issued.stable(fresh);
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return Collections.singletonList(nameOf(((AdapterEntry) entry).key)); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        if (!client) { return -1; }
        AdapterEntry held = (AdapterEntry) entry;
        List<Object> own = nodes(held.values[0]);
        int index = own.indexOf(held.key);
        if (index < 0) { return -1; }
        own.remove(index);
        List<Edge> pruned = new ArrayList<>();
        for (Object progression : progressions()) {
            for (Object other : nodes(progression)) {
                List<Object> to = links(other);
                int at = to.indexOf(held.key);
                if (at < 0) { continue; }
                to.remove(at);
                pruned.add(new Edge(other, at));
            }
        }
        edges.put(held.key, pruned);
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        if (!client) { return; }
        AdapterEntry held = (AdapterEntry) entry;
        List<Object> own = nodes(held.values[0]);
        own.add(Math.min(index, own.size()), held.key);
        List<Edge> pruned = edges.remove(held.key);
        if (pruned == null) { return; }
        for (int i = pruned.size() - 1; i >= 0; i--) {
            List<Object> to = links(pruned.get(i).from);
            to.add(Math.min(pruned.get(i).index, to.size()), held.key);
        }
    }

    @Override public void add(JsonObject entry, String where) {
        if (client) { AdapterJson.fail(where, "astral research nodes cannot be added, only removed"); }
    }
}
