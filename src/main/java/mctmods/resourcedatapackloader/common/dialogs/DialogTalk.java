package mctmods.resourcedatapackloader.common.dialogs;

import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardFire;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.cards.CardRules;
import mctmods.resourcedatapackloader.common.cards.CardSend;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.DialogDef;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.loot.Rewards;
import mctmods.resourcedatapackloader.common.util.loot.Stacks;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.network.TalkMessage;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.IntSupplier;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.npc.VillagerDataHolder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.Merchant;

public final class DialogTalk {
    public static final int CLOSE = -1;
    public static final int NO_NPC = -1;
    public static final double REACH = 8.0D;
    private static final String NPC = "{npc}";
    private static final Map<UUID, Session> SESSIONS = PlayerLogout.track(new HashMap<>());

    private DialogTalk() {}

    private static final class Session {
        final DialogDef def;
        final int npc;
        final String title;
        String node;
        List<DialogDef.Reply> shown = List.of();

        Session(DialogDef def, int npc, String title, String node) {
            this.def = def;
            this.npc = npc;
            this.title = title;
            this.node = node;
        }
    }

    public static void open(ServerPlayer player, Entity npc, String variantName, DialogDef def) { open(player, npc, npc.getId(), variantName.isEmpty() ? NPC : variantName, def); }

    public static void open(ServerPlayer player, DialogDef def) { open(player, null, NO_NPC, NPC, def); }

    private static void open(ServerPlayer player, @Nullable Entity npc, int npcId, String title, DialogDef def) {
        Session session = new Session(def, npcId, title, startNode(player, def));
        SESSIONS.put(player.getUUID(), session);
        ContentLog.LOGGER.info("Dialog {} opened for {} at node {}", def.key(), player.getName().getString(), session.node);
        def.opens().runAs(player, "Dialog " + def.key(), Map.of());
        show(player, session, npc);
    }

    private static String startNode(ServerPlayer player, DialogDef def) {
        for (DialogDef.Start start : def.starts()) {
            if (start.when() == null || !start.when().fails(player)) { return start.node(); }
        }
        return def.start();
    }

    private static void end(ServerPlayer player, Session session) {
        SESSIONS.remove(player.getUUID());
        session.def.closes().runAs(player, "Dialog " + session.def.key(), Map.of());
        ScriptEventHandlers.dialogEnd(player, session.def.key(), session.node);
    }

    public static boolean idle(ServerPlayer player) {
        if (SESSIONS.containsKey(player.getUUID())) { return false; }
        ContentLog.LOGGER.info("Dialog refused for {}: no dialog is open", player.getName().getString());
        return true;
    }

    public static void pick(ServerPlayer player, int number) {
        if (idle(player)) { return; }
        Session session = SESSIONS.get(player.getUUID());
        String who = player.getName().getString();
        if (number == CLOSE) {
            ContentLog.LOGGER.info("Dialog {} {} picked {} -> closed", session.def.key(), who, number);
            end(player, session);
            return;
        }
        Entity npc = session.npc == NO_NPC ? null : player.level().getEntity(session.npc);
        if (session.npc != NO_NPC && (npc == null || !npc.isAlive() || npc.distanceTo(player) > REACH)) {
            RDPLNetwork.sendTalk(player, TalkMessage.ending());
            end(player, session);
            ContentLog.LOGGER.info("Dialog {} refused {}: the speaker is gone or farther than {} blocks", session.def.key(), who, (int) REACH);
            return;
        }
        if (number < 1 || number > session.shown.size()) {
            ContentLog.LOGGER.info("Dialog {} ignored pick {} from {}: there are {} replies", session.def.key(), number, who, session.shown.size());
            return;
        }
        DialogDef.Reply reply = session.shown.get(number - 1);
        if (reply.when() != null && reply.when().fails(player) || !reply.takes().isEmpty() && Stacks.lacks(player, reply.takes())) {
            ContentLog.LOGGER.info("Dialog {} refused pick {} from {}: its condition no longer holds, so the node is drawn again", session.def.key(), number, who);
            show(player, session, npc);
            return;
        }
        if (reply.runs().scriptCancels(player, Map.of())) {
            ContentLog.LOGGER.info("Dialog {} {} reply {} was cancelled by its script, node drawn again", session.def.key(), who, number);
            show(player, session, npc);
            return;
        }
        if (!reply.takes().isEmpty()) { Stacks.take(player, reply.takes()); }
        ContentLog.LOGGER.info("Dialog {} {} picked {} -> {}", session.def.key(), who, number, reply.target().isEmpty() ? (reply.close() ? "closed" : session.node) : reply.target());
        if (!reply.sets().isEmpty()) { reply.sets().apply(player, "Dialog " + session.def.key()); }
        reply.runs().runFunction(player, "Dialog " + session.def.key());
        if (!reply.card().isEmpty()) { card(player, session, reply.card()); }
        Rewards.loot(player.serverLevel(), player, reply.loot(), "Dialog " + session.def.key());
        ScriptEventHandlers.dialogPick(player, session.def.key(), session.node, number, reply.text());
        CardEvents.dialogPicked(player, session.def.key());
        if (!reply.target().isEmpty()) { session.node = reply.target(); }
        if (reply.close()) {
            RDPLNetwork.sendTalk(player, TalkMessage.ending());
            end(player, session);
            if (reply.trade()) { trade(player, session, npc); }
        }
        else { show(player, session, npc); }
    }

    private static void trade(ServerPlayer player, Session session, Entity npc) {
        if (!(npc instanceof Merchant merchant) || merchant.getTradingPlayer() != null) {
            ContentLog.LOGGER.info("Dialog {} trade reply from {} opened nothing: the speaker is not a free merchant", session.def.key(), player.getName().getString());
            return;
        }
        merchant.setTradingPlayer(player);
        merchant.openTradingScreen(player, npc.getDisplayName(), npc instanceof VillagerDataHolder holder ? holder.getVillagerData().getLevel() : 1);
    }

    private static void card(ServerPlayer player, Session session, String named) {
        CardRule rule = CardRules.find(named);
        if (rule == null) { ContentLog.LOGGER.error("Dialog {} shows the card {}, which no pack provides, so no card is shown", session.def.key(), named); }
        else { CardFire.show(rule, player); }
    }

    private static void show(ServerPlayer player, Session session, @Nullable Entity npc) {
        DialogDef def = session.def;
        DialogDef.Node node = def.nodes().get(session.node);
        String name = npc == null ? "" : npc.getName().getString();
        List<DialogDef.Reply> shown = new ArrayList<>();
        for (DialogDef.Reply reply : node.replies()) {
            if ((reply.when() == null || !reply.when().fails(player)) && (reply.takes().isEmpty() || !Stacks.lacks(player, reply.takes()))) { shown.add(reply); }
        }
        session.shown = shown;
        String title = line(node.title() != null ? node.title() : def.title() != null ? def.title() : session.title, player, name);
        List<String> lines = new ArrayList<>();
        for (String line : node.lines()) { lines.add(line(line, player, name)); }
        List<String> replies = new ArrayList<>();
        for (DialogDef.Reply reply : shown) { replies.add(line(reply.text(), player, name)); }
        if (RDPLNetwork.reaches(player)) { RDPLNetwork.sendTalk(player, new TalkMessage(session.npc, false, title, lines, replies, icon(def), image(def), background(def), panel(def), font(def), tint(def, def.titleColor()), tint(def, def.textColor()), tint(def, def.replyColor()), tint(def, def.hoverColor()), tint(def, def.hoverBackground()), def.history() == null || def.history())); }
        else { chat(player, title, lines, replies); }
        if (shown.isEmpty()) { end(player, session); }
    }

    private static String line(String text, ServerPlayer player, String name) { return CardSend.fill(text.replace(NPC, name), player, List.of()); }

    private static void chat(ServerPlayer player, String title, List<String> lines, List<String> replies) {
        Says.line(player, ChatFormatting.YELLOW, title);
        for (String line : lines) { Says.line(player, ChatFormatting.YELLOW, line); }
        for (int i = 0; i < replies.size(); i++) {
            MutableComponent row = Component.literal("[" + (i + 1) + "] ").withStyle(Style.EMPTY.withColor(ChatFormatting.AQUA).withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/rdplserver talk " + (i + 1))));
            row.append(Says.marked(replies.get(i), ChatFormatting.AQUA));
            player.sendSystemMessage(row);
        }
    }

    private static ItemStack icon(DialogDef def) {
        if (def.icon() == null) { return Says.icon(); }
        return def.icon().isEmpty() ? ItemStack.EMPTY : ContentStacks.parse(ResourceLocation.tryParse(def.key()), def.icon(), 1);
    }

    private static int color(DialogDef def, @Nullable String value, IntSupplier fallback) { return value == null || value.isEmpty() ? fallback.getAsInt() : ContentParser.color(value, "dialog " + def.key()) & 0xFFFFFF; }

    private static int background(DialogDef def) { return color(def, def.color(), Says::background); }

    private static String image(DialogDef def) { return def.image() == null ? Says.image() : def.image(); }

    private static boolean panel(DialogDef def) { return def.background() == null ? Says.panel() : def.background(); }

    private static String font(DialogDef def) { return def.font() == null ? Says.font() : def.font(); }

    private static int tint(DialogDef def, @Nullable String value) { return color(def, value, () -> -1); }
}
