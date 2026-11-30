package mctmods.resourcedatapackloader.common.util;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumHand;

public final class ItemUseOnce {
    private static final Map<UUID, long[]> CLICKS = PlayerLogout.track(new HashMap<>());

    private ItemUseOnce() {}

    public static void blockClicked(EntityPlayer player, EnumHand hand) {
        CLICKS.computeIfAbsent(player.getUniqueID(), id -> new long[] {-1L, -1L})[hand.ordinal()] = player.world.getTotalWorldTime();
    }

    public static boolean followsBlockClick(EntityPlayer player, EnumHand hand) {
        long[] ticks = CLICKS.get(player.getUniqueID());
        return ticks != null && ticks[hand.ordinal()] == player.world.getTotalWorldTime();
    }
}
