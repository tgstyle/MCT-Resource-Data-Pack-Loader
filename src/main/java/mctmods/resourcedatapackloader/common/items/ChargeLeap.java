package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.WeaponDef;
import mctmods.resourcedatapackloader.common.util.ContentEffects;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public final class ChargeLeap {
    private static final int HOLD_TICKS = 72000;
    private static final int PARTICLE_COUNT = 16;
    private static final Map<UUID, Integer> AIR = PlayerLogout.track(new HashMap<>());
    private static final Set<WeaponDef.Slam> UNKNOWN_POTIONS = new HashSet<>();

    private ChargeLeap() {}

    public static void clear() {
        AIR.clear();
        UNKNOWN_POTIONS.clear();
    }

    @Nullable private static WeaponDef.Leap leap(ItemStack stack) {
        WeaponDef weapon = ContentWeapons.weapon(stack);
        return weapon == null ? null : weapon.leap();
    }

    public static InteractionResult start(Item item, Player player, InteractionHand hand, InteractionResult otherwise) {
        WeaponDef.Leap leap = leap(player.getItemInHand(hand));
        if (leap == null || player.getCooldowns().isOnCooldown(item.getDefaultInstance()) || leap.onGround() && !player.onGround()) { return otherwise; }
        player.startUsingItem(hand);
        return InteractionResult.CONSUME;
    }

    public static int duration(ItemStack stack, int otherwise) { return leap(stack) == null ? otherwise : HOLD_TICKS; }

    public static ItemUseAnimation action(ItemStack stack, ItemUseAnimation otherwise) { return leap(stack) == null ? otherwise : ItemUseAnimation.BOW; }

    public static boolean release(ItemStack stack, Level level, LivingEntity entity, int timeLeft) {
        WeaponDef.Leap leap = leap(stack);
        if (leap == null || level.isClientSide() || !(entity instanceof ServerPlayer player)) { return false; }
        int held = HOLD_TICKS - timeLeft;
        if (held < leap.minTicks() || leap.onGround() && !player.onGround() || player.getCooldowns().isOnCooldown(stack)) { return false; }
        float charge = Math.min(held, leap.maxTicks()) / (float) leap.maxTicks();
        float yaw = player.getYRot() * Mth.DEG_TO_RAD;
        player.setDeltaMovement(-Mth.sin(yaw) * leap.forward() * charge, leap.upward() * charge, Mth.cos(yaw) * leap.forward() * charge);
        LineCompat.markVelocity(player);
        if (leap.cooldown() > 0) { player.getCooldowns().addCooldown(stack, leap.cooldown()); }
        return true;
    }

    public static void onTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        WeaponDef weapon = ContentWeapons.weapon(player.getMainHandItem());
        UUID id = player.getUUID();
        if (weapon == null || weapon.slam() == null) {
            if (!AIR.isEmpty()) { AIR.remove(id); }
            return;
        }
        boolean free = player.isInWater() || player.isInLava() || player.isPassenger() || player.onClimbable() || player.isFallFlying() || player.getAbilities().flying;
        if (!player.onGround() && !free) {
            AIR.merge(id, 1, Integer::sum);
            return;
        }
        Integer air = AIR.remove(id);
        if (air != null && player.onGround() && !free && player.isAlive() && air >= weapon.slam().minAirTicks()) { slam(player, weapon.slam(), air); }
    }

    private static void slam(ServerPlayer player, WeaponDef.Slam slam, int air) {
        float amount = slam.damage() * Math.min(air / (float) slam.fullAirTicks(), 1.0F);
        double radiusSqr = (double) slam.radius() * slam.radius();
        AABB search = player.getBoundingBox().inflate(slam.radius());
        ContentWeapons.sweeping(() -> {
            for (LivingEntity victim : player.level().getEntitiesOfClass(LivingEntity.class, search, near -> ContentWeapons.struck(player, player, near))) {
                if (victim.distanceToSqr(player) > radiusSqr) { continue; }
                if (amount > 0.0F) { victim.hurtServer(player.level(), player.damageSources().playerAttack(player), amount); }
                if (!victim.isAlive()) { continue; }
                affect(slam, victim);
                push(player, victim, slam);
            }
        });
        if (slam.particles() != null && player.level() instanceof ServerLevel level) {
            level.sendParticles(slam.particles(), player.getX(), player.getY() + 0.1D, player.getZ(), PARTICLE_COUNT, slam.radius() / 2.0D, 0.1D, slam.radius() / 2.0D, 0.0D);
        }
        if (slam.sound() != null) { ContentWeapons.sound(slam.sound(), player); }
    }

    private static void affect(WeaponDef.Slam slam, LivingEntity victim) {
        if (slam.effect() == null) { return; }
        MobEffectInstance effect = ContentEffects.resolve(slam.effect(), slam.effect().duration(), slam.effect().showParticles());
        if (effect != null) { victim.addEffect(effect); }
        else if (UNKNOWN_POTIONS.add(slam)) { ContentLog.LOGGER.error("A landingSlam names the potion {}, which does not exist, so it applies no effect", slam.effect().potion()); }
    }

    private static void push(Player player, LivingEntity victim, WeaponDef.Slam slam) {
        if (slam.knockback() <= 0.0F && slam.lift() <= 0.0F) { return; }
        AttributeInstance resistance = victim.getAttribute(Attributes.KNOCKBACK_RESISTANCE);
        double open = Math.max(0.0D, 1.0D - (resistance == null ? 0.0D : resistance.getValue()));
        if (open <= 0.0D) { return; }
        double dx = victim.getX() - player.getX();
        double dz = victim.getZ() - player.getZ();
        double length = Math.sqrt(dx * dx + dz * dz);
        Vec3 away = length > 1.0E-4D ? new Vec3(dx / length * slam.knockback() * open, 0.0D, dz / length * slam.knockback() * open) : Vec3.ZERO;
        victim.setDeltaMovement(victim.getDeltaMovement().add(away.x, slam.lift() * open, away.z));
        LineCompat.markVelocity(victim);
    }
}
