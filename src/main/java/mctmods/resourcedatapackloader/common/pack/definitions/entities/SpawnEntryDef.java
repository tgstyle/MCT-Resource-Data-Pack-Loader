package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import java.util.List;

public record SpawnEntryDef(String creatureType, int weight, int min, int max, List<String> seasons, List<String> dimensions) {
    public boolean gated() { return !seasons.isEmpty() || !dimensions.isEmpty(); }
}
