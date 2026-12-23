package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.loading.ContentOwners;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.mixin.integration.forge.IJsonContext;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryModifiable;

public final class RecipeOverrides {
    private static final String KEPT = ", leaving the original in place";
    private static final String CONSTANTS = "_constants.json";
    private static final String CONDITIONS = "conditions";
    private static final String ITEM = "item";
    private static final String REMOVE = "remove";
    private static final String EXTENSION = "." + PackManager.JSON;
    private static final Map<String, JsonContext> CONTEXTS = new HashMap<>();
    private static final Map<String, Boolean> REGISTERED = new HashMap<>();
    private static final Set<ResourceLocation> SERVED = new HashSet<>();
    private static final Map<ResourceLocation, String> SERVED_TEXT = new HashMap<>();
    private static int overridden;
    private static int skipped;
    private static int removed;

    private RecipeOverrides() {}

    private static boolean disabled() { return Config.recipes.disableOverrides || PackManager.get().isEmpty(); }

    public static BiFunction<Path, Path, Boolean> wrap(BiFunction<Path, Path, Boolean> original) {
        boolean overrides = !disabled();
        boolean skipMissing = Config.recipes.skipMissingItems;
        if (!overrides && !skipMissing) { return original; }
        return (root, file) -> {
            if (overrides && serve(root, file)) { return Boolean.TRUE; }
            if (skipMissing && skip(root, file)) { return Boolean.TRUE; }
            return original.apply(root, file);
        };
    }

    @Nullable private static String[] locate(Path root, Path file) {
        String relative = root.relativize(file).toString().replace('\\', '/');
        if (!relative.endsWith(EXTENSION) || relative.startsWith("_")) { return null; }
        String modid = modIdOf(root);
        if (modid == null) { return null; }
        return new String[] {modid, relative.substring(0, relative.length() - EXTENSION.length())};
    }

    private static boolean serve(Path root, Path file) {
        String[] at = locate(root, file);
        if (at == null) { return false; }
        String modid = at[0];
        String path = at[1];
        String contents = PackManager.get().read(modid, path, PackManager.RECIPES, PackManager.JSON);
        if (contents == null) { return false; }
        ResourceLocation key = new ResourceLocation(modid, path);
        if (Config.reload.recipes) { SERVED_TEXT.put(key, contents); }
        if (isRemoval(key, contents)) {
            SERVED.add(key);
            removed++;
            return true;
        }
        IRecipe recipe = build(key, contents, context(modid, root));
        if (recipe == null) { return false; }
        ContentOwners.as(modid, () -> ForgeRegistries.RECIPES.register(recipe.setRegistryName(key)));
        SERVED.add(key);
        overridden++;
        return true;
    }

    private static boolean skip(Path root, Path file) {
        String[] at = locate(root, file);
        if (at == null) { return false; }
        String modid = at[0];
        JsonObject json = read(file);
        if (json == null) { return false; }
        String missing = findMissing(json, modid);
        if (missing == null) { return false; }
        if (!conditionsPass(json, modid, root)) { return false; }
        String path = at[1];
        ContentLog.LOGGER.debug("Skipping recipe {}:{}, it uses '{}' which is not registered", modid, path, missing);
        skipped++;
        return true;
    }

    private static void logFailure(ResourceLocation key, String stage, Exception ex) {
        ContentLog.LOGGER.error("Parsing error in recipe {} while {}" + KEPT + ": {}", key, stage, ex.getMessage());
        ContentLog.LOGGER.debug("Recipe {} failed while {}", key, stage, ex);
    }

    private static boolean skipPackRecipe(ResourceLocation key, String contents, String namespace) {
        JsonObject json = JsonUtils.gsonDeserialize(Json.GSON, contents, JsonObject.class);
        if (json == null) { return false; }
        String missing = findMissing(json, namespace);
        if (missing == null) { return false; }
        ContentLog.LOGGER.debug("Skipping pack recipe {}, it uses '{}' which is not registered", key, missing);
        skipped++;
        return true;
    }

    @Nullable private static JsonObject read(Path file) {
        try {
            return JsonUtils.gsonDeserialize(Json.GSON, Json.readText(file), JsonObject.class);
        }
        catch (IOException | IllegalArgumentException | JsonParseException ex) { return null; }
    }

    private static boolean conditionsPass(JsonObject json, String modid, Path root) {
        try { return CraftingHelper.processConditions(json, CONDITIONS, context(modid, root)); }
        catch (RuntimeException ex) { return false; }
    }

    @Nullable private static String findMissing(JsonElement element, String modid) {
        if (element.isJsonArray()) {
            for (JsonElement child : element.getAsJsonArray()) {
                String missing = findMissing(child, modid);
                if (missing != null) { return missing; }
            }
            return null;
        }
        if (!element.isJsonObject()) { return null; }
        for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) {
            if (CONDITIONS.equals(entry.getKey())) { continue; }
            JsonElement value = entry.getValue();
            if (ITEM.equals(entry.getKey()) && value.isJsonPrimitive()) {
                String name = qualify(value.getAsString(), modid);
                if (name != null && !registered(name)) { return name; }
                continue;
            }
            String missing = findMissing(value, modid);
            if (missing != null) { return missing; }
        }
        return null;
    }

    @Nullable private static String qualify(String name, String modid) {
        if (name.isEmpty() || name.charAt(0) == '#') { return null; }
        return name.indexOf(':') < 0 ? modid + ":" + name : name;
    }

    private static boolean registered(String name) {
        Boolean known = REGISTERED.get(name);
        if (known != null) { return known; }
        boolean present;
        try { present = ForgeRegistries.ITEMS.containsKey(new ResourceLocation(name)); }
        catch (RuntimeException ex) { present = true; }
        REGISTERED.put(name, present);
        return present;
    }

    @Nullable private static String modIdOf(Path root) {
        Path parent = root.getParent();
        if (parent == null) { return null; }
        Path name = parent.getFileName();
        if (name == null) { return null; }
        String raw = name.toString();
        if (raw.endsWith("/") || raw.endsWith("\\")) { return raw.substring(0, raw.length() - 1); }
        return raw;
    }

    private static boolean isRemoval(ResourceLocation key, String contents) {
        try {
            JsonObject json = JsonUtils.gsonDeserialize(Json.GSON, contents, JsonObject.class);
            return json != null && Json.getBoolean(json, REMOVE, false);
        }
        catch (IllegalArgumentException | JsonParseException ex) {
            logFailure(key, "checking whether it is a removal", ex);
            return false;
        }
    }

    @Nullable private static IRecipe build(ResourceLocation key, String contents, JsonContext ctx) {
        try {
            JsonObject json = JsonUtils.gsonDeserialize(Json.GSON, contents, JsonObject.class);
            if (json == null) {
                ContentLog.LOGGER.error("Recipe {} is empty or null" + KEPT, key);
                return null;
            }
            if (!CraftingHelper.processConditions(json, CONDITIONS, ctx)) {
                ContentLog.LOGGER.debug("Recipe {} was skipped by its own conditions" + KEPT, key);
                return null;
            }
            IRecipe recipe = CraftingHelper.getRecipe(json, ctx);
            if (recipe == null) { ContentLog.LOGGER.error("Recipe {} produced no result" + KEPT, key); }
            return recipe;
        }
        catch (IllegalArgumentException | JsonParseException ex) {
            logFailure(key, "building it", ex);
            return null;
        }
    }

    private static JsonContext context(String modid, @Nullable Path root) {
        JsonContext ctx = CONTEXTS.get(modid);
        if (ctx != null) { return ctx; }
        ctx = new JsonContext(modid);
        if (root != null) { loadConstants(root, ctx); }
        CONTEXTS.put(modid, ctx);
        return ctx;
    }

    private static void loadConstants(Path root, JsonContext ctx) {
        Path file = root.resolve(CONSTANTS);
        if (!Files.isRegularFile(file)) { return; }
        try {
            JsonObject[] json = JsonUtils.gsonDeserialize(Json.GSON, Json.readText(file), JsonObject[].class);
            if (json != null) { ((IJsonContext) ctx).rdpl$loadConstants(json); }
        }
        catch (IOException | IllegalArgumentException | JsonParseException ex) {
            ContentLog.LOGGER.error("Could not read {} for {}, recipe constants will be unavailable", CONSTANTS, ctx.getModId(), ex);
        }
    }

    static JsonContext constants(String modid, Path root) {
        JsonContext ctx = new JsonContext(modid);
        loadConstants(root, ctx);
        return ctx;
    }

    @Nullable static IRecipe parsed(JsonObject json, JsonContext ctx) {
        try { return CraftingHelper.processConditions(json, CONDITIONS, ctx) ? CraftingHelper.getRecipe(json, ctx) : null; }
        catch (IllegalArgumentException | JsonParseException ex) { return null; }
    }

    public static void registerAdditions(IForgeRegistry<IRecipe> registry) {
        if (skipped > 0) { Summary.info("recipes.skipped", "Skipped " + skipped + " recipe(s) that use items which are not registered, usually content a mod's config has disabled"); }
        skipped = 0;
        REGISTERED.clear();
        if (disabled()) { return; }
        int[] counts = registerWhere(registry, key -> true);
        int total = overridden + counts[1];
        if (total > 0 || counts[0] > 0 || removed > 0) { Summary.info("recipes.applied", "Recipes: " + total + " replaced, " + counts[0] + " added, " + removed + " removed"); }
        removed = 0;
        SERVED.clear();
        CONTEXTS.clear();
        overridden = 0;
    }

    public static void registerGenerated(IForgeRegistry<IRecipe> registry, Set<ResourceLocation> keys) {
        if (disabled() || keys.isEmpty()) { return; }
        SERVED.clear();
        CONTEXTS.clear();
        REGISTERED.clear();
        registerWhere(registry, keys::contains);
        removed = 0;
        skipped = 0;
        CONTEXTS.clear();
    }

    private static int[] registerWhere(IForgeRegistry<IRecipe> registry, Predicate<ResourceLocation> wanted) {
        int[] counts = new int[2];
        Json.eachFile(PackManager.RECIPES, "recipe", (key, contents) -> {
            String namespace = key.getNamespace();
            if (key.getPath().startsWith("_") || !wanted.test(key)) { return; }
            if (SERVED.contains(key)) { return; }
            if (isRemoval(key, contents)) {
                if (registry.containsKey(key) && remove(registry, key)) { removed++; }
                return;
            }
            if (Config.recipes.skipMissingItems && skipPackRecipe(key, contents, namespace)) { return; }
            IRecipe recipe = build(key, contents, context(namespace, null));
            if (recipe == null) { return; }
            boolean existing = registry.containsKey(key);
            if (existing && !remove(registry, key)) { return; }
            RecipeRemovals.register(registry, key, recipe);
            counts[existing ? 1 : 0]++;
        });
        return counts;
    }

    private static boolean remove(IForgeRegistry<IRecipe> registry, ResourceLocation key) {
        IForgeRegistryModifiable<IRecipe> modifiable = RecipeRemovals.modifiable(registry);
        if (modifiable == null) {
            ContentLog.LOGGER.error("Cannot replace recipe {}, the registry does not allow removal", key);
            return false;
        }
        RecipeRemovals.drop(modifiable, registry, key);
        return true;
    }

    static void warnChanged(IForgeRegistry<IRecipe> forge) {
        for (Map.Entry<ResourceLocation, String> served : SERVED_TEXT.entrySet()) {
            ResourceLocation key = served.getKey();
            String fresh = PackManager.get().read(key.getNamespace(), key.getPath(), PackManager.RECIPES, PackManager.JSON);
            if (fresh == null) { ContentLog.LOGGER.warn("The recipe override {} was removed since load; override files are not reloadable, restart to drop it", key); }
            else if (!fresh.equals(served.getValue())) { ContentLog.LOGGER.warn("The recipe override {} changed since load; override files are not reloadable, restart to apply it", key); }
        }
        PackManager.get().forEach(PackManager.RECIPES, PackManager.JSON, (namespace, path, contents) -> {
            ResourceLocation key = new ResourceLocation(namespace, path);
            if (!SERVED_TEXT.containsKey(key) && forge.containsKey(key) && !RecipeJournal.addedKey(key)) { ContentLog.LOGGER.warn("The recipe override {} was added since load; override files are not reloadable, restart to apply it", key); }
        });
    }
}
