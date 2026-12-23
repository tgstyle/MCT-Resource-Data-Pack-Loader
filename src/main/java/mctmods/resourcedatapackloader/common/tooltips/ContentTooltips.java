package mctmods.resourcedatapackloader.common.tooltips;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.clientevents.WhenReach;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;

public final class ContentTooltips {
    public static final int NO_POSITION = Integer.MIN_VALUE;
    private static final String SHIFT = "shift";
    private static final String POSITION = "position";
    private static final String REPLACE = "replace";
    private static final String POTION = "potion";
    private static final String HOLDS = "holds";
    private static final String FOOD = "food";
    private static final List<String> FILE_KEYS = List.of("items", "enchantments");
    private static final String CLEAR = "clear";
    private static final String REGEX = "regex";
    private static final List<String> ITEM_KEYS = List.of("item", FOOD, POTION, "lines", SHIFT, POSITION, REPLACE, "when", CLEAR, REGEX);
    private static final List<String> ENCHANTMENT_KEYS = List.of("enchantment", "lines", SHIFT, POSITION, REPLACE, "when");
    private static final List<Entry> ITEMS = new ArrayList<>();
    private static final Map<ResourceLocation, List<Rule>> ENCHANTMENTS = new HashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private ContentTooltips() {}

    public static boolean none() {
        if (!GENERATION.stale()) { return ITEMS.isEmpty() && ENCHANTMENTS.isEmpty(); }
        ITEMS.clear();
        ENCHANTMENTS.clear();
        if (!Config.content.tooltips() || Config.content.vanillaClients()) { return true; }
        Json.eachObject(PackManager.TOOLTIPS, "tooltip file", ContentTooltips::read);
        boolean none = ITEMS.isEmpty() && ENCHANTMENTS.isEmpty();
        if (!none) { Summary.info("tooltips", "Loaded tooltip lines for " + ITEMS.size() + " item(s) and " + ENCHANTMENTS.size() + " enchantment(s)"); }
        return none;
    }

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
        CardWhen when = null;
        JsonObject written = Json.object(entry, "when");
        if (!written.entrySet().isEmpty()) {
            when = CardParser.when(holdsObject(written), key, "Tooltip");
            List<String> unreadable = WhenReach.serverOnly(when);
            if (!unreadable.isEmpty()) {
                ContentLog.LOGGER.error("A tooltip entry in {} has when keys {}, which are only testable on the server, skipping the entry", key, unreadable);
                return null;
            }
        }
        List<Line> parsed = new ArrayList<>();
        for (String raw : lines) { parsed.add(new Line(key, raw)); }
        return new Rule(parsed, shift, position, replace, when, "tooltip " + key, clear, regex);
    }

    private static JsonObject holdsObject(JsonObject when) {
        if (!when.has(HOLDS) || !when.get(HOLDS).isJsonPrimitive()) { return when; }
        JsonObject copy = new JsonObject();
        for (Map.Entry<String, JsonElement> each : when.entrySet()) { copy.add(each.getKey(), each.getValue()); }
        JsonObject holds = new JsonObject();
        holds.addProperty("item", when.get(HOLDS).getAsString());
        copy.add(HOLDS, holds);
        return copy;
    }

    public static boolean anyWhen(Predicate<CardWhen> test) {
        none();
        for (Entry entry : ITEMS) {
            if (entry.rule().when != null && test.test(entry.rule().when)) { return true; }
        }
        for (List<Rule> rules : ENCHANTMENTS.values()) {
            for (Rule rule : rules) {
                if (rule.when != null && test.test(rule.when)) { return true; }
            }
        }
        return false;
    }

    public static boolean needsStages() { return anyWhen(when -> !when.tag.isEmpty() || !when.noTag.isEmpty()); }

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
            ItemMatch match = ItemMatch.parseFood(key, Json.getString(entry, "item", ""), Json.getBoolean(entry, FOOD, false));
            String named = Json.text(entry, POTION, "");
            Holder<Potion> potion = named.isEmpty() ? null : Registered.holder(BuiltInRegistries.POTION, ResourceLocation.tryParse(named));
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
            ResourceLocation enchantment = ResourceLocation.tryParse(name);
            if (enchantment == null || lines.isEmpty()) {
                ContentLog.LOGGER.error("An enchantments entry in {} needs an enchantment id and at least one line, skipping '{}'", key, name);
                continue;
            }
            Rule rule = rule(key, entry, "enchantments", lines, false, null);
            if (rule != null) { ENCHANTMENTS.computeIfAbsent(enchantment, ignored -> new ArrayList<>()).add(rule); }
        }
    }

    public static List<Rule> forItem(ItemStack stack) {
        List<Rule> rules = new ArrayList<>();
        for (Entry entry : ITEMS) {
            if (entry.match().matches(stack) && (entry.potion() == null || potionOf(stack, entry.potion()))) { rules.add(entry.rule()); }
        }
        return rules;
    }

    private static boolean potionOf(ItemStack stack, Holder<Potion> wanted) {
        PotionContents contents = stack.get(DataComponents.POTION_CONTENTS);
        return contents != null && contents.potion().filter(held -> held.value() == wanted.value()).isPresent();
    }

    public static List<Rule> forEnchantment(ResourceLocation enchantment) { return ENCHANTMENTS.getOrDefault(enchantment, List.of()); }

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

        public String render(ItemStack stack, String translated, @Nullable HolderLookup.Provider access) {
            if (translated.indexOf('{') < 0) { return translated; }
            if (!translated.equals(seen)) {
                seen = translated;
                seenText = TooltipText.parse(file, translated);
            }
            return seenText.plain() ? translated : seenText.fill(stack, access);
        }
    }

    public static final class Rule {
        public final List<Line> lines;
        public final boolean shift;
        public final int position;
        public final boolean replace;
        @Nullable public final CardWhen when;
        public final String source;
        public final boolean clear;
        @Nullable public final Pattern regex;

        public boolean trims() { return clear || regex != null; }

        private Rule(List<Line> lines, boolean shift, int position, boolean replace, @Nullable CardWhen when, String source, boolean clear, @Nullable Pattern regex) {
            this.clear = clear;
            this.regex = regex;
            this.when = when;
            this.source = source;
            this.lines = lines;
            this.shift = shift;
            this.position = position;
            this.replace = replace;
        }
    }

    private record Entry(ItemMatch match, @Nullable Holder<Potion> potion, Rule rule) {}
}
