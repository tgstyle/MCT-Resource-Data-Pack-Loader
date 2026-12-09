package mctmods.resourcedatapackloader.common.util.ticks;

import mctmods.resourcedatapackloader.common.rubic.server.CubeProviderServer;
import mctmods.resourcedatapackloader.common.rubic.world.interfaces.IColumn;
import mctmods.resourcedatapackloader.common.rubic.world.interfaces.ICube;

import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraftforge.fml.common.FMLCommonHandler;

public final class TickCounts {
    private TickCounts() {}

    public static void recountLoaded() {
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server != null) { server.addScheduledTask(() -> recountWorlds(server)); }
    }

    private static void recountWorlds(MinecraftServer server) {
        for (WorldServer world : server.worlds) {
            boolean rubic = world.getChunkProvider() instanceof CubeProviderServer;
            for (Chunk chunk : world.getChunkProvider().getLoadedChunks()) {
                if (rubic) {
                    for (ICube cube : ((IColumn) chunk).getLoadedCubes()) { recount(cube.getStorage()); }
                }
                else {
                    for (ExtendedBlockStorage storage : chunk.getBlockStorageArray()) { recount(storage); }
                }
            }
        }
    }

    private static void recount(@Nullable ExtendedBlockStorage storage) {
        if (storage != null) { storage.recalculateRefCounts(); }
    }
}
