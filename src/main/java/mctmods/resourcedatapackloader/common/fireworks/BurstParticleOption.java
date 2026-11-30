package mctmods.resourcedatapackloader.common.fireworks;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.Objects;
import java.util.Optional;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;

@SuppressWarnings("deprecation")
public final class BurstParticleOption implements ParticleOptions {
    public static final ParticleOptions.Deserializer<BurstParticleOption> DESERIALIZER = new ParticleOptions.Deserializer<>() {
        @Override
        @Nonnull
        public BurstParticleOption fromCommand(@Nonnull ParticleType<BurstParticleOption> type, @Nonnull StringReader reader) throws CommandSyntaxException {
            reader.expect(' ');
            Item item = ForgeRegistries.ITEMS.getValue(ResourceLocation.read(reader));
            ResourceLocation texture = null;
            if (reader.canRead() && reader.peek() == ' ') {
                reader.skip();
                texture = ResourceLocation.read(reader);
            }
            return new BurstParticleOption(type, new ItemStack(Objects.requireNonNull(item)), texture);
        }

        @Override
        @Nonnull
        public BurstParticleOption fromNetwork(@Nonnull ParticleType<BurstParticleOption> type, @Nonnull FriendlyByteBuf buffer) {
            return new BurstParticleOption(type, buffer.readItem(), buffer.readNullable(FriendlyByteBuf::readResourceLocation));
        }
    };

    private final ParticleType<BurstParticleOption> type;
    private final ItemStack stack;
    @Nullable private final ResourceLocation texture;

    public BurstParticleOption(ParticleType<BurstParticleOption> type, ItemStack stack) { this(type, stack, null); }

    public BurstParticleOption(ParticleType<BurstParticleOption> type, ResourceLocation texture) { this(type, ItemStack.EMPTY, texture); }

    private BurstParticleOption(ParticleType<BurstParticleOption> type, ItemStack stack, @Nullable ResourceLocation texture) {
        this.type = type;
        this.stack = stack.copy();
        this.texture = texture;
    }

    public static Codec<BurstParticleOption> codec(ParticleType<BurstParticleOption> type) {
        return RecordCodecBuilder.create(instance -> instance.group(
                ItemStack.CODEC.optionalFieldOf("item", ItemStack.EMPTY).forGetter(option -> option.stack),
                ResourceLocation.CODEC.optionalFieldOf("texture").forGetter(option -> Optional.ofNullable(option.texture))
        ).apply(instance, (stack, texture) -> new BurstParticleOption(type, stack, texture.orElse(null))));
    }

    @Override
    public void writeToNetwork(@Nonnull FriendlyByteBuf buffer) {
        buffer.writeItem(stack);
        buffer.writeNullable(texture, FriendlyByteBuf::writeResourceLocation);
    }

    @Override
    @Nonnull
    public String writeToString() { return ForgeRegistries.PARTICLE_TYPES.getKey(type) + " " + ForgeRegistries.ITEMS.getKey(stack.getItem()) + (texture == null ? "" : " " + texture); }

    @Override
    @Nonnull
    public ParticleType<BurstParticleOption> getType() { return type; }

    public ItemStack getItem() { return stack; }

    @Nullable public ResourceLocation getTexture() { return texture; }
}
