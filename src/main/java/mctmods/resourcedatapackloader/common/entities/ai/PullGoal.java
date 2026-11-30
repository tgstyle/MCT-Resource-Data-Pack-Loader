package mctmods.resourcedatapackloader.common.entities.ai;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.entities.PullingHand;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ShadowHandDef;
import mctmods.resourcedatapackloader.common.util.entity.Looking;
import mctmods.resourcedatapackloader.common.util.entity.Stalking;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import java.util.EnumSet;
import javax.annotation.Nullable;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public final class PullGoal extends Goal {
    private static final double NEAREST = 4.0D;
    private static final float SPEED = 1.5F;
    private final PathfinderMob mob;
    private final ItemStack stack;
    private final int reload;
    private final float power;
    private final boolean follows;
    private static final double SPREAD = 0.0075D;
    @Nullable private final ShadowHandDef shadow;
    @Nullable private Player target;
    private int cooldown;
    private int wait;

    public PullGoal(PathfinderMob mob, ItemStack stack, int reload, float power, boolean follows) { this(mob, stack, reload, power, follows, null); }

    public PullGoal(PathfinderMob mob, ItemStack stack, ShadowHandDef shadow) { this(mob, stack, 0, 0.0F, false, shadow); }

    private PullGoal(PathfinderMob mob, ItemStack stack, int reload, float power, boolean follows, @Nullable ShadowHandDef shadow) {
        this.mob = mob;
        this.stack = stack;
        this.reload = reload;
        this.power = power;
        this.follows = follows;
        this.shadow = shadow;
        cooldown = reload;
        setFlags(EnumSet.noneOf(Flag.class));
    }

    @Override public boolean requiresUpdateEveryTick() { return true; }

    @Nullable private Player pick() {
        Player found = mob.getTarget() instanceof Player aimed ? aimed : follows ? Stalking.nearest(mob) : null;
        if (found == null || found.isCreative() || found.isSpectator() || !found.isAlive()) { return null; }
        double range = Stalking.range(mob);
        double away = mob.distanceToSqr(found);
        return away > NEAREST * NEAREST && away < range * range && mob.getSensing().hasLineOfSight(found) ? found : null;
    }

    @Nullable private Player shadowPick(ShadowHandDef hand) {
        for (Player player : mob.level().getEntitiesOfClass(Player.class, mob.getBoundingBox().inflate(hand.search()))) {
            if (player.isCreative() || mob.level().getMaxLocalRawBrightness(player.blockPosition()) < hand.light()) { continue; }
            double distance = mob.distanceTo(player);
            if (distance > hand.minRange() && distance < hand.maxRange() && mob.getSensing().hasLineOfSight(player)) { return player; }
        }
        return null;
    }

    @Override public boolean canUse() {
        if (shadow != null) { return true; }
        if (wait > 0) {
            wait--;
            return false;
        }
        wait = reducedTickDelay(10);
        target = pick();
        return target != null;
    }

    @Override public boolean canContinueToUse() { return shadow != null || target != null && target.isAlive() && pick() != null; }

    @Override public void stop() { target = null; }

    @Override public void tick() {
        if (shadow != null) {
            shadowTick(shadow);
            return;
        }
        if (cooldown > 0) { cooldown--; }
        if (cooldown > 0 || target == null) { return; }
        cooldown = reload;
        launch(new PullingHand(mob.level(), mob, stack, power, Stalking.range(mob)), target, 0.0F);
    }

    private void shadowTick(ShadowHandDef hand) {
        if (mob.level().isClientSide()) { return; }
        if (cooldown > 0) {
            cooldown--;
            return;
        }
        if (mob.getRandom().nextFloat() >= hand.chance()) { return; }
        Player found = shadowPick(hand);
        if (found == null) { return; }
        cooldown = hand.reload() + (hand.reloadSpread() > 0 ? mob.getRandom().nextInt(hand.reloadSpread()) : 0);
        launch(new PullingHand(mob.level(), mob, stack, hand), found, Math.max(0.0F, hand.inaccuracy() - mob.level().getDifficulty().getId() * hand.inaccuracyPerDifficulty()));
    }

    private void launch(PullingHand hand, Player aimAt, float spread) {
        Looking.at(mob, aimAt);
        Vec3 at = new Vec3(aimAt.getX() - hand.getX(), aimAt.getEyeY() - hand.getY(), aimAt.getZ() - hand.getZ()).normalize();
        double scatter = SPREAD * spread;
        RandomSource random = mob.getRandom();
        hand.aim(at.x + random.nextGaussian() * scatter, at.y + random.nextGaussian() * scatter, at.z + random.nextGaussian() * scatter, SPEED);
        mob.level().addFreshEntity(hand);
        SoundEvent own = ContentEntities.sound(mob, ContentEntities.THROW);
        if (own != null) { mob.playSound(own, 1.0F, 1.0F); }
        LineCompat.swing(mob);
    }
}
