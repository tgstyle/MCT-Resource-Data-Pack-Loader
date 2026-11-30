package mctmods.resourcedatapackloader.common.itemlocks;

import mctmods.resourcedatapackloader.common.recipes.RecipeLocks;
import mctmods.resourcedatapackloader.common.util.PlayerValueSync;
import mctmods.resourcedatapackloader.core.network.AbstractStringListMessage;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class ItemLockSync {
    private static final int INTERVAL = 20;
    private static final PlayerValueSync<Set<String>> SYNC = new PlayerValueSync<>(ContentItemLocks::open, ContentItemLocks::any, ItemLockSync::send);
    private static final PlayerValueSync<Set<String>> RECIPES = new PlayerValueSync<>(RecipeLocks::barred, RecipeLocks::any, ItemLockSync::sendRecipes);
    private static int ticks;

    private ItemLockSync() {}

    @SubscribeEvent public static void onTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !RecipeLocks.any()) { return; }
        if (++ticks % INTERVAL != 0) { return; }
        List<EntityPlayerMP> players = FMLCommonHandler.instance().getMinecraftServerInstance().getPlayerList().getPlayers();
        SYNC.pushAll(players);
        RECIPES.pushAll(players);
    }

    @SubscribeEvent public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.player instanceof EntityPlayerMP)) { return; }
        SYNC.fresh((EntityPlayerMP) event.player);
        RECIPES.fresh((EntityPlayerMP) event.player);
    }

    public static void resendAll(MinecraftServer server) {
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            boolean told = SYNC.told(player);
            SYNC.fresh(player);
            if (told && !ContentItemLocks.any()) { send(player, Collections.emptySet()); }
            boolean heard = RECIPES.told(player);
            RECIPES.fresh(player);
            if (heard && !RecipeLocks.any()) { sendRecipes(player, Collections.emptySet()); }
        }
    }

    private static void sendRecipes(EntityPlayerMP player, Set<String> barred) {
        if (barred.size() > AbstractStringListMessage.MOST) { ContentLog.LOGGER.error("{} is barred from {} recipes, more than the {} a player can be told, so the rest stay shown in JEI", player.getName(), barred.size(), AbstractStringListMessage.MOST); }
        boolean sent = RDPLNetwork.sendRecipeLocks(player, barred);
        ContentLog.LOGGER.debug("recipe locks: {} barred from {} recipe(s), {}", player.getName(), barred.size(), sent ? "sent" : "not reachable");
    }

    private static void send(EntityPlayerMP player, Set<String> open) {
        boolean sent = RDPLNetwork.sendUnlocks(player, open);
        ContentLog.LOGGER.debug("item locks: {} open {} of {} {}, {}", player.getName(), open.size(), ContentItemLocks.count(), open, sent ? "sent" : "not reachable");
    }
}
