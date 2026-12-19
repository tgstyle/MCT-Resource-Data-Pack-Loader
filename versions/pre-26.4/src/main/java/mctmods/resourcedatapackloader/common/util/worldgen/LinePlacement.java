package mctmods.resourcedatapackloader.common.util.worldgen;

import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.placement.PlacementContext;

public final class LinePlacement {
    private LinePlacement() {}

    public static WorldGenLevel level(PlacementContext context) { return context.getLevel(); }
}
