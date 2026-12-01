package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.sounds.ContentSounds;

import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.registries.ForgeRegistries;

public final class HeldSounds {
    @Nullable private static Loop loop;
    @Nullable private static ResourceLocation playing;

    private HeldSounds() {}

    public static void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) { return; }
        Minecraft mc = Minecraft.getInstance();
        if (mc.isPaused()) { return; }
        if (loop != null && loop.isStopped()) {
            loop = null;
            playing = null;
        }
        ResourceLocation wanted = wanted(mc.player);
        if (Objects.equals(wanted, playing)) { return; }
        if (loop != null) { loop.finish(); }
        loop = null;
        playing = wanted;
        if (wanted == null) { return; }
        loop = new Loop(sound(wanted));
        mc.getSoundManager().play(loop);
    }

    @Nullable private static ResourceLocation wanted(@Nullable LocalPlayer player) {
        if (player == null) { return null; }
        for (InteractionHand hand : InteractionHand.values()) {
            ResourceLocation named = heldSound(player.getItemInHand(hand));
            if (named != null) { return named; }
        }
        return null;
    }

    @Nullable private static ResourceLocation heldSound(ItemStack stack) {
        if (stack.isEmpty()) { return null; }
        ItemDef def = ContentRegistry.itemDef(ForgeRegistries.ITEMS.getKey(stack.getItem()));
        return def == null || def.wear() == null ? null : def.wear().heldSound();
    }

    private static SoundEvent sound(ResourceLocation name) {
        SoundEvent registered = ContentSounds.find(name);
        return registered == null ? SoundEvent.createVariableRangeEvent(name) : registered;
    }

    private static final class Loop extends AbstractTickableSoundInstance {
        private Loop(SoundEvent sound) {
            super(sound, SoundSource.PLAYERS, SoundInstance.createUnseededRandom());
            looping = true;
            delay = 0;
            attenuation = SoundInstance.Attenuation.NONE;
            relative = true;
        }

        private void finish() { stop(); }

        @Override public void tick() {
            if (Minecraft.getInstance().player == null) { stop(); }
        }
    }
}
