package mctmods.resourcedatapackloader.common.entities.ai;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.entities.PullingHand;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ShadowHandDef;
import mctmods.resourcedatapackloader.common.util.entity.Looking;
import mctmods.resourcedatapackloader.common.util.entity.Walking;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import javax.annotation.Nullable;

public final class PullGoal extends Goal {
    private static final double NEAR_SQ = 16.0D;
    private final PathfinderMob mob;
    private final ItemStack stack;
    private final int reload;
    private final float power;
    private final boolean follows;
    @Nullable private final ShadowHandDef shadow;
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
    }

    @Nullable private Player shadowPick(ShadowHandDef hand) {
        for (Player player : mob.level().getEntitiesOfClass(Player.class, mob.getBoundingBox().inflate(hand.search()))) {
            if (player.isCreative() || mob.level().getMaxLocalRawBrightness(player.blockPosition()) < hand.light()) { continue; }
            double distance = mob.distanceTo(player);
            if (distance > hand.minRange() && distance < hand.maxRange() && mob.getSensing().hasLineOfSight(player)) { return player; }
        }
        return null;
    }

    @Nullable private Player target() {
        if (mob.getTarget() instanceof Player aimed && !aimed.isCreative() && !aimed.isSpectator()) { return aimed; }
        return follows ? mob.level().getNearestPlayer(TargetingConditions.forCombat().range(Walking.followRange(mob)), mob) : null;
    }

    @Override public boolean canUse() {
        if (shadow != null) { return true; }
        if (next == 0L) { next = mob.level().getGameTime() + reload; }
        if (mob.level().getGameTime() < next) { return false; }
        Player target = target();
        if (target == null) { return false; }
        double away = mob.distanceToSqr(target);
        double range = Walking.followRange(mob);
        return away > NEAR_SQ && away <= range * range && mob.getSensing().hasLineOfSight(target);
    }

    @Override public boolean canContinueToUse() { return shadow != null; }

    @Override public boolean requiresUpdateEveryTick() { return shadow != null; }

    @Override public void tick() {
        if (shadow == null) { return; }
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
        Player target = target();
        if (target == null) { return; }
        next = mob.level().getGameTime() + reload;
        launch(new PullingHand(mob.level(), mob, stack, power), target, 0.0F);
    }

    private void launch(PullingHand hand, Player target, float spread) {
        Looking.at(mob, target);
        hand.aim(new Vec3(target.getX(), target.getEyeY(), target.getZ()), spread);
        mob.level().addFreshEntity(hand);
        SoundEvent own = ContentEntities.sound(mob, ContentEntities.THROW);
        if (own != null) { mob.playSound(own, 1.0F, 1.0F); }
        mob.swing(InteractionHand.MAIN_HAND);
    }
}
