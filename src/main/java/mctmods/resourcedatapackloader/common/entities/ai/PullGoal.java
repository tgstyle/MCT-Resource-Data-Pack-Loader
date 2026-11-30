package mctmods.resourcedatapackloader.common.entities.ai;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.entities.PullingHand;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ShadowHandDef;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.common.util.entity.Looking;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundEvent;
import javax.annotation.Nullable;

public final class PullGoal extends EntityAIBase {
    private static final double MIN_DISTANCE = 4.0D;
    private static final float SPEED = 1.5F;
    private final EntityCreature creature;
    private final ItemStack stack;
    private final int reload;
    private final float power;
    private final boolean follows;
    @Nullable private final ShadowHandDef shadow;
    private long next;
    private int cooldown;
    private EntityPlayer target;

    public PullGoal(EntityCreature creature, ItemStack stack, int reload, float power, boolean follows) { this(creature, stack, reload, power, follows, null); }

    public PullGoal(EntityCreature creature, ItemStack stack, ShadowHandDef shadow) { this(creature, stack, 0, 0.0F, false, shadow); }

    private PullGoal(EntityCreature creature, ItemStack stack, int reload, float power, boolean follows, @Nullable ShadowHandDef shadow) {
        this.creature = creature;
        this.stack = stack;
        this.reload = reload;
        this.power = power;
        this.follows = follows;
        this.shadow = shadow;
        setMutexBits(0);
    }

    @Nullable private EntityPlayer pick() {
        EntityLivingBase aimed = creature.getAttackTarget();
        double range = ContentAttributes.followRange(creature);
        EntityPlayer found = aimed instanceof EntityPlayer ? (EntityPlayer) aimed : null;
        if (found != null && (found.isCreative() || found.isSpectator())) { found = null; }
        if (found == null && follows) { found = creature.world.getNearestAttackablePlayer(creature, range, range); }
        if (found == null) { return null; }
        double distance = creature.getDistance(found);
        return distance >= MIN_DISTANCE && distance <= range && creature.getEntitySenses().canSee(found) ? found : null;
    }

    @Nullable private EntityPlayer shadowPick(ShadowHandDef hand) {
        for (EntityPlayer player : creature.world.getEntitiesWithinAABB(EntityPlayer.class, creature.getEntityBoundingBox().grow(hand.search))) {
            if (player.isCreative() || creature.world.getLight(player.getPosition()) < hand.light) { continue; }
            double distance = creature.getDistance(player);
            if (distance > hand.minRange && distance < hand.maxRange && creature.getEntitySenses().canSee(player)) { return player; }
        }
        return null;
    }

    @Override public boolean shouldExecute() {
        if (shadow != null) { return true; }
        if (next == 0L) { next = creature.world.getTotalWorldTime() + reload; }
        if (creature.world.getTotalWorldTime() < next) { return false; }
        target = pick();
        return target != null;
    }

    @Override public boolean shouldContinueExecuting() { return shadow != null; }

    @Override public void startExecuting() {
        if (shadow != null) { return; }
        next = creature.world.getTotalWorldTime() + reload;
        launch(new PullingHand(creature.world, creature, stack, power), target, 0.0F);
        target = null;
    }

    @Override public void updateTask() {
        if (shadow == null) { return; }
        if (cooldown > 0) {
            cooldown--;
            return;
        }
        if (creature.getRNG().nextFloat() >= shadow.chance) { return; }
        EntityPlayer found = shadowPick(shadow);
        if (found == null) { return; }
        cooldown = shadow.reload + (shadow.reloadSpread > 0 ? creature.getRNG().nextInt(shadow.reloadSpread) : 0);
        launch(new PullingHand(creature.world, creature, stack, shadow), found, Math.max(0.0F, shadow.inaccuracy - creature.world.getDifficulty().getId() * shadow.inaccuracyPerDifficulty));
    }

    private void launch(PullingHand hand, EntityPlayer at, float spread) {
        Looking.at(creature, at);
        hand.aim(at.posX - hand.posX, at.posY + at.getEyeHeight() - hand.posY, at.posZ - hand.posZ, SPEED, spread);
        creature.world.spawnEntity(hand);
        SoundEvent own = ContentEntities.soundEvent(creature, ContentEntities.THROW);
        if (own != null) { creature.playSound(own, 1.0F, 1.0F); }
        creature.swingArm(EnumHand.MAIN_HAND);
    }
}
