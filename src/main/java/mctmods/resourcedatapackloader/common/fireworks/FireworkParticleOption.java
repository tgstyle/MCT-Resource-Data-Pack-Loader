package mctmods.resourcedatapackloader.common.fireworks;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import javax.annotation.Nonnull;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

public final class FireworkParticleOption implements ParticleOptions {
    private final ParticleType<FireworkParticleOption> type;
    private final Identifier texture;

    public FireworkParticleOption(ParticleType<FireworkParticleOption> type, Identifier texture) {
        this.type = type;
        this.texture = texture;
    }

    public static MapCodec<FireworkParticleOption> codec(ParticleType<FireworkParticleOption> type) {
        return RecordCodecBuilder.mapCodec(instance -> instance.group(
                Identifier.CODEC.fieldOf("texture").forGetter(FireworkParticleOption::getTexture)
        ).apply(instance, texture -> new FireworkParticleOption(type, texture)));
    }

    public static StreamCodec<? super RegistryFriendlyByteBuf, FireworkParticleOption> streamCodec(ParticleType<FireworkParticleOption> type) {
        return StreamCodec.composite(
                Identifier.STREAM_CODEC, FireworkParticleOption::getTexture,
                texture -> new FireworkParticleOption(type, texture));
    }

    @Override @Nonnull
    public ParticleType<FireworkParticleOption> getType() { return type; }

    public Identifier getTexture() { return texture; }
}
