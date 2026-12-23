package mctmods.resourcedatapackloader.core.network;

import net.minecraft.network.FriendlyByteBuf;
import java.util.List;

public record StructureHereMessage(List<String> names) {
    public static void write(StructureHereMessage message, FriendlyByteBuf buf) { StringListCodec.write(message.names, buf); }

    public static StructureHereMessage read(FriendlyByteBuf buf) { return new StructureHereMessage(StringListCodec.read(buf)); }
}
