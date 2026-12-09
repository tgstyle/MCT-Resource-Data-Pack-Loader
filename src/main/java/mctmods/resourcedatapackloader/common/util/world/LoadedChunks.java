package mctmods.resourcedatapackloader.common.util.world;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.server.level.ChunkHolder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.LevelChunk;

public final class LoadedChunks {
    private LoadedChunks() {}

    public static List<LevelChunk> in(ServerLevel level) {
        List<LevelChunk> found = new ArrayList<>();
        for (ChunkHolder holder : level.getChunkSource().chunkMap.visibleChunkMap.values()) {
            LevelChunk chunk = level.getChunkSource().getChunkNow(holder.getPos().x(), holder.getPos().z());
            if (chunk != null) { found.add(chunk); }
        }
        return found;
    }
}
