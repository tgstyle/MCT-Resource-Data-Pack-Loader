package mctmods.resourcedatapackloader.common.tooltips;

import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.syncdata.DataCheck;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.common.util.entity.WornCheck;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.Nullable;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionType;
import net.minecraft.potion.PotionUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class ContentTooltips {
    public static final int NO_POSITION = Integer.MIN_VALUE;
    private static final String SHIFT = "shift";
    private static final String POSITION = "position";
    private static final String REPLACE = "replace";
    private static final String CLEAR = "clear";
    private static final String REGEX = "regex";
    private static final String POTION = "potion";
    private static final String DATA = "data";
    private static final String HOLDS = "holds";
    private static final String ADVANCEMENT = "advancement";
    private static final List<String> WHEN_KEYS = Collections.unmodifiableList(Arrays.asList(DATA, "worn", HOLDS, ADVANCEMENT));
    private static final List<String> FILE_KEYS = Collections.unmodifiableList(Arrays.asList("items", "enchantments"));
    private static final List<String> ITEM_KEYS = Collections.unmodifiableList(Arrays.asList("item", POTION, "lines", SHIFT, POSITION, REPLACE, "when", CLEAR, REGEX));
    private static final List<String> ENCHANTMENT_KEYS = Collections.unmodifiableList(Arrays.asList("enchantment", "lines", SHIFT, POSITION, REPLACE, "when"));
    private static final List<Entry> ITEMS = new ArrayList<>();
    private static final Map<Enchantment, List<Rule>> ENCHANTMENTS = new HashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private ContentTooltips() {}

    public static boolean none() {
        if (GENERATION.stale()) {
            ITEMS.clear();
            ENCHANTMENTS.clear();
            if (Config.content.tooltips && !Config.content.vanillaClients) {
                Json.eachObject(PackManager.TOOLTIPS, "tooltip file", ContentTooltips::read);
                if (wanted()) { Summary.info("tooltips", "Loaded tooltip lines for " + ITEMS.size() + " item entry/entries and " + ENCHANTMENTS.size() + " enchantment(s)"); }
            }
        }
        return !wanted();
    }

    private static boolean wanted() { return !ITEMS.isEmpty() || !ENCHANTMENTS.isEmpty(); }

    @Nullable private static Pattern regex(ResourceLocation key, JsonObject entry) {
        String pattern = Json.getString(entry, REGEX, "");
        if (pattern.isEmpty()) { return null; }
        try { return Pattern.compile(pattern); }
        catch (PatternSyntaxException e) {
            ContentLog.LOGGER.error("An items entry in {} for item '{}' has the regex '{}', which is not a valid pattern, ignoring the regex", key, Json.getString(entry, "item", ""), pattern);
            return null;
        }
    }

    @Nullable private static Rule rule(ResourceLocation key, JsonObject entry, String kind, List<String> lines, boolean clear, @Nullable Pattern regex) {
        boolean shift = Json.getBoolean(entry, SHIFT, false);
        boolean replace = Json.getBoolean(entry, REPLACE, false);
        int position = Json.getInt(entry, POSITION, NO_POSITION);
        if (position < 0 && position != NO_POSITION) {
            ContentLog.LOGGER.error("An {} entry in {} has position {}, which is not a whole number of 0 or more, skipping it", kind, key, position);
            return null;
        }
        if (replace && position == NO_POSITION && regex == null) {
            ContentLog.LOGGER.error("An {} entry in {} sets replace without position, so its lines are added at the end", kind, key);
            replace = false;
        }
        List<DataCheck> data = Collections.emptyList();
        JsonObject when = Json.object(entry, "when");
        for (Map.Entry<String, JsonElement> each : when.entrySet()) {
            if (!WHEN_KEYS.contains(each.getKey())) {
                ContentLog.LOGGER.error("A tooltip entry in {} has a when key '{}', which tooltips cannot test, skipping the entry", key, each.getKey());
                return null;
            }
        }
        if (when.has(DATA)) { data = DataCheck.parse(when.get(DATA), "A tooltip entry", "when", key); }
        ItemStack holds = ItemStack.EMPTY;
        if (when.has(HOLDS)) {
            holds = ContentStacks.parse(key, Json.trimmed(when, HOLDS, ""), 1);
            if (holds.isEmpty()) {
                ContentLog.LOGGER.error("A tooltip entry in {} has a when holds that is not an item, skipping the entry", key);
                return null;
            }
        }
        List<Line> parsed = new ArrayList<>();
        for (String raw : lines) { parsed.add(new Line(key, raw)); }
        return new Rule(parsed, shift, position, replace, data, WornCheck.parse(when, key, "Tooltip"), holds, Json.trimmed(when, ADVANCEMENT, ""), clear, regex);
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "items", new JsonArray()), "An items entry in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, "items", ITEM_KEYS);
            List<String> lines = Json.strings(entry, "lines");
            boolean clear = Json.getBoolean(entry, CLEAR, false);
            Pattern regex = regex(key, entry);
            if (lines.isEmpty() && !clear && regex == null) {
                ContentLog.LOGGER.error("An items entry in {} has no lines, skipping it", key);
                continue;
            }
            ItemMatch match = ItemMatch.parse(key, Json.getString(entry, "item", ""));
            String named = Json.trimmed(entry, POTION, "");
            PotionType potion = named.isEmpty() ? null : Registries.find(ForgeRegistries.POTION_TYPES, new ResourceLocation(named));
            if (!named.isEmpty() && potion == null) {
                ContentLog.LOGGER.error("An items entry in {} names the potion '{}', which is not a known potion type, skipping it", key, named);
                continue;
            }
            Rule rule = match == null ? null : rule(key, entry, "items", lines, clear, regex);
            if (rule != null) { ITEMS.add(new Entry(match, potion, rule)); }
        }
        for (JsonObject entry : Json.objectsOrSkip(Json.getJsonArray(json, "enchantments", new JsonArray()), "An enchantments entry in {} is not an object, skipping it", key)) {
            Json.unknownKeys(entry, "enchantments", ENCHANTMENT_KEYS);
            List<String> lines = Json.strings(entry, "lines");
            String name = Json.getString(entry, "enchantment", "");
            Enchantment enchantment = name.isEmpty() ? null : Registries.find(ForgeRegistries.ENCHANTMENTS, new ResourceLocation(name));
            if (enchantment == null || lines.isEmpty()) {
                ContentLog.LOGGER.error("An enchantments entry in {} needs a known enchantment and at least one line, skipping '{}'", key, name);
                continue;
            }
            Rule rule = rule(key, entry, "enchantments", lines, false, null);
            if (rule != null) { ENCHANTMENTS.computeIfAbsent(enchantment, ignored -> new ArrayList<>()).add(rule); }
        }
    }

    public static List<Rule> forItem(ItemStack stack) {
        List<Rule> rules = new ArrayList<>();
        for (Entry entry : ITEMS) {
            if (entry.match.matches(stack) && (entry.potion == null || PotionUtils.getPotionFromItem(stack) == entry.potion)) { rules.add(entry.rule); }
        }
        return rules;
    }

    public static List<Rule> forEnchantment(Enchantment enchantment) { return ENCHANTMENTS.getOrDefault(enchantment, new ArrayList<>()); }

    public static final class Line {
        private final Object file;
        private final String raw;
        private String seen;
        private TooltipText seenText;

        private Line(Object file, String raw) {
            this.file = file;
            this.raw = raw;
            this.seen = raw;
            this.seenText = TooltipText.parse(file, raw);
        }

        public String raw() { return raw; }

        public String render(ItemStack stack, String translated) {
            if (translated.indexOf('{') < 0) { return translated; }
            if (!translated.equals(seen)) {
                seen = translated;
                seenText = TooltipText.parse(file, translated);
            }
            return seenText.plain() ? translated : seenText.fill(stack);
        }
    }

    public static final class Rule {
        public final List<Line> lines;
        public final boolean shift;
        public final int position;
        public final boolean replace;
        public final List<DataCheck> data;
        public final WornCheck worn;
        public final ItemStack holds;
        public final String advancement;
        public final boolean clear;
        @Nullable public final Pattern regex;

        public boolean trims() { return clear || regex != null; }

        private Rule(List<Line> lines, boolean shift, int position, boolean replace, List<DataCheck> data, WornCheck worn, ItemStack holds, String advancement, boolean clear, @Nullable Pattern regex) {
            this.clear = clear;
            this.regex = regex;
            this.data = data;
            this.worn = worn;
            this.holds = holds;
            this.advancement = advancement;
            this.lines = lines;
            this.shift = shift;
            this.position = position;
            this.replace = replace;
        }
    }

    private static final class Entry {
        private final ItemMatch match;
        @Nullable private final PotionType potion;
        private final Rule rule;

        private Entry(ItemMatch match, @Nullable PotionType potion, Rule rule) {
            this.match = match;
            this.potion = potion;
            this.rule = rule;
        }
    }
}
