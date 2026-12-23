package mctmods.resourcedatapackloader.common.entities.made;

import javax.annotation.Nonnull;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class PackArrow extends EntityArrow {
    private int life;

    public PackArrow(World world) {
        super(world);
        setSize(PackBehavior.width(this), PackBehavior.height(this));
        setDamage(PackBehavior.type(this).damage);
        pickupStatus = PackBehavior.type(this).pickup ? EntityArrow.PickupStatus.ALLOWED : EntityArrow.PickupStatus.DISALLOWED;
    }

    @Nonnull @Override protected ItemStack getArrowStack() { return PackBehavior.stack(PackBehavior.type(this).arrowItem); }

    @Override public void onUpdate() {
        super.onUpdate();
        life++;
        if (!world.isRemote && PackBehavior.expired(this, life)) { if (ScriptEventHandlers.despawnVetoed(this)) { life = 0; } else { setDead(); } }
    }

    @Override public void writeEntityToNBT(@Nonnull NBTTagCompound compound) {
        super.writeEntityToNBT(compound);
        compound.setInteger("Life", life);
    }

    @Override public void readEntityFromNBT(@Nonnull NBTTagCompound compound) {
        super.readEntityFromNBT(compound);
        life = compound.getInteger("Life");
    }
}
