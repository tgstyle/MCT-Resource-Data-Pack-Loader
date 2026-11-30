package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SeasonDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;

import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.event.TickEvent;

public final class SeasonClock {
    private static long received;
    private static long receivedTotal;
    private static long since;
    private static Map<ResourceLocation, Long> receivedDays = Map.of();

    private SeasonClock() {}

    public static long ticks(@Nullable MinecraftServer server, SeasonDef def, ResourceLocation dimension) {
        if (def.clock() == SeasonDef.Clock.TOTAL_TIME) { return totalTicks(server); }
        long world = worldTicks(server);
        if (def.clock() == SeasonDef.Clock.OWN_DAY) { return ownDays(server, dimension) * DimensionTraitsDef.VANILLA_DAY + Math.floorMod(world, DimensionTraitsDef.VANILLA_DAY); }
        return world;
    }

    public static long worldTicks(@Nullable MinecraftServer server) { return server == null ? received + since : server.overworld().getDayTime(); }

    public static long totalTicks(@Nullable MinecraftServer server) { return server == null ? receivedTotal + since : server.overworld().getGameTime(); }

    static long ownDays(@Nullable MinecraftServer server, ResourceLocation dimension) {
        if (server == null) {
            Long held = receivedDays.get(dimension);
            return held != null ? held : Math.floorDiv(received + since, DimensionTraitsDef.VANILLA_DAY);
        }
        Long held = SeasonDayStorage.get(server).get(dimension);
        return held != null ? held : CardPlace.day(server.overworld());
    }

    public static void received(long worldTicks, long totalTicks, Map<ResourceLocation, Long> days) {
        received = worldTicks;
        receivedTotal = totalTicks;
        receivedDays = days;
        since = 0L;
    }

    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) { since++; }
    }
}
