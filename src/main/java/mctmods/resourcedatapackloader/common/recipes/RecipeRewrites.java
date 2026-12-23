package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.json.JsonTree;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryModifiable;

public final class RecipeRewrites {
    private static final String TEMPLATE = "template";
    private static final String EDIT = "edit";
    private static final String RECIPES = "recipes";
    private static final String CONDITIONS = "conditions";
    private static final Set<String> OPS = Collections.unmodifiableSet(new HashSet<>(Arrays.asList("set", "multiply", "replace")));
    private static final Set<String> ROUNDS = Collections.unmodifiableSet(new HashSet<>(Arrays.asList("nearest", "down", "up")));
    private static final Pattern PLACEHOLDER = Pattern.compile("\\{([A-Za-z0-9_]+(\\.[A-Za-z0-9_]+)*)}");
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final List<Rewrite> REWRITES = new ArrayList<>();
    private static final Set<String> REPORTED = new HashSet<>();
    private static int edited;
    private static int templated;

    private RecipeRewrites() {}

    public static boolean reads(JsonObject json) { return json.has(TEMPLATE) || json.has(EDIT) || json.has("script") || json.has("scriptFile"); }

    static List<Rewrite> bridged() {
        read();
        return Collections.unmodifiableList(REWRITES);
    }

    private static void reload() {
        REPORTED.clear();
        edited = 0;
        templated = 0;
        read();
    }

    private static void read() {
        if (!GENERATION.stale()) { return; }
        REWRITES.clear();
        if (!Config.recipes.swaps) { return; }
        Json.eachObject(PackManager.RECIPE_SWAPS, "recipe rewrite file", RecipeRewrites::read);
    }

    public static void apply(IForgeRegistry<IRecipe> registry) {
        reload();
        if (REWRITES.isEmpty()) { return; }
        IForgeRegistryModifiable<IRecipe> modifiable = RecipeRemovals.modifiable(registry, "no recipe was rewritten");
        if (modifiable == null) { return; }
        try (RecipeSources sources = new RecipeSources()) {
            for (ResourceLocation key : new ArrayList<>(registry.getKeys())) {
                if (key.getPath().startsWith("_")) { continue; }
                IRecipe held = registry.getValue(key);
                IRecipe subject = held;
                JsonObject current = null;
                JsonContext ctx = null;
                for (Rewrite file : REWRITES) {
                    boolean scoped = !file.scope.selectsNothing();
                    if (scoped && !file.scope.selects(key, subject)) { continue; }
                    if (current == null) {
                        RecipeSources.Found found = sources.find(key);
                        if (found == null || !madeBy(found, held)) {
                            if (scoped) { missing(key, file.key); }
                            continue;
                        }
                        current = found.json;
                        ctx = found.ctx;
                    }
                    if (!file.types.isEmpty() && !file.types.matches(type(current, ctx))) { continue; }
                    Result next = rewrite(file, key, current, ctx);
                    if (next == null) { continue; }
                    current = next.json;
                    subject = next.recipe;
                }
                if (subject != held) {
                    RecipeRemovals.drop(modifiable, registry, key);
                    RecipeRemovals.register(registry, key, subject);
                }
            }
        }
        if (edited > 0 || templated > 0) { Summary.info("recipes.rewritten", "Edited " + edited + " recipe(s) and rewrote " + templated + " recipe(s) from a template"); }
    }

    private static String type(JsonObject json, JsonContext ctx) {
        String type = Json.getString(json, "type", "");
        return type.isEmpty() ? type : ctx.appendModId(type);
    }

    private static boolean madeBy(RecipeSources.Found found, IRecipe held) {
        IRecipe built = RecipeOverrides.parsed(found.json, found.ctx);
        return built != null && built.getClass() == held.getClass() && ItemStack.areItemStacksEqual(built.getRecipeOutput(), held.getRecipeOutput());
    }

    private static void missing(ResourceLocation key, ResourceLocation file) {
        if (REPORTED.add("missing/" + key)) { ContentLog.LOGGER.info("Left {} alone, no recipe file made it (selected by {})", key, file); }
    }

    private static void read(ResourceLocation key, JsonObject json) {
        if (!json.has("swaps")) { Json.unknownKeys(json, "the top level", SwapEntry.FILE_KEYS); }
        if (!ContentRegistry.available(json, key)) { return; }
        ScriptRef script = script(key, json);
        if (!json.has(TEMPLATE) && !json.has(EDIT) && script == null) { return; }
        RecipeTypeFilter types = new RecipeTypeFilter();
        types.read(key, json);
        RecipeSelector scope = new RecipeSelector();
        if (json.has(RECIPES) && json.get(RECIPES).isJsonObject()) {
            JsonObject recipes = json.getAsJsonObject(RECIPES);
            scope.read(key, recipes);
            if (scope.invalid() > 0) {
                ContentLog.LOGGER.error("Recipe rewrite file {} has a regex that is not valid, ignoring it", key);
                return;
            }
            if (scope.badMatch()) { return; }
            if (scope.selectsNothing() && (scope.isAll() || types.isEmpty())) {
                ContentLog.LOGGER.error("Recipe rewrite file {} selects no recipes, ignoring it", key);
                return;
            }
        }
        else if (types.isEmpty()) {
            ContentLog.LOGGER.error("Recipe rewrite file {} needs a recipes object or a types list saying which recipes it covers, ignoring it", key);
            return;
        }
        JsonObject template = null;
        if (json.has(TEMPLATE)) {
            if (json.get(TEMPLATE).isJsonObject()) { template = json.getAsJsonObject(TEMPLATE); }
            else { ContentLog.LOGGER.error("The template in {} is not an object, ignoring it", key); }
        }
        List<Edit> edits = new ArrayList<>();
        if (json.has(EDIT)) {
            for (JsonElement element : Json.getJsonArray(json, EDIT)) {
                Edit edit = edit(key, element);
                if (edit != null) { edits.add(edit); }
            }
        }
        if (template == null && edits.isEmpty() && script == null) { return; }
        REWRITES.add(new Rewrite(key, scope, types, edits, template, script));
    }

    @Nullable private static ScriptRef script(ResourceLocation key, JsonObject json) {
        boolean inline = !Json.getString(json, "script", "").trim().isEmpty();
        boolean file = !Json.getString(json, "scriptFile", "").trim().isEmpty();
        if (!inline && !file) { return null; }
        if (inline && file) {
            ContentLog.LOGGER.error("Recipe rewrite file {} has more than one of script and scriptFile, ignoring both", key);
            return null;
        }
        ScriptEngine.prepare();
        return ScriptRef.read(key, json);
    }

    @Nullable private static Edit edit(ResourceLocation key, JsonElement element) {
        JsonObject json = element.isJsonObject() ? element.getAsJsonObject() : new JsonObject();
        String op = Json.getString(json, "op", "");
        String path = Json.getString(json, "path", "");
        if (!OPS.contains(op) || path.isEmpty()) {
            ContentLog.LOGGER.error("An edit in {} needs an op of set, multiply or replace and a path, skipping it", key);
            return null;
        }
        if (JsonTree.badPath(path)) {
            ContentLog.LOGGER.error("The path '{}' in {} has an empty part, skipping it", path, key);
            return null;
        }
        if (!"multiply".equals(op)) {
            if (json.has("value")) { return new Edit(op, path, json.get("value"), 0, "nearest"); }
            ContentLog.LOGGER.error("An edit in {} needs a value, skipping it", key);
            return null;
        }
        JsonElement by = json.get("by");
        if (by == null || !by.isJsonPrimitive() || !by.getAsJsonPrimitive().isNumber()) {
            ContentLog.LOGGER.error("An edit in {} needs a number to multiply by, skipping it", key);
            return null;
        }
        String round = Json.getString(json, "round", "nearest");
        if (!ROUNDS.contains(round)) {
            ContentLog.LOGGER.error("The round '{}' of an edit in {} is not nearest, down or up, using nearest", round, key);
            round = "nearest";
        }
        return new Edit(op, path, JsonNull.INSTANCE, by.getAsDouble(), round);
    }

    @Nullable private static Result rewrite(Rewrite file, ResourceLocation id, JsonObject current, JsonContext ctx) {
        JsonObject working = JsonTree.copy(current);
        if (blocked(file, id, working)) { return null; }
        JsonObject made = working;
        if (file.template != null) {
            made = new Filler(working, id, file.key).run(file.template);
            if (made == null) { return null; }
            if (working.has(CONDITIONS) && !made.has(CONDITIONS)) { made.add(CONDITIONS, JsonTree.copy(working.get(CONDITIONS))); }
        }
        IRecipe recipe = RecipeOverrides.parsed(made, ctx);
        if (recipe == null) {
            ContentLog.LOGGER.error("Left {} alone, its rewritten form from {} does not parse", id, file.key);
            return null;
        }
        Result result = new Result(made, recipe);
        if (file.script != null) { result = scripted(file, id, result, ctx); }
        if (!file.edits.isEmpty()) { edited++; }
        if (file.template != null) { templated++; }
        return result;
    }

    private static Result scripted(Rewrite file, ResourceLocation id, Result before, JsonContext ctx) {
        ScriptEngine.Called called = ScriptEngine.callWith(file.script, before.json.toString());
        if (called.failure != null) { return kept(file, id, before, "failed", "failed: " + called.failure); }
        if (called.text == null) { return kept(file, id, before, "null", "returned null"); }
        JsonElement result;
        try { result = new JsonParser().parse(called.text); }
        catch (JsonParseException e) { return kept(file, id, before, "text", "returned text that is not JSON"); }
        if (!result.isJsonObject()) { return kept(file, id, before, "shape", "returned JSON that is not an object"); }
        IRecipe recipe = RecipeOverrides.parsed(result.getAsJsonObject(), ctx);
        if (recipe == null) { return kept(file, id, before, "recipe", "returned a recipe that does not parse"); }
        return new Result(result.getAsJsonObject(), recipe);
    }

    private static Result kept(Rewrite file, ResourceLocation id, Result before, String kind, String why) {
        if (REPORTED.add(file.key + "/" + kind)) { ContentLog.LOGGER.error("The script of recipe rewrite file {} {} (first seen on {}), keeping each such recipe as it was before the script", file.key, why, id); }
        return before;
    }

    private static boolean blocked(Rewrite file, ResourceLocation id, JsonObject recipe) {
        for (Edit edit : file.edits) {
            JsonElement held = JsonTree.get(recipe, edit.path);
            JsonElement parent = JsonTree.parent(recipe, edit.path);
            if (parent == null || held == null && !"set".equals(edit.op)) {
                ContentLog.LOGGER.info("Left {} alone, it has no {} for the edit in {}", id, edit.path, file.key);
                return true;
            }
            JsonElement value = JsonTree.copy(edit.value);
            if ("multiply".equals(edit.op)) {
                if (!held.isJsonPrimitive() || !held.getAsJsonPrimitive().isNumber()) {
                    ContentLog.LOGGER.error("Left {} alone, the {} that the edit in {} multiplies is not a number", id, edit.path, file.key);
                    return true;
                }
                value = multiplied(held.getAsJsonPrimitive(), edit.by, edit.round);
            }
            JsonTree.put(parent, JsonTree.last(edit.path), value);
        }
        return false;
    }

    static JsonPrimitive multiplied(JsonPrimitive value, double by, String round) {
        double was = value.getAsDouble();
        double product = was * by;
        String text = value.getAsString();
        if (text.indexOf('.') >= 0 || text.indexOf('e') >= 0 || text.indexOf('E') >= 0) { return new JsonPrimitive(product); }
        long rounded;
        if ("down".equals(round)) { rounded = (long) Math.floor(product); }
        else if ("up".equals(round)) { rounded = (long) Math.ceil(product); }
        else { rounded = Math.round(product); }
        if (was > 0 && by > 0 && rounded == 0) { rounded = 1; }
        return new JsonPrimitive(rounded);
    }

    private static final class Filler {
        private final JsonObject recipe;
        private final ResourceLocation id;
        private final ResourceLocation key;
        private boolean failed;

        private Filler(JsonObject recipe, ResourceLocation id, ResourceLocation key) {
            this.recipe = recipe;
            this.id = id;
            this.key = key;
        }

        @Nullable private JsonObject run(JsonObject template) {
            JsonObject filled = JsonTree.map(template, (name, value) -> fill(value));
            return failed ? null : filled;
        }

        private JsonElement fill(JsonElement template) {
            if (failed) { return template; }
            if (template.isJsonObject()) { return JsonTree.map(template.getAsJsonObject(), (name, value) -> fill(value)); }
            if (template.isJsonArray()) { return JsonTree.map(template.getAsJsonArray(), this::fill); }
            if (!template.isJsonPrimitive() || !template.getAsJsonPrimitive().isString()) { return JsonTree.copy(template); }
            return text(template.getAsString());
        }

        private JsonElement text(String text) {
            Matcher matcher = PLACEHOLDER.matcher(text);
            if (matcher.matches()) {
                JsonElement found = found(matcher.group(1));
                return found == null ? new JsonPrimitive(text) : JsonTree.copy(found);
            }
            StringBuffer out = new StringBuffer();
            while (matcher.find()) {
                JsonElement found = found(matcher.group(1));
                if (found == null) { break; }
                if (!found.isJsonPrimitive()) {
                    ContentLog.LOGGER.error("Left {} alone, its {} is not a single value the template in {} can put in text", id, matcher.group(1), key);
                    failed = true;
                    break;
                }
                matcher.appendReplacement(out, Matcher.quoteReplacement(found.getAsString()));
            }
            matcher.appendTail(out);
            return new JsonPrimitive(out.toString());
        }

        @Nullable private JsonElement found(String path) {
            JsonElement found = JsonTree.get(recipe, path);
            if (found != null && !found.isJsonNull()) { return found; }
            ContentLog.LOGGER.info("Left {} alone, it has no {} for the template in {}", id, path, key);
            failed = true;
            return null;
        }
    }

    private static final class Result {
        private final JsonObject json;
        private final IRecipe recipe;

        private Result(JsonObject json, IRecipe recipe) {
            this.json = json;
            this.recipe = recipe;
        }
    }

    static final class Rewrite {
        final ResourceLocation key;
        final RecipeSelector scope;
        private final RecipeTypeFilter types;
        final List<Edit> edits;
        @Nullable private final JsonObject template;
        @Nullable private final ScriptRef script;

        private Rewrite(ResourceLocation key, RecipeSelector scope, RecipeTypeFilter types, List<Edit> edits, @Nullable JsonObject template, @Nullable ScriptRef script) {
            this.key = key;
            this.scope = scope;
            this.types = types;
            this.edits = edits;
            this.template = template;
            this.script = script;
        }

        boolean wholesale() { return template != null || script != null; }
    }

    static final class Edit {
        final String op;
        final String path;
        final JsonElement value;
        final double by;
        final String round;

        private Edit(String op, String path, JsonElement value, double by, String round) {
            this.op = op;
            this.path = path;
            this.value = value;
            this.by = by;
            this.round = round;
        }
    }
}
