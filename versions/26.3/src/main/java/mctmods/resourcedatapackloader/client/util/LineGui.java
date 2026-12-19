package mctmods.resourcedatapackloader.client.util;

import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvent;

public final class LineGui {
    public static final RenderPipeline TEXTURED = RenderPipelines.GUI_TEXTURED;

    private LineGui() {}

    public static SimpleSoundInstance ui(SoundEvent sound, float pitch, float volume) { return SimpleSoundInstance.forUI(sound, pitch, volume); }

    public static boolean shown(AbstractWidget widget) { return widget.visible; }

    public static void show(AbstractWidget widget, boolean shown) { widget.visible = shown; }
}
