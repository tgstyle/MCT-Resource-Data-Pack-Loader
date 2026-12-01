package mctmods.resourcedatapackloader.client.util;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.core.util.Registries;

import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.MovingSound;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class HeldSounds {
    @Nullable private static Loop loop;
    @Nullable private static ResourceLocation playing;

    private HeldSounds() {}

    @SubscribeEvent public static void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) { return; }
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.isGamePaused()) { return; }
        if (loop != null && loop.isDonePlaying()) {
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
        mc.getSoundHandler().playSound(loop);
    }

    @Nullable private static ResourceLocation wanted(@Nullable EntityPlayerSP player) {
        if (player == null) { return null; }
        for (EnumHand hand : EnumHand.values()) {
            ResourceLocation named = heldSound(player.getHeldItem(hand));
            if (named != null) { return named; }
        }
        return null;
    }

    @Nullable private static ResourceLocation heldSound(ItemStack stack) {
        if (stack.isEmpty()) { return null; }
        ItemDef def = ContentRegistry.itemDef(stack.getItem());
        return def == null || def.wear == null ? null : def.wear.heldSound;
    }

    private static SoundEvent sound(ResourceLocation name) {
        SoundEvent registered = Registries.find(ForgeRegistries.SOUND_EVENTS, name);
        return registered == null ? new SoundEvent(name) : registered;
    }

    private static final class Loop extends MovingSound {
        private Loop(SoundEvent sound) {
            super(sound, SoundCategory.PLAYERS);
            repeat = true;
            repeatDelay = 0;
            attenuationType = AttenuationType.NONE;
        }

        private void finish() { donePlaying = true; }

        @Override public void update() {
            if (Minecraft.getMinecraft().player == null) { donePlaying = true; }
        }
    }
}
