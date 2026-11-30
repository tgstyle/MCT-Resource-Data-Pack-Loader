package mctmods.resourcedatapackloader.common.pack.definitions.sky;

import javax.annotation.Nullable;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.Identifier;

public record SkyEventDef(float dayChance, float nightChance, @Nullable Identifier item, int minHeight, int maxHeight, String sound, @Nullable SimpleParticleType trail, @Nullable MeteorDef meteor) {
    public float chance(boolean day) { return day ? dayChance : nightChance; }
}
