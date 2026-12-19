package mctmods.resourcedatapackloader.common.blocks;

import javax.annotation.Nullable;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.state.BlockState;

public record DispenseSpec(String action, @Nullable BlockState state, @Nullable EntityType<?> entity, float speed, float inaccuracy) {
    public static DispenseSpec of(String action) { return new DispenseSpec(action, null, null, 0.0F, 0.0F); }

    public static DispenseSpec place(@Nullable BlockState state) { return new DispenseSpec("place", state, null, 0.0F, 0.0F); }

    public static DispenseSpec shoot(EntityType<?> entity, float speed, float inaccuracy) { return new DispenseSpec("shoot", null, entity, speed, inaccuracy); }
}
