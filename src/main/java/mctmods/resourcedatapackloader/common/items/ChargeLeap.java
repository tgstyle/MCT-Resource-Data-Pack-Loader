package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.definitions.items.WeaponDef;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.entity.PotionEffects;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ActionResult;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

@Mod.EventBusSubscriber(modid = ResourceDataPackLoader.MOD_ID) public final class ChargeLeap {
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
        return weapon == null ? null : weapon.leap;
    }

    public static ActionResult<ItemStack> start(Item item, EntityPlayer player, EnumHand hand, ActionResult<ItemStack> otherwise) {
        ItemStack held = player.getHeldItem(hand);
        WeaponDef.Leap leap = leap(held);
        if (leap == null || player.getCooldownTracker().hasCooldown(item) || leap.onGround && !player.onGround) { return otherwise; }
        player.setActiveHand(hand);
        return new ActionResult<>(EnumActionResult.SUCCESS, held);
    }

    public static int duration(ItemStack stack, int otherwise) { return leap(stack) == null ? otherwise : HOLD_TICKS; }

    public static EnumAction action(ItemStack stack, EnumAction otherwise) { return leap(stack) == null ? otherwise : EnumAction.BOW; }

    public static void release(ItemStack stack, World world, EntityLivingBase entity, int timeLeft) {
        WeaponDef.Leap leap = leap(stack);
        if (leap == null || world.isRemote || !(entity instanceof EntityPlayerMP)) { return; }
        EntityPlayerMP player = (EntityPlayerMP) entity;
        int held = HOLD_TICKS - timeLeft;
        if (held < leap.minTicks || leap.onGround && !player.onGround || player.getCooldownTracker().hasCooldown(stack.getItem())) { return; }
        float charge = Math.min(held, leap.maxTicks) / (float) leap.maxTicks;
        float yaw = player.rotationYaw * 0.017453292F;
        player.motionX = -MathHelper.sin(yaw) * leap.forward * charge;
        player.motionZ = MathHelper.cos(yaw) * leap.forward * charge;
        player.motionY = leap.upward * charge;
        player.velocityChanged = true;
        if (leap.cooldown > 0) { player.getCooldownTracker().setCooldown(stack.getItem(), leap.cooldown); }
    }

    @SubscribeEvent public static void onTick(TickEvent.PlayerTickEvent event) {
        EntityPlayer player = event.player;
        if (event.phase != TickEvent.Phase.END || player.world.isRemote) { return; }
        WeaponDef weapon = ContentWeapons.weapon(player.getHeldItemMainhand());
        UUID id = player.getUniqueID();
        if (weapon == null || weapon.slam == null) {
            if (!AIR.isEmpty()) { AIR.remove(id); }
            return;
        }
        boolean free = player.isInWater() || player.isInLava() || player.isRiding() || player.isOnLadder() || player.isElytraFlying() || player.capabilities.isFlying;
        if (!player.onGround && !free) {
            AIR.merge(id, 1, Integer::sum);
            return;
        }
        Integer air = AIR.remove(id);
        if (air != null && player.onGround && !free && player.isEntityAlive() && air >= weapon.slam.minAirTicks) { slam(player, weapon.slam, air); }
    }

    private static void slam(EntityPlayer player, WeaponDef.Slam slam, int air) {
        float amount = slam.damage * Math.min(air / (float) slam.fullAirTicks, 1.0F);
        double radiusSqr = (double) slam.radius * slam.radius;
        AxisAlignedBB search = player.getEntityBoundingBox().grow(slam.radius);
        ContentWeapons.sweeping(() -> {
            for (EntityLivingBase victim : player.world.getEntitiesWithinAABB(EntityLivingBase.class, search, near -> ContentWeapons.struck(player, player, near))) {
                if (victim.getDistanceSq(player) > radiusSqr) { continue; }
                if (amount > 0.0F) { victim.attackEntityFrom(DamageSource.causePlayerDamage(player), amount); }
                if (!victim.isEntityAlive()) { continue; }
                affect(slam, victim);
                push(player, victim, slam);
            }
        });
        if (slam.particles != null && player.world instanceof WorldServer) {
            ((WorldServer) player.world).spawnParticle(slam.particles, player.posX, player.posY + 0.1D, player.posZ, PARTICLE_COUNT, slam.radius / 2.0D, 0.1D, slam.radius / 2.0D, 0.0D);
        }
        if (slam.sound != null) { ContentWeapons.sound(slam.sound, player); }
    }

    private static void affect(WeaponDef.Slam slam, EntityLivingBase victim) {
        if (slam.effect == null) { return; }
        PotionEffect effect = PotionEffects.resolve(slam.effect, slam.effect.duration, slam.effect.showParticles);
        if (effect != null) { victim.addPotionEffect(effect); }
        else if (UNKNOWN_POTIONS.add(slam)) { ContentLog.LOGGER.error("A landingSlam names the potion {}, which does not exist, so it applies no effect", slam.effect.potion); }
    }

    private static void push(EntityPlayer player, EntityLivingBase victim, WeaponDef.Slam slam) {
        if (slam.knockback <= 0.0F && slam.lift <= 0.0F) { return; }
        double open = Math.max(0.0D, 1.0D - victim.getEntityAttribute(SharedMonsterAttributes.KNOCKBACK_RESISTANCE).getAttributeValue());
        if (open <= 0.0D) { return; }
        double dx = victim.posX - player.posX;
        double dz = victim.posZ - player.posZ;
        double length = Math.sqrt(dx * dx + dz * dz);
        if (length > 1.0E-4D) {
            victim.motionX += dx / length * slam.knockback * open;
            victim.motionZ += dz / length * slam.knockback * open;
        }
        victim.motionY += slam.lift * open;
        victim.velocityChanged = true;
    }
}
