package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.WeaponDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.ContentEffects;
import mctmods.resourcedatapackloader.common.util.ItemUseGate;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.entity.DamageSources;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.event.ItemAttributeModifierEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.registries.ForgeRegistries;

public final class ContentWeapons {
    private static final UUID REACH_ID = UUID.fromString("5f1c7a42-6d3b-4e0a-9a7e-2b8c1d4f6a90");
    private static final float FULL_STRENGTH = 0.9F;
    private static final float SWEEP_KNOCKBACK = 0.4F;
    private static final double VERTICAL_SLACK = 1.0D;
    private static final int PARTICLE_COUNT = 8;
    private static final double PARTICLE_SPEED = 0.02D;
    private static final Set<WeaponDef.OnHit> UNKNOWN_POTIONS = new HashSet<>();
    private static final Map<UUID, Progress> COMBOS = PlayerLogout.track(new HashMap<>());
    private static final Map<UUID, Blow> BLOWS = PlayerLogout.track(new HashMap<>());
    private static final List<Finish> FINISHES = new ArrayList<>();
    private static boolean sweeping;

    private ContentWeapons() {}

    @Nullable public static WeaponDef weapon(ItemStack stack) {
        if (stack.isEmpty()) { return null; }
        ItemDef def = ContentRegistry.itemDef(ForgeRegistries.ITEMS.getKey(stack.getItem()));
        return def == null ? null : def.weapon();
    }

    public static void clear() {
        COMBOS.clear();
        BLOWS.clear();
        FINISHES.clear();
        UNKNOWN_POTIONS.clear();
        ChargeLeap.clear();
    }

    public static void onModifiers(ItemAttributeModifierEvent event) {
        if (event.getSlotType() != EquipmentSlot.MAINHAND) { return; }
        WeaponDef weapon = weapon(event.getItemStack());
        if (weapon == null || !weapon.hasReach()) { return; }
        event.addModifier(ForgeMod.ENTITY_REACH.get(), new AttributeModifier(REACH_ID, "RDPL attack reach", weapon.attackReach() - WeaponDef.VANILLA_REACH, AttributeModifier.Operation.ADDITION));
    }

    public static void onAttack(AttackEntityEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        ItemStack held = player.getMainHandItem();
        WeaponDef weapon = weapon(held);
        if (weapon == null || (weapon.combo() == null && weapon.sweep() == null && !weapon.onHit())) {
            COMBOS.remove(player.getUUID());
            BLOWS.remove(player.getUUID());
            return;
        }
        BLOWS.put(player.getUUID(), new Blow(event.getTarget().getId(), weapon, ForgeRegistries.ITEMS.getKey(held.getItem()), player.getAttackStrengthScale(0.5F), player.level().getGameTime()));
    }

    public static void onHurt(LivingHurtEvent event) {
        DamageSource source = event.getSource();
        if (sweeping || !source.is(DamageTypes.PLAYER_ATTACK) || !(source.getEntity() instanceof ServerPlayer player) || source.getDirectEntity() != player) { return; }
        Blow blow = BLOWS.remove(player.getUUID());
        LivingEntity target = event.getEntity();
        if (blow == null || blow.target() != target.getId() || blow.time() != player.level().getGameTime()) { return; }
        if (blow.weapon().fireSeconds() > 0 && !MobStats.targets(blow.weapon().fireSkips(), target)) { target.setSecondsOnFire(blow.weapon().fireSeconds()); }
        List<WeaponDef.OnHit> landed = rolled(blow.weapon(), player.getRandom());
        WeaponDef.Finisher finisher = blow.weapon().finisher();
        if (finisher != null && MobStats.targets(finisher.targets(), target)) { FINISHES.add(new Finish(target, finisher)); }
        boolean full = blow.strength() > FULL_STRENGTH;
        WeaponDef.Sweep sweep = blow.weapon().sweep();
        WeaponDef.Combo combo = blow.weapon().combo();
        if (combo != null) {
            Progress progress = COMBOS.computeIfAbsent(player.getUUID(), id -> new Progress());
            if (!full) { progress.reset(); }
            else {
                WeaponDef.Step step = combo.steps().get(progress.next(blow.item(), blow.time(), combo));
                event.setAmount(event.getAmount() * step.damage());
                if (step.sweep() != null) { sweep = step.sweep(); }
            }
        }
        if (full && sweep != null) { strike(player, target, blow.weapon(), sweep, event.getAmount() * sweep.damage(), landed); }
        if (!landed.isEmpty()) { event.setAmount(event.getAmount() + hits(player, target, landed)); }
    }

    public static void onTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || FINISHES.isEmpty()) { return; }
        List<Finish> queued = new ArrayList<>(FINISHES);
        FINISHES.clear();
        sweeping(() -> { for (Finish finish : queued) { finish(finish.target(), finish.finisher()); } });
    }

    static void sweeping(Runnable work) {
        sweeping = true;
        try { work.run(); }
        finally { sweeping = false; }
    }

    static boolean struck(Player player, LivingEntity target, LivingEntity other) {
        return other != player && other != target && other.isAlive() && !other.isSpectator() && !player.isAlliedTo(other) && !(other instanceof ArmorStand stand && stand.isMarker());
    }

    private static List<WeaponDef.OnHit> rolled(WeaponDef weapon, RandomSource random) {
        if (weapon.hits().isEmpty()) { return List.of(); }
        List<WeaponDef.OnHit> landed = new ArrayList<>();
        for (WeaponDef.OnHit each : weapon.hits()) {
            if (each.chance() >= 1.0F || random.nextFloat() < each.chance()) { landed.add(each); }
        }
        return landed;
    }

    private static float hits(ServerPlayer player, LivingEntity target, List<WeaponDef.OnHit> landed) {
        float extra = 0.0F;
        for (WeaponDef.OnHit each : landed) {
            extra += each.extraDamage();
            affect(each, target);
            if (each.radius() > 0.0F) { sweeping(() -> splash(player, target, each)); }
            if (each.sound() != null) { sound(each.sound(), target); }
        }
        return extra;
    }

    private static void splash(ServerPlayer player, LivingEntity target, WeaponDef.OnHit hit) {
        double radius = hit.radius();
        for (LivingEntity victim : player.level().getEntitiesOfClass(LivingEntity.class, target.getBoundingBox().inflate(radius), near -> struck(player, target, near))) {
            if (victim.distanceToSqr(target) > radius * radius) { continue; }
            if (hit.extraDamage() > 0.0F) { victim.hurt(player.damageSources().playerAttack(player), hit.extraDamage()); }
            affect(hit, victim);
        }
    }

    private static void affect(WeaponDef.OnHit hit, LivingEntity victim) {
        if (hit.effect() != null) {
            MobEffectInstance effect = ContentEffects.resolve(hit.effect(), hit.effect().duration(), hit.effect().showParticles());
            if (effect != null) { victim.addEffect(effect); }
            else if (UNKNOWN_POTIONS.add(hit)) { ContentLog.LOGGER.error("An onHit entry names the potion {}, which does not exist, so it applies no effect", hit.effect().potion()); }
        }
        if (hit.particles() != null && victim.level() instanceof ServerLevel level) {
            level.sendParticles(hit.particles(), victim.getX(), victim.getY() + victim.getBbHeight() / 2.0D, victim.getZ(), PARTICLE_COUNT, victim.getBbWidth() / 2.0D, victim.getBbHeight() / 4.0D, victim.getBbWidth() / 2.0D, PARTICLE_SPEED);
        }
    }

    static void sound(ResourceLocation name, LivingEntity at) {
        SoundEvent event = Registered.find(ForgeRegistries.SOUND_EVENTS, name);
        if (event != null) { at.level().playSound(null, at.getX(), at.getY(), at.getZ(), event, SoundSource.PLAYERS, 1.0F, 1.0F); }
    }

    public static void onBreak(BlockEvent.BreakEvent event) { ItemUseGate.cancel(event, breaksNothing(event.getPlayer().getMainHandItem())); }

    public static void onClickBlock(PlayerInteractEvent.LeftClickBlock event) { ItemUseGate.cancel(event, breaksNothing(event.getEntity().getMainHandItem())); }

    private static boolean breaksNothing(ItemStack held) {
        WeaponDef weapon = weapon(held);
        return weapon != null && weapon.noBlockBreak();
    }

    private static float yaw(ServerPlayer player) { return player.getYRot() * Mth.DEG_TO_RAD; }

    private static void finish(LivingEntity target, WeaponDef.Finisher finisher) {
        if (!target.isAlive() || target.isRemoved() || !(target.level() instanceof ServerLevel level)) { return; }
        target.invulnerableTime = 0;
        if (!Float.isNaN(finisher.health())) { target.setHealth(finisher.health()); }
        if (!Float.isNaN(finisher.damage())) { target.hurt(DamageSources.source(level, finisher.damageType(), "A finisher"), finisher.damage()); }
        if (finisher.horizontal() > 0.0F || finisher.vertical() > 0.0F) {
            RandomSource random = target.getRandom();
            target.push((random.nextFloat() * 2.0F - 1.0F) * finisher.horizontal(), random.nextFloat() * finisher.vertical(), (random.nextFloat() * 2.0F - 1.0F) * finisher.horizontal());
            target.hurtMarked = true;
        }
    }

    private static void strike(ServerPlayer player, LivingEntity target, WeaponDef weapon, WeaponDef.Sweep sweep, float damage, List<WeaponDef.OnHit> landed) {
        sweeping(() -> {
            float yaw = yaw(player);
            for (LivingEntity victim : gather(player, target, weapon, sweep)) {
                if (damage <= 0.0F) { break; }
                victim.knockback(SWEEP_KNOCKBACK, Mth.sin(yaw), -Mth.cos(yaw));
                victim.hurt(player.damageSources().playerAttack(player), damage);
                for (WeaponDef.OnHit each : landed) {
                    if (each.swept()) { affect(each, victim); }
                }
            }
        });
        player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.PLAYER_ATTACK_SWEEP, player.getSoundSource(), 1.0F, 1.0F);
        player.sweepAttack();
    }

    private static List<LivingEntity> gather(ServerPlayer player, LivingEntity target, WeaponDef weapon, WeaponDef.Sweep sweep) {
        AABB body = player.getBoundingBox();
        boolean box = sweep.shape() == WeaponDef.Shape.BOX;
        double reach = box ? weapon.reachOrVanilla() : sweep.reach();
        double halfWidth = sweep.shape() == WeaponDef.Shape.LINE ? sweep.width() / 2.0D : 0.0D;
        AABB search = box ? target.getBoundingBox().inflate(1.0D, 0.25D, 1.0D) : body.inflate(reach + halfWidth);
        List<LivingEntity> found = player.level().getEntitiesOfClass(LivingEntity.class, search, other -> struck(player, target, other));
        List<LivingEntity> inside = new ArrayList<>();
        for (LivingEntity other : found) {
            if (contains(player, other, sweep, reach, halfWidth)) { inside.add(other); }
        }
        return inside;
    }

    private static boolean contains(ServerPlayer player, LivingEntity other, WeaponDef.Sweep sweep, double reach, double halfWidth) {
        AABB box = other.getBoundingBox();
        if (sweep.shape() == WeaponDef.Shape.BOX) { return player.distanceToSqr(other) < reach * reach; }
        if (sweep.shape() == WeaponDef.Shape.LINE) {
            Vec3 eye = player.getEyePosition();
            Vec3 look = player.getLookAngle();
            AABB wide = box.inflate(halfWidth);
            return wide.contains(eye) || wide.clip(eye, eye.add(look.x * reach, look.y * reach, look.z * reach)).isPresent();
        }
        AABB body = player.getBoundingBox();
        if (box.maxY <= body.minY - VERTICAL_SLACK || box.minY >= body.maxY + VERTICAL_SLACK) { return false; }
        double gapX = Math.max(Math.max(box.minX - player.getX(), player.getX() - box.maxX), 0.0D);
        double gapZ = Math.max(Math.max(box.minZ - player.getZ(), player.getZ() - box.maxZ), 0.0D);
        double gap = Math.sqrt(gapX * gapX + gapZ * gapZ);
        if (gap > reach) { return false; }
        if (sweep.shape() == WeaponDef.Shape.CIRCLE || gap < 1.0E-3D) { return true; }
        double toX = (box.minX + box.maxX) / 2.0D - player.getX();
        double toZ = (box.minZ + box.maxZ) / 2.0D - player.getZ();
        double length = Math.sqrt(toX * toX + toZ * toZ);
        if (length < 1.0E-6D) { return true; }
        float yaw = yaw(player);
        double facing = (toX * -Mth.sin(yaw) + toZ * Mth.cos(yaw)) / length;
        return facing >= Math.cos(Math.toRadians(sweep.angle() / 2.0D));
    }

    private record Finish(LivingEntity target, WeaponDef.Finisher finisher) {}

    private record Blow(int target, WeaponDef weapon, ResourceLocation item, float strength, long time) {}

    private static final class Progress {
        @Nullable private ResourceLocation item;
        private int step;
        private long last;

        void reset() { this.item = null; }

        int next(ResourceLocation held, long now, WeaponDef.Combo combo) {
            boolean fresh = item == null || !item.equals(held) || step >= combo.steps().size() || now - last > combo.window();
            int index = fresh ? 0 : step;
            this.item = held;
            this.step = index + 1;
            this.last = now;
            return index;
        }
    }
}
