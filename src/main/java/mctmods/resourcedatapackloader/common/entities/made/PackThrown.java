package mctmods.resourcedatapackloader.common.entities.made;

import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class PackThrown extends ThrowableItemProjectile {
    private static final Set<EntityType<?>> REPORTED = ConcurrentHashMap.newKeySet();
    private int life;

    public PackThrown(EntityType<? extends PackThrown> type, Level level) { super(type, level); }

    @Nonnull @Override protected Item getDefaultItem() {
        Item own = PackBehavior.item(PackBehavior.type(this).item);
        if (own != Items.AIR) { return own; }
        Item arrow = PackBehavior.item(PackBehavior.type(this).arrowItem);
        if (arrow != Items.AIR) { return arrow; }
        if (REPORTED.add(getType())) { ContentLog.LOGGER.error("Entity type {} names no item for its thrown projectile, so it shows a snowball", getType()); }
        return Items.SNOWBALL;
    }

    @Override protected double getDefaultGravity() {
        float own = PackBehavior.type(this).gravity;
        return own < 0.0F ? super.getDefaultGravity() : own;
    }

    @Override public void tick() {
        super.tick();
        life++;
        if (!level().isClientSide() && PackBehavior.expired(this, life)) {
            if (ScriptEventHandlers.despawnVetoed(this)) { life = 0; }
            else { discard(); }
        }
    }

    @Override protected void onHitEntity(@Nonnull EntityHitResult result) {
        super.onHitEntity(result);
        if (level() instanceof ServerLevel server) { result.getEntity().hurtServer(server, damageSources().thrown(this, getOwner()), PackBehavior.type(this).damage); }
    }

    @Override protected void onHit(@Nonnull HitResult result) {
        super.onHit(result);
        if (!level().isClientSide()) { discard(); }
    }

    @Override protected void addAdditionalSaveData(@Nonnull ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putInt("Life", life);
    }

    @Override protected void readAdditionalSaveData(@Nonnull ValueInput input) {
        super.readAdditionalSaveData(input);
        life = input.getIntOr("Life", 0);
    }
}
