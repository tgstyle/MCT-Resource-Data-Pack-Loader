package mctmods.resourcedatapackloader.common.util.worldgen;

import mctmods.resourcedatapackloader.common.generated.ContentFormats;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.BiomeDef;
import mctmods.resourcedatapackloader.common.worldgen.biome.ContentBiomes;
import mctmods.resourcedatapackloader.common.pack.loading.WorldgenFiles;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.GameData;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.neoforge.server.ServerLifecycleHooks;

public final class BiomeNames {
    private BiomeNames() {}

    @Nullable public static TagKey<Biome> tag(String type) {
        String named = ContentFormats.biomeTag(type);
        return named == null ? null : tagged(named);
    }

    public static boolean matches(List<String> wanted, Holder<Biome> biome) {
        if (wanted.isEmpty()) { return true; }
        for (String one : wanted) {
            if (hit(one, biome)) { return true; }
        }
        return false;
    }

    public static boolean known(String name) {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        return server == null || server.registryAccess().registryOrThrow(Registries.BIOME).holders().anyMatch(held -> hit(name, held));
    }

    private static boolean hit(String one, Holder<Biome> biome) {
        String trimmed = one.trim();
        if (trimmed.startsWith("#")) {
            TagKey<Biome> tag = tag(trimmed.substring(1));
            return tag != null && biome.is(tag);
        }
        ResourceLocation name = biome.unwrapKey().map(ResourceKey::location).orElse(null);
        return name != null && (trimmed.equalsIgnoreCase(shownName(name)) || trimmed.equalsIgnoreCase(name.toString()) || trimmed.equalsIgnoreCase(name.getPath()));
    }

    public static String title(Holder<Biome> biome) {
        ResourceLocation name = biome.unwrapKey().map(ResourceKey::location).orElse(null);
        if (name == null) { return ""; }
        StringBuilder title = new StringBuilder();
        for (String word : name.getPath().split("_")) {
            if (word.isEmpty()) { continue; }
            if (!title.isEmpty()) { title.append(' '); }
            title.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));
        }
        return title.toString();
    }

    @Nullable public static TagKey<Biome> tagged(String named) {
        ResourceLocation id = Registered.tagId(named);
        return id == null ? null : TagKey.create(Registries.BIOME, id);
    }

    public static Set<String> tagMembers(ResourceLocation tag) { return collect(tag, new LinkedHashSet<>()); }

    private static Set<String> collect(ResourceLocation tag, Set<ResourceLocation> visited) {
        Set<String> found = new LinkedHashSet<>();
        if (!visited.add(tag)) { return found; }
        JsonObject json = GameData.json(WorldgenFiles.id(ContentFormats.BIOME_TAGS, tag));
        if (json == null) { return found; }
        for (JsonElement element : Json.getJsonArray(json, "values", new JsonArray())) {
            String value = element.isJsonObject() ? Json.getString(element.getAsJsonObject(), "id", "") : element.getAsString();
            if (value.startsWith("#")) {
                ResourceLocation nested = ResourceLocation.tryParse(value.substring(1));
                if (nested != null) { found.addAll(collect(nested, visited)); }
            }
            else if (!value.isEmpty()) { found.add(value); }
        }
        return found;
    }

    private static String shownName(ResourceLocation biome) {
        BiomeDef def = ContentBiomes.def(biome);
        return def != null ? def.name() : Lang.vanilla("biome." + biome.getNamespace() + "." + biome.getPath());
    }

    public static boolean named(ResourceLocation biome, Collection<String> names) {
        if (names.isEmpty()) { return false; }
        Set<String> wanted = Settings.lower(names);
        return wanted.contains(biome.toString().toLowerCase(Locale.ROOT)) || wanted.contains(shownName(biome).toLowerCase(Locale.ROOT));
    }

    public static List<String> ids(Collection<String> names) {
        Set<String> out = new LinkedHashSet<>();
        Set<String> wanted = Settings.lower(names);
        for (String name : wanted) {
            if (name.indexOf(':') >= 0) { out.add(name); }
        }
        for (ResourceLocation biome : ContentBiomes.known()) {
            if (wanted.contains(shownName(biome).toLowerCase(Locale.ROOT))) { out.add(biome.toString()); }
        }
        return new ArrayList<>(out);
    }
}
