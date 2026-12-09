package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public final class LootTargets {
    public static final String TARGET = "target";
    public static final String TARGET_TYPE = "targetType";
    private static final String OTHER = "other";
    private static final List<String> TYPES = List.of("chest", "block", "entity", "fishing", "gift", "barter", "archaeology");
    private final List<ResourceLocation> ids = new ArrayList<>();
    private final List<String> namespaces = new ArrayList<>();
    private final List<Pattern> patterns = new ArrayList<>();
    private final String type;
    private final String key;

    private LootTargets(List<String> words, String type) {
        for (String word : words) {
            if (word.startsWith("@")) { this.namespaces.add(word.substring(1)); }
            else if (isRegex(word)) { this.patterns.add(Pattern.compile(word.substring(1, word.length() - 1))); }
            else { this.ids.add(ContentParser.location(word)); }
        }
        this.type = type;
        this.key = words + "|" + type;
    }

    @Nullable public static LootTargets read(JsonObject json, ResourceLocation file, String kind) {
        List<String> words = new ArrayList<>();
        if (json.has(TARGET)) {
            JsonElement target = json.get(TARGET);
            if (target.isJsonArray()) {
                for (JsonElement element : target.getAsJsonArray()) { addWord(words, element, file, kind); }
            }
            else { addWord(words, target, file, kind); }
        }
        String type = null;
        if (json.has(TARGET_TYPE)) {
            JsonElement element = json.get(TARGET_TYPE);
            type = element.isJsonPrimitive() ? element.getAsString().trim().toLowerCase(Locale.ROOT) : "";
            if (!TYPES.contains(type)) {
                ContentLog.LOGGER.error("{} {} has targetType '{}', which is not one of {}, ignoring it", kind, file, element, TYPES);
                return null;
            }
        }
        if (words.isEmpty() && type == null) {
            ContentLog.LOGGER.error("{} {} has no usable target table or targetType, ignoring it", kind, file);
            return null;
        }
        return new LootTargets(words, type);
    }

    private static boolean isRegex(String word) { return word.length() > 1 && word.startsWith("/") && word.endsWith("/"); }

    private static void addWord(List<String> words, JsonElement element, ResourceLocation file, String kind) {
        String word = element.isJsonPrimitive() ? element.getAsString().trim() : "";
        if (word.isEmpty() || word.equals("@")) {
            ContentLog.LOGGER.error("{} {} has a target '{}' that is not a table id, @namespace or /regex/, skipping it", kind, file, element);
            return;
        }
        if (isRegex(word)) {
            try {
                Pattern.compile(word.substring(1, word.length() - 1));
            }
            catch (PatternSyntaxException ex) {
                ContentLog.LOGGER.error("{} {} has target {} with a bad regex ({}), skipping it", kind, file, word, ex.getDescription());
                return;
            }
        }
        else if (!word.startsWith("@") && ContentParser.location(word) == null) {
            ContentLog.LOGGER.error("{} {} has a target '{}' that is not a valid table id, skipping it", kind, file, word);
            return;
        }
        words.add(word);
    }

    public static String typeOf(ResourceLocation name) {
        String path = name.getPath();
        if (path.startsWith("chests/")) { return "chest"; }
        if (path.startsWith("blocks/")) { return "block"; }
        if (path.startsWith("entities/")) { return "entity"; }
        if (path.startsWith("gameplay/fishing")) { return "fishing"; }
        if (path.startsWith("gameplay/hero_of_the_village/") || path.equals("gameplay/cat_morning_gift")) { return "gift"; }
        if (path.equals("gameplay/piglin_bartering")) { return "barter"; }
        if (path.startsWith("archaeology/")) { return "archaeology"; }
        return OTHER;
    }

    public boolean matches(ResourceLocation name) {
        if (type != null && !type.equals(typeOf(name))) { return false; }
        if (ids.isEmpty() && namespaces.isEmpty() && patterns.isEmpty()) { return true; }
        if (ids.contains(name) || namespaces.contains(name.getNamespace())) { return true; }
        String full = name.toString();
        for (Pattern pattern : patterns) {
            if (pattern.matcher(full).matches()) { return true; }
        }
        return false;
    }

    @Override public boolean equals(Object other) { return other instanceof LootTargets && ((LootTargets) other).key.equals(key); }

    @Override public int hashCode() { return key.hashCode(); }
}
