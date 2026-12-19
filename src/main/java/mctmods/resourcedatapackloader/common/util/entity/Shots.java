package mctmods.resourcedatapackloader.common.util.entity;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.ShootDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ShootKind;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineVanilla;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.hurtingprojectile.SmallFireball;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public final class Shots {
    private static final double STEP = 0.5D;
    private static final int CHARGE_EVERY = 2;
    private static final float SPEED = 1.6F;
    private static final String OWNER = "An entity variant that shoots";
    private static final Set<String> MISSING = ConcurrentHashMap.newKeySet();

    private Shots() {}

    public static void charge(Mob mob, ShootDef shoots) {
        if (mob.tickCount % CHARGE_EVERY != 0) { return; }
        Vec3 eyes = mob.getEyePosition();
        dot(mob.level(), eyes.x, eyes.y, eyes.z, shoots);
    }

    public static void fire(Mob mob, LivingEntity aimed, ShootDef shoots) {
        switch (shoots.kind()) {
            case BEAM -> beam(mob, aimed, shoots);
            case SMALL_FIREBALL -> spit(mob, aimed);
            case SNOWBALL -> lob(mob, aimed, new Snowball(mob.level(), mob, new ItemStack(Items.SNOWBALL)));
            default -> lob(mob, aimed, arrow(mob, shoots));
        }
        sound(mob, shoots);
    }

    private static void beam(Mob mob, LivingEntity aimed, ShootDef shoots) {
        Vec3 from = mob.getEyePosition();
        Vec3 toward = aimed.getEyePosition().subtract(from);
        Vec3 to = from.add(toward.normalize().scale(shoots.range()));
        Vec3 end = mob.level().clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, mob)).getLocation();
        EntityHitResult struck = struck(mob, from, end);
        if (struck != null) {
            end = struck.getLocation();
            if (mob.level() instanceof ServerLevel server) { struck.getEntity().hurtServer(server, DamageSources.by(shoots.damageType(), mob, OWNER), shoots.damage()); }
        }
        draw(mob.level(), from, end, shoots);
    }

    @Nullable private static EntityHitResult struck(Mob mob, Vec3 from, Vec3 to) {
        AABB sweep = new AABB(from, to).inflate(1.0D);
        List<Entity> near = mob.level().getEntities(mob, sweep, each -> each instanceof LivingEntity && each.isPickable() && !mob.hasPassenger(each) && mob.getVehicle() != each);
        EntityHitResult best = null;
        double nearest = Double.MAX_VALUE;
        for (Entity each : near) {
            Optional<Vec3> hit = each.getBoundingBox().inflate(each.getPickRadius()).clip(from, to);
            if (hit.isEmpty()) { continue; }
            double away = from.distanceToSqr(hit.get());
            if (away < nearest) {
                nearest = away;
                best = new EntityHitResult(each, hit.get());
            }
        }
        return best;
    }

    private static void draw(Level level, Vec3 from, Vec3 to, ShootDef shoots) {
        Vec3 line = to.subtract(from);
        int steps = (int) (line.length() / STEP);
        for (int i = 1; i <= steps; i++) {
            Vec3 at = from.add(line.scale((double) i / steps));
            dot(level, at.x, at.y, at.z, shoots);
        }
    }

    private static void dot(Level level, double x, double y, double z, ShootDef shoots) {
        if (level instanceof ServerLevel server && shoots.particles() != null) { server.sendParticles(shoots.particles(), x, y, z, 1, 0.0D, 0.0D, 0.0D, 0.0D); }
    }

    private static void spit(Mob mob, LivingEntity aimed) {
        double dx = aimed.getX() - mob.getX();
        double dy = aimed.getY(0.5D) - mob.getY(0.5D);
        double dz = aimed.getZ() - mob.getZ();
        SmallFireball ball = new SmallFireball(mob.level(), mob, new Vec3(dx, dy, dz));
        ball.setPos(ball.getX(), mob.getY(0.5D) + 0.5D, ball.getZ());
        mob.level().addFreshEntity(ball);
    }

    private static AbstractArrow arrow(Mob mob, ShootDef shoots) {
        Arrow arrow = new Arrow(mob.level(), mob, new ItemStack(Items.ARROW), null);
        arrow.setBaseDamage(shoots.damage() / SPEED);
        return arrow;
    }

    private static void lob(Mob mob, LivingEntity aimed, Projectile projectile) {
        double dx = aimed.getX() - mob.getX();
        double dy = aimed.getY() + aimed.getBbHeight() / 3.0F - projectile.getY();
        double dz = aimed.getZ() - mob.getZ();
        projectile.shoot(dx, dy + Math.sqrt(dx * dx + dz * dz) * 0.2D, dz, SPEED, 14 - mob.level().getDifficulty().getId() * 4);
        mob.level().addFreshEntity(projectile);
    }

    private static void sound(Mob mob, ShootDef shoots) {
        Identifier id = shoots.sound().isEmpty() ? null : Identifier.tryParse(shoots.sound());
        SoundEvent own = id == null ? null : Registered.find(BuiltInRegistries.SOUND_EVENT, id);
        if (own == null && !shoots.sound().isEmpty() && MISSING.add(shoots.sound())) { ContentLog.LOGGER.error("An entity variant shoots with sound {}, which nothing registers, so the vanilla shot plays", shoots.sound()); }
        mob.playSound(own != null ? own : vanilla(shoots.kind()), 1.0F, 1.0F);
    }

    private static SoundEvent vanilla(ShootKind kind) { return kind == ShootKind.SNOWBALL ? SoundEvents.SNOWBALL_THROW : kind == ShootKind.ARROW ? SoundEvents.SKELETON_SHOOT : LineVanilla.blazeShoot(); }
}
