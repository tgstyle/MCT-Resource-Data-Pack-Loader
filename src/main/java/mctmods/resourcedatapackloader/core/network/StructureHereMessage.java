package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record StructureHereMessage(List<String> names) implements CustomPacketPayload {
    public static final Type<StructureHereMessage> TYPE = new Type<>(ResourceDataPackLoader.id("structure_here"));
    public static final StreamCodec<RegistryFriendlyByteBuf, StructureHereMessage> CODEC = StringListCodec.of(StructureHereMessage::names, StructureHereMessage::new);

    @Override @Nonnull public Type<? extends CustomPacketPayload> type() { return TYPE; }
}
