package mctmods.resourcedatapackloader.common.entities;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.ShadowHandDef;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public final class PullingHand extends AbstractPackProjectile {
    private static final double SPEED = 1.5D;
    private static final double PULL = 0.15D;
    private static final double LIFT = 0.35D;
    private static final double CAP = 2.0D;
    private static final double SPREAD = 0.0075D;
    private float power;
    private int life;
    private int age;
    @Nullable private ShadowHandDef shadow;

    public PullingHand(EntityType<? extends PullingHand> type, Level level) { super(type, level); }

    public PullingHand(Level level, LivingEntity thrower, ItemStack stack, @Nullable ShadowHandDef shadow) {
        this(ContentEntities.pullingHand(), level);
        thrownBy(thrower, stack);
        this.shadow = shadow;
    }

    public PullingHand(Level level, LivingEntity thrower, ItemStack stack, float power) {
        this(ContentEntities.pullingHand(), level);
        thrownBy(thrower, stack);
        this.power = power;
        life = (int) Math.ceil(thrower.getAttributeValue(Attributes.FOLLOW_RANGE) / SPEED) + 5;
    }

    public void aim(Vec3 at) { aim(at, 0.0F); }

    public void aim(Vec3 at, float spread) {
        Vec3 way = at.subtract(position()).normalize();
        double scatter = SPREAD * spread;
        setDeltaMovement(new Vec3(way.x + random.nextGaussian() * scatter, way.y + random.nextGaussian() * scatter, way.z + random.nextGaussian() * scatter).scale(SPEED));
        face();
        yRotO = getYRot();
        xRotO = getXRot();
    }

    @Override public void tick() {
        super.tick();
        if (stepRemote()) { return; }
        if (gone()) {
            discard();
            return;
        }
        Vec3 from = position();
        Vec3 to = from.add(getDeltaMovement());
        BlockHitResult block = trace(from, to);
        boolean blocked = block.getType() != HitResult.Type.MISS;
        if (blocked) { to = block.getLocation(); }
        Player hit = nearestHit(Player.class, from, to, player -> !player.isSpectator() && player.isAlive());
        if (hit != null) {
            pull(hit);
            discard();
            return;
        }
        if (blocked) {
            discard();
            return;
        }
        setPos(to.x, to.y, to.z);
        if (shadow != null) { setDeltaMovement(getDeltaMovement().add(0.0D, -shadow.gravity(), 0.0D)); }
        face();
    }

    private boolean gone() {
        if (owner == null || !owner.isAlive() || owner.level() != level()) { return true; }
        return shadow == null ? ++age > life : distanceToSqr(owner) > shadow.leash() * shadow.leash();
    }

    private void yank(Player player, ShadowHandDef hand) {
        if (owner == null) { return; }
        Vec3 way = owner.position().subtract(player.position());
        player.setDeltaMovement(way.x * hand.pull(), way.y * hand.pull() + Math.sqrt(player.distanceTo(owner)) * hand.lift(), way.z * hand.pull());
        player.setOnGround(false);
        player.hurtMarked = true;
        if (!hand.overlay().isEmpty() && player instanceof ServerPlayer target) { RDPLNetwork.sendShadowHand(target, hand.overlay(), hand.overlayTicks()); }
    }

    private void pull(Player player) {
        if (owner == null) { return; }
        if (shadow != null) {
            yank(player, shadow);
            return;
        }
        Vec3 pull = owner.position().subtract(player.position()).scale(PULL * power).add(0.0D, LIFT, 0.0D);
        if (pull.length() > CAP) { pull = pull.normalize().scale(CAP); }
        player.push(pull.x, pull.y, pull.z);
        player.hurtMarked = true;
        player.resetFallDistance();
    }

    @Override public boolean shouldBeSaved() { return false; }

    @Override protected void readAdditionalSaveData(@Nonnull CompoundTag tag) {}

    @Override protected void addAdditionalSaveData(@Nonnull CompoundTag tag) {}
}
