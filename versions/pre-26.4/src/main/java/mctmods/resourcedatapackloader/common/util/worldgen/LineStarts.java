package mctmods.resourcedatapackloader.common.util.worldgen;

import net.minecraft.world.level.levelgen.structure.StructureStart;
import org.jspecify.annotations.Nullable;

public final class LineStarts {
    private LineStarts() {}

    public static boolean valid(@Nullable StructureStart start) { return start != null && start.isValid(); }
}
