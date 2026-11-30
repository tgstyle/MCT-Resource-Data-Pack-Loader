package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.common.potions.PotionBehaviors;

import net.minecraft.client.Minecraft;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;

public final class ClientPotionSprint {
    private ClientPotionSprint() {}

    public static void onInput(MovementInputUpdateEvent event) {
        if (!PotionBehaviors.blocksSprint(event.getEntity())) { return; }
        Minecraft.getInstance().options.keySprint.setDown(false);
        event.getEntity().setSprinting(false);
    }
}
