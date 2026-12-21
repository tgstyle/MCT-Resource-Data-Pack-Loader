package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.core.util.LineCommands;

import java.util.Arrays;
import java.util.Map;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.HitResult;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.CommandEvent;
import net.neoforged.neoforge.event.ServerChatEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public final class ScriptInputEvents {
    private static final String MESSAGE = "message";
    private static final String BUTTON = "button";
    private static final String HAND = "hand";

    private ScriptInputEvents() {}

    public static void swung(ServerPlayer player, InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND || !ScriptEvents.has(ScriptEventDef.AIR_CLICK) || player.isSpectator()) { return; }
        ServerLevel level = player.level();
        if (InteractBusy.busyNow(player, level)) { return; }
        if (player.pick(player.blockInteractionRange(), 1.0F, false).getType() == HitResult.Type.BLOCK) { return; }
        ScriptEventHandlers.fireWith(ScriptEventDef.AIR_CLICK, level, player.blockPosition(), null, player, ScriptEventHandlers.held(player), player, HAND, hand.name(), BUTTON, "left", ScriptEvents.PLAYER, player);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        if (clickBlock(event, "left")) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (clickBlock(event, "right")) { event.setCanceled(true); }
    }

    private static boolean clickBlock(PlayerInteractEvent event, String button) {
        Player player = event.getEntity();
        if (!ScriptEvents.has(ScriptEventDef.BLOCK_CLICK) || !(player.level() instanceof ServerLevel level)) { return false; }
        BlockState state = level.getBlockState(event.getPos());
        return ScriptEventHandlers.fireWith(ScriptEventDef.BLOCK_CLICK, level, event.getPos(), state, player, event.getItemStack(), player, ScriptEvents.STATE, state, HAND, event.getHand().name(), BUTTON, button);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        Player player = event.getEntity();
        if (!ScriptEvents.has(ScriptEventDef.ENTITY_INTERACT) || !(player.level() instanceof ServerLevel level)) { return; }
        Entity target = event.getTarget();
        if (ScriptEventHandlers.fireWith(ScriptEventDef.ENTITY_INTERACT, level, target.blockPosition(), null, target, event.getItemStack(), player, ScriptEvents.ENTITY, target, HAND, event.getHand().name())) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onChat(ServerChatEvent event) {
        ServerPlayer player = event.getPlayer();
        if (!ScriptEvents.has(ScriptEventDef.CHAT)) { return; }
        ServerLevel level = player.level();
        Map<String, Object> bindings = ScriptEvents.bind(level, player);
        bindings.put(MESSAGE, event.getRawText());
        ScriptEvents.complete(bindings, player.blockPosition(), player, ScriptEventHandlers.held(player), player);
        if (ScriptEvents.fire(ScriptEventDef.CHAT, level, player.blockPosition(), null, player, ScriptEventHandlers.held(player), bindings)) {
            event.setCanceled(true);
            return;
        }
        Object replaced = bindings.get(ScriptActions.REPLACED);
        if (replaced instanceof String text) { event.setMessage(Component.literal(text)); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onCommand(CommandEvent event) {
        if (!ScriptEvents.has(ScriptEventDef.COMMAND_RUN)) { return; }
        CommandSourceStack sender = LineCommands.source(event);
        String[] words = LineCommands.text(event).strip().split(" +");
        String command = words[0].startsWith("/") ? words[0].substring(1) : words[0];
        String[] args = words.length < 2 ? new String[0] : Arrays.copyOfRange(words, 1, words.length);
        Entity actor = sender.getEntity();
        Player player = actor instanceof Player who ? who : null;
        BlockPos pos = BlockPos.containing(sender.getPosition());
        if (ScriptEventHandlers.fireWith(ScriptEventDef.COMMAND_RUN, sender.getLevel(), pos, null, actor, ScriptEventHandlers.held(actor), player, "command", command, "args", args, ScriptEvents.SENDER, sender)) { event.setCanceled(true); }
    }
}
