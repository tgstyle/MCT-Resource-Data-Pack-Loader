package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.CommandEvent;
import net.minecraftforge.event.ServerChatEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;

public final class ScriptInputEvents {
    private static final String MESSAGE = "message";
    private static final String BUTTON = "button";
    private static final Map<UUID, Long> BUSY = new HashMap<>();

    private ScriptInputEvents() {}

    private static void busy(EntityPlayer player) { if (!player.world.isRemote) { BUSY.put(player.getUniqueID(), player.world.getTotalWorldTime()); } }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true) public static void onAttack(AttackEntityEvent event) { busy(event.getEntityPlayer()); }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true) public static void onInteract(PlayerInteractEvent event) { if (!(event instanceof PlayerInteractEvent.LeftClickEmpty)) { busy(event.getEntityPlayer()); } }

    @SubscribeEvent public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) { BUSY.remove(event.player.getUniqueID()); }

    public static void swung(EntityPlayerMP player, EnumHand hand) {
        if (hand != EnumHand.MAIN_HAND || !ScriptEvents.has(ScriptEventDef.AIR_CLICK) || player.isSpectator()) { return; }
        Long last = BUSY.get(player.getUniqueID());
        if (last != null && last == player.world.getTotalWorldTime()) { return; }
        Vec3d eyes = player.getPositionEyes(1.0F);
        RayTraceResult hit = player.world.rayTraceBlocks(eyes, eyes.add(player.getLookVec().scale(player.getEntityAttribute(EntityPlayer.REACH_DISTANCE).getAttributeValue())), false, false, true);
        if (hit != null && hit.typeOfHit == RayTraceResult.Type.BLOCK && !player.world.isAirBlock(hit.getBlockPos())) { return; }
        ScriptEventHandlers.fireWith(ScriptEventDef.AIR_CLICK, player.world, player.getPosition(), null, player, ScriptEventHandlers.held(player), player, "hand", hand.name(), BUTTON, "left", ScriptEvents.PLAYER, player);
    }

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
