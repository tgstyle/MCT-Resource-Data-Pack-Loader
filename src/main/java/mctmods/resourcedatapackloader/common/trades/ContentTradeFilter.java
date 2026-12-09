package mctmods.resourcedatapackloader.common.trades;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.GameData;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;

public final class ContentTradeFilter {
    private static final String TAGS = "tags/villager_trade/";
    private static final String TRADES = "villager_trade/";

    private ContentTradeFilter() {}

    @Nullable public static ItemSelection selector(Identifier key, String name, List<String> texts) {
        if (texts.isEmpty()) { return null; }
        ItemSelection selection = new ItemSelection("Clear " + name, "matches");
        selection.readNames(texts, key);
        if (selection.items().isEmpty() && selection.tags().isEmpty()) {
            ContentLog.LOGGER.error("Clear in {} has {} selector {} that matches no item, skipping the clear", key, name, texts);
            return null;
        }
        if (!selection.tags().isEmpty()) { ContentLog.LOGGER.warn("Clear in {} has {} selector {} naming an item tag, which this line cannot read while trades are built, so the tag matches nothing", key, name, texts); }
        return selection;
    }

    public static void apply(Identifier set, List<String> held, Set<Identifier> based, @Nullable ItemSelection sells, @Nullable ItemSelection buys) {
        if (sells == null && buys == null) {
            held.clear();
            based.add(set);
            return;
        }
        if (based.add(set)) { held.addAll(members(set, new LinkedHashSet<>())); }
        held.removeIf(trade -> removed(trade, sells, buys));
    }

    private static List<String> members(Identifier tag, Set<Identifier> seen) {
        List<String> found = new ArrayList<>();
        Identifier at = tag.withPath(TAGS + tag.getPath() + PackManager.JSON_SUFFIX);
        if (!seen.add(tag) || !GameData.has(at)) { return found; }
        JsonObject json = GameData.json(at);
        if (json == null || !json.has("values") || !json.get("values").isJsonArray()) { return found; }
        for (JsonElement value : json.getAsJsonArray("values")) {
            String text = value.isJsonObject() && value.getAsJsonObject().has("id") ? value.getAsJsonObject().get("id").getAsString() : value.isJsonPrimitive() ? value.getAsString() : "";
            if (text.startsWith("#")) {
                Identifier nested = Identifier.tryParse(text.substring(1));
                if (nested != null) { found.addAll(members(nested, seen)); }
            }
            else if (!text.isEmpty()) { found.add(text); }
        }
        return found;
    }

    private static boolean removed(String trade, @Nullable ItemSelection sells, @Nullable ItemSelection buys) {
        Identifier id = Identifier.tryParse(trade);
        JsonObject json = id == null ? null : GameData.json(id.withPath(TRADES + id.getPath() + PackManager.JSON_SUFFIX));
        if (json == null) { return false; }
        if (sells != null && !matches(sells, json, "gives")) { return false; }
        return buys == null || matches(buys, json, "wants") || matches(buys, json, "additional_wants");
    }

    private static boolean matches(ItemSelection selection, JsonObject trade, String member) {
        JsonElement stack = trade.get(member);
        if (stack == null || !stack.isJsonObject() || !stack.getAsJsonObject().has("id")) { return false; }
        Identifier item = Identifier.tryParse(stack.getAsJsonObject().get("id").getAsString());
        return item != null && selection.matches(Set.of(item), Map.of());
    }
}
