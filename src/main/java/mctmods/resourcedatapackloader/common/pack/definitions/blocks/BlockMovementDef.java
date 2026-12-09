package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;

public final class BlockMovementDef {
    public static final AxisAlignedBB NO_COLLISION = new AxisAlignedBB(0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D);
    @Nullable public final AxisAlignedBB collision;
    @Nullable public final Float speedFactor;
    @Nullable public final Float jumpFactor;

    public BlockMovementDef(@Nullable AxisAlignedBB collision, @Nullable Float speedFactor, @Nullable Float jumpFactor) {
        this.collision = collision;
        this.speedFactor = speedFactor;
        this.jumpFactor = jumpFactor;
    }
}
