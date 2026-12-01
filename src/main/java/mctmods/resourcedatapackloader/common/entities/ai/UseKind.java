package mctmods.resourcedatapackloader.common.entities.ai;

import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.block.BlockTNT;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.entity.projectile.EntityTippedArrow;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemLingeringPotion;
import net.minecraft.item.ItemSnowball;
import net.minecraft.item.ItemSplashPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public enum UseKind {
    POTION(4.0D, 14.0D), TNT(0.0D, 16.0D), PEARL(8.0D, 32.0D), LAVA(0.0D, 5.0D), SNOWBALL(3.0D, 16.0D), BOW(4.0D, 20.0D), FIRE(0.0D, 3.0D), BOOK(0.0D, 32.0D);

    private static final EntityEquipmentSlot[] READERS = { EntityEquipmentSlot.MAINHAND, EntityEquipmentSlot.HEAD, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.FEET };
    private static final int BURN_SECONDS = 8;
    private static final double PLACE = 4.5D;
    private static final int PLACED_FUSE = 40;
    private static final int THROWN_FUSE = 60;
    private final double near;
    private final double far;

    UseKind(double near, double far) {
        this.near = near;
        this.far = far;
    }

    @Nullable public static UseKind of(ItemStack stack) {
        if (stack.isEmpty()) { return null; }
        if (stack.getItem() instanceof ItemSplashPotion || stack.getItem() instanceof ItemLingeringPotion) { return POTION; }
        if (stack.getItem() instanceof ItemBlock && ((ItemBlock) stack.getItem()).getBlock() instanceof BlockTNT) { return TNT; }
        if (stack.getItem() instanceof ItemEnderPearl) { return PEARL; }
        if (stack.getItem() == Items.LAVA_BUCKET) { return LAVA; }
        if (stack.getItem() instanceof ItemSnowball) { return SNOWBALL; }
        if (stack.getItem() == Items.FLINT_AND_STEEL) { return FIRE; }
        if (stack.getItem() == Items.ENCHANTED_BOOK) { return BOOK; }
        return stack.getItem() instanceof ItemBow ? BOW : null;
    }

    boolean ready(EntityLiving mob, EntityLivingBase aim) {
        double apart = mob.getDistance(aim);
        if (apart < near || apart > far || this == BOW && mob instanceof IRangedAttackMob) { return false; }
        if (this == LAVA) { return MobGriefing.allowed(mob); }
        if (this == BOOK) { return reader(mob) != null; }
        if (this == FIRE && aim.isBurning()) { return false; }
        return mob.getEntitySenses().canSee(aim) && (this != TNT || apart > PLACE || MobGriefing.allowed(mob));
    }

    boolean consumes() { return this != BOW && this != FIRE; }

    boolean wears() { return this == FIRE; }

    @Nullable private static ItemStack reader(EntityLiving mob) {
        for (EntityEquipmentSlot slot : READERS) {
            ItemStack worn = mob.getItemStackFromSlot(slot);
            if (!worn.isEmpty()) { return worn; }
        }
        return null;
    }

    private static boolean read(EntityLiving mob, ItemStack book) {
        ItemStack reader = reader(mob);
        if (reader == null) { return false; }
        Map<Enchantment, Integer> merged = EnchantmentHelper.getEnchantments(reader);
        for (Map.Entry<Enchantment, Integer> entry : EnchantmentHelper.getEnchantments(book).entrySet()) { merged.merge(entry.getKey(), entry.getValue(), Math::max); }
        EnchantmentHelper.setEnchantments(merged, reader);
        mob.playSound(SoundEvents.ENTITY_PLAYER_LEVELUP, 0.5F, 1.0F);
        return true;
    }

    boolean use(EntityLiving mob, EntityLivingBase aim, ItemStack stack, int lifetime) {
        World world = mob.world;
        double dx = aim.posX - mob.posX;
        double dz = aim.posZ - mob.posZ;
        double flat = MathHelper.sqrt(dx * dx + dz * dz);
        double dy = aim.getEntityBoundingBox().minY + aim.height / 3.0F - (mob.posY + mob.getEyeHeight());
        switch (this) {
            case POTION: {
                EntityPotion potion = new EntityPotion(world, mob, stack.copy());
                potion.rotationPitch -= -20.0F;
                potion.shoot(aim.posX + aim.motionX - mob.posX, aim.posY + aim.getEyeHeight() - 1.1D - mob.posY, aim.posZ + aim.motionZ - mob.posZ, 0.75F, 8.0F);
                world.spawnEntity(potion);
                mob.playSound(SoundEvents.ENTITY_SPLASH_POTION_THROW, 1.0F, 0.8F + mob.getRNG().nextFloat() * 0.4F);
                return true;
            }
            case TNT: {
                if (flat > PLACE) { TntToss.prime(mob, mob.posX, mob.posY + mob.getEyeHeight(), mob.posZ, THROWN_FUSE, new Vec3d(dx, dy + flat * 0.2D, dz).normalize().scale(0.5D + flat * 0.03D)); }
                else { TntToss.prime(mob, aim.posX, aim.posY, aim.posZ, PLACED_FUSE, Vec3d.ZERO); }
                return true;
            }
            case PEARL: return fling(new EntityEnderPearl(world, mob), dx, dy, dz, flat, 1.5F, 1.0F);
            case SNOWBALL: return fling(new EntitySnowball(world, mob), dx, dy, dz, flat, 1.6F, 12.0F);
            case LAVA: return lava(mob, aim, lifetime);
            case FIRE: {
                aim.setFire(BURN_SECONDS);
                mob.playSound(SoundEvents.ITEM_FLINTANDSTEEL_USE, 1.0F, world.rand.nextFloat() * 0.4F + 0.8F);
                return true;
            }
            case BOOK: return read(mob, stack);
            default: return shoot(mob, dx, dy, dz, flat);
        }
    }

    private static boolean fling(EntityThrowable thrown, double dx, double dy, double dz, double flat, float speed, float spread) {
        thrown.shoot(dx, dy + flat * 0.2D, dz, speed, spread);
        thrown.world.spawnEntity(thrown);
        thrown.world.playSound(null, thrown.posX, thrown.posY, thrown.posZ, SoundEvents.ENTITY_SNOWBALL_THROW, thrown.getSoundCategory(), 0.5F, 0.4F);
        return true;
    }

    private static boolean shoot(EntityLiving mob, double dx, double dy, double dz, double flat) {
        EntityTippedArrow arrow = new EntityTippedArrow(mob.world, mob);
        arrow.setEnchantmentEffectsFromEntity(mob, 1.0F);
        arrow.pickupStatus = EntityArrow.PickupStatus.DISALLOWED;
        arrow.shoot(dx, dy + flat * 0.2D, dz, 1.6F, 14 - mob.world.getDifficulty().getId() * 4);
        mob.world.spawnEntity(arrow);
        mob.playSound(SoundEvents.ENTITY_SKELETON_SHOOT, 1.0F, 1.0F / (mob.getRNG().nextFloat() * 0.4F + 0.8F));
        return true;
    }

    private static boolean lava(EntityLiving mob, EntityLivingBase aim, int lifetime) {
        BlockPos at = new BlockPos(aim);
        if (!mob.world.isAirBlock(at) || !(mob.world instanceof WorldServer)) { return false; }
        BlockRestore restore = BlockRestore.get((WorldServer) mob.world);
        if (restore.full()) { return false; }
        mob.world.setBlockState(at, Blocks.FLOWING_LAVA.getDefaultState(), 11);
        restore.add(at, Blocks.AIR.getDefaultState(), BlockRestore.LAVA, mob.world.getTotalWorldTime() + lifetime);
        mob.playSound(SoundEvents.ITEM_BUCKET_EMPTY_LAVA, 1.0F, 1.0F);
        return true;
    }
}
