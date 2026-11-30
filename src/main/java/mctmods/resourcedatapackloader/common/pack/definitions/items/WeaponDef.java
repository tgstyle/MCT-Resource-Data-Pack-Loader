package mctmods.resourcedatapackloader.common.pack.definitions.items;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionEffectDef;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.resources.ResourceLocation;

public record WeaponDef(float attackReach, @Nullable Sweep sweep, @Nullable Combo combo, int fireSeconds, List<String> fireSkips, @Nullable Finisher finisher, List<OnHit> hits, boolean unbreakable, boolean noBlockBreak,
                        @Nullable Leap leap, @Nullable Slam slam) {
    public static final float VANILLA_REACH = 3.0F;
    public static final float MOST_REACH = 64.0F;

    public boolean onHit() { return fireSeconds > 0 || finisher != null || !hits.isEmpty(); }

    public boolean hasReach() { return !Float.isNaN(attackReach); }

    public float reachOrVanilla() { return hasReach() ? attackReach : VANILLA_REACH; }

    public enum Shape { BOX, ARC, LINE, CIRCLE }

    public record Sweep(Shape shape, float reach, float angle, float width, float damage) {}

    public record Step(float damage, @Nullable Sweep sweep) {}

    public record Combo(int window, List<Step> steps) {}

    public record Finisher(List<String> targets, float health, float damage, String damageType, float horizontal, float vertical) {}

    public record OnHit(@Nullable PotionEffectDef effect, float chance, float radius, float extraDamage, boolean swept, @Nullable ParticleOptions particles, @Nullable ResourceLocation sound) {}

    public record Leap(int minTicks, int maxTicks, float upward, float forward, int cooldown, boolean onGround) {}

    public record Slam(float radius, float damage, int minAirTicks, int fullAirTicks, @Nullable PotionEffectDef effect, float knockback, float lift, @Nullable ParticleOptions particles, @Nullable ResourceLocation sound) {}
}
