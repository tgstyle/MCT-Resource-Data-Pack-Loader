package mctmods.resourcedatapackloader.common.rules;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nonnull;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.saveddata.SavedData;

public final class GameRuleStorage extends SavedData {
    private static final String NAME = "rdpl_gamerules";
    private static final Factory<GameRuleStorage> FACTORY = new Factory<>(GameRuleStorage::new, (tag, lookup) -> read(tag));
    private final Map<String, Map<String, String>> kept = new LinkedHashMap<>();
    private final Map<String, GameRules> live = new LinkedHashMap<>();
    private final Map<String, Map<String, String>> baselines = new LinkedHashMap<>();
    private final Map<String, Map<String, String>> overlays = new LinkedHashMap<>();
    private final Map<String, Set<String>> covered = new LinkedHashMap<>();

    static GameRuleStorage of(MinecraftServer server) { return server.overworld().getDataStorage().computeIfAbsent(FACTORY, NAME); }

    private static GameRuleStorage read(CompoundTag tag) {
        GameRuleStorage held = new GameRuleStorage();
        for (String dimension : tag.getAllKeys()) {
            CompoundTag rules = tag.getCompound(dimension);
            Map<String, String> values = new LinkedHashMap<>();
            for (String name : rules.getAllKeys()) { values.put(name, rules.getString(name)); }
            if (!values.isEmpty()) { held.kept.put(dimension, values); }
        }
        return held;
    }

    static Map<String, String> values(GameRules rules) {
        CompoundTag tag = rules.createTag();
        Map<String, String> values = new LinkedHashMap<>();
        for (String name : tag.getAllKeys()) { values.put(name, tag.getString(name)); }
        return values;
    }

    Map<String, String> saved(String dimension) { return Collections.unmodifiableMap(kept.getOrDefault(dimension, Collections.emptyMap())); }

    void watch(String dimension, GameRules rules, Map<String, String> baseline, Set<String> overlaid, Map<String, String> overlay) {
        live.put(dimension, rules);
        baselines.put(dimension, baseline);
        covered.put(dimension, overlaid);
        overlays.put(dimension, overlay);
    }

    void overlay(String dimension, Map<String, String> next) {
        GameRules rules = live.get(dimension);
        if (rules == null) { return; }
        refresh();
        Map<String, String> marked = kept.getOrDefault(dimension, Collections.emptyMap());
        Map<String, String> setting = new LinkedHashMap<>();
        for (String name : overlays.getOrDefault(dimension, Collections.emptyMap()).keySet()) {
            String base = baselines.get(dimension).get(name);
            if (base != null && !next.containsKey(name) && !marked.containsKey(name)) { setting.put(name, base); }
        }
        for (Map.Entry<String, String> rule : next.entrySet()) {
            if (!marked.containsKey(rule.getKey())) { setting.put(rule.getKey(), rule.getValue()); }
        }
        if (!setting.isEmpty()) { rules.assignFrom(ContentGameRules.layered(rules.createTag(), setting), null); }
        overlays.put(dimension, next);
    }

    Set<String> unwatched() {
        Set<String> left = new LinkedHashSet<>(kept.keySet());
        left.removeAll(live.keySet());
        return left;
    }

    private Map<String, Map<String, String>> changed() {
        Map<String, Map<String, String>> now = new LinkedHashMap<>();
        for (Map.Entry<String, GameRules> entry : live.entrySet()) {
            Map<String, String> baseline = baselines.get(entry.getKey());
            Map<String, String> overlay = overlays.getOrDefault(entry.getKey(), Collections.emptyMap());
            Set<String> overlaid = covered.getOrDefault(entry.getKey(), Collections.emptySet());
            Map<String, String> marked = kept.getOrDefault(entry.getKey(), Collections.emptyMap());
            Map<String, String> differs = new LinkedHashMap<>();
            for (Map.Entry<String, String> rule : values(entry.getValue()).entrySet()) {
                String expected = overlay.getOrDefault(rule.getKey(), baseline.get(rule.getKey()));
                if (!rule.getValue().equals(expected) || overlaid.contains(rule.getKey()) && marked.containsKey(rule.getKey())) { differs.put(rule.getKey(), rule.getValue()); }
            }
            if (!differs.isEmpty()) { now.put(entry.getKey(), differs); }
        }
        return now;
    }

    private void refresh() {
        Map<String, Map<String, String>> now = changed();
        if (!now.equals(kept)) {
            kept.clear();
            kept.putAll(now);
            setDirty();
        }
    }

    @Override public boolean isDirty() {
        refresh();
        return super.isDirty();
    }

    @Override @Nonnull public CompoundTag save(@Nonnull CompoundTag tag, @Nonnull HolderLookup.Provider lookup) {
        for (Map.Entry<String, Map<String, String>> entry : kept.entrySet()) {
            CompoundTag rules = new CompoundTag();
            for (Map.Entry<String, String> rule : entry.getValue().entrySet()) { rules.putString(rule.getKey(), rule.getValue()); }
            tag.put(entry.getKey(), rules);
        }
        return tag;
    }
}
