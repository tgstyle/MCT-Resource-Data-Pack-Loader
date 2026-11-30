package mctmods.resourcedatapackloader.common.syncdata;

import javax.annotation.Nullable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public interface DataReader {
    @Nullable SyncValue get(String name);

    default boolean known() { return true; }

    static DataReader server(Player player) { return name -> SyncData.read(player, name); }

    static DataReader world(Level level) { return name -> SyncData.readWorld(level, name); }

    static DataReader client() { return SyncMirror.reader(); }
}
