package mctmods.resourcedatapackloader.core.network;

import net.minecraft.network.FriendlyByteBuf;
import java.util.List;

public record StageTagsMessage(List<String> tags) {
    public static void write(StageTagsMessage message, FriendlyByteBuf buf) { StringListCodec.write(message.tags, buf); }

    public static StageTagsMessage read(FriendlyByteBuf buf) { return new StageTagsMessage(StringListCodec.read(buf)); }
}
