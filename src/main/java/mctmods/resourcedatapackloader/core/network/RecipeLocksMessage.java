package mctmods.resourcedatapackloader.core.network;

import net.minecraft.network.FriendlyByteBuf;
import java.util.List;

public record RecipeLocksMessage(List<String> barred, boolean more) {
    public static void write(RecipeLocksMessage message, FriendlyByteBuf buf) {
        StringListCodec.write(message.barred, buf);
        buf.writeBoolean(message.more);
    }

    public static RecipeLocksMessage read(FriendlyByteBuf buf) { return new RecipeLocksMessage(StringListCodec.read(buf), buf.readBoolean()); }
}
