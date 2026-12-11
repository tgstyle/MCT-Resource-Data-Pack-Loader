package mctmods.resourcedatapackloader.common.stages;

import mctmods.resourcedatapackloader.common.clientevents.ClientEvents;
import mctmods.resourcedatapackloader.common.hud.HudFiles;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.TickEvent;

public final class StageSync {
    private static final Map<UUID, Set<String>> SENT = PlayerLogout.track(new HashMap<>());

    private StageSync() {}

    public static void onTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player) || player.tickCount % 20 != 0) { return; }
        if (HudFiles.needsStages() || ClientEvents.needsStages()) { send(player); }
    }

    private static void send(ServerPlayer player) {
        Set<String> now = new HashSet<>(player.getTags());
        if (!now.equals(SENT.get(player.getUUID())) && RDPLNetwork.sendStages(player, now)) { SENT.put(player.getUUID(), now); }
    }
}
