package mctmods.resourcedatapackloader.common.util.entity;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.ShootDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ShootKind;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.entity.projectile.EntityTippedArrow;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class Shots {
    private static final double STEP = 0.5D;
    private static final int CHARGE_EVERY = 2;
    private static final float SPEED = 1.6F;
    private static final double MIN_RED = 1.0D / 255.0D;
    private static final Set<String> MISSING = new HashSet<>();

    private Shots() {}

    public static void charge(EntityLiving mob, ShootDef shoots) {
        if (mob.ticksExisted % CHARGE_EVERY != 0) { return; }
        Vec3d eyes = eyes(mob);
        dot(mob.world, eyes.x, eyes.y, eyes.z, shoots);
    }

    public static void fire(EntityLiving mob, EntityLivingBase aimed, ShootDef shoots) {
        switch (shoots.kind) {
            case BEAM: beam(mob, aimed, shoots); break;
            case SMALL_FIREBALL: spit(mob, aimed); break;
            case SNOWBALL: lob(mob, aimed, new EntitySnowball(mob.world, mob)); break;
            default: lob(mob, aimed, arrow(mob, shoots)); break;
        }
        sound(mob, shoots);
    }

    private static Vec3d eyes(EntityLiving mob) { return new Vec3d(mob.posX, mob.posY + mob.getEyeHeight(), mob.posZ); }

    private static void beam(EntityLiving mob, EntityLivingBase aimed, ShootDef shoots) {
        Vec3d from = eyes(mob);
        Vec3d toward = new Vec3d(aimed.posX, aimed.posY + aimed.getEyeHeight(), aimed.posZ).subtract(from);
        Vec3d to = from.add(toward.normalize().scale(shoots.range));
        RayTraceResult block = mob.world.rayTraceBlocks(from, to, false, true, false);
        Vec3d end = block == null ? to : block.hitVec;
        RayTraceResult struck = struck(mob, from, end);
        if (struck != null) {
            end = struck.hitVec;
            struck.entityHit.attackEntityFrom(DamageSources.by(shoots.damageType, mob), shoots.damage);
        }
        draw(mob.world, from, end, shoots);
    }

    @Nullable private static RayTraceResult struck(EntityLiving mob, Vec3d from, Vec3d to) {
        AxisAlignedBB sweep = new AxisAlignedBB(from.x, from.y, from.z, to.x, to.y, to.z).grow(1.0D);
        List<Entity> near = mob.world.getEntitiesInAABBexcluding(mob, sweep, each -> each instanceof EntityLivingBase && each.canBeCollidedWith() && !mob.isRidingOrBeingRiddenBy(each));
        RayTraceResult best = null;
        double nearest = Double.MAX_VALUE;
        for (Entity each : near) {
            RayTraceResult hit = each.getEntityBoundingBox().grow(each.getCollisionBorderSize()).calculateIntercept(from, to);
            if (hit == null) { continue; }
            double away = from.squareDistanceTo(hit.hitVec);
            if (away < nearest) {
                nearest = away;
                best = new RayTraceResult(each, hit.hitVec);
            }
        }
        return best;
    }

    private static void draw(World world, Vec3d from, Vec3d to, ShootDef shoots) {
        Vec3d line = to.subtract(from);
        int steps = (int) (line.length() / STEP);
        for (int i = 1; i <= steps; i++) {
            Vec3d at = from.add(line.scale((double) i / steps));
            dot(world, at.x, at.y, at.z, shoots);
        }
    }

    private static void dot(World world, double x, double y, double z, ShootDef shoots) {
        if (!(world instanceof WorldServer) || shoots.particles == null) { return; }
        WorldServer server = (WorldServer) world;
        if (shoots.particles == EnumParticleTypes.REDSTONE) { server.spawnParticle(shoots.particles, x, y, z, 0, Math.max(MIN_RED, (shoots.color >> 16 & 255) / 255.0D), Math.max(MIN_RED, (shoots.color >> 8 & 255) / 255.0D), Math.max(MIN_RED, (shoots.color & 255) / 255.0D), 1.0D); }
        else { server.spawnParticle(shoots.particles, x, y, z, 1, 0.0D, 0.0D, 0.0D, 0.0D); }
    }

    private static void spit(EntityLiving mob, EntityLivingBase aimed) {
        double dx = aimed.posX - mob.posX;
        double dy = aimed.getEntityBoundingBox().minY + aimed.height / 2.0F - (mob.posY + mob.height / 2.0F);
        double dz = aimed.posZ - mob.posZ;
        EntitySmallFireball ball = new EntitySmallFireball(mob.world, mob, dx, dy, dz);
        ball.posY = mob.posY + mob.height / 2.0F + 0.5D;
        mob.world.spawnEntity(ball);
    }

    private static EntityArrow arrow(EntityLiving mob, ShootDef shoots) {
        EntityTippedArrow arrow = new EntityTippedArrow(mob.world, mob);
        arrow.setDamage(shoots.damage / SPEED);
        return arrow;
    }

    private static <T extends Entity & IProjectile> void lob(EntityLiving mob, EntityLivingBase aimed, T projectile) {
        double dx = aimed.posX - mob.posX;
        double dy = aimed.getEntityBoundingBox().minY + aimed.height / 3.0F - projectile.posY;
        double dz = aimed.posZ - mob.posZ;
        projectile.shoot(dx, dy + MathHelper.sqrt(dx * dx + dz * dz) * 0.2D, dz, SPEED, 14 - mob.world.getDifficulty().getId() * 4);
        mob.world.spawnEntity(projectile);
    }

    private static void sound(EntityLiving mob, ShootDef shoots) {
        SoundEvent own = shoots.sound.isEmpty() ? null : Registries.find(ForgeRegistries.SOUND_EVENTS, new ResourceLocation(shoots.sound));
        if (own == null && !shoots.sound.isEmpty() && MISSING.add(shoots.sound)) { ContentLog.LOGGER.error("An entity variant shoots with sound {}, which nothing registers, so the vanilla shot plays", shoots.sound); }
        mob.playSound(own != null ? own : vanilla(shoots.kind), 1.0F, 1.0F);
    }

    private static SoundEvent vanilla(ShootKind kind) { return kind == ShootKind.SNOWBALL ? SoundEvents.ENTITY_SNOWBALL_THROW : kind == ShootKind.ARROW ? SoundEvents.ENTITY_SKELETON_SHOOT : SoundEvents.ENTITY_BLAZE_SHOOT; }
}
