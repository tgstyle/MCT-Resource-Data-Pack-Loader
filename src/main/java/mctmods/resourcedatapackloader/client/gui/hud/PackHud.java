package mctmods.resourcedatapackloader.client.gui.hud;

import mctmods.resourcedatapackloader.client.events.ClientWhen;
import mctmods.resourcedatapackloader.client.scripts.ClientScripts;
import mctmods.resourcedatapackloader.client.util.ClientCompat;
import mctmods.resourcedatapackloader.client.util.ClientStages;
import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.common.hud.HudDef;
import mctmods.resourcedatapackloader.common.hud.HudFiles;
import mctmods.resourcedatapackloader.common.hud.HudShow;
import mctmods.resourcedatapackloader.common.syncdata.DataCheck;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.entity.player.Player;

public final class PackHud {
    private static final Set<String> HIDDEN = new HashSet<>();

    private PackHud() {}

    public static void hide(String id) { HIDDEN.add(id); }

    public static void show(String id) { HIDDEN.remove(id); }

    public static void onLayer(GuiGraphicsExtractor graphics, DeltaTracker ignoredDelta) {
        Minecraft game = Minecraft.getInstance();
        if (game.player == null || ClientCompat.hudHidden(game)) { return; }
        Screen screen = ClientCompat.screen(game);
        List<HudDef> defs = HudFiles.all();
        for (HudDef def : defs) {
            if (!HIDDEN.contains(def.id()) && visible(def.id(), def.show(), game.player, screen)) { HudPainter.draw(graphics, def, graphics.guiWidth(), graphics.guiHeight()); }
        }
    }

    private static boolean visible(String id, HudShow show, Player player, @Nullable Screen screen) {
        if (!DataCheck.met(show.data(), DataReader.client())) { return false; }
        CardWhen when = show.when();
        if (when != null && (!ClientWhen.met(when, player) || when.script != null && !ClientScripts.allows(when.script, id, player))) { return false; }
        for (String stage : show.stages()) {
            if (!ClientStages.has(stage)) { return false; }
        }
        for (String stage : show.notStages()) {
            if (ClientStages.has(stage)) { return false; }
        }
        ItemMatch holds = show.holds();
        if (holds != null && !holds.matches(player.getMainHandItem()) && !holds.matches(player.getOffhandItem())) { return false; }
        return switch (show.screen()) {
            case "" -> true;
            case HudShow.SCREEN_NONE -> screen == null;
            case HudShow.SCREEN_ANY -> screen != null;
            default -> screen != null && screen.getClass().getSimpleName().equalsIgnoreCase(show.screen());
        };
    }
}
