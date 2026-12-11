package mctmods.resourcedatapackloader.client.events;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.common.clientevents.ClientEvents;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.client.gui.components.debug.DebugScreenEntryList;
import net.minecraft.client.gui.components.debug.DebugScreenEntryStatus;
import net.minecraft.client.gui.components.debug.DebugScreenProfile;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import net.neoforged.neoforge.client.event.RegisterDebugEntriesEvent;

public final class DebugLines {
    private static boolean synced;

    private DebugLines() {}

    public static void onRegister(RegisterDebugEntriesEvent event) {
        Identifier id = ResourceDataPackLoader.id("client_events");
        event.register(id, DebugLines::display);
        event.includeInProfile(id, DebugScreenProfile.DEFAULT, DebugScreenEntryStatus.IN_OVERLAY);
    }

    public static void tick() {
        if (synced) { return; }
        synced = true;
        DebugScreenEntryList entries = Minecraft.getInstance().debugEntries;
        if (entries.isUsingProfile(DebugScreenProfile.DEFAULT)) { entries.loadProfile(DebugScreenProfile.DEFAULT); }
    }

    public static List<String> lines(boolean right) {
        List<String> lines = new ArrayList<>();
        Player player = Minecraft.getInstance().player;
        if (player == null) { return lines; }
        for (ClientEventDef def : ClientEvents.of(ClientEventDef.DEBUG_TEXT)) {
            if (def.right == right && ClientEventRunner.passes(def, player, player.blockPosition(), null)) { lines.add(def.lineValue.text(DataReader.client())); }
        }
        return lines;
    }

    private static void display(DebugScreenDisplayer displayer, @Nullable Level level, @Nullable LevelChunk clientChunk, @Nullable LevelChunk serverChunk) {
        lines(false).forEach(displayer::addLine);
        lines(true).forEach(displayer::addLine);
    }
}
