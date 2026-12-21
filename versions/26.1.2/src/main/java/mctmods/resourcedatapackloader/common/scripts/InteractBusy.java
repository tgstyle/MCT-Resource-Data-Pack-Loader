package mctmods.resourcedatapackloader.common.scripts;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public final class InteractBusy {
    private static final Map<UUID, Long> BUSY = new HashMap<>();

    private InteractBusy() {}

    static boolean busyNow(Player player, ServerLevel level) {
        Long last = BUSY.get(player.getUUID());
        return last != null && last == level.getGameTime();
    }

    private static void busy(Player player) { if (player.level() instanceof ServerLevel level) { BUSY.put(player.getUUID(), level.getGameTime()); } }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true) public static void onAttack(AttackEntityEvent event) { busy(event.getEntity()); }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true) public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) { busy(event.getEntity()); }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true) public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) { busy(event.getEntity()); }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true) public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) { busy(event.getEntity()); }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true) public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) { busy(event.getEntity()); }

    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true) public static void onEntityInteractSpecific(PlayerInteractEvent.EntityInteractSpecific event) { busy(event.getEntity()); }

    @SubscribeEvent public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) { BUSY.remove(event.getEntity().getUUID()); }
}
