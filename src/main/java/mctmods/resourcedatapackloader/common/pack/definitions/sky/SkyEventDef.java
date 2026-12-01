package mctmods.resourcedatapackloader.common.pack.definitions.sky;

import javax.annotation.Nullable;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.Identifier;

public record SkyEventDef(float dayChance, float nightChance, @Nullable Identifier item, int minHeight, int maxHeight, String sound, @Nullable SimpleParticleType trail, @Nullable MeteorDef meteor,
                       @Nullable Identifier lightBlock, @Nullable VisitedChanceDef afterVisit) {
    public float chance(boolean day, boolean visited) { return visited && afterVisit != null ? afterVisit.chance(day) : day ? dayChance : nightChance; }
}
