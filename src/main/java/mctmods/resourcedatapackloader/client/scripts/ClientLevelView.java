package mctmods.resourcedatapackloader.client.scripts;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public final class ClientLevelView {
    private final ClientLevel level;

    ClientLevelView(ClientLevel level) { this.level = level; }

    public String getDimension() { return level.dimension().identifier().toString(); }

    public long getTime() { return level.getGameTime(); }

    public BlockState getBlockState(int x, int y, int z) { return level.getBlockState(new BlockPos(x, y, z)); }

    public BlockState getBlockState(BlockPos pos) { return level.getBlockState(pos); }

    public String getBiome(int x, int y, int z) { return level.getBiome(new BlockPos(x, y, z)).unwrapKey().map(key -> key.identifier().toString()).orElse("null"); }
}
