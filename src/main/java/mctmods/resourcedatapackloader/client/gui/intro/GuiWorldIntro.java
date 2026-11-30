package mctmods.resourcedatapackloader.client.gui.intro;

import mctmods.resourcedatapackloader.client.gui.hud.MarkPage;
import mctmods.resourcedatapackloader.client.util.Crisp;
import mctmods.resourcedatapackloader.client.util.Draw;
import mctmods.resourcedatapackloader.common.intro.ContentWorldIntro;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.IntroPageDef;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT) public class GuiWorldIntro extends GuiScreen {
    private static final int TEXT_WIDTH = 274;
    private static final int MARGIN = 40;
    private static final int BUTTONS = 36;
    private static final int FITS = 4;
    private static final float SMALLEST = 0.5F;
    private static final float DERIVED_SPEED = 0.25F;
    private static final int NEXT = 0;
    private static final int SKIP = 1;
    private final List<IntroPageDef> pages;
    private final List<String> written = new ArrayList<>();
    @Nullable private final ISound music;
    private boolean landBeingMade;
    private int page;
    private boolean sounding;
    private MarkPage layout = new MarkPage(new ArrayList<>(), TEXT_WIDTH);
    private float scale = 1.0F;
    private float totalScrollLength;
    private float ticks;

    private GuiWorldIntro(List<IntroPageDef> pages, @Nullable ISound music, boolean landBeingMade) {
        this.pages = pages;
        this.music = music;
        this.landBeingMade = landBeingMade;
    }

    public static void open(boolean landBeingMade, List<ResourceLocation> keys) {
        List<IntroPageDef> pages = ContentWorldIntro.pages(keys);
        if (pages.isEmpty()) { return; }
        Minecraft.getMinecraft().displayGuiScreen(new GuiWorldIntro(pages, track(keys), landBeingMade));
    }

    public static void landMade() { if (Minecraft.getMinecraft().currentScreen instanceof GuiWorldIntro) { ((GuiWorldIntro) Minecraft.getMinecraft().currentScreen).landBeingMade = false; } }

    @Override public boolean doesGuiPauseGame() { return !landBeingMade; }

    @Nullable private static ISound track(List<ResourceLocation> keys) {
        ResourceLocation key = ContentWorldIntro.music(keys);
        if (key == null) { return null; }
        SoundEvent event = Registries.find(ForgeRegistries.SOUND_EVENTS, key);
        if (event == null) {
            ContentLog.LOGGER.error("World intro names music {}, which nothing registers, so it plays silently", key);
            return null;
        }
        return PositionedSoundRecord.getMusicRecord(event);
    }

    @Override public void initGui() {
        buttonList.clear();
        if (page >= pages.size() - 1) { buttonList.add(new GuiButton(NEXT, width / 2 - 100, height - 28, 200, 20, I18n.format("rdpl.intro.continue"))); }
        else {
            buttonList.add(new GuiButton(NEXT, width / 2 - 154, height - 28, 150, 20, I18n.format("rdpl.intro.next")));
            buttonList.add(new GuiButton(SKIP, width / 2 + 4, height - 28, 150, 20, I18n.format("rdpl.intro.skip")));
        }
        loadPage();
        if (music != null && !sounding) {
            sounding = true;
            mc.getSoundHandler().playSound(music);
        }
    }

    @Override public void updateScreen() {
        ticks += 1.0F;
        IntroPageDef def = pages.get(page);
        boolean timed = def.time > IntroPageDef.DERIVE;
        if (!timed && (def.still() || page >= pages.size() - 1)) { return; }
        if (ticks >= duration()) { advance(); }
    }

    @Override public void setWorldAndResolution(@Nonnull Minecraft mc, int width, int height) { super.setWorldAndResolution(mc, Crisp.fit(width), Crisp.fit(height)); }

    @Override public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        Crisp.raise();
        drawPageBackground(partialTicks);
        int footer = (int) Math.round(BUTTONS * Crisp.gui());
        GL11.glEnable(GL11.GL_SCISSOR_TEST);
        GL11.glScissor(0, footer, mc.displayWidth, Math.max(0, mc.displayHeight - footer));
        layout.draw(width, height, offset(partialTicks), scale, pages.get(page).still());
        GL11.glDisable(GL11.GL_SCISSOR_TEST);
        super.drawScreen(Crisp.fit(mouseX), Crisp.fit(mouseY), partialTicks);
        Crisp.lower();
    }

    @Override protected void actionPerformed(GuiButton button) {
        if (button.id == SKIP) { finish(); }
        else if (button.id == NEXT) { advance(); }
    }

    @Override protected void keyTyped(char typedChar, int keyCode) { if (keyCode == 1) { finish(); } }

    private void advance() {
        if (page >= pages.size() - 1) {
            finish();
            return;
        }
        page++;
        ticks = 0.0F;
        initGui();
    }

    @Override public void onGuiClosed() { if (music != null) { mc.getSoundHandler().stopSound(music); } }

    private void finish() {
        RDPLNetwork.introDone();
        mc.displayGuiScreen(null);
    }

    private float duration() {
        IntroPageDef def = pages.get(page);
        if (def.time > IntroPageDef.DERIVE) { return def.time * 20.0F; }
        return Math.abs(endOffset() - startOffset()) / DERIVED_SPEED;
    }

    private float startOffset() { return pages.get(page).up() ? height : -totalScrollLength; }

    private float endOffset() {
        IntroPageDef def = pages.get(page);
        if (def.settle) {
            float step = layout.last() * def.textScale;
            return (height - step) / 2.0F - Math.max(layout.height() * def.textScale - step, 0.0F);
        }
        return def.up() ? -totalScrollLength - 24.0F : height + 24.0F;
    }

    private float offset(float partialTicks) {
        IntroPageDef def = pages.get(page);
        if (def.still()) { return Math.max(0.0F, (height - BUTTONS - totalScrollLength) / 2.0F); }
        float start = startOffset();
        float span = duration();
        if (span <= 0.0F) { return endOffset(); }
        return start + (endOffset() - start) * Math.min((ticks + partialTicks) / span, 1.0F);
    }

    private void drawPageBackground(float partialTicks) {
        IntroPageDef def = pages.get(page);
        if (def.backgrounds.isEmpty()) {
            drawBackground(0);
            return;
        }
        int index = def.cycles() ? (int) ((ticks + partialTicks) / (def.interval * 20.0F)) % def.backgrounds.size() : 0;
        Draw.blit(def.backgrounds.get(index), 0, 0, width, height, 1.0F);
    }

    private void loadPage() {
        written.clear();
        IntroPageDef def = pages.get(page);
        scale = def.textScale;
        read(def);
        if (!def.still()) {
            wrap((int) MathHelper.clamp((width - MARGIN) / scale, 1.0F, TEXT_WIDTH));
            return;
        }
        float room = height - BUTTONS;
        scale = Crisp.scale(scale);
        for (int tries = 0; tries < FITS; tries++) {
            wrap(wrapWidth());
            if (totalScrollLength <= room || scale <= SMALLEST) { return; }
            scale = Crisp.below(scale * room / totalScrollLength, SMALLEST);
        }
        wrap(wrapWidth());
    }

    private int wrapWidth() { return (int) Math.max(1.0F, (width - MARGIN * 2) / scale); }

    private void read(IntroPageDef def) {
        if (def.text == null) { return; }
        InputStream stream = null;
        try {
            stream = mc.getResourceManager().getResource(def.text).getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
            String name = mc.getSession().getUsername();
            String line;
            while ((line = reader.readLine()) != null) { written.add(line.replaceAll("PLAYERNAME", name)); }
        }
        catch (IOException ex) { ContentLog.LOGGER.error("Could not read intro text {}, showing the page without it: {}", def.text, ex.getMessage()); }
        finally { IOUtils.closeQuietly(stream); }
    }

    private void wrap(int widest) {
        layout = new MarkPage(written, widest);
        totalScrollLength = layout.height() * scale;
    }
}
