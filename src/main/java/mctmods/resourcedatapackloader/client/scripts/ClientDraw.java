package mctmods.resourcedatapackloader.client.scripts;

import mctmods.resourcedatapackloader.client.gui.hud.HudPainter;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

public final class ClientDraw {
    private static final Identifier OWNER = Identifier.fromNamespaceAndPath("rdpl", "script");
    private static final Map<String, ItemStack> ITEMS = new HashMap<>();
    private final GuiGraphicsExtractor graphics;
    private boolean open = true;

    ClientDraw(GuiGraphicsExtractor graphics) { this.graphics = graphics; }

    static void forget() { ITEMS.clear(); }

    void close() { open = false; }

    private void check() {
        if (!open) { throw new IllegalStateException("draw is valid inside hud_draw only"); }
    }

    public void text(String text, int x, int y, String color) {
        check();
        HudPainter.text(graphics, Minecraft.getInstance().font, text, x, y, ContentParser.color(color, "draw.text"));
    }

    public void bar(int x, int y, int width, int height, double value, double max, String color, String back) {
        check();
        HudPainter.bar(graphics, x, y, width, height, max <= 0.0D ? 0.0D : value / max, ContentParser.color(color, "draw.bar"), ContentParser.color(back, "draw.bar"));
    }

    public void icon(String texture, int x, int y, int width, int height) {
        check();
        HudPainter.blit(graphics, Identifier.parse(texture), x, y, width, height, 1.0F);
    }

    public void item(String item, int x, int y) {
        check();
        HudPainter.item(graphics, ITEMS.computeIfAbsent(item, name -> ContentStacks.parse(OWNER, name, 1)), x, y);
    }

    public void rect(int x, int y, int width, int height, String color, double alpha) {
        check();
        HudPainter.rect(graphics, x, y, width, height, ContentParser.color(color, "draw.rect"), (float) alpha);
    }
}
