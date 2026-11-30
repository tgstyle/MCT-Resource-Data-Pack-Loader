package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.io.port.cross.CrossJson;
import mctmods.resourcedatapackloader.common.pack.io.port.cross.CrossStacks;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.json.JsonTree;

import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.JsonOps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.TagParser;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;

final class SwapEntry {
    static final List<String> FILE_KEYS = List.of("requires", "swaps", "remainder", "transfer", "recipes", "template", "edit", "scriptFile", "script", "types", "before_swaps");
    private static final List<String> SWAP_KEYS = List.of("from", "to", "output", "recipes", "except", "types", "paths");
    private static final List<String> FROM_KEYS = List.of("names", "namespaces", "tags");
    private static final List<String> SCOPE_KEYS = List.of("names", "namespaces", "outputs", "regex", "inputs");
    private static final String CUSTOM_DATA = "minecraft:custom_data";
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final List<SwapEntry> ALL = new ArrayList<>();
    private final ItemSelection from = new ItemSelection("Recipe swap", "replaces");
    private final RecipeSelector scope = new RecipeSelector();
    private final RecipeSelector except = new RecipeSelector();
    private final RecipeTypeFilter types = new RecipeTypeFilter();
    private final List<String> paths = new ArrayList<>();
    private final ResourceLocation key;
    private final ResourceLocation to;
    private final boolean output;
    private final boolean scoped;
    private final boolean tagged;
    private Set<ResourceLocation> named = Set.of();
    @Nullable private JsonObject data;

    private SwapEntry(ResourceLocation key, ResourceLocation to, boolean output, boolean scoped, boolean tagged) {
        this.key = key;
        this.to = to;
        this.output = output;
        this.scoped = scoped;
        this.tagged = tagged;
    }

    static List<SwapEntry> all() {
        if (GENERATION.stale()) {
            ALL.clear();
            if (Config.recipes.swaps()) { Json.eachObject(PackManager.RECIPE_SWAPS, "recipe swap file", SwapEntry::readFile); }
        }
        return Collections.unmodifiableList(ALL);
    }

    Set<ResourceLocation> items() { return named; }

    Set<ResourceLocation> tags() { return from.tags(); }

    ResourceLocation to() { return to; }

    ResourceLocation key() { return key; }

    boolean tagged() { return tagged; }

    boolean foreign(String type) { return types.matches(type); }

    List<String> paths() { return paths; }

    boolean output() { return output; }

    boolean unscoped() { return !scoped; }

    boolean inScope(ResourceLocation id) { return !scoped || scope.matchesName(id); }

    boolean inScope(Recipe<?> recipe) { return scoped && scope.matchesInput(recipe); }

    boolean excepts() { return !except.isEmpty(); }

    boolean excludes(ResourceLocation id, @Nullable Recipe<?> recipe, ItemStack made) { return except.matchesName(id) || except.matchesOutput(made) || recipe != null && except.matchesInput(recipe); }

    @Nullable JsonObject data() { return data; }

    private static void readFile(ResourceLocation key, JsonObject json) {
        if (!ContentRegistry.available(Json.strings(json, "requires"), key)) { return; }
        if (!json.has("swaps") && (json.has("remainder") || json.has("transfer") || json.has("template") || json.has("edit") || json.has("script") || json.has("scriptFile"))) { return; }
        if (!json.has("swaps")) {
            ContentLog.LOGGER.error("Recipe swap file {} has no swaps array, ignoring it", key);
            return;
        }
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        for (JsonObject element : Json.objectsOrSkip(Json.getJsonArray(json, "swaps"), "A swap in {} is not an object, skipping it", key)) {
            SwapEntry entry = read(key, element);
            if (entry != null) { ALL.add(entry); }
        }
    }

    @Nullable private static SwapEntry read(ResourceLocation key, JsonObject json) {
        if (!json.has("from") || !json.get("from").isJsonObject()) {
            ContentLog.LOGGER.error("A swap in {} needs a from object, skipping it", key);
            return null;
        }
        Json.unknownKeys(json, "swaps", SWAP_KEYS);
        Json.unknownKeys(json.getAsJsonObject("from"), "from", FROM_KEYS);
        String target = Json.getString(json, "to", "");
        boolean tagged = target.startsWith("#");
        int brace = tagged ? -1 : target.indexOf('{');
        ResourceLocation id = tagged ? Registered.tagId(target) : itemId(key, brace < 0 ? target : target.substring(0, brace).trim());
        if (id == null) {
            if (tagged) { ContentLog.LOGGER.error("The to tag '{}' of a swap in {} is not a valid name, skipping it", target, key); }
            else { ContentLog.LOGGER.error("A swap in {} needs a valid to item, skipping it", key); }
            return null;
        }
        if (json.has("recipes") && !json.get("recipes").isJsonObject()) {
            ContentLog.LOGGER.error("A swap in {} has a recipes value that is not an object, skipping it", key);
            return null;
        }
        boolean scoped = json.has("recipes");
        SwapEntry entry = new SwapEntry(key, id, Json.getBoolean(json, "output", false), scoped, tagged);
        entry.from.read(json.getAsJsonObject("from"), key);
        if (entry.from.unnamed()) {
            ContentLog.LOGGER.error("The from of a swap in {} names nothing, skipping it", key);
            return null;
        }
        entry.from.unknown();
        entry.named = new LinkedHashSet<>(entry.from.items());
        if (entry.named.isEmpty() && entry.from.tags().isEmpty()) {
            ContentLog.LOGGER.error("The from of a swap in {} matches no registered item, skipping it", key);
            return null;
        }
        if (!tagged && entry.named.contains(id)) {
            ContentLog.LOGGER.error("The to item {} of a swap in {} is matched by its own from, skipping it", id, key);
            return null;
        }
        if (scoped) { entry.readScope(key, json.getAsJsonObject("recipes")); }
        if (json.has("except") && !json.get("except").isJsonObject()) { ContentLog.LOGGER.error("A swap in {} has an except value that is not an object, ignoring it", key); }
        else if (json.has("except")) {
            Json.unknownKeys(json.getAsJsonObject("except"), "except", SCOPE_KEYS);
            entry.except.read(key, json.getAsJsonObject("except"));
        }
        if (brace >= 0) { entry.data = data(key, id, target.substring(brace)); }
        entry.readTypes(key, json);
        return entry;
    }

    @Nullable private static JsonObject data(ResourceLocation key, ResourceLocation id, String written) {
        try {
            CompoundTag held = CrossStacks.up(id.toString(), TagParser.parseTag(written)).getCompound(CrossJson.COMPONENTS);
            JsonObject out = new JsonObject();
            for (String name : held.getAllKeys()) {
                Tag value = Objects.requireNonNull(held.get(name));
                out.add(name, CUSTOM_DATA.equals(name) ? new JsonPrimitive(value.toString()) : NbtOps.INSTANCE.convertTo(JsonOps.INSTANCE, value));
            }
            return out.isEmpty() ? null : out;
        }
        catch (CommandSyntaxException wrong) {
            ContentLog.LOGGER.error("The item nbt '{}' in {} is not valid, so it is ignored: {}", written, key, wrong.getMessage());
            return null;
        }
    }

    @Nullable private static ResourceLocation itemId(ResourceLocation key, String target) {
        Item item = ContentStacks.find(key, target);
        return item == null ? null : BuiltInRegistries.ITEM.getKey(item);
    }

    private void readTypes(ResourceLocation key, JsonObject json) {
        types.read(key, json);
        List<String> listed = Json.strings(json, "paths");
        if (!listed.isEmpty() && types.isEmpty()) {
            ContentLog.LOGGER.error("A swap in {} has paths but no types, ignoring its paths", key);
            return;
        }
        for (String path : listed) {
            if (JsonTree.badPath(path)) { ContentLog.LOGGER.error("The path '{}' in {} has an empty part, skipping it", path, key); }
            else { paths.add(path); }
        }
    }

    private void readScope(ResourceLocation key, JsonObject recipes) {
        Json.unknownKeys(recipes, "recipes", SCOPE_KEYS);
        if (recipes.has("outputs")) { ContentLog.LOGGER.error("A swap in {} has outputs in its recipes, which a swap does not read, ignoring it", key); }
        JsonObject limits = new JsonObject();
        for (String member : new String[] {"names", "namespaces", "regex", "inputs"}) {
            if (recipes.has(member)) { limits.add(member, recipes.get(member)); }
        }
        scope.read(key, limits);
    }
}
