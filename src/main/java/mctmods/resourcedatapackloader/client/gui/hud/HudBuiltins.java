package mctmods.resourcedatapackloader.client.gui.hud;

import mctmods.resourcedatapackloader.client.util.ClientCompat;
import mctmods.resourcedatapackloader.client.util.ClientFacts;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.common.syncdata.SyncValue;

import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;

public final class HudBuiltins implements DataReader {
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
        return switch (name) {
            case "screen_width" -> SyncValue.number(width);
            case "screen_height" -> SyncValue.number(height);
            case "mouse_x" -> SyncValue.number(mouseX());
            case "mouse_y" -> SyncValue.number(mouseY());
            case "weight" -> SyncValue.number(ClientFacts.weight());
            case "weight_max" -> SyncValue.number(ClientFacts.weightMax());
            case "season" -> SyncValue.text(ClientFacts.season());
            case "day" -> SyncValue.number(ClientFacts.day());
            case "hunger" -> SyncValue.number(ClientFacts.hunger());
            default -> base.known() ? base.get(name) : null;
        };
    }

    private int mouseX() {
        Minecraft game = Minecraft.getInstance();
        return ClientCompat.screen(game) == null ? width / 2 : (int) game.mouseHandler.getScaledXPos(game.getWindow());
    }

    private int mouseY() {
        Minecraft game = Minecraft.getInstance();
        return ClientCompat.screen(game) == null ? height / 2 : (int) game.mouseHandler.getScaledYPos(game.getWindow());
    }
}
