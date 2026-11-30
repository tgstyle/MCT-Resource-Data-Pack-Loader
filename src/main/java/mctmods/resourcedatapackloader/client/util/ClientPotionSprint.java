package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.common.potions.PotionBehaviors;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Input;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;

public final class ClientPotionSprint {
    private ClientPotionSprint() {}

    public static void onInput(MovementInputUpdateEvent event) {
        if (!PotionBehaviors.blocksSprint(event.getEntity())) { return; }
        Input keys = event.getInput().keyPresses;
        event.getInput().keyPresses = new Input(keys.forward(), keys.backward(), keys.left(), keys.right(), keys.jump(), keys.shift(), false);
        Minecraft.getInstance().options.keySprint.setDown(false);
        event.getEntity().setSprinting(false);
    }
}
