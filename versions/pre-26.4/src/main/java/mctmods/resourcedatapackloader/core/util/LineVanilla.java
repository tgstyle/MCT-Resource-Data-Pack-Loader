package mctmods.resourcedatapackloader.core.util;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public final class LineVanilla {
    private LineVanilla() {}

    public static int fireworkColor(DyeColor dye) { return dye.getFireworkColor(); }

    public static SoundEvent blazeShoot() { return SoundEvents.BLAZE_SHOOT; }

    public static BlockSetType woodSet() { return BlockSetType.OAK; }

    public static <T extends Entity> EntityType.Builder<T> velocity(EntityType.Builder<T> builder, boolean velocity) { return builder.setShouldReceiveVelocityUpdates(velocity); }

    public static Item.Properties spawnEgg(Item.Properties properties, EntityType<?> type) { return properties.spawnEgg(type); }
}
