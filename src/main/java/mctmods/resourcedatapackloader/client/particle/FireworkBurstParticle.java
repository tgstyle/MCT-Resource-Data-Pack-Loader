package mctmods.resourcedatapackloader.client.particle;

import mctmods.resourcedatapackloader.common.fireworks.FireworkParticleOption;

import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.BreakingItemParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.data.AtlasIds;
import net.minecraft.util.RandomSource;

public final class FireworkBurstParticle extends BreakingItemParticle {
    private static final float SIZE_SCALE = 2.0F;
    private static final int LIFETIME = 30;
    private static final float GRAVITY = 0.05F;
    private static final float FRICTION = 0.92F;

    private FireworkBurstParticle(ClientLevel level, double x, double y, double z, double xa, double ya, double za, TextureAtlasSprite sprite) {
        super(level, x, y, z, xa, ya, za, sprite);
        this.quadSize *= SIZE_SCALE;
        this.lifetime = LIFETIME;
        this.gravity = GRAVITY;
        this.friction = FRICTION;
    }

    @Override
    protected float getU0() {
        return this.sprite.getU0();
    }

    @Override
    protected float getU1() {
        return this.sprite.getU1();
    }

    @Override
    protected float getV0() {
        return this.sprite.getV0();
    }

    @Override
    protected float getV1() {
        return this.sprite.getV1();
    }

    public static final class TextureProvider implements ParticleProvider<FireworkParticleOption> {
        @Override
        public Particle createParticle(@Nonnull FireworkParticleOption options, @Nonnull ClientLevel level, double x, double y, double z, double xAux, double yAux, double zAux, @Nonnull RandomSource random) {
            TextureAtlasSprite sprite = Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(AtlasIds.BLOCKS).getSprite(options.getTexture());
            return new FireworkBurstParticle(level, x, y, z, xAux, yAux, zAux, sprite);
        }
    }

    public static final class Provider extends BreakingItemParticle.ItemParticleProvider<ItemParticleOption> {
        @Override
        public Particle createParticle(@Nonnull ItemParticleOption options, @Nonnull ClientLevel level, double x, double y, double z, double xAux, double yAux, double zAux, @Nonnull RandomSource random) {
            return new FireworkBurstParticle(level, x, y, z, xAux, yAux, zAux, this.getSprite(options.getItem(), level, random));
        }
    }
}
