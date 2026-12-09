package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMovementDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class BlockMovement {
    private static final Map<Block, VoxelShape> OVERRIDE_COLLISIONS = new IdentityHashMap<>();
    private static volatile Map<Block, VoxelShape> collisions = Collections.emptyMap();

    private BlockMovement() {}

    public static BlockBehaviour.Properties factors(BlockBehaviour.Properties properties, @Nullable BlockMovementDef def) {
        if (def == null) { return properties; }
        BlockBehaviour.Properties made = properties;
        if (def.speedFactor() != null) { made = made.speedFactor(def.speedFactor()); }
        if (def.jumpFactor() != null) { made = made.jumpFactor(def.jumpFactor()); }
        return made;
    }

    public static void override(Block block, BlockMovementDef def) {
        if (def.collision() != null) { OVERRIDE_COLLISIONS.put(block, def.collision()); }
        if (def.speedFactor() != null) { block.speedFactor = def.speedFactor(); }
        if (def.jumpFactor() != null) { block.jumpFactor = def.jumpFactor(); }
    }

    public static void clearOverrides() { OVERRIDE_COLLISIONS.clear(); }

    public static void publish() {
        Map<Block, VoxelShape> next = new IdentityHashMap<>();
        for (ContentRegistry.BlockEntry entry : ContentRegistry.blocks()) {
            BlockMovementDef def = entry.def().movement();
            if (def != null && def.collision() != null) { next.put(entry.block(), def.collision()); }
        }
        next.putAll(OVERRIDE_COLLISIONS);
        collisions = next.isEmpty() ? Collections.emptyMap() : next;
    }

    @Nullable public static VoxelShape collision(Block block) {
        Map<Block, VoxelShape> now = collisions;
        return now.isEmpty() ? null : now.get(block);
    }
}
