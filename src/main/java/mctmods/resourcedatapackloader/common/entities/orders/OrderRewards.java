package mctmods.resourcedatapackloader.common.entities.orders;

import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.OrderDef;
import mctmods.resourcedatapackloader.common.scoring.ContentScoring;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.util.loot.Rewards;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

final class OrderRewards {
    private OrderRewards() {}

    static void give(World world, WorkOrder order) {
        MinecraftServer server = world.getMinecraftServer();
        if (server == null || !(world instanceof WorldServer)) { return; }
        OrderDef def = order.def;
        List<EntityPlayerMP> earners = earners(server, order);
        ContentLog.LOGGER.info("The order {} is filled, and {} player(s) are rewarded", def.name, earners.size());
        for (EntityPlayerMP player : earners) {
            ContentScoring.orderDone(player, def.points);
            Rewards.loot((WorldServer) player.world, player, def.loot);
            def.wins.runAs(player, "Order " + def.name, bindings(player, order));
            CardEvents.orderDone(player, def.sign);
            ScriptEventHandlers.orderDone(player, def.sign);
        }
    }

    private static Map<String, Object> bindings(EntityPlayerMP player, WorkOrder order) {
        Map<String, Object> bindings = new HashMap<>();
        bindings.put("player", player);
        bindings.put("order", order.def.name);
        return bindings;
    }

    private static List<EntityPlayerMP> earners(MinecraftServer server, WorkOrder order) {
        List<EntityPlayerMP> earners = new ArrayList<>();
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            if (order.team.isEmpty()) {
                if (player.getUniqueID().equals(order.owner)) { earners.add(player); }
                continue;
            }
            ScorePlayerTeam side = ContentOrders.teamOf(player);
            if (ContentOrders.onTeam(side, order.team)) { earners.add(player); }
        }
        return earners;
    }
}
