package mctmods.resourcedatapackloader.common.environment;


import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SeasonDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;

import java.util.Collections;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;

public final class SeasonClock {
    private static long received;
    private static long receivedTotal;
    private static long since;
    private static Map<Integer, Long> receivedDays = Collections.emptyMap();

    private SeasonClock() {}

    public static long ticks(@Nullable MinecraftServer server, SeasonDef def, int dimension) {
        if (def.clock == SeasonDef.Clock.TOTAL_TIME) { return totalTicks(server); }
        long world = worldTicks(server);
        if (def.clock == SeasonDef.Clock.OWN_DAY) { return ownDays(server, dimension) * DimensionTraitsDef.VANILLA_DAY + Math.floorMod(world, DimensionTraitsDef.VANILLA_DAY); }
        return world;
    }

    public static long worldTicks(@Nullable MinecraftServer server) {
        if (server == null) { return received + since; }
        WorldServer overworld = DimensionManager.getWorld(0);
        return overworld == null ? 0L : overworld.getWorldTime();
    }

    public static long totalTicks(@Nullable MinecraftServer server) {
        if (server == null) { return receivedTotal + since; }
        WorldServer overworld = DimensionManager.getWorld(0);
        return overworld == null ? 0L : overworld.getTotalWorldTime();
    }

    static long ownDays(@Nullable MinecraftServer server, int dimension) {
        if (server == null) {
            Long held = receivedDays.get(dimension);
            return held != null ? held : Math.floorDiv(received + since, DimensionTraitsDef.VANILLA_DAY);
        }
        SeasonDayStorage storage = SeasonDayStorage.get(server);
        Long held = storage == null ? null : storage.get(dimension);
        if (held != null) { return held; }
        WorldServer overworld = DimensionManager.getWorld(0);
        return overworld == null ? 0L : CardPlace.day(overworld);
    }

    public static void received(long worldTicks, long totalTicks, Map<Integer, Long> days) {
        received = worldTicks;
        receivedTotal = totalTicks;
        receivedDays = days;
        since = 0L;
    }

    @SubscribeEvent public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) { since++; }
    }

    @SubscribeEvent public static void onDisconnect(FMLNetworkEvent.ClientDisconnectionFromServerEvent event) { received(0L, 0L, Collections.emptyMap()); }
}
