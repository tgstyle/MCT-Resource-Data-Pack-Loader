package mctmods.resourcedatapackloader.common.fireworks;

import mctmods.resourcedatapackloader.common.blocks.LineDispense;

import net.minecraft.world.item.Item;

public final class FireworkDispensing {
    private FireworkDispensing() {}

    public static void register() {
        for (Item item : ContentFireworks.dispensing().keySet()) { LineDispense.launch(item); }
    }
}
