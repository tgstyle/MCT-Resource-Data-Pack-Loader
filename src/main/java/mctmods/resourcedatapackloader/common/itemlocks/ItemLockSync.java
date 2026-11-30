package mctmods.resourcedatapackloader.common.itemlocks;

import mctmods.resourcedatapackloader.common.recipes.RecipeLocks;
import mctmods.resourcedatapackloader.common.util.PlayerValueSync;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.network.StringListCodec;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.List;
import java.util.Set;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public final class ItemLockSync {
    private static final int EVERY = 20;
    private static final PlayerValueSync<Set<String>> SYNC = new PlayerValueSync<>(ContentItemLocks::open, ContentItemLocks::any, ItemLockSync::send);
    private static final PlayerValueSync<Set<String>> RECIPES = new PlayerValueSync<>(RecipeLocks::barred, RecipeLocks::any, ItemLockSync::sendRecipes);

    private ItemLockSync() {}

    public static void onTick(ServerTickEvent.Post event) {
        MinecraftServer server = event.getServer();
        if (!RecipeLocks.any() || server.getTickCount() % EVERY != 0) { return; }
        List<ServerPlayer> players = server.getPlayerList().getPlayers();
        SYNC.pushAll(players);
        RECIPES.pushAll(players);
    }

    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        SYNC.fresh(player);
        RECIPES.fresh(player);
    }

    public static void resendAll(MinecraftServer server) {
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            boolean told = SYNC.told(player);
            SYNC.fresh(player);
            if (told && !ContentItemLocks.any()) { send(player, Set.of()); }
            boolean heard = RECIPES.told(player);
            RECIPES.fresh(player);
            if (heard && !RecipeLocks.any()) { sendRecipes(player, Set.of()); }
        }
    }

    private static void sendRecipes(ServerPlayer player, Set<String> barred) {
        if (barred.size() > StringListCodec.MOST) { ContentLog.LOGGER.error("{} is barred from {} recipes, more than the {} a player can be told, so the rest stay shown in JEI", player.getName().getString(), barred.size(), StringListCodec.MOST); }
        boolean sent = RDPLNetwork.sendRecipeLocks(player, barred);
        ContentLog.LOGGER.debug("recipe locks: {} barred from {} recipe(s), {}", player.getName().getString(), barred.size(), sent ? "sent" : "not reachable");
    }

    private static void send(ServerPlayer player, Set<String> open) {
        boolean sent = RDPLNetwork.sendUnlocks(player, open);
        ContentLog.LOGGER.debug("item locks: {} open {} of {} {}, {}", player.getName().getString(), open.size(), ContentItemLocks.count(), open, sent ? "sent" : "not reachable");
    }
}
