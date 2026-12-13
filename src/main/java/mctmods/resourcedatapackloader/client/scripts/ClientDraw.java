package mctmods.resourcedatapackloader.client.scripts;

import mctmods.resourcedatapackloader.client.gui.hud.HudPainter;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.types.ContentTypes;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ClientDraw {
    private static final ResourceLocation OWNER = new ResourceLocation("rdpl", "script");
    private static final Map<String, ItemStack> ITEMS = new HashMap<>();
    private boolean open = true;

    ClientDraw() {}

    static void forget() { ITEMS.clear(); }

    void close() { open = false; }

    private void check() {
        if (!open) { throw new IllegalStateException("draw is valid inside hud_draw only"); }
    }

    public void text(String text, int x, int y, String color) {
        check();
        HudPainter.text(Minecraft.getMinecraft().fontRenderer, text, x, y, ContentTypes.rgb(color, "draw.text"));
    }

    public void bar(int x, int y, int width, int height, double value, double max, String color, String back) {
        check();
        HudPainter.bar(x, y, width, height, max <= 0.0D ? 0.0D : value / max, ContentTypes.rgb(color, "draw.bar"), ContentTypes.rgb(back, "draw.bar"));
    }

    public void icon(String texture, int x, int y, int width, int height) {
        check();
        HudPainter.blit(new ResourceLocation(texture), x, y, width, height, 1.0F);
    }

    public void item(String item, int x, int y) {
        check();
        HudPainter.item(ITEMS.computeIfAbsent(item, name -> ContentStacks.parse(OWNER, name, 1)), x, y);
    }

    public void rect(int x, int y, int width, int height, String color, double alpha) {
        check();
        HudPainter.rect(x, y, width, height, ContentTypes.rgb(color, "draw.rect"), (float) alpha);
    }
}
