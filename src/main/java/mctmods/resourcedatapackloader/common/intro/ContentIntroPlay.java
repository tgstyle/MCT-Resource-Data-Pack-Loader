package mctmods.resourcedatapackloader.common.intro;

import mctmods.resourcedatapackloader.common.cards.CardFire;
import mctmods.resourcedatapackloader.common.pregen.ContentPregenHold;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.entity.PlayerPersisted;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;

public final class ContentIntroPlay {
    private static final String SEEN = "rdplIntroSeen";
    private static final Map<UUID, List<ResourceLocation>> PLAYING = PlayerLogout.track(new HashMap<>());

    private ContentIntroPlay() {}

    public static boolean enabled() { return !ContentWorldIntro.pages().isEmpty(); }

    @SubscribeEvent public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.player instanceof EntityPlayerMP)) { return; }
        EntityPlayerMP player = (EntityPlayerMP) event.player;
        if (willPlay(player)) { start(player); }
    }

    public static boolean willPlay(EntityPlayerMP player) {
        if (!enabled() || RDPLNetwork.vanilla(player)) { return false; }
        List<ResourceLocation> keys = ContentWorldIntro.keysFor(player);
        return !keys.isEmpty() && !(ContentWorldIntro.once(keys) && PlayerPersisted.of(player).getBoolean(SEEN));
    }

    public static boolean play(EntityPlayerMP player) {
        if (!enabled() || RDPLNetwork.vanilla(player) || PLAYING.containsKey(player.getUniqueID()) || ContentWorldIntro.keysFor(player).isEmpty()) { return false; }
        start(player);
        return true;
    }

    private static void start(EntityPlayerMP player) {
        List<ResourceLocation> keys = ContentWorldIntro.keysFor(player);
        PLAYING.put(player.getUniqueID(), keys);
        RDPLNetwork.playIntro(player, keys);
    }

    public static boolean reading(UUID player) { return PLAYING.containsKey(player); }

    public static void finished(EntityPlayerMP player) {
        List<ResourceLocation> keys = PLAYING.remove(player.getUniqueID());
        if (keys == null) { return; }
        if (ContentWorldIntro.once(keys)) { PlayerPersisted.of(player).setBoolean(SEEN, true); }
        ContentPregenHold.releaseAfterIntro(player);
        CardFire.afterIntro(player);
        ScriptEventHandlers.introDone(player);
    }

    public static void replay(EntityPlayerMP player) { PlayerPersisted.of(player).removeTag(SEEN); }
}
