package mctmods.resourcedatapackloader.core.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import java.util.List;

public record IntroPlayMessage(boolean landBeingMade, List<ResourceLocation> keys) {
    public static void write(IntroPlayMessage message, FriendlyByteBuf buf) {
        buf.writeBoolean(message.landBeingMade);
        buf.writeCollection(message.keys, FriendlyByteBuf::writeResourceLocation);
    }

    public static IntroPlayMessage read(FriendlyByteBuf buf) { return new IntroPlayMessage(buf.readBoolean(), buf.readList(FriendlyByteBuf::readResourceLocation)); }
}
