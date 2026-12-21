package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;

import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.context.ParsedCommandNode;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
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
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public final class ScriptInputEvents {
    private static final String MESSAGE = "message";
    private static final String BUTTON = "button";
    private static final String HAND = "hand";
    private static final Map<UUID, Long> BUSY = new HashMap<>();

    private ScriptInputEvents() {}

    private static void busy(Player player) { if (player instanceof ServerPlayer server) { BUSY.put(server.getUUID(), server.serverLevel().getGameTime()); } }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true) public static void onAttack(AttackEntityEvent event) { busy(event.getEntity()); }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true) public static void onBusyLeftBlock(PlayerInteractEvent.LeftClickBlock event) { busy(event.getEntity()); }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true) public static void onBusyRightBlock(PlayerInteractEvent.RightClickBlock event) { busy(event.getEntity()); }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true) public static void onBusyItem(PlayerInteractEvent.RightClickItem event) { busy(event.getEntity()); }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true) public static void onBusyEntity(PlayerInteractEvent.EntityInteract event) { busy(event.getEntity()); }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true) public static void onBusySpecific(PlayerInteractEvent.EntityInteractSpecific event) { busy(event.getEntity()); }

    @SubscribeEvent public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) { BUSY.remove(event.getEntity().getUUID()); }

    public static void swung(ServerPlayer player, InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND || !ScriptEvents.has(ScriptEventDef.AIR_CLICK) || player.isSpectator()) { return; }
        Long last = BUSY.get(player.getUUID());
        if (last != null && last == player.serverLevel().getGameTime()) { return; }
        if (player.pick(player.blockInteractionRange(), 1.0F, false).getType() == HitResult.Type.BLOCK) { return; }
        ScriptEventHandlers.fireWith(ScriptEventDef.AIR_CLICK, player.serverLevel(), player.blockPosition(), null, player, ScriptEventHandlers.held(player), player, HAND, hand.name(), BUTTON, "left", ScriptEvents.PLAYER, player);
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
        if (!ScriptEvents.has(ScriptEventDef.CHAT) || !(player.level() instanceof ServerLevel level)) { return; }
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
        ParseResults<CommandSourceStack> parse = event.getParseResults();
        CommandSourceStack sender = parse.getContext().getSource();
        if (!ScriptEvents.has(ScriptEventDef.COMMAND_RUN) || parse.getContext().getNodes().isEmpty()) { return; }
        ParsedCommandNode<CommandSourceStack> first = parse.getContext().getNodes().getFirst();
        String rest = parse.getReader().getString().substring(first.getRange().getEnd()).trim();
        String[] args = rest.isEmpty() ? new String[0] : rest.split("\\s+");
        Entity actor = sender.getEntity();
        Player player = sender.getEntity() instanceof Player given ? given : null;
        if (ScriptEventHandlers.fireWith(ScriptEventDef.COMMAND_RUN, sender.getLevel(), BlockPos.containing(sender.getPosition()), null, actor, ScriptEventHandlers.held(actor), player, "command", first.getNode().getName(), "args", args, ScriptEvents.SENDER, new ScriptSender(sender))) { event.setCanceled(true); }
    }
}
