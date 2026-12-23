package mctmods.resourcedatapackloader.common.entities.made;

import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;

import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class PackThing extends Entity {
    private int life;

    public PackThing(World world) {
        super(world);
        setSize(PackBehavior.width(this), PackBehavior.height(this));
    }

    @Override protected void entityInit() {}

    @Override public void onUpdate() {
        super.onUpdate();
        life++;
        if (!world.isRemote && PackBehavior.expired(this, life)) { if (ScriptEventHandlers.despawnVetoed(this)) { life = 0; } else { setDead(); } }
    }

    @Override protected void readEntityFromNBT(NBTTagCompound compound) { life = compound.getInteger("Life"); }

    @Override protected void writeEntityToNBT(NBTTagCompound compound) { compound.setInteger("Life", life); }
}
