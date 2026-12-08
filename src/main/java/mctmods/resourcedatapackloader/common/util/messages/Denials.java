package mctmods.resourcedatapackloader.common.util.messages;

import mctmods.resourcedatapackloader.common.cards.CardFire;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.cards.CardRules;
import mctmods.resourcedatapackloader.common.util.TellThrottle;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.TextFormatting;

public final class Denials {
    public static final String CARD = "card:";
    private static final int TOLD_EVERY = 40;
    private static final TellThrottle TOLD = new TellThrottle(TOLD_EVERY);

    private Denials() {}

    public static boolean due(EntityPlayer player, String id) {
        long now = player.world.getTotalWorldTime();
        String who = player.getName() + "|" + id;
        if (!TOLD.ready(who, now)) { return false; }
        TOLD.mark(who, now);
        return true;
    }

    public static void show(EntityPlayer player, String id, String deny) {
        if (deny.isEmpty() || !due(player, id)) { return; }
        if (!deny.startsWith(CARD)) {
            Says.bar(player, "", TextFormatting.RED, deny);
            return;
        }
        CardRule card = CardRules.find(deny.substring(CARD.length()));
        if (card != null && player instanceof EntityPlayerMP) { CardFire.show(card, (EntityPlayerMP) player); }
    }

    public static void checkCard(String kind, String id, String deny) {
        if (deny.startsWith(CARD) && CardRules.find(deny.substring(CARD.length())) == null) { ContentLog.LOGGER.error("{} file {} denies with the card {}, which no pack defines, so its deny shows nothing", kind, id, deny.substring(CARD.length())); }
    }
}
