package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import net.minecraft.core.particles.SimpleParticleType;

public record AmbientParticleDef(SimpleParticleType type, float chance, int count, float spread) {}
