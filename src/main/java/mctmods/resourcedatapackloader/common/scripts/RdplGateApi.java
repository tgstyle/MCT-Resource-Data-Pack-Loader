package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.gates.ContentGates;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;

import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;

public final class RdplGateApi {
    private final GateDef def;
    @Nullable private final EntityPlayer player;

    public RdplGateApi(GateDef def, @Nullable EntityPlayer player) {
        this.def = def;
        this.player = player;
    }

    public boolean open() { return player != null && !ContentGates.bars(player, def); }

    public boolean grant(EntityPlayer who) { return ContentGates.unlock(who, def, false); }

    public void revoke(EntityPlayer who) { ContentGates.lock(who, def); }
}
