package mctmods.resourcedatapackloader.common.trades;

import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.PriceScaleDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.TradeDef;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.core.util.Summary;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.Merchant;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.Level;

public final class ContentTradeGate {
    private static final Map<String, TradeDef> GATED = new HashMap<>();

    private ContentTradeGate() {}

    public static void gate(String set, TradeDef def, Item buy, @Nullable Item buySecondary, Item sell) {
        if (!def.gated()) { return; }
        TradeDef prior = GATED.put(key(set, def.profession(), buy, buySecondary == null ? Items.AIR : buySecondary, sell), def);
        if (prior != null && !prior.key().equals(def.key())) { LastWins.replaced("Trade condition", "the trade's items", prior.key(), def.key()); }
    }

    public static void summarize() { if (!GATED.isEmpty()) { Summary.info("content_trade_gate", "Gated " + GATED.size() + " villager trade(s) by player condition"); } }

    private static String key(String set, String profession, Item buy, Item buySecondary, Item sell) { return set + "#" + profession + "|" + BuiltInRegistries.ITEM.getKey(buy) + "|" + BuiltInRegistries.ITEM.getKey(buySecondary) + "|" + BuiltInRegistries.ITEM.getKey(sell); }

    @Nullable private static TradeDef find(Villager villager, MerchantOffer offer) {
        String profession = String.valueOf(BuiltInRegistries.VILLAGER_PROFESSION.getKey(villager.getVillagerData().profession().value()));
        String set = villager.level() instanceof ServerLevel level ? ContentEnvironments.trades(level, villager.blockPosition()).set() : "";
        TradeDef def = GATED.get(key(set, profession, offer.getBaseCostA().getItem(), offer.getCostB().getItem(), offer.getResult().getItem()));
        return def == null && !set.isEmpty() ? GATED.get(key("", profession, offer.getBaseCostA().getItem(), offer.getCostB().getItem(), offer.getResult().getItem())) : def;
    }

    private static boolean passes(TradeDef def, ServerPlayer player, Villager villager) {
        Level level = villager.level();
        BlockPos where = villager.blockPosition();
        if (!def.dimensions().isEmpty() && WorldWhere.outsideDimensions(level, def.dimensions())) { return false; }
        if (!def.environments().isEmpty() && WorldWhere.outsideEnvironments(level, where, def.environments())) { return false; }
        if (!def.seasons().isEmpty() && WorldWhere.outsideSeasons(level, "", def.seasons())) { return false; }
        if (!def.advancement().isEmpty() && !Advancements.has(player, def.advancement())) { return false; }
        return !def.standing().any() || def.standing().earnedBy(player);
    }

    public static MerchantOffers shown(Merchant trader, MerchantOffers offers) {
        if (GATED.isEmpty() || !(trader instanceof Villager villager) || !(villager.getTradingPlayer() instanceof ServerPlayer player)) { return offers; }
        MerchantOffers kept = new MerchantOffers();
        boolean hidden = false;
        for (MerchantOffer offer : offers) {
            TradeDef def = find(villager, offer);
            if (def == null || passes(def, player, villager)) { kept.add(offer); }
            else { hidden = true; }
        }
        return hidden ? kept : offers;
    }

    public static void scale(Villager villager, ServerPlayer player) {
        if (GATED.isEmpty()) { return; }
        for (MerchantOffer offer : villager.getOffers()) {
            TradeDef def = find(villager, offer);
            if (def == null) { continue; }
            PriceScaleDef scale = def.scale();
            if (scale == null || !passes(def, player, villager)) { continue; }
            Integer score = Standing.score(player, scale.objective());
            ItemStack base = offer.getBaseCostA();
            offer.addToSpecialPriceDiff(scale.apply(base.getCount(), score == null ? 0 : score, base.getMaxStackSize()) - base.getCount());
        }
    }
}
