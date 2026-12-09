package mctmods.resourcedatapackloader.common.util.ticks;

import mctmods.resourcedatapackloader.common.util.world.LoadedChunks;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class TickCounts {
    private TickCounts() {}

    public static void recountLoaded() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server != null) { server.execute(() -> recountLevels(server)); }
    }

    private static void recountLevels(MinecraftServer server) {
        for (ServerLevel level : server.getAllLevels()) {
            for (LevelChunk chunk : LoadedChunks.in(level)) {
                for (LevelChunkSection section : chunk.getSections()) { section.recalcBlockCounts(); }
            }
        }
    }
}
