package mctmods.resourcedatapackloader.common.entities.made;

import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;

import javax.annotation.Nonnull;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class PackThing extends Entity {
    private int life;

    public PackThing(EntityType<? extends PackThing> type, Level level) { super(type, level); }

    @Override protected void defineSynchedData(@Nonnull SynchedEntityData.Builder builder) {}

    @Override public void tick() {
        super.tick();
        life++;
        if (!level().isClientSide && PackBehavior.expired(this, life)) {
            if (ScriptEventHandlers.despawnVetoed(this)) { life = 0; }
            else { discard(); }
        }
    }

    @Override protected void readAdditionalSaveData(@Nonnull CompoundTag tag) { life = tag.getInt("Life"); }

    @Override protected void addAdditionalSaveData(@Nonnull CompoundTag tag) { tag.putInt("Life", life); }
}
