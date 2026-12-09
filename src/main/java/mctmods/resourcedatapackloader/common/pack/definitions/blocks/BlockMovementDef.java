package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import javax.annotation.Nullable;
import net.minecraft.world.phys.shapes.VoxelShape;

public record BlockMovementDef(@Nullable VoxelShape collision, @Nullable Float speedFactor, @Nullable Float jumpFactor) {}
