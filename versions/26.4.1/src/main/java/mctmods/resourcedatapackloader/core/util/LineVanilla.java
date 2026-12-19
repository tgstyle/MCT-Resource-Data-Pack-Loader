package mctmods.resourcedatapackloader.core.util;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public final class LineVanilla {
    private LineVanilla() {}

    public static int fireworkColor(DyeColor dye) { return FireworkExplosion.defaultFireworkTint(dye); }

    public static SoundEvent blazeShoot() { return SoundEvents.BLAZE_SHOOT.value(); }

    public static BlockSetType woodSet() { return BlockSetType.DEFAULT_WOOD; }

    public static <T extends Entity> EntityType.Builder<T> velocity(EntityType.Builder<T> builder, boolean velocity) { return velocity ? builder : builder.dontTrackDeltas(); }

    public static Item.Properties spawnEgg(Item.Properties properties, EntityType<?> type) { return properties.spawns(type); }
}
