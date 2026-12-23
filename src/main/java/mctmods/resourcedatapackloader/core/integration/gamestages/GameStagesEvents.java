package mctmods.resourcedatapackloader.core.integration.gamestages;

import mctmods.resourcedatapackloader.common.scripts.ScriptPlayerEvents;
import mctmods.resourcedatapackloader.common.stages.Stages;

import java.util.HashMap;
import java.util.Map;
import net.darkhax.gamestages.GameStageHelper;
import net.darkhax.gamestages.event.GameStageEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class GameStagesEvents {
    private static final Map<String, Boolean> PRIOR = new HashMap<>();

    private GameStagesEvents() {}

    private static String key(EntityPlayer player, String stage) { return player.getUniqueID() + "/" + stage; }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onAdd(GameStageEvent.Add event) { PRIOR.put(key(event.getEntityPlayer(), event.getStageName()), GameStageHelper.hasStage(event.getEntityPlayer(), event.getStageName())); }

    @SubscribeEvent(priority = EventPriority.LOWEST) public static void onRemove(GameStageEvent.Remove event) { PRIOR.put(key(event.getEntityPlayer(), event.getStageName()), GameStageHelper.hasStage(event.getEntityPlayer(), event.getStageName())); }

    @SubscribeEvent public static void onAdded(GameStageEvent.Added event) { if (changed(event, false)) { ScriptPlayerEvents.stageChanged((EntityPlayerMP) event.getEntityPlayer(), event.getStageName(), true); } }

    @SubscribeEvent public static void onRemoved(GameStageEvent.Removed event) { if (changed(event, true)) { ScriptPlayerEvents.stageChanged((EntityPlayerMP) event.getEntityPlayer(), event.getStageName(), false); } }

    private static boolean changed(GameStageEvent event, boolean hadBefore) {
        if (!Stages.viaGameStages() || !(event.getEntityPlayer() instanceof EntityPlayerMP)) { return false; }
        Boolean prior = PRIOR.remove(key(event.getEntityPlayer(), event.getStageName()));
        return prior == null || prior == hadBefore;
    }
}
