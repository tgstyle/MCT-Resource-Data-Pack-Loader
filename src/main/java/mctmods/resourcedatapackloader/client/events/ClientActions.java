package mctmods.resourcedatapackloader.client.events;

import mctmods.resourcedatapackloader.client.gui.hud.PackHud;
import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ClientActions {
    private ClientActions() {}

    public static void run(ClientEventDef def) {
        for (String id : def.show) { PackHud.show(id); }
        for (String id : def.hide) { PackHud.hide(id); }
        if (!def.sound.isEmpty()) { play("Client event " + def.id, def.sound, def.volume, def.pitch); }
    }

    public static void play(String owner, String id, float volume, float pitch) {
        SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(id));
        if (sound == null) {
            ContentLog.LOGGER.errorOnce("{} plays the sound '{}', which is not registered, so it plays nothing", owner, id);
            return;
        }
        EntityPlayer player = Minecraft.getMinecraft().player;
        if (player == null) { Minecraft.getMinecraft().getSoundHandler().playSound(PositionedSoundRecord.getMasterRecord(sound, pitch)); }
        else { Minecraft.getMinecraft().getSoundHandler().playSound(new PositionedSoundRecord(sound, SoundCategory.MASTER, volume, pitch, player.getPosition())); }
    }
}
