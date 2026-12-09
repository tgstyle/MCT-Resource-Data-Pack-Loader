package mctmods.resourcedatapackloader.common.anvils;

import mctmods.resourcedatapackloader.common.items.ItemModifiers;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemNeed;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserItemNeeds;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.AnvilUpdateEvent;

public final class AnvilRules {
    private static final String MATCH = "match";
    private static final String REPAIR_WITH = "repairWith";
    private static final String PER_UNIT = "repairPerUnit";
    private static final String PENALTY = "penalty";
    private static final String MULTIPLIER = "multiplier";
    private static final String FACTOR = "factor";
    private static final double MOST_MULTIPLIED = 100.0D;
    private static final int MOST_FACTOR = 16;
    private static final List<String> PENALTY_KEYS = Collections.singletonList(FACTOR);
    private static final List<Entry> RULES = new ArrayList<>();
    private static final ThreadLocal<EntityPlayer> WORKER = new ThreadLocal<>();
    private static final ThreadLocal<Integer> REFUSED = new ThreadLocal<>();

    private AnvilRules() {}

    private static final class Entry {
        private final ItemMatch match;
        private final AnvilMath.Rule rule;
        @Nullable private final ItemNeed needs;

        private Entry(ItemMatch match, AnvilMath.Rule rule, @Nullable ItemNeed needs) {
            this.match = match;
            this.rule = rule;
            this.needs = needs;
        }
    }

    static void reset() { RULES.clear(); }

    static int count() { return RULES.size(); }

    static boolean names(JsonObject json) { return json.has(MATCH); }

    static void read(ResourceLocation key, JsonObject json) {
        ItemMatch match = ItemMatch.parse(key, Json.text(json, MATCH, ""));
        if (match == null) { return; }
        ItemMatch with = null;
        if (json.has(REPAIR_WITH)) {
            with = ItemMatch.parse(key, Json.text(json, REPAIR_WITH, ""));
            if (with == null) { return; }
        }
        AnvilMath.Rule rule = new AnvilMath.Rule(with, Json.ranged(json, PER_UNIT, 0.25F, Float.MIN_VALUE, 1.0F, key), cost(key, json, "repairCost"), cost(key, json, "combineCost"), cost(key, json, "bookCost"), growth(key, json), Json.getBoolean(json, "repair", true), Json.getBoolean(json, "combine", true));
        RULES.add(new Entry(match, rule, ContentParserItemNeeds.gate("Anvil rule " + key, json)));
    }

    private static AnvilMath.Cost cost(ResourceLocation key, JsonObject json, String name) {
        if (!json.has(name)) { return AnvilMath.VANILLA_COST; }
        JsonElement held = json.get(name);
        Integer flat = Json.whole(held, 1, AnvilCosts.HIGHEST);
        if (flat != null) { return new AnvilMath.Cost(flat, 1.0D); }
        if (held.isJsonObject() && held.getAsJsonObject().size() == 1 && held.getAsJsonObject().has(MULTIPLIER)) {
            JsonElement times = held.getAsJsonObject().get(MULTIPLIER);
            if (times.isJsonPrimitive() && times.getAsJsonPrimitive().isNumber() && times.getAsDouble() > 0.0D && times.getAsDouble() <= MOST_MULTIPLIED) { return new AnvilMath.Cost(-1, times.getAsDouble()); }
        }
        ContentLog.LOGGER.error("Anvil rule {} gives {} the value {}, which is neither a whole number of levels from 1 to {} nor {\"{}\": a number above 0 up to {}}, so vanilla's cost is used", key, name, held, AnvilCosts.HIGHEST, MULTIPLIER, MOST_MULTIPLIED);
        return AnvilMath.VANILLA_COST;
    }

    private static int growth(ResourceLocation key, JsonObject json) {
        if (!json.has(PENALTY)) { return AnvilMath.VANILLA_GROWTH; }
        JsonElement held = json.get(PENALTY);
        if (Json.isString(held)) {
            String named = held.getAsString().trim().toLowerCase(Locale.ROOT);
            if ("vanilla".equals(named)) { return AnvilMath.VANILLA_GROWTH; }
            if ("none".equals(named)) { return AnvilMath.NO_GROWTH; }
        }
        else if (held.isJsonObject() && held.getAsJsonObject().has(FACTOR)) {
            Json.unknownKeys(held.getAsJsonObject(), PENALTY, PENALTY_KEYS);
            Integer factor = Json.whole(held.getAsJsonObject().get(FACTOR), 0, MOST_FACTOR);
            if (factor != null) { return factor; }
        }
        ContentLog.LOGGER.error("Anvil rule {} gives {} the value {}, which is not \"vanilla\", \"none\" or {\"{}\": a whole number from 0 to {}}, so vanilla's penalty is used", key, PENALTY, held, FACTOR, MOST_FACTOR);
        return AnvilMath.VANILLA_GROWTH;
    }

    @Nullable public static EntityPlayer worker() { return WORKER.get(); }

    public static void begin(EntityPlayer player) {
        WORKER.set(player);
        REFUSED.remove();
    }

    @Nullable public static Integer end() {
        WORKER.remove();
        Integer refused = REFUSED.get();
        REFUSED.remove();
        return refused;
    }

    static void apply(AnvilUpdateEvent event) {
        EntityPlayer player = WORKER.get();
        if (player == null || event.getLeft().isEmpty() || event.getRight().isEmpty()) { return; }
        AnvilMath.Rule rule = rule(event.getLeft(), player);
        if (rule == null) { return; }
        AnvilMath.Worked worked = AnvilMath.work(event.getLeft(), event.getRight(), event.getName(), player, rule);
        if (worked.output.isEmpty()) {
            REFUSED.set(worked.cost);
            event.setCanceled(true);
            return;
        }
        offer(event, worked.output, worked.cost, worked.material);
    }

    @Nullable private static AnvilMath.Rule rule(ItemStack left, EntityPlayer player) {
        AnvilMath.Rule keyed = ItemModifiers.repairRule(left.getItem());
        if (keyed != null) { return keyed; }
        Entry entry = RULES.isEmpty() ? null : ItemMatch.pick(RULES, each -> each.match, left);
        if (entry == null || (entry.needs != null && !entry.needs.met(player))) { return null; }
        return entry.rule;
    }

    public static void offer(AnvilUpdateEvent event, ItemStack output, int cost, int material) {
        event.setOutput(output);
        event.setCost(cost);
        event.setMaterialCost(material);
    }
}
