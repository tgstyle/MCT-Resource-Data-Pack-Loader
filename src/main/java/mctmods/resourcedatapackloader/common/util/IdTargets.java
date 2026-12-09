package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public final class IdTargets {
    private final List<ResourceLocation> ids = new ArrayList<>();
    private final List<String> namespaces = new ArrayList<>();
    private final List<Pattern> patterns = new ArrayList<>();
    private final List<String> words;

    private IdTargets(List<String> words) {
        for (String word : words) {
            if (word.startsWith("@")) { this.namespaces.add(word.substring(1)); }
            else if (isRegex(word)) { this.patterns.add(Pattern.compile(word.substring(1, word.length() - 1))); }
            else { this.ids.add(ContentParser.location(word)); }
        }
        this.words = words;
    }

    @Nullable public static IdTargets read(@Nullable JsonElement element, ResourceLocation file, String label) {
        if (element == null) { return null; }
        List<String> words = new ArrayList<>();
        if (element.isJsonArray()) {
            for (JsonElement entry : element.getAsJsonArray()) { addWord(words, entry, file, label); }
        }
        else { addWord(words, element, file, label); }
        return words.isEmpty() ? null : new IdTargets(words);
    }

    private static boolean isRegex(String word) {
        return word.length() > 1 && word.startsWith("/") && word.endsWith("/");
    }

    private static void addWord(List<String> words, JsonElement element, ResourceLocation file, String label) {
        String word = element.isJsonPrimitive() ? element.getAsString().trim() : "";
        if (word.isEmpty() || word.equals("@")) {
            ContentLog.LOGGER.error("{} {} has a target '{}' that is not a table id, @namespace or /regex/, skipping it", label, file, element);
            return;
        }
        if (isRegex(word)) {
            try {
                Pattern.compile(word.substring(1, word.length() - 1));
            }
            catch (PatternSyntaxException ex) {
                ContentLog.LOGGER.error("{} {} has target {} with a bad regex ({}), skipping it", label, file, word, ex.getDescription());
                return;
            }
        }
        else if (!word.startsWith("@") && ContentParser.location(word) == null) {
            ContentLog.LOGGER.error("{} {} has a target '{}' that is not a valid table id, skipping it", label, file, word);
            return;
        }
        words.add(word);
    }

    public boolean matches(ResourceLocation name) {
        if (ids.contains(name) || namespaces.contains(name.getNamespace())) { return true; }
        String full = name.toString();
        for (Pattern pattern : patterns) {
            if (pattern.matcher(full).matches()) { return true; }
        }
        return false;
    }

    @Override public boolean equals(Object other) { return other instanceof IdTargets && ((IdTargets) other).words.equals(words); }

    @Override public int hashCode() { return words.hashCode(); }

    @Override public String toString() { return words.toString(); }
}
