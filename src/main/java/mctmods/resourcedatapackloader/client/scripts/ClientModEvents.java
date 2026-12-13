package mctmods.resourcedatapackloader.client.scripts;

import mctmods.resourcedatapackloader.client.events.ClientActions;
import mctmods.resourcedatapackloader.client.events.ClientEventRunner;
import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.common.clientevents.ClientEvents;
import mctmods.resourcedatapackloader.common.scripts.ModEventTable;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.EventPriority;

public final class ClientModEvents {
    public static final String EVENT = "event";
    private static final ModEventTable<ClientEventDef> TABLE = new ModEventTable<>(ClientEventDef.CLIENT_EVENT, ClientModEvents::fire);
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Set<Class<?>> RUNNING = new HashSet<>();

    private ClientModEvents() {}

    public static void register() {
        MinecraftForge.EVENT_BUS.addListener(EventPriority.HIGHEST, false, TickEvent.ClientTickEvent.class, event -> { if (event.phase == TickEvent.Phase.START) { refresh(); } });
        MinecraftForge.EVENT_BUS.addListener(EventPriority.LOW, false, Event.class, TABLE::onAny);
    }

    private static void refresh() {
        if (!GENERATION.stale()) { return; }
        TABLE.clear();
        for (ClientEventDef def : ClientEvents.of(ClientEventDef.CLIENT_EVENT)) { TABLE.accept(ResourceLocation.parse(def.id), def.className, def.busName, def.subclasses, def); }
    }

    private static void fire(List<ClientEventDef> entries, Event event) {
        Minecraft game = Minecraft.getInstance();
        Player player = game.player;
        if (!game.isSameThread() || player == null || !RUNNING.add(event.getClass())) { return; }
        try {
            long time = player.level().getGameTime();
            boolean cancelled = false;
            for (ClientEventDef entry : entries) {
                if (!entry.due(time) || !ClientEventRunner.passes(entry, player, player.blockPosition(), null, ItemStack.EMPTY)) { continue; }
                if (ScriptEngine.CANCEL.equals(ClientScripts.run(entry, player, Collections.singletonMap(EVENT, event)))) { cancelled = true; }
                else { ClientActions.run(entry); }
            }
            if (cancelled && event.isCancelable()) { event.setCanceled(true); }
        } finally { RUNNING.remove(event.getClass()); }
    }
}
