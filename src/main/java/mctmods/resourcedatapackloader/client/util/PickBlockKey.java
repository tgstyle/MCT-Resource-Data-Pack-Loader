package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.core.network.RDPLNetwork;

import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.neoforge.client.event.InputEvent;

public class PickBlockKey {
    public static void onPick(InputEvent.InteractionKeyMappingTriggered event) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!event.isPickBlock() || minecraft.player == null || !minecraft.player.getAbilities().instabuild) { return; }
        if (minecraft.hitResult instanceof BlockHitResult hit && hit.getType() == HitResult.Type.BLOCK) { RDPLNetwork.pickBlock(hit.getBlockPos()); }
    }
}
