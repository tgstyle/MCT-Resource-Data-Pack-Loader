package mctmods.resourcedatapackloader.common.util;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;

public final class ItemUseOnce {
    private static final Map<UUID, long[]> CLICKS = PlayerLogout.track(new HashMap<>());

    private ItemUseOnce() {}

    public static void blockClicked(Player player, InteractionHand hand) {
        CLICKS.computeIfAbsent(player.getUUID(), id -> new long[] {-1L, -1L})[hand.ordinal()] = player.level().getGameTime();
    }

    public static boolean followsBlockClick(Player player, InteractionHand hand) {
        long[] ticks = CLICKS.get(player.getUUID());
        return ticks != null && ticks[hand.ordinal()] == player.level().getGameTime();
    }
}
