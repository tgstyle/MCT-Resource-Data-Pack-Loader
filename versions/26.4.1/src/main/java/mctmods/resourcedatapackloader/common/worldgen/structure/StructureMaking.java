package mctmods.resourcedatapackloader.common.worldgen.structure;

import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.chunk.ChunkAccess;

public final class StructureMaking {
    private static final ThreadLocal<StructureManager> MANAGER = new ThreadLocal<>();

    private StructureMaking() {}

    @Nullable public static StructureManager manager() { return MANAGER.get(); }

    public static ChunkAccess within(StructureManager manager, Supplier<ChunkAccess> work) {
        StructureManager held = MANAGER.get();
        MANAGER.set(manager);
        try { return work.get(); }
        finally {
            if (held == null) { MANAGER.remove(); }
            else { MANAGER.set(held); }
        }
    }
}
