package mctmods.resourcedatapackloader.client.gui.hud;

import mctmods.resourcedatapackloader.client.scripts.ClientScripts;
import mctmods.resourcedatapackloader.client.util.LineGui;
import mctmods.resourcedatapackloader.common.hud.HudDef;
import mctmods.resourcedatapackloader.common.hud.HudPart;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.core.util.math.Colors;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;

public final class HudPainter {
    private static final int GAP = 2;
    private static final int OPAQUE = 0xFF;
    private static final int BACK_ALPHA = 0xC0;

    private HudPainter() {}

    public static void draw(GuiGraphicsExtractor graphics, HudDef def, int screenWidth, int screenHeight) {
        Font font = Minecraft.getInstance().font;
        DataReader reader = HudBuiltins.over(DataReader.client(), screenWidth, screenHeight);
        int count = def.parts().size();
        int[] widths = new int[count];
        int total = 0;
        int row = 0;
        int flowing = 0;
        for (int at = 0; at < count; at++) {
            HudPart part = def.parts().get(at);
            widths[at] = widthOf(part, font, reader);
            row = Math.max(row, heightOf(part, font));
            if (part.flows()) {
                total += widths[at];
                flowing++;
            }
        }
        total += GAP * Math.max(0, flowing - 1);
        int cursor = baseX(def.anchor(), screenWidth, total) + def.offsetX();
        int top = baseY(def.anchor(), screenHeight, row) + def.offsetY();
        for (int at = 0; at < count; at++) {
            HudPart part = def.parts().get(at);
            if (HudPart.SCRIPT.equals(part.type)) { ClientScripts.draw(graphics, part.script, def.id() + "#" + at, screenWidth, screenHeight); }
            else { paint(graphics, part, cursor + part.x, top + (row - heightOf(part, font)) / 2 + part.y, widths[at], reader, font); }
            if (part.flows()) { cursor += widths[at] + GAP; }
        }
    }

    private static int widthOf(HudPart part, Font font, DataReader reader) { return HudPart.TEXT.equals(part.type) ? font.width(part.text.text(reader)) : part.width; }

    private static int heightOf(HudPart part, Font font) { return HudPart.TEXT.equals(part.type) ? font.lineHeight : HudPart.LINE.equals(part.type) ? 0 : part.height; }

    private static int baseX(String anchor, int width, int own) {
        if (anchor.endsWith("left")) { return 0; }
        return anchor.endsWith("right") ? width - own : (width - own) / 2;
    }

    private static int baseY(String anchor, int height, int own) {
        if (anchor.startsWith("top")) { return 0; }
        return anchor.startsWith("bottom") ? height - own : (height - own) / 2;
    }

    private static void paint(GuiGraphicsExtractor graphics, HudPart part, int x, int y, int width, DataReader reader, Font font) {
        switch (part.type) {
            case HudPart.TEXT -> text(graphics, font, part.text.text(reader), x, y, part.color);
            case HudPart.ICON -> {
                if (part.texture != null) { blit(graphics, part.texture, x, y, width, part.height, part.alpha); }
            }
            case HudPart.BAR -> {
                double max = part.max.number(reader);
                bar(graphics, x, y, width, part.height, max <= 0.0D ? 0.0D : part.value.number(reader) / max, part.color, part.back);
            }
            case HudPart.ITEM -> item(graphics, part.stack, x, y);
            case HudPart.RECTANGLE -> {
                if (part.texture != null) { blit(graphics, part.texture, x, y, width, part.height, part.alpha); }
                else { rect(graphics, x, y, width, part.height, part.color, part.alpha); }
            }
            case HudPart.GRADIENT -> gradient(graphics, part, x, y, width);
            default -> line(graphics, part, x, y);
        }
    }

    public static void text(GuiGraphicsExtractor graphics, Font font, String text, int x, int y, int rgb) { graphics.text(font, text, x, y, Colors.withAlpha(rgb, OPAQUE), true); }

    public static void bar(GuiGraphicsExtractor graphics, int x, int y, int width, int height, double ratio, int color, int back) {
        double clamped = Math.clamp(ratio, 0.0D, 1.0D);
        graphics.fill(x, y, x + width, y + height, Colors.withAlpha(back, BACK_ALPHA));
        graphics.fill(x + 1, y + 1, x + 1 + (int) Math.round((width - 2) * clamped), y + height - 1, Colors.withAlpha(color, OPAQUE));
    }

    public static void item(GuiGraphicsExtractor graphics, ItemStack stack, int x, int y) { graphics.item(stack, x, y); }

    public static void rect(GuiGraphicsExtractor graphics, int x, int y, int width, int height, int rgb, float alpha) { graphics.fill(x, y, x + width, y + height, Colors.withAlpha(rgb, alpha)); }

    public static void blit(GuiGraphicsExtractor graphics, Identifier texture, int x, int y, int width, int height, float alpha) {
        graphics.blit(LineGui.TEXTURED, texture, x, y, 0.0F, 0.0F, width, height, width, height, ARGB.white(alpha));
    }

    private static void gradient(GuiGraphicsExtractor graphics, HudPart part, int x, int y, int width) {
        int from = Colors.withAlpha(part.from, part.alpha);
        int to = Colors.withAlpha(part.to, part.alpha);
        if (!part.horizontal) {
            graphics.fillGradient(x, y, x + width, y + part.height, from, to);
            return;
        }
        for (int column = 0; column < width; column++) {
            graphics.fill(x + column, y, x + column + 1, y + part.height, ARGB.srgbLerp(width < 2 ? 0.0F : column / (float) (width - 1), from, to));
        }
    }

    private static void line(GuiGraphicsExtractor graphics, HudPart part, int x, int y) {
        int thickness = Math.max(1, part.width);
        int argb = Colors.withAlpha(part.color, part.alpha);
        graphics.pose().pushMatrix();
        graphics.pose().translate(x, y);
        graphics.pose().rotate((float) Math.atan2(part.toY, part.toX));
        graphics.fill(0, -thickness / 2, Math.round(Mth.sqrt((float) (part.toX * part.toX + part.toY * part.toY))), thickness - thickness / 2, argb);
        graphics.pose().popMatrix();
    }
}
