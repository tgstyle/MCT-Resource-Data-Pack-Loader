package mctmods.resourcedatapackloader.client.events;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.components.debug.DebugColumn;
import net.minecraft.client.gui.components.debug.DebugGroup;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.client.gui.components.debug.DebugScreenEntryList;
import net.minecraft.client.gui.components.debug.DebugScreenEntryStatus;
import net.minecraft.client.gui.components.debug.DebugScreenProfile;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.AppendDebugScreenProfilesEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

public final class DebugLines {
    private static final DeferredRegister<DebugScreenEntry> ENTRIES = DeferredRegister.create(ClientRegistries.DEBUG_SCREEN_ENTRY, ResourceDataPackLoader.MOD_ID);
    private static final ResourceKey<DebugScreenEntry> ID = ResourceKey.create(ClientRegistries.DEBUG_SCREEN_ENTRY, ResourceDataPackLoader.id("client_events"));
    private static final DebugGroup LEFT = DebugGroup.Builder.titleless().withPreferredColumn(DebugColumn.Side.LEFT).build();
    private static final DebugGroup RIGHT = DebugGroup.Builder.titleless().withPreferredColumn(DebugColumn.Side.RIGHT).build();
    private static boolean synced;

    private DebugLines() {}

    public static void register(IEventBus modBus) {
        ENTRIES.register("client_events", PackEntry::new);
        ENTRIES.register(modBus);
        modBus.addListener(DebugLines::onRegister);
    }

    public static void onRegister(AppendDebugScreenProfilesEvent event) { event.includeInProfile(ID, DebugScreenProfile.DEFAULT, DebugScreenEntryStatus.IN_OVERLAY); }

    public static void tick() {
        if (synced) { return; }
        synced = true;
        DebugScreenEntryList entries = Minecraft.getInstance().debugEntries;
        if (entries.isUsingProfile(DebugScreenProfile.DEFAULT)) { entries.loadProfile(DebugScreenProfile.DEFAULT); }
    }

    public static List<String> lines(boolean right) {
        Player player = Minecraft.getInstance().player;
        if (player == null || !Minecraft.getInstance().debugEntries.isCurrentlyEnabled(ID)) { return new ArrayList<>(); }
        return ClientEventRunner.debugText(player, right);
    }

    @NullMarked private static final class PackEntry implements DebugScreenEntry {
        @Override public void display(DebugScreenDisplayer displayer, @Nullable Level level, @Nullable LevelChunk clientChunk, @Nullable LevelChunk serverChunk) {
            Player player = Minecraft.getInstance().player;
            if (player == null) { return; }
            List<String> left = ClientEventRunner.debugText(player, false);
            if (!left.isEmpty()) { displayer.addToGroup(LEFT, left); }
            List<String> right = ClientEventRunner.debugText(player, true);
            if (!right.isEmpty()) { displayer.addToGroup(RIGHT, right); }
        }

        @Override public boolean isAllowed(boolean reducedDebugInfo) { return true; }
    }
}
