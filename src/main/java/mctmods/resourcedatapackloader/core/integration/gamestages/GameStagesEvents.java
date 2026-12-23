package mctmods.resourcedatapackloader.core.integration.gamestages;

import mctmods.resourcedatapackloader.common.scripts.ScriptPlayerEvents;
import mctmods.resourcedatapackloader.common.stages.Stages;

import java.util.HashMap;
import java.util.Map;
import net.darkhax.gamestages.GameStageHelper;
import net.darkhax.gamestages.event.GameStageEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public final class GameStagesEvents {
    private static final Map<String, Boolean> PRIOR = new HashMap<>();

    private GameStagesEvents() {}

    private static String key(Player player, String stage) { return player.getUUID() + "/" + stage; }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onAdd(GameStageEvent.Add event) { PRIOR.put(key(event.getEntity(), event.getStageName()), GameStageHelper.hasStage(event.getEntity(), event.getStageName())); }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onRemove(GameStageEvent.Remove event) { PRIOR.put(key(event.getEntity(), event.getStageName()), GameStageHelper.hasStage(event.getEntity(), event.getStageName())); }

    @SubscribeEvent public static void onAdded(GameStageEvent.Added event) { if (changed(event, false) && event.getEntity() instanceof ServerPlayer player) { ScriptPlayerEvents.stageChanged(player, event.getStageName(), true); } }

    @SubscribeEvent public static void onRemoved(GameStageEvent.Removed event) { if (changed(event, true) && event.getEntity() instanceof ServerPlayer player) { ScriptPlayerEvents.stageChanged(player, event.getStageName(), false); } }

    private static boolean changed(GameStageEvent event, boolean hadBefore) {
        if (!Stages.viaGameStages()) { return false; }
        Boolean prior = PRIOR.remove(key(event.getEntity(), event.getStageName()));
        return prior == null || prior == hadBefore;
    }
}
