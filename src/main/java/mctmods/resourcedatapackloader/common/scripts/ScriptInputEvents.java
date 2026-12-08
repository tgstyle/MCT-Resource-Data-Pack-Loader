package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;

import java.util.Map;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.CommandEvent;
import net.minecraftforge.event.ServerChatEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class ScriptInputEvents {
    private static final String MESSAGE = "message";
    private static final String BUTTON = "button";

    private ScriptInputEvents() {}

    @SubscribeEvent(priority = EventPriority.LOW) public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        if (clickBlock(event, "left")) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (clickBlock(event, "right")) { event.setCanceled(true); }
    }

    private static boolean clickBlock(PlayerInteractEvent event, String button) {
        EntityPlayer player = event.getEntityPlayer();
        if (!ScriptEvents.has(ScriptEventDef.BLOCK_CLICK) || player.world.isRemote) { return false; }
        World world = player.world;
        IBlockState state = world.getBlockState(event.getPos());
        return ScriptEventHandlers.fireWith(ScriptEventDef.BLOCK_CLICK, world, event.getPos(), state, player, event.getItemStack(), player, ScriptEvents.STATE, state, "hand", event.getHand().name(), BUTTON, button);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        EntityPlayer player = event.getEntityPlayer();
        if (!ScriptEvents.has(ScriptEventDef.ENTITY_INTERACT) || player.world.isRemote) { return; }
        Entity target = event.getTarget();
        if (ScriptEventHandlers.fireWith(ScriptEventDef.ENTITY_INTERACT, player.world, target.getPosition(), null, target, event.getItemStack(), player, ScriptEvents.ENTITY, target, "hand", event.getHand().name())) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onChat(ServerChatEvent event) {
        EntityPlayerMP player = event.getPlayer();
        if (!ScriptEvents.has(ScriptEventDef.CHAT) || player.world.isRemote) { return; }
        Map<String, Object> bindings = ScriptEvents.bind((WorldServer) player.world, player);
        bindings.put(MESSAGE, event.getMessage());
        ScriptEvents.complete(bindings, player.getPosition(), player, ScriptEventHandlers.held(player), player);
        if (ScriptEvents.fire(ScriptEventDef.CHAT, player.world, player.getPosition(), null, player, ScriptEventHandlers.held(player), bindings)) {
            event.setCanceled(true);
            return;
        }
        Object replaced = bindings.get(ScriptActions.REPLACED);
        if (replaced instanceof String) { event.setComponent(new TextComponentTranslation("chat.type.text", player.getDisplayName(), replaced)); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onCommand(CommandEvent event) {
        ICommandSender sender = event.getSender();
        World world = sender.getEntityWorld();
        if (!ScriptEvents.has(ScriptEventDef.COMMAND_RUN) || world.isRemote || !(world instanceof WorldServer)) { return; }
        Entity actor = sender.getCommandSenderEntity();
        EntityPlayer player = sender instanceof EntityPlayerMP ? (EntityPlayerMP) sender : null;
        if (ScriptEventHandlers.fireWith(ScriptEventDef.COMMAND_RUN, world, sender.getPosition(), null, actor, ScriptEventHandlers.held(actor), player, "command", event.getCommand().getName(), "args", event.getParameters(), ScriptEvents.SENDER, sender)) { event.setCanceled(true); }
    }
}
