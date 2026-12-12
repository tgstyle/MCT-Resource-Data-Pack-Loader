package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.blocks.BlockGroup;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;

import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public final class SpawnSwapDef {
    public final List<String> entities;
    public final List<Result> becomes;
    public final List<String> biomes;
    public final List<String> biomeTypes;
    public final BlockGroup blocks;
    public final boolean requireAll;
    public final SpawnGateDef gate;
    public final boolean elsewhere;
    public final float chance;
    public final int lightBelow;
    public final boolean night;
    public final int extra;
    public final boolean fromSpawners;
    public final RunSpec runs;

    public SpawnSwapDef(List<String> entities, List<Result> becomes, List<String> biomes, List<String> biomeTypes, BlockGroup blocks, boolean requireAll, SpawnGateDef gate,
                        boolean elsewhere, float chance, int lightBelow, boolean night, int extra, boolean fromSpawners, RunSpec runs) {
        this.entities = entities;
        this.becomes = becomes;
        this.biomes = biomes;
        this.biomeTypes = biomeTypes;
        this.blocks = blocks;
        this.requireAll = requireAll;
        this.gate = gate;
        this.elsewhere = elsewhere;
        this.chance = chance;
        this.lightBelow = lightBelow;
        this.night = night;
        this.extra = extra;
        this.fromSpawners = fromSpawners;
        this.runs = runs;
    }

    public boolean swaps() { return !becomes.isEmpty(); }

    public boolean placed() { return !biomes.isEmpty() || !biomeTypes.isEmpty() || !blocks.isEmpty(); }

    public static final class Result {
        public final String entity;
        public final int weight;
        @Nullable public final Map<String, String> equipment;
        @Nullable public final Map<String, String> extraEquipment;

        public Result(String entity, int weight, @Nullable Map<String, String> equipment, @Nullable Map<String, String> extraEquipment) {
            this.entity = entity;
            this.weight = Math.max(1, weight);
            this.equipment = equipment;
            this.extraEquipment = extraEquipment;
        }

        @Nullable public Map<String, String> gear(boolean extra) { return extra ? extraEquipment : equipment; }
    }
}
