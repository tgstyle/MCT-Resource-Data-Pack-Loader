package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import javax.annotation.Nullable;
import net.minecraft.util.EnumParticleTypes;

public final class ShootDef {
    public final ShootKind kind;
    public final float damage;
    public final String damageType;
    public final float range;
    public final int cooldown;
    public final int chargeTicks;
    @Nullable public final EnumParticleTypes particles;
    public final int color;
    public final String sound;

    public ShootDef(ShootKind kind, float damage, String damageType, float range, int cooldown, int chargeTicks, @Nullable EnumParticleTypes particles, int color, String sound) {
        this.kind = kind;
        this.damage = damage;
        this.damageType = damageType;
        this.range = range;
        this.cooldown = cooldown;
        this.chargeTicks = chargeTicks;
        this.particles = particles;
        this.color = color;
        this.sound = sound;
    }
}
