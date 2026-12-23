package mctmods.resourcedatapackloader.client.gui.hud;

import mctmods.resourcedatapackloader.client.util.ClientFacts;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.common.syncdata.SyncValue;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Mouse;

import javax.annotation.Nullable;

@SideOnly(Side.CLIENT) public final class HudBuiltins implements DataReader {
    private final DataReader base;
    private final int width;
    private final int height;

    private HudBuiltins(DataReader base, int width, int height) {
        this.base = base;
        this.width = width;
        this.height = height;
    }

    public static DataReader over(DataReader base, int width, int height) { return new HudBuiltins(base, width, height); }

    @Override @Nullable public SyncValue get(String name) {
        switch (name) {
            case "screen_width": { return SyncValue.number(width); }
            case "screen_height": { return SyncValue.number(height); }
            case "mouse_x": { return SyncValue.number(mouseX()); }
            case "mouse_y": { return SyncValue.number(mouseY()); }
            case "weight": { return SyncValue.number(ClientFacts.weight()); }
            case "weight_max": { return SyncValue.number(ClientFacts.weightMax()); }
            case "season": { return SyncValue.text(ClientFacts.season()); }
            case "day": { return SyncValue.number(ClientFacts.day()); }
            case "hunger": { return SyncValue.number(ClientFacts.hunger()); }
            default: { return base.known() ? base.get(name) : null; }
        }
    }

    private int mouseX() { return Minecraft.getMinecraft().currentScreen == null ? width / 2 : Mouse.getX() * width / Minecraft.getMinecraft().displayWidth; }

    private int mouseY() { return Minecraft.getMinecraft().currentScreen == null ? height / 2 : height - Mouse.getY() * height / Minecraft.getMinecraft().displayHeight - 1; }
}
