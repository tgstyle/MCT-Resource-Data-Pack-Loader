package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.common.gui.ContainerPouch;
import mctmods.resourcedatapackloader.common.gui.PackGuiHandler;
import mctmods.resourcedatapackloader.common.items.ContentContainerItem;
import mctmods.resourcedatapackloader.core.network.handler.AbstractServerMessageHandler;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class PouchRenameMessage implements IMessage {
    public static final int MAX_NAME = 35;
    private String name = "";

    public PouchRenameMessage() {}

    public PouchRenameMessage(String name) { this.name = name; }

    public static String clean(String text) {
        String cleaned = ChatAllowedCharacters.filterAllowedCharacters(text).trim();
        return cleaned.length() > MAX_NAME ? cleaned.substring(0, MAX_NAME) : cleaned;
    }

    public static void rename(ItemStack stack, String cleaned) {
        if (cleaned.isEmpty()) { stack.clearCustomName(); }
        else { stack.setStackDisplayName(cleaned); }
    }

    @Override public void fromBytes(ByteBuf buf) { name = ByteBufUtils.readUTF8String(buf); }

    @Override public void toBytes(ByteBuf buf) { ByteBufUtils.writeUTF8String(buf, name); }

    public static class Handler extends AbstractServerMessageHandler<PouchRenameMessage> {
        @Override public void handleServerMessage(EntityPlayerMP player, PouchRenameMessage message, MessageContext ctx) {
            if (!(player.openContainer instanceof ContainerPouch)) { return; }
            ContainerPouch open = (ContainerPouch) player.openContainer;
            ItemStack stack = open.opened();
            if (!open.canInteractWith(player) || !(stack.getItem() instanceof ContentContainerItem) || !((ContentContainerItem) stack.getItem()).holds(stack).carry.rename) { return; }
            rename(stack, clean(message.name));
            PackGuiHandler.reopen(player, open.guiId(), open.guiX());
        }
    }
}
