package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.gui.ContentContainerMenu;
import mctmods.resourcedatapackloader.common.items.ContentContainerItem;

import java.util.function.Supplier;
import javax.annotation.Nonnull;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.StringUtil;
import net.minecraft.world.item.ItemStack;

public record PouchRenameMessage(String name) implements CustomPacketPayload {
    public static final int MAX_NAME = 35;
    public static final Type<PouchRenameMessage> TYPE = new Type<>(ResourceDataPackLoader.id("pouchrename"));
    public static final StreamCodec<RegistryFriendlyByteBuf, PouchRenameMessage> CODEC = StreamCodec.composite(ByteBufCodecs.STRING_UTF8, PouchRenameMessage::name, PouchRenameMessage::new);

    @Override @Nonnull public Type<? extends CustomPacketPayload> type() { return TYPE; }

    public static String clean(String text) {
        String cleaned = StringUtil.filterText(text).trim();
        return cleaned.length() > MAX_NAME ? cleaned.substring(0, MAX_NAME) : cleaned;
    }

    public static void rename(ItemStack stack, String cleaned) {
        if (cleaned.isEmpty()) { stack.remove(DataComponents.CUSTOM_NAME); }
        else { stack.set(DataComponents.CUSTOM_NAME, Component.literal(cleaned)); }
    }

    public static void apply(ServerPlayer player, String name) {
        if (!(player.containerMenu instanceof ContentContainerMenu menu) || !menu.stillValid(player)) { return; }
        ItemStack stack = menu.opened();
        Supplier<ItemStack> source = menu.source();
        if (source == null || !(stack.getItem() instanceof ContentContainerItem item) || !item.holds().carry().rename()) { return; }
        rename(stack, clean(name));
        item.reopen(player, stack, source, menu.worn());
    }
}
