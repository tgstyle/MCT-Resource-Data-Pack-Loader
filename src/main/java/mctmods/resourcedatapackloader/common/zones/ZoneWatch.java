package mctmods.resourcedatapackloader.common.zones;

import mctmods.resourcedatapackloader.common.pack.definitions.zones.ZoneDef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class ZoneWatch {
    private static final int STEP = 10;
    private static final Map<UUID, Set<String>> INSIDE = PlayerLogout.track(new HashMap<>());

    private ZoneWatch() {}

    @SubscribeEvent public static void onTick(TickEvent.PlayerTickEvent event) {
        EntityPlayer player = event.player;
        if (event.phase != TickEvent.Phase.END || player == null || player.world == null || player.world.isRemote || player.ticksExisted % STEP != 0) { return; }
        update(player);
    }

    @SubscribeEvent public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        EntityPlayer player = event.player;
        if (player != null && player.world != null && !player.world.isRemote) { update(player); }
    }

    private static void update(EntityPlayer player) {
        List<ZoneDef> hooked = ZoneRules.hooked(player.world);
        Set<String> before = INSIDE.get(player.getUniqueID());
        if (before == null && hooked.isEmpty()) { return; }
        Set<String> now = new HashSet<>();
        List<ZoneDef> entered = new ArrayList<>();
        for (ZoneDef zone : hooked) {
            if (!ZoneRules.holds(zone, player)) { continue; }
            now.add(zone.id);
            if (before == null || !before.contains(zone.id)) { entered.add(zone); }
        }
        INSIDE.put(player.getUniqueID(), now);
        for (ZoneDef zone : entered) {
            if (zone.hooks != null && zone.hooks.enter != null) { fire(zone.hooks.enter, zone, player); }
        }
        if (before == null) { return; }
        for (String id : before) {
            ZoneDef zone = now.contains(id) ? null : ZoneRules.find(id);
            if (zone != null && zone.hooks != null && zone.hooks.leave != null) { fire(zone.hooks.leave, zone, player); }
        }
    }

    public static void fire(RunSpec hook, ZoneDef zone, EntityPlayer player) {
        Map<String, Object> bindings = new HashMap<>();
        bindings.put(ScriptEvents.PLAYER, player);
        bindings.put("zone", zone.id);
        bindings.put(ScriptEvents.POS, player.getPosition());
        bindings.put("entering", zone.hooks != null && hook == zone.hooks.enter);
        hook.runAs(player, "Zone " + zone.id, bindings);
    }
}
