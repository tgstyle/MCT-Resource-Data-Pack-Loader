package mctmods.resourcedatapackloader.client.events;

import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.common.clientevents.ClientEvents;

import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;

public final class ClientEventRunner {
    private static boolean started;
    private static boolean joined;
    private static long ticks;

    private ClientEventRunner() {}

    public static void onTick(ClientTickEvent.Post ignoredEvent) {
        Minecraft game = Minecraft.getInstance();
        if (!started) {
            started = true;
            fire(ClientEventDef.CLIENT_START, game.player);
        }
        if (game.player == null) {
            joined = false;
            return;
        }
        ticks++;
        if (!joined) {
            joined = true;
            fire(ClientEventDef.CLIENT_LOGIN, game.player);
        }
        fire(ClientEventDef.CLIENT_TICK, game.player);
    }

    public static void onLogout(ClientPlayerNetworkEvent.LoggingOut ignoredEvent) {
        joined = false;
        fire(ClientEventDef.CLIENT_LOGOUT, null);
    }

    private static void fire(String kind, @Nullable Player player) {
        for (ClientEventDef def : ClientEvents.of(kind)) {
            if (def.due(ticks) && (player == null ? def.when == null : passes(def, player, player.blockPosition(), null))) { ClientActions.run(def); }
        }
    }

    static boolean passes(ClientEventDef def, Player player, BlockPos pos, @Nullable BlockState state) {
        if (!def.filter.matches(player.level(), pos, state, player, player.getMainHandItem())) { return false; }
        return def.when == null || ClientWhen.met(def.when, player);
    }
}
