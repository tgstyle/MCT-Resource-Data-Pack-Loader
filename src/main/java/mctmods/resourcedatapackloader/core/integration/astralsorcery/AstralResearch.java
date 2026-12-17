package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

final class AstralResearch implements AdapterTarget {
    private static final String NODE_OP = "node";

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
    private final Map<Object, List<Edge>> edges = new WeakHashMap<>();
    private final List<AstralResearchChange> changes = new ArrayList<>();

    AstralResearch(boolean client) { this.client = client; }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        if (!client) { return Collections.emptyList(); }
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Object progression : AstralResearchNodes.progressions()) {
            for (Object node : AstralResearchNodes.nodes(progression)) { fresh.add(new AdapterEntry(node, progression)); }
        }
        List<Object> all = issued.stable(fresh);
        all.addAll(changes);
        return all;
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException {
        if (entry instanceof AstralResearchChange) { return Collections.emptyList(); }
        return Collections.singletonList(AstralResearchNodes.nameOf(((AdapterEntry) entry).key));
    }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        if (!client) { return -1; }
        if (entry instanceof AstralResearchChange) { return withdraw((AstralResearchChange) entry); }
        AdapterEntry held = (AdapterEntry) entry;
        List<Object> own = AstralResearchNodes.nodes(held.values[0]);
        int index = own.indexOf(held.key);
        if (index < 0) { return -1; }
        own.remove(index);
        List<Edge> pruned = new ArrayList<>();
        for (Object progression : AstralResearchNodes.progressions()) {
            for (Object other : AstralResearchNodes.nodes(progression)) {
                List<Object> to = AstralResearchNodes.links(other);
                for (int at = to.indexOf(held.key); at >= 0; at = to.indexOf(held.key)) {
                    to.remove(at);
                    pruned.add(new Edge(other, at));
                }
            }
        }
        edges.put(held.key, pruned);
        return index;
    }

    private int withdraw(AstralResearchChange change) throws ReflectiveOperationException {
        int index = changes.indexOf(change);
        if (index < 0) { return -1; }
        change.revert();
        changes.remove(index);
        return index;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        if (!client) { return; }
        if (entry instanceof AstralResearchChange) {
            AstralResearchChange change = (AstralResearchChange) entry;
            change.apply();
            changes.add(Math.min(index, changes.size()), change);
            return;
        }
        AdapterEntry held = (AdapterEntry) entry;
        List<Object> own = AstralResearchNodes.nodes(held.values[0]);
        own.add(Math.min(index, own.size()), held.key);
        List<Edge> pruned = edges.remove(held.key);
        if (pruned == null) { return; }
        for (int i = pruned.size() - 1; i >= 0; i--) {
            List<Object> to = AstralResearchNodes.links(pruned.get(i).from);
            to.add(Math.min(pruned.get(i).index, to.size()), held.key);
        }
    }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        if (!client) { return; }
        String op = Json.text(entry, "op", NODE_OP);
        if (NODE_OP.equals(op)) {
            AdapterEntry made = AstralResearchBuilder.node(entry, where);
            if (made != null) {
                AstralResearchNodes.register(made);
                ContentLog.LOGGER.info("astral research: added node {}", AstralResearchNodes.nameOf(made.key));
            }
            return;
        }
        AstralResearchChange change = AstralResearchBuilder.change(op, entry, where);
        if (change == null) { return; }
        change.apply();
        changes.add(change);
        ContentLog.LOGGER.info("astral research: {} {}", op, change.describe());
    }
}
