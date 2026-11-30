package mctmods.resourcedatapackloader.common.gates;

import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;

public final class RocketFlights {
    private RocketFlights() {}

    public static boolean refuses(Entity rocket, int to) {
        List<EntityPlayerMP> riders = riders(rocket);
        if (riders.isEmpty() && ContentGates.refusesUnmanned(rocket.world, to)) { return true; }
        for (EntityPlayerMP rider : riders) {
            if (ContentGates.barsDimension(rider, to)) { return true; }
        }
        return false;
    }

    public static boolean launches(Entity rocket, int to) {
        if (rocket.world.isRemote) { return true; }
        List<EntityPlayerMP> riders = riders(rocket);
        if (ScriptEventHandlers.rocketLaunch(rocket, riders.isEmpty() ? null : riders.get(0), to)) { return false; }
        CardEvents.rocket(CardRule.ROCKET_LAUNCH, rocket, riders);
        return true;
    }

    public static void mapLaunch(Entity rocket, EntityPlayerMP player) {
        ScriptEventHandlers.rocketLaunch(rocket, player, rocket.world.provider.getDimension());
        CardEvents.rocket(CardRule.ROCKET_LAUNCH, rocket, riders(rocket));
    }

    public static void landed(Entity rocket) {
        if (rocket.world.isRemote) { return; }
        List<EntityPlayerMP> riders = riders(rocket);
        ScriptEventHandlers.rocketLand(rocket, riders.isEmpty() ? null : riders.get(0));
        CardEvents.rocket(CardRule.ROCKET_LAND, rocket, riders);
    }

    private static List<EntityPlayerMP> riders(Entity rocket) {
        List<EntityPlayerMP> riders = new ArrayList<>();
        for (Entity passenger : rocket.getPassengers()) {
            if (passenger instanceof EntityPlayerMP) { riders.add((EntityPlayerMP) passenger); }
        }
        return riders;
    }
}
