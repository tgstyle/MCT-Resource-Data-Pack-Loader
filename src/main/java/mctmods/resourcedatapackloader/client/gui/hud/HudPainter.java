package mctmods.resourcedatapackloader.client.gui.hud;

import mctmods.resourcedatapackloader.client.scripts.ClientScripts;
import mctmods.resourcedatapackloader.client.util.Draw;
import mctmods.resourcedatapackloader.common.hud.HudDef;
import mctmods.resourcedatapackloader.common.hud.HudPart;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.core.util.math.Colors;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT) public final class HudPainter {
    private static final int GAP = 2;
    private static final int OPAQUE = 0xFF;
    private static final int BACK_ALPHA = 0xC0;

    private HudPainter() {}

    public static void draw(HudDef def, int screenWidth, int screenHeight) {
        FontRenderer font = Minecraft.getMinecraft().fontRenderer;
        DataReader reader = HudBuiltins.over(DataReader.client(), screenWidth, screenHeight);
        int count = def.parts.size();
        int[] widths = new int[count];
        int total = 0;
        int row = 0;
        int flowing = 0;
        for (int at = 0; at < count; at++) {
            HudPart part = def.parts.get(at);
            widths[at] = widthOf(part, font, reader);
            row = Math.max(row, heightOf(part, font));
            if (part.flows()) {
                total += widths[at];
                flowing++;
            }
        }
        total += GAP * Math.max(0, flowing - 1);
        int cursor = baseX(def.anchor, screenWidth, total) + def.offsetX;
        int top = baseY(def.anchor, screenHeight, row) + def.offsetY;
        for (int at = 0; at < count; at++) {
            HudPart part = def.parts.get(at);
            if (HudPart.SCRIPT.equals(part.type)) { ClientScripts.draw(part.script, def.id + "#" + at, screenWidth, screenHeight); }
            else { paint(part, cursor + part.x, top + (row - heightOf(part, font)) / 2 + part.y, widths[at], reader, font); }
            if (part.flows()) { cursor += widths[at] + GAP; }
        }
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private static int widthOf(HudPart part, FontRenderer font, DataReader reader) { return HudPart.TEXT.equals(part.type) ? font.getStringWidth(part.text.text(reader)) : part.width; }

    private static int heightOf(HudPart part, FontRenderer font) { return HudPart.TEXT.equals(part.type) ? font.FONT_HEIGHT : HudPart.LINE.equals(part.type) ? 0 : part.height; }

    private static int baseX(String anchor, int width, int own) {
        if (anchor.endsWith("left")) { return 0; }
        return anchor.endsWith("right") ? width - own : (width - own) / 2;
    }

    private static int baseY(String anchor, int height, int own) {
        if (anchor.startsWith("top")) { return 0; }
        return anchor.startsWith("bottom") ? height - own : (height - own) / 2;
    }

    private static void paint(HudPart part, int x, int y, int width, DataReader reader, FontRenderer font) {
        switch (part.type) {
            case HudPart.TEXT: {
                text(font, part.text.text(reader), x, y, part.color);
                break;
            }
            case HudPart.ICON: {
                if (part.texture != null) { blit(part, x, y, width); }
                break;
            }
            case HudPart.BAR: {
                double max = part.max.number(reader);
                bar(x, y, width, part.height, max <= 0.0D ? 0.0D : part.value.number(reader) / max, part.color, part.back);
                break;
            }
            case HudPart.ITEM: {
                item(part.stack, x, y);
                break;
            }
            case HudPart.RECTANGLE: {
                if (part.texture != null) { blit(part, x, y, width); }
                else { rect(x, y, width, part.height, part.color, part.alpha); }
                break;
            }
            case HudPart.GRADIENT: {
                gradient(part, x, y, width);
                break;
            }
            default: {
                line(part, x, y);
                break;
            }
        }
    }

    public static void text(FontRenderer font, String text, int x, int y, int rgb) { font.drawStringWithShadow(text, x, y, Colors.withAlpha(rgb, OPAQUE)); }

    public static void bar(int x, int y, int width, int height, double ratio, int color, int back) {
        double clamped = MathHelper.clamp(ratio, 0.0D, 1.0D);
        Gui.drawRect(x, y, x + width, y + height, Colors.withAlpha(back, BACK_ALPHA));
        Gui.drawRect(x + 1, y + 1, x + 1 + (int) Math.round((width - 2) * clamped), y + height - 1, Colors.withAlpha(color, OPAQUE));
    }

    public static void item(ItemStack stack, int x, int y) {
        RenderHelper.enableGUIStandardItemLighting();
        Minecraft.getMinecraft().getRenderItem().renderItemAndEffectIntoGUI(stack, x, y);
        RenderHelper.disableStandardItemLighting();
    }

    public static void rect(int x, int y, int width, int height, int rgb, float alpha) { Gui.drawRect(x, y, x + width, y + height, Colors.withAlpha(rgb, alpha)); }

    public static void blit(ResourceLocation texture, int x, int y, int width, int height, float alpha) {
        GlStateManager.enableBlend();
        Draw.blit(texture, x, y, width, height, alpha);
        GlStateManager.disableBlend();
    }

    private static void blit(HudPart part, int x, int y, int width) { blit(part.texture, x, y, width, part.height, part.alpha); }

    private static void gradient(HudPart part, int x, int y, int width) {
        GlStateManager.disableTexture2D();
        GlStateManager.enableBlend();
        GlStateManager.disableAlpha();
        GlStateManager.shadeModel(GL11.GL_SMOOTH);
        BufferBuilder buffer = Draw.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_COLOR);
        int right = x + width;
        int bottom = y + part.height;
        int topRight = part.horizontal ? part.to : part.from;
        int bottomLeft = part.horizontal ? part.from : part.to;
        vertex(buffer, right, y, topRight, part.alpha);
        vertex(buffer, x, y, part.from, part.alpha);
        vertex(buffer, x, bottom, bottomLeft, part.alpha);
        vertex(buffer, right, bottom, part.to, part.alpha);
        Tessellator.getInstance().draw();
        GlStateManager.shadeModel(GL11.GL_FLAT);
        GlStateManager.disableBlend();
        GlStateManager.enableAlpha();
        GlStateManager.enableTexture2D();
    }

    private static void line(HudPart part, int x, int y) {
        GlStateManager.disableTexture2D();
        GlStateManager.enableBlend();
        GlStateManager.glLineWidth(Math.max(1, part.width));
        BufferBuilder buffer = Draw.begin(GL11.GL_LINES, DefaultVertexFormats.POSITION_COLOR);
        vertex(buffer, x, y, part.color, part.alpha);
        vertex(buffer, x + part.toX, y + part.toY, part.color, part.alpha);
        Tessellator.getInstance().draw();
        GlStateManager.glLineWidth(1.0F);
        GlStateManager.disableBlend();
        GlStateManager.enableTexture2D();
    }

    private static void vertex(BufferBuilder buffer, int x, int y, int rgb, float alpha) { buffer.pos(x, y, 0.0D).color(Colors.redF(rgb), Colors.greenF(rgb), Colors.blueF(rgb), alpha).endVertex(); }
}
