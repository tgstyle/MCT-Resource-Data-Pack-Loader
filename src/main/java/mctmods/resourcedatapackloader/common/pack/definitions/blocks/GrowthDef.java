package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;

import java.util.List;

public record GrowthDef(int maxHeight, int stages, List<String> soil, boolean needsWater, int waterRange, boolean needsSky, boolean damage, float damageAmount, boolean breaksNeighbors, int spread, String drop, int dropCount, int chance, AmountDef produce) {
    public static GrowthDef bush() { return new GrowthDef(1, 16, List.of(), false, 1, false, false, 1.0F, false, 0, "", 1, 1, AmountDef.of(1)); }

    public static GrowthDef orBush(BlockDef def) { return def.growth() == null ? bush() : def.growth(); }
}
