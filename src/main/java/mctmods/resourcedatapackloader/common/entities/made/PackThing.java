package mctmods.resourcedatapackloader.common.entities.made;

import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;

import javax.annotation.Nonnull;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class PackThing extends Entity {
    private int life;

    public PackThing(EntityType<? extends PackThing> type, Level level) { super(type, level); }

    @Override protected void defineSynchedData(@Nonnull SynchedEntityData.Builder builder) {}

    @Override public void tick() {
        super.tick();
        life++;
        if (!level().isClientSide() && PackBehavior.expired(this, life)) {
            if (ScriptEventHandlers.despawnVetoed(this)) { life = 0; }
            else { discard(); }
        }
    }

    @Override public boolean hurtServer(@Nonnull ServerLevel level, @Nonnull DamageSource source, float damage) {
        if (!isInvulnerableToBase(source)) { markHurt(); }
        return false;
    }

    @Override protected void readAdditionalSaveData(@Nonnull ValueInput input) { life = input.getIntOr("Life", 0); }

    @Override protected void addAdditionalSaveData(@Nonnull ValueOutput output) { output.putInt("Life", life); }
}
