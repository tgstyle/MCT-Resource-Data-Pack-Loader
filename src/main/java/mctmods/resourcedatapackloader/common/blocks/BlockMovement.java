package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMovementDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.Registered;
import mctmods.resourcedatapackloader.common.util.entity.Footing;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class BlockMovement {
    private static final Map<Block, AxisAlignedBB> OVERRIDE_COLLISIONS = new IdentityHashMap<>();
    private static final Map<Block, Float> OVERRIDE_SPEEDS = new IdentityHashMap<>();
    private static final Map<Block, Float> OVERRIDE_JUMPS = new IdentityHashMap<>();
    private static volatile Map<Block, AxisAlignedBB> collisions = Collections.emptyMap();
    private static volatile Map<Block, Float> speeds = Collections.emptyMap();
    private static volatile Map<Block, Float> jumps = Collections.emptyMap();

    private BlockMovement() {}

    public static void override(Block block, BlockMovementDef def) { put(block, def, OVERRIDE_COLLISIONS, OVERRIDE_SPEEDS, OVERRIDE_JUMPS); }

    public static void clearOverrides() {
        OVERRIDE_COLLISIONS.clear();
        OVERRIDE_SPEEDS.clear();
        OVERRIDE_JUMPS.clear();
    }

    public static void publish() {
        Map<Block, AxisAlignedBB> nextCollisions = new IdentityHashMap<>();
        Map<Block, Float> nextSpeeds = new IdentityHashMap<>();
        Map<Block, Float> nextJumps = new IdentityHashMap<>();
        for (Registered<Block, BlockDef> entry : ContentRegistry.definedBlocks()) {
            if (entry.def.movement != null) { put(entry.getValue(), entry.def.movement, nextCollisions, nextSpeeds, nextJumps); }
        }
        nextCollisions.putAll(OVERRIDE_COLLISIONS);
        nextSpeeds.putAll(OVERRIDE_SPEEDS);
        nextJumps.putAll(OVERRIDE_JUMPS);
        collisions = nextCollisions;
        speeds = nextSpeeds;
        jumps = nextJumps;
    }

    private static void put(Block block, BlockMovementDef def, Map<Block, AxisAlignedBB> toCollisions, Map<Block, Float> toSpeeds, Map<Block, Float> toJumps) {
        if (def.collision != null) { toCollisions.put(block, def.collision); }
        if (def.speedFactor != null) { toSpeeds.put(block, def.speedFactor); }
        if (def.jumpFactor != null) { toJumps.put(block, def.jumpFactor); }
    }

    @Nullable public static AxisAlignedBB collision(Block block) {
        Map<Block, AxisAlignedBB> now = collisions;
        return now.isEmpty() ? null : now.get(block);
    }

    public static boolean passable(Block block) { return collision(block) == BlockMovementDef.NO_COLLISION; }

    @Nullable public static AxisAlignedBB boundingBox(AxisAlignedBB collision) { return collision == BlockMovementDef.NO_COLLISION ? Block.NULL_AABB : collision; }

    public static void addCollision(AxisAlignedBB collision, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> collidingBoxes) {
        if (collision == BlockMovementDef.NO_COLLISION) { return; }
        AxisAlignedBB placed = collision.offset(pos);
        if (entityBox.intersects(placed)) { collidingBoxes.add(placed); }
    }

    public static void afterMove(Entity entity) {
        Map<Block, Float> now = speeds;
        if (now.isEmpty() || entity.noClip || entity.motionX == 0.0D && entity.motionZ == 0.0D) { return; }
        Float factor = now.get(Footing.under(entity).getBlock());
        if (factor == null) { return; }
        entity.motionX *= factor;
        entity.motionZ *= factor;
    }

    @SubscribeEvent public static void onJump(LivingEvent.LivingJumpEvent event) {
        Map<Block, Float> now = jumps;
        if (now.isEmpty()) { return; }
        EntityLivingBase entity = event.getEntityLiving();
        Float factor = now.get(Footing.under(entity).getBlock());
        if (factor != null) { entity.motionY *= factor; }
    }
}
