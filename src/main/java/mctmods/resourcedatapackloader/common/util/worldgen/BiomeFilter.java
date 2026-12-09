package mctmods.resourcedatapackloader.common.util.worldgen;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class BiomeFilter {
    private static final String REGEX = "regex";
    private static final String AND = "and";
    private static final String OR = "or";
    private final Predicate<Biome> test;

    private BiomeFilter(Predicate<Biome> test) { this.test = test; }

    public static boolean allowsDimension(Collection<Integer> dimensions, boolean dimensionsAreBlacklist, int dimension) {
        if (dimensions.isEmpty()) { return true; }
        return dimensions.contains(dimension) != dimensionsAreBlacklist;
    }

    public static boolean blocked(Collection<Biome> named, Collection<BiomeDictionary.Type> types, boolean biomesAreBlacklist, Biome biome) { return matches(named, types, biome) == biomesAreBlacklist; }

    public static boolean matches(Collection<Biome> named, Collection<BiomeDictionary.Type> types, Biome biome) {
        if (named.contains(biome)) { return true; }
        for (BiomeDictionary.Type type : types) {
            if (BiomeDictionary.hasType(biome, type)) { return true; }
        }
        return false;
    }

    public boolean matches(Biome biome) { return test.test(biome); }

    public static boolean any(List<BiomeFilter> filters, Biome biome) {
        for (BiomeFilter filter : filters) {
            if (filter.matches(biome)) { return true; }
        }
        return false;
    }

    public static List<BiomeFilter> read(String owner, String list, String[] entries, boolean modIds) {
        List<BiomeFilter> found = new ArrayList<>();
        for (String entry : entries) {
            BiomeFilter filter = entry(owner, list, entry.trim(), modIds);
            if (filter != null) { found.add(filter); }
        }
        return found;
    }

    @Nullable private static BiomeFilter entry(String owner, String list, String entry, boolean modIds) {
        if (!entry.startsWith("{")) { return name(entry, modIds); }
        JsonElement parsed;
        try { parsed = Json.parse(entry); }
        catch (JsonParseException ex) {
            ContentLog.LOGGER.error("{} list {}: the entry {} is not valid JSON, ignoring it", owner, list, entry);
            return null;
        }
        return node(owner, list, parsed, modIds);
    }

    @Nullable private static BiomeFilter node(String owner, String list, JsonElement element, boolean modIds) {
        if (element.isJsonPrimitive()) { return name(element.getAsString().trim(), modIds); }
        if (!element.isJsonObject() || element.getAsJsonObject().size() != 1) {
            ContentLog.LOGGER.error("{} list {}: the entry {} must be a name or an object holding one of {}, {} or {}, ignoring it", owner, list, element, REGEX, AND, OR);
            return null;
        }
        Map.Entry<String, JsonElement> form = element.getAsJsonObject().entrySet().iterator().next();
        switch (form.getKey()) {
            case REGEX: return regex(owner, list, form.getValue());
            case AND: return combined(owner, list, form.getValue(), modIds, true);
            case OR: return combined(owner, list, form.getValue(), modIds, false);
            default:
                ContentLog.LOGGER.error("{} list {}: the entry {} uses '{}', which is not {}, {} or {}, ignoring it", owner, list, element, form.getKey(), REGEX, AND, OR);
                return null;
        }
    }

    private static BiomeFilter name(String entry, boolean modIds) {
        String wanted = entry.toLowerCase(Locale.ROOT);
        if (!modIds) { return new BiomeFilter(biome -> BiomeNames.named(biome, Collections.singleton(wanted))); }
        return new BiomeFilter(biome -> {
            ResourceLocation id = biome.getRegistryName();
            return id != null && id.getNamespace().equals(wanted);
        });
    }

    @Nullable private static BiomeFilter regex(String owner, String list, JsonElement held) {
        if (!held.isJsonPrimitive()) {
            ContentLog.LOGGER.error("{} list {}: {} must be a text pattern, ignoring the entry", owner, list, REGEX);
            return null;
        }
        String text = held.getAsString();
        Pattern pattern;
        try { pattern = Pattern.compile(text); }
        catch (PatternSyntaxException ex) {
            ContentLog.LOGGER.error("{} list {}: the regex '{}' is not valid ({}), ignoring that entry", owner, list, text, ex.getDescription());
            return null;
        }
        BiomeFilter filter = new BiomeFilter(biome -> {
            ResourceLocation id = biome.getRegistryName();
            return id != null && pattern.matcher(id.toString()).matches();
        });
        if (!anyRegistered(filter)) { ContentLog.LOGGER.warn("{} list {}: the regex '{}' matches no registered biome", owner, list, text); }
        return filter;
    }

    private static boolean anyRegistered(BiomeFilter filter) {
        for (Biome biome : ForgeRegistries.BIOMES) {
            if (filter.matches(biome)) { return true; }
        }
        return false;
    }

    @Nullable private static BiomeFilter combined(String owner, String list, JsonElement held, boolean modIds, boolean all) {
        String form = all ? AND : OR;
        if (!held.isJsonArray() || held.getAsJsonArray().size() == 0) {
            ContentLog.LOGGER.error("{} list {}: {} must be a list with at least one entry, ignoring the entry", owner, list, form);
            return null;
        }
        List<BiomeFilter> parts = new ArrayList<>();
        for (JsonElement part : held.getAsJsonArray()) {
            BiomeFilter filter = node(owner, list, part, modIds);
            if (filter == null) { return null; }
            parts.add(filter);
        }
        return new BiomeFilter(biome -> all ? allMatch(parts, biome) : any(parts, biome));
    }

    private static boolean allMatch(List<BiomeFilter> parts, Biome biome) {
        for (BiomeFilter part : parts) {
            if (!part.matches(biome)) { return false; }
        }
        return true;
    }
}
