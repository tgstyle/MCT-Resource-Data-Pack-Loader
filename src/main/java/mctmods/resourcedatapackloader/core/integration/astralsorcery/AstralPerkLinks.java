package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

final class AstralPerkLinks {
    private final Map<Object, Object> perks;
    private final Map<Object, Object> roots;
    private final List<Object> points;
    private final List<Object> connections;
    private final Map<Object, List<Object>> links = new HashMap<>();

    AstralPerkLinks() throws ReflectiveOperationException {
        perks = new HashMap<>(AstralPerkTree.<Map<Object, Object>>held("perkMap"));
        roots = new HashMap<>(AstralPerkTree.<Map<Object, Object>>held("rootPerks"));
        points = new ArrayList<>(AstralPerkTree.<List<Object>>held("treePoints"));
        connections = new ArrayList<>(AstralPerkTree.<List<Object>>held("connections"));
        Map<Object, Collection<Object>> now = AstralPerkTree.held("doubleConnections");
        now.forEach((perk, others) -> links.put(perk, new ArrayList<>(others)));
    }

    void restore() throws ReflectiveOperationException {
        refillMap(AstralPerkTree.held("perkMap"), perks);
        refillMap(AstralPerkTree.held("rootPerks"), roots);
        refillList(AstralPerkTree.held("treePoints"), points);
        refillList(AstralPerkTree.held("connections"), connections);
        Map<Object, Collection<Object>> now = AstralPerkTree.held("doubleConnections");
        now.clear();
        links.forEach((perk, others) -> now.put(perk, new LinkedList<>(others)));
    }

    private static void refillMap(Map<Object, Object> live, Map<Object, Object> saved) {
        live.clear();
        live.putAll(saved);
    }

    private static void refillList(List<Object> live, List<Object> saved) {
        live.clear();
        live.addAll(saved);
    }
}
