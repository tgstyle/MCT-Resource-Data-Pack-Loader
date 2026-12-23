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
import java.util.TreeSet;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;

public final class GeneratorSelect {
    private static final String TAG_PREFIX = "#";
    private static final String NAMESPACE_ALL = ":*";
    private static final String META_MARK = "@";
    private static final Pattern LITERAL = Pattern.compile("[a-z0-9_.\\-/:]+(@[0-9]+)?");

    private GeneratorSelect() {}

    public static List<Map<String, String>> matches(GeneratorFile file) {
        Map<String, Map<String, String>> found = new LinkedHashMap<>();
        switch (file.kind()) {
            case VALUES:
                values(file, found);
                break;
            case ITEMS:
            case BLOCKS:
            case ENTITIES:
                for (String entry : file.entries()) { entry(file, entry.trim(), found); }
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

    private static void entry(GeneratorFile file, String entry, Map<String, Map<String, String>> found) {
        if (entry.isEmpty()) { return; }
        if (entry.startsWith(TAG_PREFIX)) { ore(entry.substring(TAG_PREFIX.length()), found); }
        else if (entry.endsWith(NAMESPACE_ALL)) {
            String namespace = entry.substring(0, entry.length() - 1);
            for (ResourceLocation key : keys(file)) {
                if (key.toString().startsWith(namespace)) { add(found, key, null); }
            }
        }
        else if (LITERAL.matcher(entry).matches()) { literal(entry, found); }
        else { regex(file, entry, found); }
    }

    private static void literal(String entry, Map<String, Map<String, String>> found) {
        int mark = entry.indexOf(META_MARK);
        String id = mark < 0 ? entry : entry.substring(0, mark);
        add(found, new ResourceLocation(id), mark < 0 ? null : entry.substring(mark + 1));
    }

    private static void regex(GeneratorFile file, String entry, Map<String, Map<String, String>> found) {
        Pattern pattern;
        try { pattern = Pattern.compile(entry); }
        catch (PatternSyntaxException ex) {
            ContentLog.LOGGER.error("Generator {}: '{}' is neither an id nor a valid regex: {}", file.id(), entry, ex.getDescription());
            return;
        }
        for (ResourceLocation key : keys(file)) {
            if (pattern.matcher(key.toString()).matches()) { add(found, key, null); }
        }
    }

    private static void ore(String name, Map<String, Map<String, String>> found) {
        int stacks = 0;
        for (ItemStack stack : OreDictionary.getOres(name, false)) {
            ResourceLocation key = stack.getItem().getRegistryName();
            if (key == null) { continue; }
            add(found, key, String.valueOf(stack.getMetadata()));
            stacks++;
        }
        ContentLog.LOGGER.info("Generator tag #{} matched {} stack(s)", name, stacks);
    }

    private static Collection<ResourceLocation> keys(GeneratorFile file) {
        switch (file.kind()) {
            case ITEMS: return new TreeSet<>(ForgeRegistries.ITEMS.getKeys());
            case BLOCKS: return new TreeSet<>(ForgeRegistries.BLOCKS.getKeys());
            default: return new TreeSet<>(ForgeRegistries.ENTITIES.getKeys());
        }
    }

    private static void add(Map<String, Map<String, String>> found, ResourceLocation key, @Nullable String meta) {
        Map<String, String> fields = new LinkedHashMap<>();
        fields.put("id", key.toString());
        fields.put("namespace", key.getNamespace());
        fields.put("path", key.getPath());
        fields.put("name", key.getPath());
        if (meta != null) { fields.put("meta", meta); }
        found.put(key + (meta == null ? "" : META_MARK + meta), fields);
    }
}
