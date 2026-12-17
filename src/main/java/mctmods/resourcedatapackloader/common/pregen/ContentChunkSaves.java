package mctmods.resourcedatapackloader.common.pregen;

import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.util.world.ChunkSaves;
import mctmods.resourcedatapackloader.core.util.Summary;

import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class ContentChunkSaves {
    private static volatile int waiting;
    private static volatile int mark = -1;

    private ContentChunkSaves() {}

    public static void reload() { mark = -1; }

    public static boolean hurry() {
        int limit = mark;
        return limit > 0 && waiting >= limit;
    }

    @SubscribeEvent public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) { return; }
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null) { return; }
        if (mark < 0) {
            mark = Math.max(0, ContentControl.number(ContentControl.CHUNKS, ContentControl.HURRY_WRITES_ABOVE, 100));
            if (mark > 0) { Summary.info("chunks.hurry", "Writing chunks out without pausing whenever more than " + mark + " are waiting"); }
        }
        waiting = ChunkSaves.pending(server);
    }
}
