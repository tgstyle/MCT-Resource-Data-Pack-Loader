package mctmods.resourcedatapackloader.common.entities.ai;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.throwableitemprojectile.AbstractThrownPotion;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownLingeringPotion;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownSplashPotion;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.EnderpearlItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.LingeringPotionItem;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.item.SplashPotionItem;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.TntBlock;
import net.minecraft.world.phys.Vec3;

public enum UseKind {
    POTION(4.0D, 14.0D), TNT(0.0D, 16.0D), PEARL(8.0D, 32.0D), LAVA(0.0D, 5.0D), SNOWBALL(3.0D, 16.0D), BOW(4.0D, 20.0D), FIRE(0.0D, 3.0D), BOOK(0.0D, 32.0D);

    private static final EquipmentSlot[] READERS = { EquipmentSlot.MAINHAND, EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET };
    private static final float BURN_SECONDS = 8.0F;
    private static final double PLACE = 4.5D;
    private static final int PLACED_FUSE = 40;
    private static final int THROWN_FUSE = 60;
    private final double near;
    private final double far;

    UseKind(double near, double far) {
        this.near = near;
        this.far = far;
    }

    @Nullable public static UseKind of(ItemStack stack) { return stack.isEmpty() ? null : of(stack.getItem()); }

    @Nullable public static UseKind of(Item item) {
        if (item instanceof SplashPotionItem || item instanceof LingeringPotionItem) { return POTION; }
        if (item instanceof BlockItem block && block.getBlock() instanceof TntBlock) { return TNT; }
        if (item instanceof EnderpearlItem) { return PEARL; }
        if (item == Items.LAVA_BUCKET) { return LAVA; }
        if (item instanceof SnowballItem) { return SNOWBALL; }
        if (item == Items.FLINT_AND_STEEL) { return FIRE; }
        if (item == Items.ENCHANTED_BOOK) { return BOOK; }
        return item instanceof BowItem ? BOW : null;
    }

    boolean ready(Mob mob, LivingEntity aim) {
        double apart = mob.distanceTo(aim);
        if (apart < near || apart > far || this == BOW && mob instanceof RangedAttackMob) { return false; }
        if (this == LAVA) { return MobGriefing.allowed(mob); }
        if (this == BOOK) { return reader(mob) != null; }
        if (this == FIRE && aim.isOnFire()) { return false; }
        return mob.getSensing().hasLineOfSight(aim) && (this != TNT || apart > PLACE || MobGriefing.allowed(mob));
    }

    boolean consumes() { return this != BOW && this != FIRE; }

    boolean wears() { return this == FIRE; }

    @Nullable private static ItemStack reader(Mob mob) {
        for (EquipmentSlot slot : READERS) {
            ItemStack worn = mob.getItemBySlot(slot);
            if (!worn.isEmpty()) { return worn; }
        }
        return null;
    }

    private static boolean read(Mob mob, ItemStack book) {
        ItemStack reader = reader(mob);
        if (reader == null) { return false; }
        ItemEnchantments stored = book.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY);
        EnchantmentHelper.updateEnchantments(reader, merged -> {
            for (Object2IntMap.Entry<Holder<Enchantment>> entry : stored.entrySet()) { merged.upgrade(entry.getKey(), entry.getIntValue()); }
        });
        mob.playSound(SoundEvents.PLAYER_LEVELUP, 0.5F, 1.0F);
        return true;
    }

    boolean use(Mob mob, LivingEntity aim, ItemStack stack, int lifetime) {
        Level level = mob.level();
        double dx = aim.getX() - mob.getX();
        double dz = aim.getZ() - mob.getZ();
        double flat = Math.sqrt(dx * dx + dz * dz);
        double dy = aim.getBoundingBox().minY + aim.getBbHeight() / 3.0F - mob.getEyeY();
        switch (this) {
            case POTION: {
                ItemStack flask = stack.copyWithCount(1);
                AbstractThrownPotion potion = stack.getItem() instanceof LingeringPotionItem ? new ThrownLingeringPotion(level, mob, flask) : new ThrownSplashPotion(level, mob, flask);
                potion.setXRot(potion.getXRot() + 20.0F);
                Vec3 motion = aim.getDeltaMovement();
                potion.shoot(aim.getX() + motion.x - mob.getX(), aim.getEyeY() - 1.1D - mob.getY(), aim.getZ() + motion.z - mob.getZ(), 0.75F, 8.0F);
                level.addFreshEntity(potion);
                mob.playSound(SoundEvents.SPLASH_POTION_THROW, 1.0F, 0.8F + mob.getRandom().nextFloat() * 0.4F);
                return true;
            }
            case TNT: {
                if (flat > PLACE) { TntToss.prime(mob, mob.getX(), mob.getEyeY(), mob.getZ(), THROWN_FUSE, new Vec3(dx, dy + flat * 0.2D, dz).normalize().scale(0.5D + flat * 0.03D)); }
                else { TntToss.prime(mob, aim.getX(), aim.getY(), aim.getZ(), PLACED_FUSE, Vec3.ZERO); }
                return true;
            }
            case PEARL: return fling(new ThrownEnderpearl(level, mob, stack.copyWithCount(1)), dx, dy, dz, flat, 1.5F, 1.0F);
            case SNOWBALL: return fling(new Snowball(level, mob, stack.copyWithCount(1)), dx, dy, dz, flat, 1.6F, 12.0F);
            case LAVA: return lava(mob, aim, lifetime);
            case FIRE: {
                aim.igniteForSeconds(BURN_SECONDS);
                mob.playSound(SoundEvents.FLINTANDSTEEL_USE, 1.0F, level.getRandom().nextFloat() * 0.4F + 0.8F);
                return true;
            }
            case BOOK: return read(mob, stack);
            default: return shoot(mob, dx, dy, dz, flat);
        }
    }

    private static boolean fling(ThrowableProjectile thrown, double dx, double dy, double dz, double flat, float speed, float spread) {
        thrown.shoot(dx, dy + flat * 0.2D, dz, speed, spread);
        thrown.level().addFreshEntity(thrown);
        thrown.level().playSound(null, thrown.getX(), thrown.getY(), thrown.getZ(), SoundEvents.SNOWBALL_THROW, thrown.getSoundSource(), 0.5F, 0.4F);
        return true;
    }

    private static boolean shoot(Mob mob, double dx, double dy, double dz, double flat) {
        ItemStack held = mob.getMainHandItem();
        Arrow arrow = new Arrow(mob.level(), mob, new ItemStack(Items.ARROW), held.isEmpty() ? null : held);
        arrow.pickup = AbstractArrow.Pickup.DISALLOWED;
        arrow.shoot(dx, dy + flat * 0.2D, dz, 1.6F, 14 - mob.level().getDifficulty().getId() * 4);
        mob.level().addFreshEntity(arrow);
        mob.playSound(SoundEvents.SKELETON_SHOOT, 1.0F, 1.0F / (mob.getRandom().nextFloat() * 0.4F + 0.8F));
        return true;
    }

    private static boolean lava(Mob mob, LivingEntity aim, int lifetime) {
        BlockPos at = aim.blockPosition();
        if (!mob.level().isEmptyBlock(at) || !(mob.level() instanceof ServerLevel level)) { return false; }
        BlockRestore restore = BlockRestore.get(level);
        if (restore.full()) { return false; }
        level.setBlock(at, Blocks.LAVA.defaultBlockState(), 11);
        restore.add(at, Blocks.AIR.defaultBlockState(), BlockRestore.LAVA, level.getGameTime() + lifetime);
        mob.playSound(SoundEvents.BUCKET_EMPTY_LAVA, 1.0F, 1.0F);
        return true;
    }
}
