package mctmods.resourcedatapackloader.common.util.worldgen;

import mctmods.resourcedatapackloader.common.worldgen.biome.ContentBiomes;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.GameData;

import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class BiomeFilter {
    private static final String REGEX = "regex";
    private static final String AND = "and";
    private static final String OR = "or";
    private final Predicate<ResourceLocation> test;

    private BiomeFilter(Predicate<ResourceLocation> test) { this.test = test; }

    public static boolean allowsDimension(Collection<ResourceLocation> dimensions, boolean dimensionsAreBlacklist, ResourceLocation dimension) {
        if (dimensions.isEmpty()) { return true; }
        return dimensions.contains(dimension) != dimensionsAreBlacklist;
    }

    public static boolean blocked(Collection<ResourceLocation> named, Collection<TagKey<Biome>> tags, boolean biomesAreBlacklist, Holder<Biome> biome) { return matches(named, tags, biome) == biomesAreBlacklist; }

    public static boolean matches(Collection<ResourceLocation> named, Collection<TagKey<Biome>> tags, Holder<Biome> biome) {
        for (ResourceLocation id : named) {
            if (biome.is(id)) { return true; }
        }
        for (TagKey<Biome> tag : tags) {
            if (biome.is(tag)) { return true; }
        }
        return false;
    }

    public boolean matches(ResourceLocation biome) { return test.test(biome); }

    public static boolean any(List<BiomeFilter> filters, ResourceLocation biome) {
        for (BiomeFilter filter : filters) {
            if (filter.matches(biome)) { return true; }
        }
        return false;
    }

    public static List<ResourceLocation> ids(List<BiomeFilter> filters, Collection<ResourceLocation> candidates) {
        List<ResourceLocation> found = new ArrayList<>();
        for (ResourceLocation candidate : candidates) {
            if (any(filters, candidate)) { found.add(candidate); }
        }
        return found;
    }

    public static Set<ResourceLocation> registered() {
        Set<ResourceLocation> found = new LinkedHashSet<>(ContentBiomes.known());
        for (String id : GameData.modFiles("worldgen/biome")) {
            ResourceLocation parsed = ResourceLocation.tryParse(id);
            if (parsed != null) { found.add(parsed); }
        }
        return found;
    }

    public static List<BiomeFilter> read(String owner, String list, List<String> entries, boolean modIds) {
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
        try { parsed = JsonParser.parseString(entry); }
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
        return switch (form.getKey()) {
            case REGEX -> regex(owner, list, form.getValue());
            case AND -> combined(owner, list, form.getValue(), modIds, true);
            case OR -> combined(owner, list, form.getValue(), modIds, false);
            default -> {
                ContentLog.LOGGER.error("{} list {}: the entry {} uses '{}', which is not {}, {} or {}, ignoring it", owner, list, element, form.getKey(), REGEX, AND, OR);
                yield null;
            }
        };
    }

    private static BiomeFilter name(String entry, boolean modIds) {
        String wanted = entry.toLowerCase(Locale.ROOT);
        if (!modIds && wanted.startsWith("#")) {
            String named = wanted.substring(1);
            TagKey<Biome> tag = named.indexOf(':') >= 0 ? BiomeNames.tagged(named) : BiomeNames.tag(named);
            return new BiomeFilter(biome -> tag != null && tagged(tag, biome));
        }
        if (!modIds) { return new BiomeFilter(biome -> BiomeNames.named(biome, List.of(wanted))); }
        return new BiomeFilter(biome -> biome.getNamespace().equals(wanted));
    }

    private static boolean tagged(TagKey<Biome> tag, ResourceLocation biome) {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) { return BiomeNames.tagMembers(tag.location()).contains(biome.toString()); }
        return server.registryAccess().registryOrThrow(Registries.BIOME).getHolder(ResourceKey.create(Registries.BIOME, biome)).map(held -> held.is(tag)).orElse(false);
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
        BiomeFilter filter = new BiomeFilter(biome -> pattern.matcher(biome.toString()).matches());
        if (ids(List.of(filter), registered()).isEmpty()) { ContentLog.LOGGER.warn("{} list {}: the regex '{}' matches no registered biome", owner, list, text); }
        return filter;
    }

    @Nullable private static BiomeFilter combined(String owner, String list, JsonElement held, boolean modIds, boolean all) {
        String form = all ? AND : OR;
        if (!held.isJsonArray() || held.getAsJsonArray().isEmpty()) {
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

    private static boolean allMatch(List<BiomeFilter> parts, ResourceLocation biome) {
        for (BiomeFilter part : parts) {
            if (!part.matches(biome)) { return false; }
        }
        return true;
    }
}
