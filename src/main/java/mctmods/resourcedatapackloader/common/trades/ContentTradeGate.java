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
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.world.World;
import net.minecraftforge.event.village.MerchantTradeOffersEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.VillagerRegistry;

public final class ContentTradeGate {
    private static final Map<String, TradeDef> GATED = new HashMap<>();

    private ContentTradeGate() {}

    public static boolean active() { return !GATED.isEmpty(); }

    public static void gate(String set, TradeDef def, ItemStack buy, ItemStack buySecondary, ItemStack sell) {
        if (!def.gated()) { return; }
        String key = key(set, new ResourceLocation(def.profession), buy, buySecondary, sell);
        TradeDef prior = GATED.put(key, def);
        if (prior != null && !prior.key.equals(def.key)) { LastWins.replaced("Trade condition", "the trade's items", prior.key, def.key); }
    }

    public static void summarize() { if (active()) { Summary.info("content_trade_gate", "Gated " + GATED.size() + " villager trade(s) by player condition"); } }

    private static String key(String set, ResourceLocation profession, ItemStack buy, ItemStack buySecondary, ItemStack sell) { return set + "#" + profession + "|" + id(buy) + "|" + id(buySecondary) + "|" + id(sell); }

    private static String id(ItemStack stack) {
        if (stack.isEmpty()) { return ""; }
        ResourceLocation name = stack.getItem().getRegistryName();
        return name + "@" + stack.getMetadata();
    }

    @SubscribeEvent public static void onOffers(MerchantTradeOffersEvent event) {
        MerchantRecipeList list = event.getList();
        EntityPlayer player = event.getPlayer();
        if (list == null || player == null || player.world.isRemote || !(event.getMerchant() instanceof EntityVillager)) { return; }
        EntityVillager villager = (EntityVillager) event.getMerchant();
        VillagerRegistry.VillagerProfession profession = villager.getProfessionForge();
        ResourceLocation professionName = profession.getRegistryName();
        if (professionName == null) { return; }
        BlockPos where = new BlockPos(villager);
        String set = ContentEnvironments.trades(villager.world, where).set;
        for (int i = list.size() - 1; i >= 0; i--) {
            MerchantRecipe recipe = list.get(i);
            TradeDef def = GATED.get(key(set, professionName, recipe.getItemToBuy(), recipe.getSecondItemToBuy(), recipe.getItemToSell()));
            if (def == null && !set.isEmpty()) { def = GATED.get(key("", professionName, recipe.getItemToBuy(), recipe.getSecondItemToBuy(), recipe.getItemToSell())); }
            if (def == null) { continue; }
            if (!passes(def, player, villager.world, where)) { list.remove(i); }
            else if (def.scale != null) { list.set(i, scaled(recipe, def.scale, player)); }
        }
    }

    private static boolean passes(TradeDef def, EntityPlayer player, World world, BlockPos where) {
        if (!def.dimensions.isEmpty() && !WorldWhere.inDimensions(world, def.dimensions)) { return false; }
        if (!def.environments.isEmpty() && WorldWhere.outsideEnvironments(world, where, def.environments)) { return false; }
        if (!def.seasons.isEmpty() && WorldWhere.outsideSeasons(world, "", def.seasons)) { return false; }
        if (!def.advancement.isEmpty() && !Advancements.has(player, def.advancement)) { return false; }
        return !def.standing.any() || def.standing.earnedBy(player);
    }

    private static MerchantRecipe scaled(MerchantRecipe recipe, PriceScaleDef scale, EntityPlayer player) {
        @Nullable Integer score = Standing.score(player, scale.objective);
        ItemStack buy = recipe.getItemToBuy().copy();
        buy.setCount(scale.apply(buy.getCount(), score == null ? 0 : score, buy.getMaxStackSize()));
        return new ScaledRecipe(recipe, buy);
    }
}
