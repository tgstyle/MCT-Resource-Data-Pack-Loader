package mctmods.resourcedatapackloader.common.blocks.dispense;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import org.jspecify.annotations.NullMarked;

@NullMarked public record ShootDispense(EntityType<?> type, float speed, float inaccuracy) implements DispenseBehavior {
    public static final MapCodec<ShootDispense> MAP_CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            EntityType.CODEC.fieldOf("entity").forGetter(ShootDispense::type),
            Codec.FLOAT.fieldOf("speed").forGetter(ShootDispense::speed),
            Codec.FLOAT.fieldOf("inaccuracy").forGetter(ShootDispense::inaccuracy)).apply(i, ShootDispense::new));

    @Override public DispenseResult execute(BlockSource source, ItemStack dispensed) {
        Level level = source.level();
        Direction facing = source.state().getValue(DispenserBlock.FACING);
        Position at = DispenserBlock.getDispensePosition(source);
        Entity made = type.create(level, EntitySpawnReason.DISPENSER);
        if (made == null) { return DispenseResult.failure(); }
        made.snapTo(at.x(), at.y(), at.z(), 0.0F, 0.0F);
        float x = facing.getStepX();
        float y = facing.getStepY() + 0.1F;
        float z = facing.getStepZ();
        if (made instanceof Projectile projectile) { projectile.shoot(x, y, z, speed, inaccuracy); }
        else {
            double length = Math.sqrt(x * x + y * y + z * z);
            double spread = 0.0075D * inaccuracy;
            made.setDeltaMovement((x / length + level.getRandom().nextGaussian() * spread) * speed, (y / length + level.getRandom().nextGaussian() * spread) * speed, (z / length + level.getRandom().nextGaussian() * spread) * speed);
        }
        level.addFreshEntity(made);
        dispensed.shrink(1);
        return DispenseResult.success(dispensed);
    }

    @Override public MapCodec<ShootDispense> codec() { return MAP_CODEC; }
}
