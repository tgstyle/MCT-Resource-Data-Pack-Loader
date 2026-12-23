package mctmods.resourcedatapackloader.common.entities.made;

import javax.annotation.Nonnull;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;

public class PackThrown extends EntityThrowable {
    private int life;

    public PackThrown(World world) {
        super(world);
        setSize(PackBehavior.width(this), PackBehavior.height(this));
    }

    public void setThrower(EntityLivingBase thrower) { this.thrower = thrower; }

    @Override protected float getGravityVelocity() {
        float own = PackBehavior.type(this).gravity;
        return own < 0.0F ? super.getGravityVelocity() : own;
    }

    @Override public void onUpdate() {
        super.onUpdate();
        life++;
        if (!world.isRemote && PackBehavior.expired(this, life)) { if (ScriptEventHandlers.despawnVetoed(this)) { life = 0; } else { setDead(); } }
    }

    @Override protected void onImpact(RayTraceResult result) {
        if (result.entityHit != null) { result.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, getThrower()), PackBehavior.type(this).damage); }
        if (!world.isRemote) { setDead(); }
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
