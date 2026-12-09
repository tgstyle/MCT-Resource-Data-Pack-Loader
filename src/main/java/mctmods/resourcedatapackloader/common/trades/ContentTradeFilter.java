package mctmods.resourcedatapackloader.common.trades;

import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.trading.MerchantOffer;

public final class ContentTradeFilter implements VillagerTrades.ItemListing {
    private final VillagerTrades.ItemListing inner;
    @Nullable private final ItemSelection sells;
    @Nullable private final ItemSelection buys;

    public ContentTradeFilter(VillagerTrades.ItemListing inner, @Nullable ItemSelection sells, @Nullable ItemSelection buys) {
        this.inner = inner;
        this.sells = sells;
        this.buys = buys;
    }

    @Nullable @Override public MerchantOffer getOffer(@Nonnull Entity trader, @Nonnull RandomSource random) {
        MerchantOffer offer = inner.getOffer(trader, random);
        return offer == null || removed(offer) ? null : offer;
    }

    private boolean removed(MerchantOffer offer) {
        if (sells != null && !sells.matches(offer.getResult())) { return false; }
        return buys == null || buys.matches(offer.getBaseCostA()) || buys.matches(offer.getCostB());
    }

    public static int apply(List<VillagerTrades.ItemListing> listings, @Nullable ItemSelection sells, @Nullable ItemSelection buys) {
        int count = listings.size();
        if (sells == null && buys == null) { listings.clear(); }
        else { listings.replaceAll(inner -> new ContentTradeFilter(inner, sells, buys)); }
        return count;
    }

    @Nullable public static ItemSelection selector(ResourceLocation key, String name, List<String> texts) {
        if (texts.isEmpty()) { return null; }
        ItemSelection selection = new ItemSelection("Clear " + name, "matches");
        selection.readNames(texts, key);
        if (!selection.items().isEmpty() || !selection.tags().isEmpty()) { return selection; }
        ContentLog.LOGGER.error("Clear in {} has {} selector {} that matches no item, skipping the clear", key, name, texts);
        return null;
    }
}
