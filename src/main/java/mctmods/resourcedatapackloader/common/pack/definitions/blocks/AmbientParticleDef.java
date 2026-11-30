package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import net.minecraft.util.EnumParticleTypes;

public final class AmbientParticleDef {
    public final EnumParticleTypes type;
    public final float chance;
    public final int count;
    public final float spread;

    public AmbientParticleDef(EnumParticleTypes type, float chance, int count, float spread) {
        this.type = type;
        this.chance = chance;
        this.count = count;
        this.spread = spread;
    }
}
