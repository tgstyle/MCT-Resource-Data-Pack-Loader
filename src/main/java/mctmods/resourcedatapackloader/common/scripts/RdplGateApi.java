package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.gates.ContentGates;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;

import javax.annotation.Nullable;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public final class RdplGateApi {
    private final GateDef def;
    @Nullable private final Player player;

    public RdplGateApi(GateDef def, @Nullable Player player) {
        this.def = def;
        this.player = player;
    }

    public boolean open() { return player instanceof ServerPlayer shown && !ContentGates.bars(shown, def); }

    public boolean grant(ServerPlayer who) { return ContentGates.unlock(who, def, false); }

    public void revoke(ServerPlayer who) { ContentGates.lock(who, def); }
}
