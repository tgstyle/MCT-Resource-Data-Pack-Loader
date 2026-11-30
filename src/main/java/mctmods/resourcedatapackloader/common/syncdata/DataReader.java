package mctmods.resourcedatapackloader.common.syncdata;

import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public interface DataReader {
    @Nullable SyncValue get(String name);

    default boolean known() { return true; }

    static DataReader server(EntityPlayer player) { return name -> SyncData.read(player, name); }

    static DataReader world(World world) { return name -> SyncData.readWorld(world, name); }

    static DataReader client() { return SyncMirror.reader(); }
}
