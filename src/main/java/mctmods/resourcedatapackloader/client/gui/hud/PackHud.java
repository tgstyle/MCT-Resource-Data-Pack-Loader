package mctmods.resourcedatapackloader.client.gui.hud;

import mctmods.resourcedatapackloader.client.events.ClientWhen;
import mctmods.resourcedatapackloader.client.scripts.ClientScripts;
import mctmods.resourcedatapackloader.client.util.ClientStages;
import mctmods.resourcedatapackloader.common.hud.HudDef;
import mctmods.resourcedatapackloader.common.hud.HudFiles;
import mctmods.resourcedatapackloader.common.hud.HudShow;
import mctmods.resourcedatapackloader.common.syncdata.DataCheck;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class PackHud {
    private static final Set<String> HIDDEN = new HashSet<>();

    private PackHud() {}

    public static void hide(String id) { HIDDEN.add(id); }

    public static void show(String id) { HIDDEN.remove(id); }

    @SubscribeEvent public static void onHud(RenderGameOverlayEvent.Post event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.ALL) { return; }
        Minecraft game = Minecraft.getMinecraft();
        if (game.player == null || game.gameSettings.hideGUI) { return; }
        List<HudDef> defs = HudFiles.all();
        if (defs.isEmpty()) { return; }
        ScaledResolution resolution = event.getResolution();
        for (HudDef def : defs) {
            if (!HIDDEN.contains(def.id) && visible(def.id, def.show, game.player, game.currentScreen)) { HudPainter.draw(def, resolution.getScaledWidth(), resolution.getScaledHeight()); }
        }
    }

    private static boolean visible(String id, HudShow show, EntityPlayer player, @Nullable GuiScreen screen) {
        if (!DataCheck.met(show.data, DataReader.client())) { return false; }
        if (show.when != null && (!ClientWhen.met(show.when, player) || show.when.script != null && !ClientScripts.allows(show.when.script, id, player))) { return false; }
        for (String stage : show.stages) {
            if (!ClientStages.has(stage)) { return false; }
        }
        for (String stage : show.notStages) {
            if (ClientStages.has(stage)) { return false; }
        }
        if (show.holds != null && !show.holds.matches(player.getHeldItemMainhand()) && !show.holds.matches(player.getHeldItemOffhand())) { return false; }
        switch (show.screen) {
            case "": { return true; }
            case HudShow.SCREEN_NONE: { return screen == null; }
            case HudShow.SCREEN_ANY: { return screen != null; }
            default: { return screen != null && screen.getClass().getSimpleName().equalsIgnoreCase(show.screen); }
        }
    }
}
