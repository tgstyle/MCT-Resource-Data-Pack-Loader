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
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class StageSync {
    private static final Map<UUID, Set<String>> SENT = PlayerLogout.track(new HashMap<>());

    private StageSync() {}

    @SubscribeEvent public static void onTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof EntityPlayerMP) || event.player.ticksExisted % 20 != 0) { return; }
        if (HudFiles.needsStages() || ClientEvents.needsStages()) { send((EntityPlayerMP) event.player); }
    }

    private static void send(EntityPlayerMP player) {
        Set<String> now = new HashSet<>(player.getTags());
        if (!now.equals(SENT.get(player.getUniqueID())) && RDPLNetwork.sendStages(player, now)) { SENT.put(player.getUniqueID(), now); }
    }
}
