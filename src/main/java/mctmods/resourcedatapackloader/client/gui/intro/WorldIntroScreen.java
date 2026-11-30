package mctmods.resourcedatapackloader.client.gui.intro;

import mctmods.resourcedatapackloader.client.gui.hud.MarkPage;
import mctmods.resourcedatapackloader.client.util.ClientCompat;
import mctmods.resourcedatapackloader.client.util.Crisp;
import mctmods.resourcedatapackloader.common.intro.ContentWorldIntro;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.IntroPageDef;
import mctmods.resourcedatapackloader.common.sounds.ContentSounds;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;

public final class WorldIntroScreen extends Screen {
    private static final Identifier DIRT = Identifier.withDefaultNamespace("textures/block/dirt.png");
    private static final int TEXT_WIDTH = 274;
    private static final int MARGIN = 40;
    private static final int FOOTER = 36;
    private static final int FITS = 4;
    private static final float SMALLEST = 0.5F;
    private static final float DERIVED_SPEED = 0.25F;
    private final List<IntroPageDef> pages;
    private MarkPage layout;
    private final List<String> written = new ArrayList<>();
    @Nullable private final SoundInstance music;
    private boolean landBeingMade;
    private int page;
    private boolean sounding;
    private float scale = 1.0F;
    private float totalScrollLength;
    private float ticks;

    private WorldIntroScreen(List<IntroPageDef> pages, @Nullable SoundInstance music, boolean landBeingMade) {
        super(Component.literal("World intro"));
        this.pages = pages;
        this.music = music;
        this.landBeingMade = landBeingMade;
    }

    public static void open(boolean landBeingMade, List<Identifier> keys) {
        List<IntroPageDef> pages = ContentWorldIntro.pages(keys);
        if (pages.isEmpty()) { return; }
        ClientCompat.setScreen(Minecraft.getInstance(), new WorldIntroScreen(pages, track(keys), landBeingMade));
    }

    public static void landMade() { if (ClientCompat.screen(Minecraft.getInstance()) instanceof WorldIntroScreen screen) { screen.landBeingMade = false; } }

    @Override public boolean isPauseScreen() { return !landBeingMade; }

    @Nullable private static SoundInstance track(List<Identifier> keys) {
        Identifier key = ContentWorldIntro.music(keys);
        if (key == null) { return null; }
        SoundEvent event = ContentSounds.find(key);
        if (event == null) {
            ContentLog.LOGGER.error("World intro names music {}, which nothing registers, so it plays silently", key);
            return null;
        }
        return SimpleSoundInstance.forMusic(event);
    }

    @Override protected void init() {
        width = Crisp.width();
        height = Crisp.height();
        clearWidgets();
        if (page >= pages.size() - 1) { addRenderableWidget(Button.builder(Component.translatable("rdpl.intro.continue"), _ -> advance()).bounds(width / 2 - 100, height - 28, 200, 20).build()); }
        else {
            addRenderableWidget(Button.builder(Component.translatable("rdpl.intro.next"), _ -> advance()).bounds(width / 2 - 154, height - 28, 150, 20).build());
            addRenderableWidget(Button.builder(Component.translatable("rdpl.intro.skip"), _ -> finish()).bounds(width / 2 + 4, height - 28, 150, 20).build());
        }
        loadPage();
        if (music != null && !sounding) {
            sounding = true;
            Minecraft.getInstance().getSoundManager().play(music);
        }
    }

    @Override public void tick() {
        ticks += 1.0F;
        IntroPageDef def = pages.get(page);
        boolean timed = def.time() > IntroPageDef.DERIVE;
        if (!timed && (def.still() || page >= pages.size() - 1)) { return; }
        if (ticks >= duration()) { advance(); }
    }

    @Override public void extractBackground(@Nonnull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {}

    @Override public void extractRenderState(@Nonnull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        Crisp.raise(graphics);
        drawPageBackground(graphics, partialTick);
        graphics.enableScissor(0, 0, width, height - FOOTER);
        layout.draw(graphics, width, height, offset(partialTick), scale, pages.get(page).still());
        graphics.disableScissor();
        for (Renderable widget : renderables) { widget.extractRenderState(graphics, Crisp.fit(mouseX), Crisp.fit(mouseY), partialTick); }
        Crisp.lower(graphics);
    }

    @Override public boolean mouseClicked(@Nonnull MouseButtonEvent event, boolean doubleClick) { return super.mouseClicked(fit(event), doubleClick); }

    @Override public boolean mouseReleased(@Nonnull MouseButtonEvent event) { return super.mouseReleased(fit(event)); }

    private static MouseButtonEvent fit(MouseButtonEvent event) { return new MouseButtonEvent(Crisp.fit(event.x()), Crisp.fit(event.y()), event.buttonInfo()); }

    @Override public boolean keyPressed(@Nonnull KeyEvent event) {
        if (event.isEscape()) {
            finish();
            return true;
        }
        return super.keyPressed(event);
    }

    @Override public boolean shouldCloseOnEsc() { return false; }

    private void advance() {
        if (page >= pages.size() - 1) {
            finish();
            return;
        }
        page++;
        ticks = 0.0F;
        init();
    }

    @Override public void removed() { if (music != null) { Minecraft.getInstance().getSoundManager().stop(music); } }

    private void finish() {
        RDPLNetwork.introDone();
        ClientCompat.setScreen(Minecraft.getInstance(), null);
    }

    private float duration() {
        IntroPageDef def = pages.get(page);
        if (def.time() > IntroPageDef.DERIVE) { return def.time() * 20.0F; }
        return Math.abs(endOffset() - startOffset()) / DERIVED_SPEED;
    }

    private float startOffset() { return pages.get(page).up() ? height : -totalScrollLength; }

    private float endOffset() {
        IntroPageDef def = pages.get(page);
        if (def.settle()) {
            float step = layout.last() * scale;
            return (height - step) / 2.0F - Math.max(layout.height() * scale - step, 0.0F);
        }
        return def.up() ? -totalScrollLength - 24.0F : height + 24.0F;
    }

    private float offset(float partialTick) {
        IntroPageDef def = pages.get(page);
        if (def.still()) { return Math.max(0.0F, (height - FOOTER - totalScrollLength) / 2.0F); }
        float start = startOffset();
        float span = duration();
        if (span <= 0.0F) { return endOffset(); }
        return start + (endOffset() - start) * Math.min((ticks + partialTick) / span, 1.0F);
    }

    private void drawPageBackground(GuiGraphicsExtractor graphics, float partialTick) {
        IntroPageDef def = pages.get(page);
        if (def.backgrounds().isEmpty()) {
            graphics.blit(RenderPipelines.GUI_TEXTURED, DIRT, 0, 0, 0.0F, 0.0F, width, height, 32, 32, ARGB.colorFromFloat(1.0F, 0.25F, 0.25F, 0.25F));
            return;
        }
        int index = def.cycles() ? (int) ((ticks + partialTick) / (def.interval() * 20.0F)) % def.backgrounds().size() : 0;
        graphics.blit(RenderPipelines.GUI_TEXTURED, def.backgrounds().get(index), 0, 0, 0.0F, 0.0F, width, height, width, height);
    }

    private void loadPage() {
        written.clear();
        IntroPageDef def = pages.get(page);
        scale = def.textScale();
        read(def);
        if (!def.still()) {
            scale = Crisp.scale(scale);
            wrap((int) Mth.clamp((width - MARGIN) / scale, 1.0F, TEXT_WIDTH));
            return;
        }
        float room = height - FOOTER;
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
        if (def.text() == null) { return; }
        Optional<Resource> resource = Minecraft.getInstance().getResourceManager().getResource(def.text());
        if (resource.isEmpty()) {
            ContentLog.LOGGER.error("Could not find intro text {}, showing the page without it", def.text());
            return;
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(resource.get().open(), StandardCharsets.UTF_8))) {
            String name = Minecraft.getInstance().getUser().getName();
            String line;
            while ((line = reader.readLine()) != null) { written.add(line.replace("PLAYERNAME", name)); }
        }
        catch (IOException ex) { ContentLog.LOGGER.error("Could not read intro text {}, showing the page without it: {}", def.text(), ex.getMessage()); }
    }

    private void wrap(int widest) {
        layout = new MarkPage(font, written, widest);
        totalScrollLength = layout.height() * scale;
    }
}
