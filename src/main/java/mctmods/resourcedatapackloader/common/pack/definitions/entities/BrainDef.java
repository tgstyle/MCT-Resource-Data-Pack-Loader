package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public record BrainDef(List<String> memories, List<String> sensors, Map<String, List<TaskDef>> activities) {
    @Nullable public static BrainDef joined(@Nullable BrainDef first, @Nullable BrainDef then) {
        if (first == null) { return then; }
        if (then == null) { return first; }
        List<String> memories = new ArrayList<>(first.memories());
        memories.addAll(then.memories());
        List<String> sensors = new ArrayList<>(first.sensors());
        sensors.addAll(then.sensors());
        Map<String, List<TaskDef>> activities = new LinkedHashMap<>();
        first.activities().forEach((name, list) -> activities.put(name, new ArrayList<>(list)));
        then.activities().forEach((name, list) -> activities.computeIfAbsent(name, k -> new ArrayList<>()).addAll(list));
        return new BrainDef(List.copyOf(memories), List.copyOf(sensors), Map.copyOf(activities));
    }
}
