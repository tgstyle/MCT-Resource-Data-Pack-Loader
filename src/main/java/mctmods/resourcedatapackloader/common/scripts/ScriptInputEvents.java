package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;

import com.mojang.brigadier.context.CommandContextBuilder;
import com.mojang.brigadier.context.ParsedCommandNode;
import java.util.List;
import java.util.Map;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.CommandEvent;
import net.minecraftforge.event.ServerChatEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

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
        Player player = event.getEntity();
        if (!ScriptEvents.has(ScriptEventDef.BLOCK_CLICK) || !(player.level() instanceof ServerLevel level)) { return false; }
        BlockState state = level.getBlockState(event.getPos());
        return ScriptEventHandlers.fireWith(ScriptEventDef.BLOCK_CLICK, level, event.getPos(), state, player, event.getItemStack(), player, ScriptEvents.STATE, state, "hand", event.getHand().name(), BUTTON, button);
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        Player player = event.getEntity();
        if (!ScriptEvents.has(ScriptEventDef.ENTITY_INTERACT) || !(player.level() instanceof ServerLevel level)) { return; }
        Entity target = event.getTarget();
        if (ScriptEventHandlers.fireWith(ScriptEventDef.ENTITY_INTERACT, level, target.blockPosition(), null, target, event.getItemStack(), player, ScriptEvents.ENTITY, target, "hand", event.getHand().name())) { event.setCanceled(true); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onChat(ServerChatEvent event) {
        ServerPlayer player = event.getPlayer();
        if (!ScriptEvents.has(ScriptEventDef.CHAT) || !(player.level() instanceof ServerLevel level)) { return; }
        Map<String, Object> bindings = ScriptEvents.bind(level, player);
        bindings.put(MESSAGE, event.getMessage().getString());
        ScriptEvents.complete(bindings, player.blockPosition(), player, ScriptEventHandlers.held(player), player);
        if (ScriptEvents.fire(ScriptEventDef.CHAT, level, player.blockPosition(), null, player, ScriptEventHandlers.held(player), bindings)) {
            event.setCanceled(true);
            return;
        }
        Object replaced = bindings.get(ScriptActions.REPLACED);
        if (replaced instanceof String text) { event.setMessage(Component.literal(text)); }
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onCommand(CommandEvent event) {
        CommandContextBuilder<CommandSourceStack> context = event.getParseResults().getContext();
        List<ParsedCommandNode<CommandSourceStack>> nodes = context.getNodes();
        if (!ScriptEvents.has(ScriptEventDef.COMMAND_RUN) || nodes.isEmpty()) { return; }
        CommandSourceStack sender = context.getSource();
        Entity actor = sender.getEntity();
        String input = event.getParseResults().getReader().getString();
        int cut = input.indexOf(' ');
        String rest = cut < 0 ? "" : input.substring(cut + 1).trim();
        String[] args = rest.isEmpty() ? new String[0] : rest.split(" ");
        if (ScriptEventHandlers.fireWith(ScriptEventDef.COMMAND_RUN, sender.getLevel(), BlockPos.containing(sender.getPosition()), null, actor, ScriptEventHandlers.held(actor), sender.getPlayer(), "command", nodes.get(0).getNode().getName(), "args", args, ScriptEvents.SENDER, sender)) { event.setCanceled(true); }
    }
}
