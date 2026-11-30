package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import javax.annotation.Nullable;
import net.minecraft.core.particles.ParticleOptions;

public record ShootDef(ShootKind kind, float damage, String damageType, float range, int cooldown, int chargeTicks, @Nullable ParticleOptions particles, int color, String sound) {}
