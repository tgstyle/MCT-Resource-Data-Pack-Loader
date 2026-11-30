package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.WeaponDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.ItemUseGate;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.entity.DamageSources;
import mctmods.resourcedatapackloader.common.util.entity.PotionEffects;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

@Mod.EventBusSubscriber(modid = ResourceDataPackLoader.MOD_ID) public final class ContentWeapons {
    private static final float FULL_STRENGTH = 0.9F;
    private static final float SWEEP_KNOCKBACK = 0.4F;
    private static final double VERTICAL_SLACK = 1.0D;
    private static final int PARTICLE_COUNT = 8;
    private static final double PARTICLE_SPEED = 0.02D;
    private static final Set<WeaponDef.OnHit> UNKNOWN_POTIONS = new HashSet<>();
    private static final Map<UUID, Progress> COMBOS = PlayerLogout.track(new HashMap<>());
    private static final Map<UUID, Blow> BLOWS = PlayerLogout.track(new HashMap<>());
    private static final Map<EntityLivingBase, WeaponDef.Finisher> FINISHES = new LinkedHashMap<>();
    private static boolean sweeping;

    private ContentWeapons() {}

    @Nullable public static WeaponDef weapon(ItemStack stack) {
        if (stack.isEmpty()) { return null; }
        ItemDef def = ContentRegistry.itemDef(stack.getItem());
        return def == null ? null : def.weapon;
    }

    public static double reachSqr(EntityPlayer player, double vanilla, double slack) {
        WeaponDef weapon = weapon(player.getHeldItemMainhand());
        if (weapon == null || !weapon.hasReach()) { return vanilla; }
        double reach = weapon.attackReach + slack;
        return Math.max(vanilla, reach * reach);
    }

    public static void clear() {
        COMBOS.clear();
        BLOWS.clear();
        FINISHES.clear();
        UNKNOWN_POTIONS.clear();
        ChargeLeap.clear();
    }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onAttack(AttackEntityEvent event) {
        EntityPlayer player = event.getEntityPlayer();
        if (player.world.isRemote) { return; }
        ItemStack held = player.getHeldItemMainhand();
        WeaponDef weapon = weapon(held);
        UUID id = player.getUniqueID();
        if (weapon == null || (weapon.combo == null && weapon.sweep == null && !weapon.onHit())) {
            COMBOS.remove(id);
            BLOWS.remove(id);
            return;
        }
        BLOWS.put(id, new Blow(event.getTarget().getEntityId(), weapon, held.getItem().getRegistryName(), player.getCooledAttackStrength(0.5F), player.world.getTotalWorldTime()));
    }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onHurt(LivingHurtEvent event) {
        DamageSource source = event.getSource();
        if (sweeping || !(source.getTrueSource() instanceof EntityPlayer) || source.getImmediateSource() != source.getTrueSource()) { return; }
        EntityPlayer player = (EntityPlayer) source.getTrueSource();
        if (player.world.isRemote) { return; }
        Blow blow = BLOWS.remove(player.getUniqueID());
        EntityLivingBase target = event.getEntityLiving();
        if (blow == null || blow.target != target.getEntityId() || blow.time != player.world.getTotalWorldTime()) { return; }
        if (blow.weapon.fireSeconds > 0 && !MobStats.targets(blow.weapon.fireSkips, target)) { target.setFire(blow.weapon.fireSeconds); }
        List<WeaponDef.OnHit> landed = rolled(blow.weapon, player.world.rand);
        WeaponDef.Finisher finisher = blow.weapon.finisher;
        if (finisher != null && MobStats.targets(finisher.targets, target)) { FINISHES.put(target, finisher); }
        boolean full = blow.strength > FULL_STRENGTH;
        WeaponDef.Sweep sweep = blow.weapon.sweep;
        WeaponDef.Combo combo = blow.weapon.combo;
        if (combo != null) {
            Progress progress = COMBOS.computeIfAbsent(player.getUniqueID(), id -> new Progress());
            if (!full) { progress.reset(); }
            else {
                int index = progress.next(blow.item, blow.time, combo);
                WeaponDef.Step step = combo.steps.get(index);
                event.setAmount(event.getAmount() * step.damage);
                if (step.sweep != null) { sweep = step.sweep; }
            }
        }
        if (full && sweep != null) { strike(player, target, blow.weapon, sweep, event.getAmount() * sweep.damage, landed); }
        if (!landed.isEmpty()) { event.setAmount(event.getAmount() + hits(player, target, landed)); }
    }

    @SubscribeEvent public static void onTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || FINISHES.isEmpty()) { return; }
        List<Map.Entry<EntityLivingBase, WeaponDef.Finisher>> queued = new ArrayList<>(FINISHES.entrySet());
        FINISHES.clear();
        sweeping(() -> { for (Map.Entry<EntityLivingBase, WeaponDef.Finisher> each : queued) { finish(each.getKey(), each.getValue()); } });
    }

    static void sweeping(Runnable work) {
        sweeping = true;
        try { work.run(); }
        finally { sweeping = false; }
    }

    private static void finish(EntityLivingBase target, WeaponDef.Finisher finisher) {
        if (!target.isEntityAlive() || !target.world.isBlockLoaded(target.getPosition())) { return; }
        target.hurtResistantTime = 0;
        if (!Float.isNaN(finisher.health)) { target.setHealth(finisher.health); }
        if (!Float.isNaN(finisher.damage)) { target.attackEntityFrom(DamageSources.source(finisher.damageType), finisher.damage); }
        if (!target.isEntityAlive() || finisher.pushHorizontal <= 0.0F && finisher.pushVertical <= 0.0F) { return; }
        Random random = target.world.rand;
        target.motionX += (random.nextDouble() * 2.0D - 1.0D) * finisher.pushHorizontal;
        target.motionZ += (random.nextDouble() * 2.0D - 1.0D) * finisher.pushHorizontal;
        target.motionY += random.nextDouble() * finisher.pushVertical;
        target.velocityChanged = true;
    }

    static boolean struck(EntityPlayer player, EntityLivingBase target, @Nullable EntityLivingBase other) {
        return other != null && other != player && other != target && other.isEntityAlive() && EntitySelectors.NOT_SPECTATING.apply(other) && !player.isOnSameTeam(other) && !(other instanceof EntityArmorStand && ((EntityArmorStand) other).hasMarker());
    }

    private static List<WeaponDef.OnHit> rolled(WeaponDef weapon, Random random) {
        if (weapon.hits.isEmpty()) { return Collections.emptyList(); }
        List<WeaponDef.OnHit> landed = new ArrayList<>();
        for (WeaponDef.OnHit each : weapon.hits) {
            if (each.chance >= 1.0F || random.nextFloat() < each.chance) { landed.add(each); }
        }
        return landed;
    }

    private static float hits(EntityPlayer player, EntityLivingBase target, List<WeaponDef.OnHit> landed) {
        float extra = 0.0F;
        for (WeaponDef.OnHit each : landed) {
            extra += each.extraDamage;
            affect(each, target);
            if (each.radius > 0.0F) { sweeping(() -> splash(player, target, each)); }
            if (each.sound != null) { sound(each.sound, target); }
        }
        return extra;
    }

    private static void splash(EntityPlayer player, EntityLivingBase target, WeaponDef.OnHit hit) {
        double radius = hit.radius;
        AxisAlignedBB search = target.getEntityBoundingBox().grow(radius);
        for (EntityLivingBase victim : player.world.getEntitiesWithinAABB(EntityLivingBase.class, search, near -> struck(player, target, near))) {
            if (victim.getDistanceSq(target) > radius * radius) { continue; }
            if (hit.extraDamage > 0.0F) { victim.attackEntityFrom(DamageSource.causePlayerDamage(player), hit.extraDamage); }
            affect(hit, victim);
        }
    }

    private static void affect(WeaponDef.OnHit hit, EntityLivingBase victim) {
        if (hit.effect != null) {
            PotionEffect effect = PotionEffects.resolve(hit.effect, hit.effect.duration, hit.effect.showParticles);
            if (effect != null) { victim.addPotionEffect(effect); }
            else if (UNKNOWN_POTIONS.add(hit)) { ContentLog.LOGGER.error("An onHit entry names the potion {}, which does not exist, so it applies no effect", hit.effect.potion); }
        }
        if (hit.particles != null && victim.world instanceof WorldServer) {
            ((WorldServer) victim.world).spawnParticle(hit.particles, victim.posX, victim.posY + victim.height / 2.0D, victim.posZ, PARTICLE_COUNT, victim.width / 2.0D, victim.height / 4.0D, victim.width / 2.0D, PARTICLE_SPEED);
        }
    }

    static void sound(ResourceLocation name, EntityLivingBase at) {
        SoundEvent event = Registries.find(ForgeRegistries.SOUND_EVENTS, name);
        if (event != null) { at.world.playSound(null, at.posX, at.posY, at.posZ, event, SoundCategory.PLAYERS, 1.0F, 1.0F); }
    }

    @SubscribeEvent public static void onBreak(BlockEvent.BreakEvent event) { ItemUseGate.cancel(event, breaksNothing(event.getPlayer().getHeldItemMainhand())); }

    @SubscribeEvent public static void onClickBlock(PlayerInteractEvent.LeftClickBlock event) { ItemUseGate.cancel(event, breaksNothing(event.getEntityPlayer().getHeldItemMainhand())); }

    private static boolean breaksNothing(ItemStack held) {
        WeaponDef weapon = weapon(held);
        return weapon != null && weapon.noBlockBreak;
    }

    private static float yaw(EntityPlayer player) { return player.rotationYaw * 0.017453292F; }

    private static void strike(EntityPlayer player, EntityLivingBase target, WeaponDef weapon, WeaponDef.Sweep sweep, float damage, List<WeaponDef.OnHit> landed) {
        sweeping(() -> {
            float yaw = yaw(player);
            for (EntityLivingBase victim : gather(player, target, weapon, sweep)) {
                if (damage <= 0.0F) { break; }
                victim.knockBack(player, SWEEP_KNOCKBACK, MathHelper.sin(yaw), -MathHelper.cos(yaw));
                victim.attackEntityFrom(DamageSource.causePlayerDamage(player), damage);
                for (WeaponDef.OnHit each : landed) {
                    if (each.swept) { affect(each, victim); }
                }
            }
        });
        player.world.playSound(null, player.posX, player.posY, player.posZ, SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, player.getSoundCategory(), 1.0F, 1.0F);
        player.spawnSweepParticles();
    }

    private static List<EntityLivingBase> gather(EntityPlayer player, EntityLivingBase target, WeaponDef weapon, WeaponDef.Sweep sweep) {
        World world = player.world;
        AxisAlignedBB body = player.getEntityBoundingBox();
        boolean box = sweep.shape == WeaponDef.Shape.BOX;
        double reach = box ? weapon.reachOrVanilla() : sweep.reach;
        double halfWidth = sweep.shape == WeaponDef.Shape.LINE ? sweep.width / 2.0D : 0.0D;
        AxisAlignedBB search = box ? target.getEntityBoundingBox().grow(1.0D, 0.25D, 1.0D) : body.grow(reach + halfWidth);
        List<EntityLivingBase> found = world.getEntitiesWithinAABB(EntityLivingBase.class, search, other -> struck(player, target, other));
        List<EntityLivingBase> inside = new ArrayList<>();
        for (EntityLivingBase other : found) {
            if (contains(player, other, sweep, reach, halfWidth)) { inside.add(other); }
        }
        return inside;
    }

    private static boolean contains(EntityPlayer player, EntityLivingBase other, WeaponDef.Sweep sweep, double reach, double halfWidth) {
        AxisAlignedBB box = other.getEntityBoundingBox();
        if (sweep.shape == WeaponDef.Shape.BOX) { return player.getDistanceSq(other) < reach * reach; }
        if (sweep.shape == WeaponDef.Shape.LINE) {
            Vec3d eye = player.getPositionEyes(1.0F);
            Vec3d look = player.getLookVec();
            AxisAlignedBB wide = box.grow(halfWidth);
            return wide.contains(eye) || wide.calculateIntercept(eye, eye.add(look.x * reach, look.y * reach, look.z * reach)) != null;
        }
        AxisAlignedBB body = player.getEntityBoundingBox();
        if (box.maxY <= body.minY - VERTICAL_SLACK || box.minY >= body.maxY + VERTICAL_SLACK) { return false; }
        double gapX = Math.max(Math.max(box.minX - player.posX, player.posX - box.maxX), 0.0D);
        double gapZ = Math.max(Math.max(box.minZ - player.posZ, player.posZ - box.maxZ), 0.0D);
        double gap = Math.sqrt(gapX * gapX + gapZ * gapZ);
        if (gap > reach) { return false; }
        if (sweep.shape == WeaponDef.Shape.CIRCLE || gap < 1.0E-3D) { return true; }
        double toX = (box.minX + box.maxX) / 2.0D - player.posX;
        double toZ = (box.minZ + box.maxZ) / 2.0D - player.posZ;
        double length = Math.sqrt(toX * toX + toZ * toZ);
        if (length < 1.0E-6D) { return true; }
        float yaw = yaw(player);
        double facing = (toX * -MathHelper.sin(yaw) + toZ * MathHelper.cos(yaw)) / length;
        return facing >= Math.cos(Math.toRadians(sweep.angle / 2.0D));
    }

    private static final class Blow {
        final int target;
        final WeaponDef weapon;
        final ResourceLocation item;
        final float strength;
        final long time;

        Blow(int target, WeaponDef weapon, ResourceLocation item, float strength, long time) {
            this.target = target;
            this.weapon = weapon;
            this.item = item;
            this.strength = strength;
            this.time = time;
        }
    }

    private static final class Progress {
        @Nullable ResourceLocation item;
        int step;
        long last;

        void reset() { this.item = null; }

        int next(ResourceLocation held, long now, WeaponDef.Combo combo) {
            boolean fresh = item == null || !item.equals(held) || step >= combo.steps.size() || now - last > combo.window;
            int index = fresh ? 0 : step;
            this.item = held;
            this.step = index + 1;
            this.last = now;
            return index;
        }
    }
}
