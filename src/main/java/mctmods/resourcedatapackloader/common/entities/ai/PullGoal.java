package mctmods.resourcedatapackloader.common.entities.ai;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.entities.PullingHand;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ShadowHandDef;
import mctmods.resourcedatapackloader.common.util.entity.Looking;
import mctmods.resourcedatapackloader.common.util.entity.Walking;

import java.util.EnumSet;
import javax.annotation.Nullable;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public final class PullGoal extends Goal {
    private static final double NEAR = 4.0D;
    private static final double SPEED = 1.5D;
    private final PathfinderMob mob;
    private final ItemStack stack;
    private final int reload;
    private final float power;
    private final boolean follows;
    private static final double SPREAD = 0.0075D;
    @Nullable private final ShadowHandDef shadow;
    @Nullable private Player target;
    private long next;
    private int cooldown;

    public PullGoal(PathfinderMob mob, ItemStack stack, int reload, float power, boolean follows) { this(mob, stack, reload, power, follows, null); }

    public PullGoal(PathfinderMob mob, ItemStack stack, ShadowHandDef shadow) { this(mob, stack, 0, 0.0F, false, shadow); }

    private PullGoal(PathfinderMob mob, ItemStack stack, int reload, float power, boolean follows, @Nullable ShadowHandDef shadow) {
        this.mob = mob;
        this.stack = stack;
        this.reload = reload;
        this.power = power;
        this.follows = follows;
        this.shadow = shadow;
        setFlags(EnumSet.noneOf(Flag.class));
    }

    @Nullable private Player shadowPick(ShadowHandDef hand) {
        for (Player player : mob.level().getEntitiesOfClass(Player.class, mob.getBoundingBox().inflate(hand.search()))) {
            if (player.isCreative() || mob.level().getMaxLocalRawBrightness(player.blockPosition()) < hand.light()) { continue; }
            double distance = mob.distanceTo(player);
            if (distance > hand.minRange() && distance < hand.maxRange() && mob.getSensing().hasLineOfSight(player)) { return player; }
        }
        return null;
    }

    @Nullable private Player aimed() {
        double range = Walking.followRange(mob);
        LivingEntity attack = mob.getTarget();
        Player found = attack instanceof Player player && !player.isCreative() && !player.isSpectator() ? player : null;
        if (found == null && follows && attack == null) { found = mob.level().getNearestPlayer(TargetingConditions.forCombat().range(range), mob); }
        if (found == null) { return null; }
        double away = mob.distanceToSqr(found);
        return away > NEAR * NEAR && away < range * range && mob.getSensing().hasLineOfSight(found) ? found : null;
    }

    @Override public boolean canUse() {
        if (shadow != null) { return true; }
        if (next == 0L) { next = mob.level().getGameTime() + reload; }
        if (mob.level().getGameTime() < next) { return false; }
        target = aimed();
        return target != null;
    }

    @Override public boolean canContinueToUse() { return shadow != null; }

    @Override public boolean requiresUpdateEveryTick() { return shadow != null; }

    @Override public void tick() {
        if (shadow == null || mob.level().isClientSide()) { return; }
        if (cooldown > 0) {
            cooldown--;
            return;
        }
        if (mob.getRandom().nextFloat() >= shadow.chance()) { return; }
        Player found = shadowPick(shadow);
        if (found == null) { return; }
        cooldown = shadow.reload() + (shadow.reloadSpread() > 0 ? mob.getRandom().nextInt(shadow.reloadSpread()) : 0);
        launch(new PullingHand(mob.level(), mob, stack, shadow), found, Math.max(0.0F, shadow.inaccuracy() - mob.level().getDifficulty().getId() * shadow.inaccuracyPerDifficulty()));
    }

    @Override public void start() {
        if (shadow != null) { return; }
        next = mob.level().getGameTime() + reload;
        if (target == null || mob.level().isClientSide()) { return; }
        launch(new PullingHand(mob.level(), mob, stack, power), target, 0.0F);
    }

    private void launch(PullingHand hand, Player aimAt, float spread) {
        Looking.at(mob, aimAt);
        Vec3 at = new Vec3(aimAt.getX() - hand.getX(), aimAt.getEyeY() - hand.getY(), aimAt.getZ() - hand.getZ()).normalize();
        double scatter = SPREAD * spread;
        RandomSource random = mob.getRandom();
        hand.shoot(new Vec3(at.x + random.nextGaussian() * scatter, at.y + random.nextGaussian() * scatter, at.z + random.nextGaussian() * scatter).scale(SPEED));
        mob.level().addFreshEntity(hand);
        SoundEvent own = ContentEntities.sound(mob, ContentEntities.THROW);
        if (own != null) { mob.playSound(own, 1.0F, 1.0F); }
        mob.swing(InteractionHand.MAIN_HAND);
    }
}
