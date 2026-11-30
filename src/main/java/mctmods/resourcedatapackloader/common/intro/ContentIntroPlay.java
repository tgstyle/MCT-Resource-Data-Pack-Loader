package mctmods.resourcedatapackloader.common.intro;

import mctmods.resourcedatapackloader.common.cards.CardFire;
import mctmods.resourcedatapackloader.common.pregen.ContentPregen;
import mctmods.resourcedatapackloader.common.pregen.ContentPregenHold;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.entity.PlayerPersisted;
import mctmods.resourcedatapackloader.common.welcome.ContentWelcome;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

public final class ContentIntroPlay {
    private static final String SEEN = "rdplIntroSeen";
    private static final Map<UUID, List<ResourceLocation>> PLAYING = PlayerLogout.track(new HashMap<>());

    private ContentIntroPlay() {}

    public static boolean disabled() { return ContentWorldIntro.pages().isEmpty(); }

    public static boolean skips(ServerPlayer player) {
        if (disabled() || !RDPLNetwork.reaches(player)) { return true; }
        List<ResourceLocation> keys = ContentWorldIntro.keysFor(player);
        return keys.isEmpty() || ContentWorldIntro.once(keys) && PlayerPersisted.of(player, SEEN).getBoolean(SEEN);
    }

    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player && !skips(player)) { start(player); }
    }

    public static boolean play(ServerPlayer player) {
        if (disabled() || !RDPLNetwork.reaches(player) || PLAYING.containsKey(player.getUUID()) || ContentWorldIntro.keysFor(player).isEmpty()) { return false; }
        start(player);
        return true;
    }

    private static void start(ServerPlayer player) {
        List<ResourceLocation> keys = ContentWorldIntro.keysFor(player);
        PLAYING.put(player.getUUID(), keys);
        RDPLNetwork.playIntro(player, ContentPregen.landBeingMade(), keys);
    }

    public static boolean reading(UUID player) { return PLAYING.containsKey(player); }

    public static void finished(ServerPlayer player) {
        List<ResourceLocation> keys = PLAYING.remove(player.getUUID());
        if (keys == null) { return; }
        if (ContentWorldIntro.once(keys)) { PlayerPersisted.of(player, SEEN).putBoolean(SEEN, true); }
        welcomeUnlessHeld(player);
        CardFire.afterIntro(player);
        ScriptEventHandlers.introDone(player);
    }

    private static void welcomeUnlessHeld(ServerPlayer player) {
        if (ContentPregen.landBeingMade() || ContentPregenHold.releaseAfterIntro(player)) { return; }
        ContentWelcome.welcome(player);
    }

    public static void replay(ServerPlayer player) { PlayerPersisted.of(player, SEEN).remove(SEEN); }
}
