package mctmods.resourcedatapackloader.common.trades;

import mctmods.resourcedatapackloader.common.pack.definitions.villages.TradeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.WandererClearDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.neoforged.neoforge.event.village.WandererTradesEvent;

public final class ContentWanderers {
    private static final List<String> FILE_KEYS = List.of("trades", "clear");
    private static final List<String> TRADE_KEYS = List.of("sell", "buy", "buySecondary", "maxUses", "xp", "requires", "rare");
    private static final List<String> CLEAR_KEYS = List.of("rare", "requires", "sells", "buys");
    private static final List<TradeDef> GENERIC = new ArrayList<>();
    private static final List<TradeDef> RARE = new ArrayList<>();
    private static final List<WandererClearDef> CLEARS = new ArrayList<>();
    private static boolean loaded;

    private ContentWanderers() {}

    public static void load() {
        if (loaded) { return; }
        loaded = true;
        if (!Config.content.villagers()) { return; }
        Json.eachFile(PackManager.WANDERING_TRADERS, "wandering trader file", (key, contents) -> {
            if (!ContentRegistry.reserved(key)) { read(key, contents); }
        });
        int count = GENERIC.size() + RARE.size();
        if (count > 0) { Summary.info("wanderer_trades", "Loaded " + count + " wandering trader trade(s) from packs"); }
    }

    private static void read(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "wandering trader file");
        if (json == null) { return; }
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        if (json.has("clear")) {
            for (JsonObject element : Json.objectsOrSkip(Json.getJsonArray(json, "clear"), "A clear in {} is not an object, skipping it", key)) { readClear(key, element); }
        }
        if (!json.has("trades")) { return; }
        for (JsonObject element : Json.objectsOrSkip(Json.getJsonArray(json, "trades"), "A trade in {} is not an object, skipping it", key)) {
            Json.unknownKeys(element, "trades", TRADE_KEYS);
            boolean rare = Json.getBoolean(element, "rare", false);
            JsonObject plain = element.deepCopy();
            plain.remove("rare");
            TradeDef def = ContentVillagers.trade(key, plain);
            if (def != null) { (rare ? RARE : GENERIC).add(def); }
        }
    }

    private static void readClear(ResourceLocation key, JsonObject entry) {
        Json.unknownKeys(entry, "clear", CLEAR_KEYS);
        int pools = !entry.has("rare") ? WandererClearDef.BOTH : Json.getBoolean(entry, "rare", false) ? WandererClearDef.RARE : WandererClearDef.GENERIC;
        CLEARS.add(new WandererClearDef(key, pools, Json.strings(entry, "requires"), Json.strings(entry, "sells"), Json.strings(entry, "buys")));
    }

    public static void applyTrades(WandererTradesEvent event) {
        load();
        if (GENERIC.isEmpty() && RARE.isEmpty() && CLEARS.isEmpty()) { return; }
        List<VillagerTrades.ItemListing> vanillaRare = new ArrayList<>(event.getRareTrades());
        Set<ResourceLocation> emptied = clearTrades(event);
        int count = add(event.getGenericTrades(), GENERIC) + add(event.getRareTrades(), RARE);
        if (event.getRareTrades().isEmpty() && !vanillaRare.isEmpty()) {
            event.getRareTrades().addAll(vanillaRare);
            ContentLog.LOGGER.error("The wandering trader would have no rare trade left after the clears in {}, and the game cannot pick a rare trade from an empty pool, so the rare trades stay. Add a rare trade or give the clear a sells or buys", emptied);
        }
        if (count > 0) { Summary.info("content_wanderer_trades", "Added " + count + " wandering trader trade(s) from packs"); }
    }

    private static int add(List<VillagerTrades.ItemListing> listings, List<TradeDef> defs) {
        int count = 0;
        for (TradeDef def : defs) {
            ContentTrade listing = ContentVillagers.listing(def);
            if (listing == null) { continue; }
            listings.add(listing);
            count++;
        }
        return count;
    }

    private static Set<ResourceLocation> clearTrades(WandererTradesEvent event) {
        Set<ResourceLocation> emptied = new LinkedHashSet<>();
        int removed = 0;
        for (WandererClearDef def : CLEARS) {
            if (!ContentRegistry.available(def.requires(), def.key())) { continue; }
            ItemSelection sells = ContentTradeFilter.selector(def.key(), "sells", def.sells());
            ItemSelection buys = ContentTradeFilter.selector(def.key(), "buys", def.buys());
            if (sells == null && !def.sells().isEmpty() || buys == null && !def.buys().isEmpty()) { continue; }
            if ((def.pools() & WandererClearDef.GENERIC) != 0) { removed += ContentTradeFilter.apply(event.getGenericTrades(), sells, buys); }
            if ((def.pools() & WandererClearDef.RARE) != 0) {
                removed += ContentTradeFilter.apply(event.getRareTrades(), sells, buys);
                if (sells == null && buys == null) { emptied.add(def.key()); }
            }
        }
        if (removed > 0) { Summary.info("content_wanderer_clears", "Cleared " + removed + " wandering trader trade list(s) from packs"); }
        return emptied;
    }
}
