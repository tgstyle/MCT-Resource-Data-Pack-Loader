package mctmods.resourcedatapackloader.common.fireworks;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public final class FireworkParticleOption implements ParticleOptions {
    private static final Codec<ItemStack> ITEM_CODEC = Codec.withAlternative(ItemStack.SINGLE_ITEM_CODEC, ItemStack.ITEM_NON_AIR_CODEC, ItemStack::new);
    private final ParticleType<FireworkParticleOption> type;
    private final ItemStack stack;
    @Nullable private final ResourceLocation texture;

    public FireworkParticleOption(ParticleType<FireworkParticleOption> type, ItemStack stack) { this(type, stack, null); }

    public FireworkParticleOption(ParticleType<FireworkParticleOption> type, ResourceLocation texture) { this(type, ItemStack.EMPTY, texture); }

    private FireworkParticleOption(ParticleType<FireworkParticleOption> type, ItemStack stack, @Nullable ResourceLocation texture) {
        this.type = type;
        this.stack = stack.copy();
        this.texture = texture;
    }

    public static MapCodec<FireworkParticleOption> codec(ParticleType<FireworkParticleOption> type) {
        return RecordCodecBuilder.mapCodec(instance -> instance.group(
                ITEM_CODEC.optionalFieldOf("item", ItemStack.EMPTY).forGetter(FireworkParticleOption::getItem),
                ResourceLocation.CODEC.optionalFieldOf("texture").forGetter(option -> Optional.ofNullable(option.texture))
        ).apply(instance, (stack, texture) -> new FireworkParticleOption(type, stack, texture.orElse(null))));
    }

    public static StreamCodec<? super RegistryFriendlyByteBuf, FireworkParticleOption> streamCodec(ParticleType<FireworkParticleOption> type) {
        return StreamCodec.composite(
                ItemStack.OPTIONAL_STREAM_CODEC, FireworkParticleOption::getItem,
                ResourceLocation.STREAM_CODEC.apply(ByteBufCodecs::optional), option -> Optional.ofNullable(option.texture),
                (stack, texture) -> new FireworkParticleOption(type, stack, texture.orElse(null)));
    }

    @Override @Nonnull
    public ParticleType<FireworkParticleOption> getType() { return type; }

    public ItemStack getItem() { return stack; }

    @Nullable public ResourceLocation getTexture() { return texture; }
}
