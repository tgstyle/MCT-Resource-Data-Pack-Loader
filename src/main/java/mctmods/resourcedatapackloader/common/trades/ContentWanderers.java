package mctmods.resourcedatapackloader.common.trades;

import mctmods.resourcedatapackloader.common.pack.definitions.villages.TradeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.WandererClearDef;
import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineCompat;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.trading.TradeSets;

public final class ContentWanderers {
    private static final List<String> FILE_KEYS = List.of("trades", "clear");
    private static final List<String> TRADE_KEYS = List.of("sell", "buy", "buySecondary", "maxUses", "xp", "requires", "rare");
    private static final List<String> CLEAR_KEYS = List.of("rare", "requires", "sells", "buys");
    private static final String TAGS = "tags/villager_trade/";
    private static final String TRADES = "villager_trade/wandering_trader/";
    private static final Identifier COMMON = TradeSets.WANDERING_TRADER_COMMON.identifier();
    private static final Identifier UNCOMMON = TradeSets.WANDERING_TRADER_UNCOMMON.identifier();
    private static final Identifier BUYING = TradeSets.WANDERING_TRADER_BUYING.identifier();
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

    private static void read(Identifier key, String contents) {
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

    private static void readClear(Identifier key, JsonObject entry) {
        Json.unknownKeys(entry, "clear", CLEAR_KEYS);
        int pools = !entry.has("rare") ? WandererClearDef.BOTH : Json.getBoolean(entry, "rare", false) ? WandererClearDef.RARE : WandererClearDef.GENERIC;
        CLEARS.add(new WandererClearDef(key, pools, Json.strings(entry, "requires"), Json.strings(entry, "sells"), Json.strings(entry, "buys")));
    }

    public static void generateTrades() {
        load();
        if (GENERIC.isEmpty() && RARE.isEmpty() && CLEARS.isEmpty()) { return; }
        Map<Identifier, List<String>> tags = new LinkedHashMap<>();
        for (Identifier set : List.of(COMMON, UNCOMMON, BUYING)) { tags.put(set, new ArrayList<>()); }
        Set<Identifier> emptied = new LinkedHashSet<>();
        Set<Identifier> replaced = clearTrades(tags, emptied);
        int count = add(tags.get(COMMON), GENERIC, "generic") + add(tags.get(UNCOMMON), RARE, "rare");
        if (replaced.contains(UNCOMMON) && tags.get(UNCOMMON).isEmpty()) {
            replaced.remove(UNCOMMON);
            ContentLog.LOGGER.error("The wandering trader would have no rare trade left after the clears in {}, and the game cannot pick a rare trade from an empty pool, so the rare trades stay. Add a rare trade or give the clear a sells or buys", emptied);
        }
        for (Map.Entry<Identifier, List<String>> tag : tags.entrySet()) {
            if (tag.getValue().isEmpty() && !replaced.contains(tag.getKey())) { continue; }
            JsonObject json = new JsonObject();
            json.addProperty("replace", replaced.contains(tag.getKey()));
            JsonArray values = new JsonArray();
            for (String value : tag.getValue()) { values.add(value); }
            json.add("values", values);
            GeneratedResources.put(PackType.SERVER_DATA, tag.getKey().getNamespace(), TAGS + tag.getKey().getPath() + PackManager.JSON_SUFFIX, json.toString());
        }
        if (count > 0) { Summary.info("content_wanderer_trades", "Added " + count + " wandering trader trade(s) from packs"); }
    }

    private static int add(List<String> held, List<TradeDef> defs, String pool) {
        int count = 0;
        for (TradeDef def : defs) {
            ContentTrade.Listing listing = ContentVillagers.listing(def);
            if (listing == null) { continue; }
            Identifier trade = def.key().withPath(TRADES + def.key().getPath() + "/" + pool + "_" + ++count);
            GeneratedResources.put(PackType.SERVER_DATA, trade.getNamespace(), "villager_trade/" + trade.getPath() + PackManager.JSON_SUFFIX, LineCompat.lootOut(ContentTrade.json(def, listing.buy(), listing.buySecondary(), listing.sell())).toString());
            held.add(trade.toString());
        }
        return count;
    }

    private static Set<Identifier> clearTrades(Map<Identifier, List<String>> tags, Set<Identifier> emptied) {
        Set<Identifier> replaced = new LinkedHashSet<>();
        Set<Identifier> based = new HashSet<>();
        for (WandererClearDef def : CLEARS) {
            if (!ContentRegistry.available(def.requires(), def.key())) { continue; }
            ItemSelection sells = ContentTradeFilter.selector(def.key(), "sells", def.sells());
            ItemSelection buys = ContentTradeFilter.selector(def.key(), "buys", def.buys());
            if (sells == null && !def.sells().isEmpty() || buys == null && !def.buys().isEmpty()) { continue; }
            if ((def.pools() & WandererClearDef.GENERIC) != 0) {
                clearSet(COMMON, tags, based, replaced, sells, buys);
                clearSet(BUYING, tags, based, replaced, sells, buys);
            }
            if ((def.pools() & WandererClearDef.RARE) != 0) {
                clearSet(UNCOMMON, tags, based, replaced, sells, buys);
                if (sells == null && buys == null) { emptied.add(def.key()); }
            }
        }
        if (!replaced.isEmpty()) { Summary.info("content_wanderer_clears", "Cleared " + replaced.size() + " wandering trader trade list(s) from packs"); }
        return replaced;
    }

    private static void clearSet(Identifier set, Map<Identifier, List<String>> tags, Set<Identifier> based, Set<Identifier> replaced, ItemSelection sells, ItemSelection buys) {
        replaced.add(set);
        ContentTradeFilter.apply(set, tags.get(set), based, sells, buys);
    }
}
