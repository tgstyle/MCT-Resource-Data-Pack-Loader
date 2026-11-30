package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.common.gui.ContentContainerMenu;
import mctmods.resourcedatapackloader.common.items.ContentContainerItem;

import java.util.function.Supplier;
import net.minecraft.SharedConstants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

public record PouchRenameMessage(String name) {
    public static final int MAX_NAME = 35;

    public static void write(PouchRenameMessage message, FriendlyByteBuf buf) { buf.writeUtf(message.name); }

    public static PouchRenameMessage read(FriendlyByteBuf buf) { return new PouchRenameMessage(buf.readUtf()); }

    public static String clean(String text) {
        String cleaned = SharedConstants.filterText(text).trim();
        return cleaned.length() > MAX_NAME ? cleaned.substring(0, MAX_NAME) : cleaned;
    }

    public static void rename(ItemStack stack, String cleaned) {
        if (cleaned.isEmpty()) { stack.resetHoverName(); }
        else { stack.setHoverName(Component.literal(cleaned)); }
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
