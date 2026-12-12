package mctmods.resourcedatapackloader.client.events;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.common.clientevents.ClientEvents;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.debug.DebugScreenEntryList;
import net.minecraft.client.gui.components.debug.DebugScreenEntryStatus;
import net.minecraft.client.gui.components.debug.DebugScreenProfile;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.client.event.RegisterDebugEntriesEvent;

public final class DebugLines {
    private static final Identifier ID = ResourceDataPackLoader.id("client_events");
    private static boolean synced;

    private DebugLines() {}

    public static void onRegister(RegisterDebugEntriesEvent event) {
        event.register(ID, (_, _, _, _) -> {});
        event.includeInProfile(ID, DebugScreenProfile.DEFAULT, DebugScreenEntryStatus.IN_OVERLAY);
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
        if (player == null || !Minecraft.getInstance().debugEntries.isCurrentlyEnabled(ID)) { return lines; }
        for (ClientEventDef def : ClientEvents.of(ClientEventDef.DEBUG_TEXT)) {
            if (def.right == right && ClientEventRunner.passes(def, player, player.blockPosition(), null)) { lines.add(def.lineValue.text(DataReader.client())); }
        }
        return lines;
    }

    public static List<String> column(List<String> lines, boolean left, Collection<Identifier> visibleEntries) {
        if (!visibleEntries.contains(ID)) { return lines; }
        List<String> pack = lines(!left);
        if (pack.isEmpty()) { return lines; }
        if (!lines.isEmpty() && !lines.getLast().isEmpty()) { lines.add(""); }
        lines.addAll(pack);
        return lines;
    }
}
