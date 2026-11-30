package mctmods.resourcedatapackloader.common.pack.definitions.items;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionEffectDef;

import javax.annotation.Nullable;
import java.util.List;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;

public final class WeaponDef {
    public static final float VANILLA_REACH = 3.0F;
    public static final float MOST_REACH = 64.0F;
    public final float attackReach;
    @Nullable public final Sweep sweep;
    @Nullable public final Combo combo;
    public final int fireSeconds;
    public final List<String> fireSkips;
    @Nullable public final Finisher finisher;
    public final List<OnHit> hits;
    public final boolean unbreakable;
    public final boolean noBlockBreak;
    @Nullable public final Leap leap;
    @Nullable public final Slam slam;

    public WeaponDef(float attackReach, @Nullable Sweep sweep, @Nullable Combo combo, int fireSeconds, List<String> fireSkips, @Nullable Finisher finisher, List<OnHit> hits, boolean unbreakable, boolean noBlockBreak, @Nullable Leap leap, @Nullable Slam slam) {
        this.attackReach = attackReach;
        this.sweep = sweep;
        this.combo = combo;
        this.fireSeconds = fireSeconds;
        this.fireSkips = fireSkips;
        this.finisher = finisher;
        this.hits = hits;
        this.unbreakable = unbreakable;
        this.noBlockBreak = noBlockBreak;
        this.leap = leap;
        this.slam = slam;
    }

    public boolean onHit() { return fireSeconds > 0 || finisher != null || !hits.isEmpty(); }

    public boolean hasReach() { return !Float.isNaN(attackReach); }

    public float reachOrVanilla() { return hasReach() ? attackReach : VANILLA_REACH; }

    public enum Shape { BOX, ARC, LINE, CIRCLE }

    public static final class Sweep {
        public final Shape shape;
        public final float reach;
        public final float angle;
        public final float width;
        public final float damage;

        public Sweep(Shape shape, float reach, float angle, float width, float damage) {
            this.shape = shape;
            this.reach = reach;
            this.angle = angle;
            this.width = width;
            this.damage = damage;
        }
    }

    public static final class Finisher {
        public final List<String> targets;
        public final float health;
        public final float damage;
        public final String damageType;
        public final float pushHorizontal;
        public final float pushVertical;

        public Finisher(List<String> targets, float health, float damage, String damageType, float pushHorizontal, float pushVertical) {
            this.targets = targets;
            this.health = health;
            this.damage = damage;
            this.damageType = damageType;
            this.pushHorizontal = pushHorizontal;
            this.pushVertical = pushVertical;
        }
    }

    public static final class Step {
        public final float damage;
        @Nullable public final Sweep sweep;

        public Step(float damage, @Nullable Sweep sweep) {
            this.damage = damage;
            this.sweep = sweep;
        }
    }

    public static final class Combo {
        public final int window;
        public final List<Step> steps;

        public Combo(int window, List<Step> steps) {
            this.window = window;
            this.steps = steps;
        }
    }

    public static final class OnHit {
        @Nullable public final PotionEffectDef effect;
        public final float chance;
        public final float radius;
        public final float extraDamage;
        public final boolean swept;
        @Nullable public final EnumParticleTypes particles;
        @Nullable public final ResourceLocation sound;

        public OnHit(@Nullable PotionEffectDef effect, float chance, float radius, float extraDamage, boolean swept, @Nullable EnumParticleTypes particles, @Nullable ResourceLocation sound) {
            this.effect = effect;
            this.chance = chance;
            this.radius = radius;
            this.extraDamage = extraDamage;
            this.swept = swept;
            this.particles = particles;
            this.sound = sound;
        }
    }

    public static final class Leap {
        public final int minTicks;
        public final int maxTicks;
        public final float upward;
        public final float forward;
        public final int cooldown;
        public final boolean onGround;

        public Leap(int minTicks, int maxTicks, float upward, float forward, int cooldown, boolean onGround) {
            this.minTicks = minTicks;
            this.maxTicks = maxTicks;
            this.upward = upward;
            this.forward = forward;
            this.cooldown = cooldown;
            this.onGround = onGround;
        }
    }

    public static final class Slam {
        public final float radius;
        public final float damage;
        public final int minAirTicks;
        public final int fullAirTicks;
        @Nullable public final PotionEffectDef effect;
        public final float knockback;
        public final float lift;
        @Nullable public final EnumParticleTypes particles;
        @Nullable public final ResourceLocation sound;

        public Slam(float radius, float damage, int minAirTicks, int fullAirTicks, @Nullable PotionEffectDef effect, float knockback, float lift, @Nullable EnumParticleTypes particles, @Nullable ResourceLocation sound) {
            this.radius = radius;
            this.damage = damage;
            this.minAirTicks = minAirTicks;
            this.fullAirTicks = fullAirTicks;
            this.effect = effect;
            this.knockback = knockback;
            this.lift = lift;
            this.particles = particles;
            this.sound = sound;
        }
    }
}
