package mctmods.resourcedatapackloader.common.util;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.server.level.ServerPlayer;

public final class PressCooldown {
    private static final Map<UUID, Map<String, Long>> LAST = PlayerLogout.track(new HashMap<>());

    private PressCooldown() {}

    public static boolean cooling(ServerPlayer player, String id, int ticks) {
        long now = player.level().getGameTime();
        Map<String, Long> own = LAST.computeIfAbsent(player.getUUID(), ignored -> new HashMap<>());
        Long before = own.get(id);
        if (before != null && now - before < ticks) { return true; }
        own.put(id, now);
        return false;
    }
}
