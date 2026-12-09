package mctmods.resourcedatapackloader.mixin.world.entity.npc;

import mctmods.resourcedatapackloader.common.rules.ContentTradeSwitch;
import mctmods.resourcedatapackloader.common.trades.ContentTradeFilter;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractVillager.class) public abstract class AbstractVillagerMixin {
    @Inject(method = "getOffers", at = @At("RETURN"), cancellable = true) private void rdpl$offers(CallbackInfoReturnable<MerchantOffers> cir) {
        AbstractVillager self = (AbstractVillager) (Object) this;
        MerchantOffers shown = self instanceof Villager villager ? ContentTradeSwitch.offers(villager) : null;
        MerchantOffers out = shown == null ? cir.getReturnValue() : shown;
        out.removeIf(AbstractVillagerMixin::rdpl$disabled);
        if (shown != null) { cir.setReturnValue(shown); }
    }

    @Inject(method = "addOffersFromItemListings", at = @At("HEAD"), cancellable = true) private void rdpl$rerollFiltered(MerchantOffers givenMerchantOffers, VillagerTrades.ItemListing[] newTrades, int maxNumbers, CallbackInfo ci) {
        if (Arrays.stream(newTrades).noneMatch(ContentTradeFilter.class::isInstance)) { return; }
        AbstractVillager self = (AbstractVillager) (Object) this;
        List<VillagerTrades.ItemListing> left = new ArrayList<>(Arrays.asList(newTrades));
        int added = 0;
        while (added < maxNumbers && !left.isEmpty()) {
            MerchantOffer offer = left.remove(self.getRandom().nextInt(left.size())).getOffer(self, self.getRandom());
            if (offer == null) { continue; }
            givenMerchantOffers.add(offer);
            added++;
        }
        ci.cancel();
    }

    @Unique private static boolean rdpl$disabled(MerchantOffer offer) { return ContentDisabled.disabled(offer.getBaseCostA()) || ContentDisabled.disabled(offer.getCostB()) || ContentDisabled.disabled(offer.getResult()); }
}
