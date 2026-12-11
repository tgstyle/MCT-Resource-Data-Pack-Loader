package mctmods.resourcedatapackloader.common.util;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayerMP;

public final class PressCooldown {
    private static final Map<UUID, Map<String, Long>> LAST = PlayerLogout.track(new HashMap<>());

    private PressCooldown() {}

    public static boolean cooling(EntityPlayerMP player, String id, int ticks) {
        long now = player.world.getTotalWorldTime();
        Map<String, Long> own = LAST.computeIfAbsent(player.getUniqueID(), ignored -> new HashMap<>());
        Long before = own.get(id);
        if (before != null && now - before < ticks) { return true; }
        own.put(id, now);
        return false;
    }
}
