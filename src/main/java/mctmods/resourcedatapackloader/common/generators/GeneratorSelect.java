package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Placeholders;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;

public final class GeneratorSelect {
    private static final String TAG_PREFIX = "#";
    private static final String NAMESPACE_ALL = ":*";
    private static final Pattern LITERAL = Pattern.compile("[a-z0-9_.\\-/:]+");

    private GeneratorSelect() {}

    public static List<Map<String, String>> matches(GeneratorFile file) { return matches(file, tag -> Set.of()); }

    public static List<Map<String, String>> matches(GeneratorFile file, Function<ResourceLocation, Set<ResourceLocation>> tags) {
        Map<String, Map<String, String>> found = new LinkedHashMap<>();
        switch (file.kind()) {
            case VALUES -> values(file, found);
            case ITEMS, BLOCKS, ENTITIES -> { for (String entry : file.entries()) { entry(file, entry.trim(), found, tags); } }
            default -> { }
        }
        if (found.isEmpty()) { ContentLog.LOGGER.info("Generator {}: {} matched 0", file.id(), file.selector()); }
        return new ArrayList<>(found.values());
    }

    private static void values(GeneratorFile file, Map<String, Map<String, String>> found) {
        if (!file.selector().isJsonArray()) {
            ContentLog.LOGGER.error("Generator {}: 'values' must be a list of objects, skipping it", file.id());
            return;
        }
        int index = 0;
        for (JsonElement value : file.selector().getAsJsonArray()) {
            if (value.isJsonObject()) {
                Placeholders.Fields fields = new Placeholders.Fields();
                flatten("", value.getAsJsonObject(), fields);
                found.put(String.valueOf(index), fields);
            }
            else { ContentLog.LOGGER.warn("Generator {}: 'values' entry {} is not an object, skipping it", file.id(), index); }
            index++;
        }
    }

    private static void flatten(String prefix, JsonObject object, Placeholders.Fields fields) {
        for (Map.Entry<String, JsonElement> entry : object.entrySet()) {
            String name = prefix + entry.getKey();
            JsonElement value = entry.getValue();
            if (value.isJsonObject()) { flatten(name + ".", value.getAsJsonObject(), fields); }
            else if (value.isJsonPrimitive()) { fields.put(name, value.getAsJsonPrimitive()); }
        }
    }

    private static void entry(GeneratorFile file, String entry, Map<String, Map<String, String>> found, Function<ResourceLocation, Set<ResourceLocation>> tags) {
        if (entry.isEmpty()) { return; }
        if (entry.startsWith(TAG_PREFIX)) { tag(file, entry.substring(TAG_PREFIX.length()), found, tags); }
        else if (entry.endsWith(NAMESPACE_ALL)) {
            String namespace = entry.substring(0, entry.length() - 1);
            for (ResourceLocation key : keys(file)) {
                if (key.toString().startsWith(namespace)) { add(found, key); }
            }
        }
        else if (LITERAL.matcher(entry).matches()) { literal(file, entry, found); }
        else { regex(file, entry, found); }
    }

    private static void literal(GeneratorFile file, String entry, Map<String, Map<String, String>> found) {
        ResourceLocation key = ResourceLocation.tryParse(entry);
        if (key == null) { ContentLog.LOGGER.error("Generator {}: '{}' is not a valid id, skipping the entry", file.id(), entry); }
        else { add(found, key); }
    }

    private static void regex(GeneratorFile file, String entry, Map<String, Map<String, String>> found) {
        Pattern pattern;
        try { pattern = Pattern.compile(entry); }
        catch (PatternSyntaxException ex) {
            ContentLog.LOGGER.error("Generator {}: '{}' is neither an id nor a valid regex: {}", file.id(), entry, ex.getDescription());
            return;
        }
        for (ResourceLocation key : keys(file)) {
            if (pattern.matcher(key.toString()).matches()) { add(found, key); }
        }
    }

    private static void tag(GeneratorFile file, String name, Map<String, Map<String, String>> found, Function<ResourceLocation, Set<ResourceLocation>> tags) {
        ResourceLocation tag = ResourceLocation.tryParse(name);
        if (file.kind() != GeneratorFile.Kind.ITEMS || tag == null) {
            ContentLog.LOGGER.error("Generator {}: '#{}' is not an item tag, tags are read for items only, skipping the entry", file.id(), name);
            return;
        }
        Set<ResourceLocation> members = tags.apply(tag);
        for (ResourceLocation key : members) { add(found, key); }
        ContentLog.LOGGER.info("Generator tag #{} matched {} entries", name, members.size());
    }

    @SuppressWarnings("deprecation") private static Collection<ResourceLocation> keys(GeneratorFile file) {
        Set<ResourceLocation> keys = switch (file.kind()) {
            case ITEMS -> BuiltInRegistries.ITEM.keySet();
            case BLOCKS -> BuiltInRegistries.BLOCK.keySet();
            default -> BuiltInRegistries.ENTITY_TYPE.keySet();
        };
        return new TreeSet<>(keys);
    }

    private static void add(Map<String, Map<String, String>> found, ResourceLocation key) {
        Map<String, String> fields = new LinkedHashMap<>();
        fields.put("id", key.toString());
        fields.put("namespace", key.getNamespace());
        fields.put("path", key.getPath());
        fields.put("name", key.getPath());
        found.put(key.toString(), fields);
    }
}
