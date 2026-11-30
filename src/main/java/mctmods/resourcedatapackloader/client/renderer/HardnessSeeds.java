package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.common.hardness.ContentHardness;

import net.minecraft.client.Minecraft;

public final class HardnessSeeds {
    private HardnessSeeds() {}

    public static void environmentsChanged() {
        if (ContentHardness.environmentSeeded()) { Minecraft.getMinecraft().renderGlobal.loadRenderers(); }
    }
}
