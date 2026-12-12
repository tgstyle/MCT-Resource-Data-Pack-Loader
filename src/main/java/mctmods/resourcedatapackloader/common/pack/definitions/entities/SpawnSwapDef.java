package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;

import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public record SpawnSwapDef(List<String> entities, List<Result> becomes, List<String> biomes, List<String> biomeTypes, List<BlockMatchDef> blocks, boolean requireAll, SpawnGateDef gate,
                           @Nullable Elsewhere elsewhere, int extra, boolean fromSpawners, RunSpec runs) {
    public record Elsewhere(float chance, int lightBelow, boolean night) {}

    public boolean swaps() { return !becomes.isEmpty(); }

    public boolean placed() { return !biomes.isEmpty() || !biomeTypes.isEmpty() || !blocks.isEmpty(); }

    public record Result(String entity, int weight, @Nullable Map<String, String> equipment, @Nullable Map<String, String> extraEquipment) {
        public Result {
            weight = Math.max(1, weight);
        }

        @Nullable public Map<String, String> gear(boolean extra) { return extra ? extraEquipment : equipment; }
    }
}
