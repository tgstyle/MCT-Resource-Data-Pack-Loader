package mctmods.resourcedatapackloader.client.util;

import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;

public final class LineGui {
    public static final GuiPipeline TEXTURED = GuiPipeline.TEXTURED;

    private LineGui() {}

    public static SimpleSoundInstance ui(SoundEvent sound, float pitch, float volume) { return SimpleSoundInstance.forUI(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(sound), pitch, volume); }

    public static boolean shown(AbstractWidget widget) { return widget.isVisible(); }

    public static void show(AbstractWidget widget, boolean shown) { widget.setVisible(shown); }
}
