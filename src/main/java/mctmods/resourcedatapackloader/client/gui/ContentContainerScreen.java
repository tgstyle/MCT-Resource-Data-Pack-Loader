package mctmods.resourcedatapackloader.client.gui;

import mctmods.resourcedatapackloader.common.gui.ContentContainerMenu;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;

import javax.annotation.Nonnull;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public final class ContentContainerScreen extends BackdropContainerScreen<ContentContainerMenu> {
    private static final ResourceLocation SHEET = ResourceLocation.withDefaultNamespace("textures/gui/container/generic_54.png");
    static final int EDGE = 7;
    static final int HEADER = 17;
    private static final int CELL = ContentContainerMenu.SLOT;
    private static final int FOOT = 96;
    private static final int FOOT_SOURCE = 126;
    private static final int RIGHT_SOURCE = 169;
    private static final int SILL = 3;
    private static final int SILL_SOURCE = FOOT_SOURCE + FOOT - SILL;
    private static final int PLAYER_WIDE = 162;
    private static final int PLAIN_X = 8;
    private static final int PLAIN_Y = 5;
    private static final int PLAIN_WIDE = 16;
    private static final int PLAIN_TALL = 10;
    private static final String RENAME_LABEL = "Aa";
    private static final String ELLIPSIS = "...";
    private static final int TITLE_TEXT = 0x404040;
    private final ContainerDef def;

    public ContentContainerScreen(ContentContainerMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.def = menu.def();
        this.imageWidth = def.guiTexture() != null ? def.guiWidth() : ContentContainerMenu.width(def);
        this.imageHeight = def.guiTexture() != null ? def.guiHeight() : ContentContainerMenu.height(def);
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override protected void init() {
        super.init();
        if (!def.carry().rename()) { return; }
        addRenderableWidget(Button.builder(Component.literal(RENAME_LABEL), button -> renaming()).bounds(leftPos + imageWidth - 24, topPos + 3, 16, 12).tooltip(Tooltip.create(Component.translatable("rdpl.container.rename"))).build());
    }

    private void renaming() {
        if (minecraft != null) { minecraft.setScreen(new RenamePouchScreen(this, menu.opened())); }
    }

    private int titleWidth() { return imageWidth - 16 - (def.carry().rename() ? 18 : 0); }

    @Override public void render(@Nonnull GuiGraphics graphics, int mouseX, int mouseY, float partial) {
        super.render(graphics, mouseX, mouseY, partial);
        if (font.width(title) > titleWidth() && mouseX >= leftPos + titleLabelX && mouseX < leftPos + titleLabelX + titleWidth() && mouseY >= topPos + titleLabelY && mouseY < topPos + titleLabelY + font.lineHeight) { graphics.renderTooltip(font, title, mouseX, mouseY); }
    }

    @Override protected void renderLabels(@Nonnull GuiGraphics graphics, int mouseX, int mouseY) {
        Component shown = font.width(title) > titleWidth() ? Component.literal(font.plainSubstrByWidth(title.getString(), titleWidth() - font.width(ELLIPSIS)) + ELLIPSIS) : title;
        graphics.drawString(font, shown, titleLabelX, titleLabelY, TITLE_TEXT, false);
        graphics.drawString(font, playerInventoryTitle, inventoryLabelX, inventoryLabelY, TITLE_TEXT, false);
    }

    @Override protected void renderBg(@Nonnull GuiGraphics graphics, float partial, int mouseX, int mouseY) {
        ResourceLocation own = def.guiTexture();
        if (own != null) {
            graphics.blit(own, leftPos, topPos, 0, 0, imageWidth, imageHeight);
            return;
        }
        frame(graphics, leftPos, topPos, imageWidth, def.rows(), def.columns());
    }

    public static void frame(GuiGraphics graphics, int left, int top, int wide, int rows, int columns) { frame(graphics, left, top, wide, rows, columns, rows); }

    public static void frame(GuiGraphics graphics, int left, int top, int wide, int rows, int columns, int cellRows) {
        head(graphics, left, top, wide);
        for (int row = 0; row < rows; row++) { band(graphics, left, top + HEADER + row * CELL, wide, row < cellRows ? columns : 0); }
        foot(graphics, left, top + HEADER + rows * CELL, wide);
    }

    private static void head(GuiGraphics graphics, int left, int y, int wide) {
        graphics.blit(SHEET, left, y, 0, 0, EDGE, HEADER);
        tile(graphics, left + EDGE, y, wide - EDGE - EDGE, HEADER, EDGE, 0, CELL, HEADER);
        graphics.blit(SHEET, left + wide - EDGE, y, RIGHT_SOURCE, 0, EDGE, HEADER);
    }

    private static void band(GuiGraphics graphics, int left, int y, int wide, int columns) {
        int cells = columns * CELL;
        int start = (wide - cells) / 2;
        graphics.blit(SHEET, left, y, 0, HEADER, EDGE, CELL);
        plain(graphics, left + EDGE, y, start - EDGE, CELL);
        for (int column = 0; column < columns; column++) { graphics.blit(SHEET, left + start + column * CELL, y, EDGE, HEADER, CELL, CELL); }
        plain(graphics, left + start + cells, y, wide - EDGE - start - cells, CELL);
        graphics.blit(SHEET, left + wide - EDGE, y, RIGHT_SOURCE, HEADER, EDGE, CELL);
    }

    private static void foot(GuiGraphics graphics, int left, int y, int wide) {
        plain(graphics, left + EDGE, y, wide - EDGE - EDGE, FOOT);
        sill(graphics, left, y + FOOT - SILL, wide);
        graphics.blit(SHEET, left, y, 0, FOOT_SOURCE, EDGE, FOOT);
        graphics.blit(SHEET, left + wide - EDGE, y, RIGHT_SOURCE, FOOT_SOURCE, EDGE, FOOT);
        graphics.blit(SHEET, left + (wide - PLAYER_WIDE) / 2, y, EDGE, FOOT_SOURCE, PLAYER_WIDE, FOOT);
    }

    private static void sill(GuiGraphics graphics, int left, int y, int wide) { tile(graphics, left + EDGE, y, wide - EDGE - EDGE, SILL, EDGE, SILL_SOURCE, CELL, SILL); }

    private static void plain(GuiGraphics graphics, int x, int y, int wide, int tall) { tile(graphics, x, y, wide, tall, PLAIN_X, PLAIN_Y, PLAIN_WIDE, PLAIN_TALL); }

    private static void tile(GuiGraphics graphics, int x, int y, int wide, int tall, int sourceX, int sourceY, int tileW, int tileH) {
        for (int down = 0; down < tall; down += tileH) {
            int high = Math.min(tileH, tall - down);
            for (int across = 0; across < wide; across += tileW) { graphics.blit(SHEET, x + across, y + down, sourceX, sourceY, Math.min(tileW, wide - across), high); }
        }
    }
}
