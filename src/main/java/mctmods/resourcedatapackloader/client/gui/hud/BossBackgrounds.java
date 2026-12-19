package mctmods.resourcedatapackloader.client.gui.hud;

import mctmods.resourcedatapackloader.client.util.LineGui;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.core.network.BossBackgroundMessage;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;

public final class BossBackgrounds {
    private static final int BAR_WIDTH = 182;
    private static final Map<UUID, Held> BACKGROUNDS = new HashMap<>();

    private BossBackgrounds() {}

    private record Held(Identifier texture, int width, int height, int x, int y) {}

    public static void set(BossBackgroundMessage message) {
        @Nullable Identifier texture = message.texture().isEmpty() ? null : ContentParser.location(message.texture());
        if (texture == null) { BACKGROUNDS.remove(message.bar()); }
        else { BACKGROUNDS.put(message.bar(), new Held(texture, message.width(), message.height(), message.x(), message.y())); }
    }

    public static void reset() { BACKGROUNDS.clear(); }

    public static void onBar(GuiGraphicsExtractor graphics, UUID bar, int x, int y, int increment) {
        Held held = BACKGROUNDS.get(bar);
        if (held == null) { return; }
        int width = held.width > 0 ? held.width : BAR_WIDTH;
        int height = held.height > 0 ? held.height : increment;
        graphics.blit(LineGui.TEXTURED, held.texture, x + held.x, y - Minecraft.getInstance().font.lineHeight + held.y, 0.0F, 0.0F, width, height, width, height, ARGB.white(1.0F));
    }
}
