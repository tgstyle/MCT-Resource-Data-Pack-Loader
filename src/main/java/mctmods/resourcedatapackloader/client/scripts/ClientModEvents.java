package mctmods.resourcedatapackloader.client.scripts;

import mctmods.resourcedatapackloader.client.events.ClientActions;
import mctmods.resourcedatapackloader.client.events.ClientEventRunner;
import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.common.clientevents.ClientEvents;
import mctmods.resourcedatapackloader.common.scripts.ModEventTable;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventBus;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ClientModEvents {
    public static final String EVENT = "event";
    private static final ModEventTable<ClientEventDef> TABLE = new ModEventTable<>(ClientEventDef.CLIENT_EVENT);
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Set<Class<?>> RUNNING = new HashSet<>();

    private ClientModEvents() {}

    public static void register() {
        for (ScriptEventBus bus : ScriptEventBus.values()) { bus.bus.register(new Listener(bus)); }
    }

    private static void refresh() {
        if (!GENERATION.stale()) { return; }
        TABLE.clear();
        for (ClientEventDef def : ClientEvents.of(ClientEventDef.CLIENT_EVENT)) { TABLE.accept(new ResourceLocation(def.id), def.className, def.busName, def.subclasses, def); }
    }

    public static final class Listener {
        private final ScriptEventBus bus;

        private Listener(ScriptEventBus bus) { this.bus = bus; }

        @SubscribeEvent(priority = EventPriority.HIGHEST) public void onHighest(Event event) { hear(EventPriority.HIGHEST, event); }

        @SubscribeEvent(priority = EventPriority.HIGH) public void onHigh(Event event) { hear(EventPriority.HIGH, event); }

        @SubscribeEvent(priority = EventPriority.NORMAL) public void onNormal(Event event) { hear(EventPriority.NORMAL, event); }

        @SubscribeEvent(priority = EventPriority.LOW) public void onLow(Event event) { hear(EventPriority.LOW, event); }

        @SubscribeEvent(priority = EventPriority.LOWEST) public void onLowest(Event event) { hear(EventPriority.LOWEST, event); }

        private void hear(EventPriority priority, Event event) {
            Minecraft game = Minecraft.getMinecraft();
            if (!game.isCallingFromMinecraftThread()) { return; }
            refresh();
            if (TABLE.empty(bus)) { return; }
            List<ClientEventDef> entries = new ArrayList<>();
            for (ClientEventDef entry : TABLE.resolve(bus, event.getClass())) {
                if (entry.priority == priority) { entries.add(entry); }
            }
            if (!entries.isEmpty()) { fire(game, entries, event); }
        }
    }

    private static void fire(Minecraft game, List<ClientEventDef> entries, Event event) {
        EntityPlayer player = game.player;
        if (player == null || !RUNNING.add(event.getClass())) { return; }
        try {
            long time = player.world.getTotalWorldTime();
            boolean cancelled = false;
            for (ClientEventDef entry : entries) {
                if (!entry.due(time) || !ClientEventRunner.passes(entry, player, player.getPosition(), null, ItemStack.EMPTY)) { continue; }
                if (ScriptEngine.CANCEL.equals(ClientScripts.run(entry, player, Collections.singletonMap(EVENT, event)))) { cancelled = true; }
                else { ClientActions.run(entry); }
            }
            if (cancelled && event.isCancelable()) { event.setCanceled(true); }
        } finally { RUNNING.remove(event.getClass()); }
    }
}
