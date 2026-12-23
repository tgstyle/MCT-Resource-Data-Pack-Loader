package mctmods.resourcedatapackloader.common.generators;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Placeholders;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;

public final class GeneratorSelect {
    private static final String TAG_PREFIX = "#";
    private static final String NAMESPACE_ALL = ":*";
    private static final Pattern LITERAL = Pattern.compile("[a-z0-9_.\\-/:]+");

    private GeneratorSelect() {}

    public static List<Map<String, String>> matches(GeneratorFile file, Map<ResourceLocation, Set<ResourceLocation>> itemTags) {
        Map<String, Map<String, String>> found = new LinkedHashMap<>();
        switch (file.kind()) {
            case VALUES:
                values(file, found);
                break;
            case ITEMS:
            case BLOCKS:
            case ENTITIES:
                for (String entry : file.entries()) { entry(file, entry.trim(), itemTags, found); }
                break;
            default:
                break;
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

    private static void entry(GeneratorFile file, String entry, Map<ResourceLocation, Set<ResourceLocation>> itemTags, Map<String, Map<String, String>> found) {
        if (entry.isEmpty()) { return; }
        if (entry.startsWith(TAG_PREFIX)) { tag(file, entry.substring(TAG_PREFIX.length()), itemTags, found); }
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
        ResourceLocation id = ResourceLocation.tryParse(entry);
        if (id == null) { ContentLog.LOGGER.error("Generator {}: '{}' is not a valid id, skipping it", file.id(), entry); }
        else { add(found, id); }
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

    private static void tag(GeneratorFile file, String name, Map<ResourceLocation, Set<ResourceLocation>> itemTags, Map<String, Map<String, String>> found) {
        ResourceLocation id = ResourceLocation.tryParse(name);
        if (id == null) {
            ContentLog.LOGGER.error("Generator {}: '#{}' is not a valid tag id, skipping it", file.id(), name);
            return;
        }
        Set<ResourceLocation> members = new TreeSet<>();
        Set<ResourceLocation> reloaded = file.kind() == GeneratorFile.Kind.ITEMS ? itemTags.get(id) : null;
        if (reloaded != null) { members.addAll(reloaded); }
        else { members(registry(file), id, members); }
        for (ResourceLocation key : members) { add(found, key); }
        ContentLog.LOGGER.info("Generator tag #{} matched {} entry(ies)", name, members.size());
    }

    private static <T> void members(Registry<T> registry, ResourceLocation id, Set<ResourceLocation> out) {
        registry.getTag(TagKey.create(registry.key(), id)).ifPresent(set -> set.forEach(holder -> holder.unwrapKey().ifPresent(key -> out.add(key.location()))));
    }

    private static Registry<?> registry(GeneratorFile file) {
        return switch (file.kind()) {
            case ITEMS -> BuiltInRegistries.ITEM;
            case BLOCKS -> BuiltInRegistries.BLOCK;
            default -> BuiltInRegistries.ENTITY_TYPE;
        };
    }

    private static Set<ResourceLocation> keys(GeneratorFile file) { return new TreeSet<>(registry(file).keySet()); }

    private static void add(Map<String, Map<String, String>> found, ResourceLocation key) {
        Map<String, String> fields = new LinkedHashMap<>();
        fields.put("id", key.toString());
        fields.put("namespace", key.getNamespace());
        fields.put("path", key.getPath());
        fields.put("name", key.getPath());
        found.put(key.toString(), fields);
    }
}
