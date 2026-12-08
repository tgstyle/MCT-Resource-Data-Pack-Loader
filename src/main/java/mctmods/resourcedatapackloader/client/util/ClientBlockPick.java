package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.core.network.RDPLNetwork;

import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.client.event.InputEvent;

public final class ClientBlockPick {
    private ClientBlockPick() {}

    public static void onInput(InputEvent.InteractionKeyMappingTriggered event) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!event.isPickBlock() || minecraft.player == null || !minecraft.player.getAbilities().instabuild || !(minecraft.hitResult instanceof BlockHitResult hit)) { return; }
        RDPLNetwork.pickBlock(hit.getBlockPos());
    }
}
