package mctmods.resourcedatapackloader.common.entities.made;

import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;

import javax.annotation.Nonnull;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class PackArrow extends AbstractArrow {
    private int life;

    public PackArrow(EntityType<? extends PackArrow> type, Level level) {
        super(type, level);
        setBaseDamage(PackBehavior.type(this).damage);
        pickup = PackBehavior.type(this).pickup ? AbstractArrow.Pickup.ALLOWED : AbstractArrow.Pickup.DISALLOWED;
    }

    @Nonnull @Override protected ItemStack getDefaultPickupItem() { return PackBehavior.stack(PackBehavior.type(this).arrowItem); }

    @Override public void tick() {
        super.tick();
        life++;
        if (!level().isClientSide && PackBehavior.expired(this, life)) {
            if (ScriptEventHandlers.despawnVetoed(this)) { life = 0; }
            else { discard(); }
        }
    }

    @Override public void addAdditionalSaveData(@Nonnull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Life", life);
    }

    @Override public void readAdditionalSaveData(@Nonnull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        life = tag.getInt("Life");
    }
}
