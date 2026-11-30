package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import java.util.List;
import javax.annotation.Nonnull;

public record RecipeLocksMessage(List<String> barred) implements CustomPacketPayload {
    public static final Type<RecipeLocksMessage> TYPE = new Type<>(ResourceDataPackLoader.id("recipelocks"));
    public static final StreamCodec<RegistryFriendlyByteBuf, RecipeLocksMessage> CODEC = StringListCodec.of(RecipeLocksMessage::barred, RecipeLocksMessage::new);

    @Override @Nonnull public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
