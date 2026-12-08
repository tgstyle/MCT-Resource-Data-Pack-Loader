package mctmods.resourcedatapackloader.common.util.messages;

import mctmods.resourcedatapackloader.common.cards.CardFire;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.cards.CardRules;
import mctmods.resourcedatapackloader.common.util.TellThrottle;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import net.minecraft.ChatFormatting;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public final class Denials {
    public static final String CARD = "card:";
    private static final int TOLD_EVERY = 40;
    private static final TellThrottle TOLD = new TellThrottle(TOLD_EVERY);

    private Denials() {}

    public static boolean due(Player player, String id) {
        long now = player.level().getGameTime();
        String who = player.getGameProfile().getName() + "|" + id;
        if (!TOLD.ready(who, now)) { return false; }
        TOLD.mark(who, now);
        return true;
    }

    public static void show(Player player, String id, String deny) {
        if (deny.isEmpty() || !(player instanceof ServerPlayer served) || !due(player, id)) { return; }
        if (!deny.startsWith(CARD)) {
            Says.bar(served, "", ChatFormatting.RED, deny);
            return;
        }
        CardRule card = CardRules.find(deny.substring(CARD.length()));
        if (card != null) { CardFire.show(card, served); }
    }

    public static void checkCard(String kind, String id, String deny) {
        if (deny.startsWith(CARD) && CardRules.find(deny.substring(CARD.length())) == null) { ContentLog.LOGGER.error("{} file {} denies with the card {}, which no pack defines, so its deny shows nothing", kind, id, deny.substring(CARD.length())); }
    }
}
