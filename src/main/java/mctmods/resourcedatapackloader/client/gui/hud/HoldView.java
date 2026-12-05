package mctmods.resourcedatapackloader.client.gui.hud;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.client.util.CardFont;
import mctmods.resourcedatapackloader.client.util.Crisp;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.math.Colors;
import mctmods.resourcedatapackloader.core.util.math.MathUtil;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FastColor;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.client.gui.overlay.ForgeGui;

public final class HoldView {
    private static final float FOG_REACH = 2.0F;
    private static final float VANILLA_START = 0.25F;
    private static final int SHOW = 60;
    private static final int FADE = 60;
    private static final ResourceLocation LOGO = ResourceDataPackLoader.id("textures/gui/hold.png");
    private static final int LOGO_WIDTH = 329;
    private static final int LOGO_HEIGHT = 150;
    private static final int MARGIN = 12;
    private static final int SUBTITLE_TOP = 10;
    private static final String KEY = "pregenLogo";
    private static String warnedAbout = "";
    private static final int TEXT_ABOVE_MIDDLE = 36;
    private static final float TEXT_SCALE = 1.5F;
    private static final int PULSE_CYCLE = 1500;
    private static final int PULSE_HELD = 750;
    private static final int PULSE_FADE = 500;
    private static final float PULSE_LEAST = 0.11F;
    private static String warning = "";
    private static String note = "";
    private static CardFont.Face face = new CardFont.Face(Style.DEFAULT_FONT, null);
    private static boolean fogging;
    private static boolean shaded = true;
    private static final int NOTE_COLOR = Colors.GREEN_TEXT;
    private static final float NOTE_SCALE = 2.0F;
    private static final int WARNING_COLOR = Says.rgb(ChatFormatting.RED);
    private static final int BACKDROP_ALPHA = 0x99;
    private static final int BACKDROP_PAD = 4;
    private static boolean held;
    private static int showing;
    private static final int BAR_SHOW = 60;
    private static final int BAR_FADE = 20;
    private static final int BAR_SKIP = 8;
    private static final int BAR_ABOVE_BOTTOM = 68;
    private static String barText = "";
    private static int barTime;

    private HoldView() {}

    public static void set(boolean holding, String said, boolean fog, boolean shade, String font) {
        warning = said;
        shaded = shade;
        face = CardFont.of(font);
        if (holding) {
            note = "";
            fogging = fog;
        }
        if (holding == held) { return; }
        held = holding;
        showing = holding ? 0 : SHOW + FADE;
    }

    public static void note(String said, boolean shade, String font) {
        note = said == null ? "" : said;
        shaded = shade;
        face = CardFont.of(font);
        if (note.isEmpty()) { return; }
        if (!held) { showing = SHOW + FADE; }
    }

    public static void bar(String said) {
        barText = said;
        barTime = BAR_SHOW;
    }

    public static boolean showing() { return held || showing > 0; }

    private static float strength(float partialTicks) {
        if (held || showing > FADE) { return 1.0F; }
        if (showing <= 0) { return 0.0F; }
        return Math.max(0.0F, MathUtil.ramp(showing - partialTicks, FADE));
    }

    public static void onFog(ViewportEvent.RenderFog event) {
        if (!held && !fogging) { return; }
        float strength = strength((float) event.getPartialTick());
        if (strength <= 0.0F) { return; }
        float eased = MathUtil.smoothstep(strength);
        float reach = event.getFarPlaneDistance();
        float near = reach * VANILLA_START * (1.0F - eased);
        float far = Math.min(reach, FOG_REACH * eased + reach * (1.0F - eased));
        event.setNearPlaneDistance(near);
        event.setFarPlaneDistance(far);
        event.setCanceled(true);
    }

    public static void onHud(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        GuiGraphics graphics = event.getGuiGraphics();
        if (mc.screen != null) { return; }
        Crisp.raise(graphics);
        if (held) { warn(graphics); }
        else { welcome(graphics, strength(event.getPartialTick())); }
        Crisp.lower(graphics);
    }

    public static void drawBar(ForgeGui gui, GuiGraphics graphics, float partialTicks, int screenWidth, int screenHeight) {
        if (barText.isEmpty() || barTime <= 0 || gui.getMinecraft().options.hideGui) { return; }
        int alpha = Math.min(255, (int) ((barTime - partialTicks) * 255.0F / BAR_FADE));
        if (alpha <= BAR_SKIP) { return; }
        Minecraft mc = Minecraft.getInstance();
        Component text = Component.literal(barText).withStyle(ChatFormatting.YELLOW);
        int width = mc.font.width(text);
        int back = mc.options.getBackgroundColor(0.0F);
        int fade = alpha << 24 & 0xFF000000;
        graphics.pose().pushPose();
        graphics.pose().translate(Math.floorDiv(screenWidth, 2), screenHeight - BAR_ABOVE_BOTTOM, 0.0F);
        if (back != 0) { graphics.fill(-width / 2 - 2, -4 - 2, -width / 2 + width + 2, -4 + 9 + 2, FastColor.ARGB32.multiply(back, 0xFFFFFF | fade)); }
        graphics.drawString(mc.font, text, -width / 2, -4, 0xFFFFFF | fade);
        graphics.pose().popPose();
    }

    private static void welcome(GuiGraphics graphics, float strength) {
        if (strength <= 0.0F) { return; }
        double gui = Crisp.gui();
        int screenWidth = (int) Math.round(Crisp.width() * gui);
        int times = Math.max(1, screenWidth / 4 / LOGO_WIDTH);
        int width = LOGO_WIDTH * times;
        int height = LOGO_HEIGHT * times;
        int margin = (int) Math.round(MARGIN * gui);
        int left = leftFor(screenWidth, width, margin);
        int top = Math.max(margin, (int) Math.round((Crisp.height() / 2.0D + SUBTITLE_TOP - MARGIN) * gui) - height);
        RenderSystem.enableBlend();
        graphics.setColor(1.0F, 1.0F, 1.0F, strength);
        graphics.pose().pushPose();
        graphics.pose().scale((float) (1.0D / gui), (float) (1.0D / gui), 1.0F);
        graphics.blit(LOGO, left, top, 0.0F, 0.0F, width, height, width, height);
        graphics.pose().popPose();
        graphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.disableBlend();
        greet(graphics, strength);
    }

    private static float pulse() {
        long at = System.currentTimeMillis() % PULSE_CYCLE;
        if (at < PULSE_HELD) { return 1.0F; }
        return MathUtil.drain(at - PULSE_HELD, PULSE_FADE);
    }

    private static void greet(GuiGraphics graphics, float strength) {
        if (note.isEmpty() || strength < PULSE_LEAST) { return; }
        line(graphics, note, NOTE_SCALE, Crisp.height() / 2.0F + SUBTITLE_TOP, strength, NOTE_COLOR);
    }

    private static void warn(GuiGraphics graphics) {
        if (warning.isEmpty()) { return; }
        float pulse = pulse();
        if (pulse < PULSE_LEAST) { return; }
        line(graphics, warning, TEXT_SCALE, Crisp.height() / 2.0F - TEXT_ABOVE_MIDDLE, pulse, WARNING_COLOR);
    }

    private static void line(GuiGraphics graphics, String said, float wanted, float top, float strength, int color) {
        Minecraft mc = Minecraft.getInstance();
        float scale = Crisp.scale(wanted);
        Component text = MarkText.text(face, said);
        int width = mc.font.width(text);
        float x = Crisp.snap((Crisp.width() - width * scale) / 2.0F);
        float y = Crisp.snap(top);
        backdrop(graphics, x, y, Math.round(width * scale), Math.round(mc.font.lineHeight * scale), strength);
        graphics.pose().pushPose();
        graphics.pose().scale(scale, scale, 1.0F);
        graphics.drawString(mc.font, text.getVisualOrderText(), x / scale, y / scale, Colors.overlay(color, Math.round(strength * 0xFF)), true);
        graphics.pose().popPose();
    }

    private static void backdrop(GuiGraphics graphics, float x, float y, int width, int height, float strength) {
        if (!shaded) { return; }
        graphics.fill(Math.round(x) - BACKDROP_PAD, Math.round(y) - BACKDROP_PAD, Math.round(x) + width + BACKDROP_PAD, Math.round(y) + height + BACKDROP_PAD, Colors.withAlpha(0, Math.round(strength * BACKDROP_ALPHA)));
    }

    private static int leftFor(int screenWidth, int width, int margin) {
        String asked = Settings.lower(ContentControl.text(ContentControl.CHUNKS, KEY, Config.chunks.pregenLogo()));
        if ("left".equals(asked)) { return margin; }
        if ("right".equals(asked)) { return screenWidth - margin - width; }
        if (!"center".equals(asked) && !asked.isEmpty() && !asked.equals(warnedAbout)) {
            warnedAbout = asked;
            ContentLog.LOGGER.error("{} '{}' is not left, center or right, so the logo stands in the center", KEY, asked);
        }
        return (screenWidth - width) / 2;
    }

    public static void tick() {
        if (barTime > 0 && !Minecraft.getInstance().isPaused()) { barTime--; }
        if (held || showing <= 0) { return; }
        showing--;
        if (showing <= 0) {
            note = "";
            fogging = false;
        }
    }

    public static void reset() {
        held = false;
        showing = 0;
        fogging = false;
        warning = "";
        note = "";
        barText = "";
        barTime = 0;
    }
}
