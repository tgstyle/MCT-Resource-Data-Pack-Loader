package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.Recipe;

final class RecipeSubject {
    private static final Map<String, String> TYPES = new ConcurrentHashMap<>();
    private static final Set<String> UNREADABLE = ConcurrentHashMap.newKeySet();
    private static volatile Map<Identifier, Entry> pending = Map.of();
    private static volatile State state = new State(Map.of(), null);

    private static class Held {
        @Nullable final JsonObject json;
        @Nullable private volatile RecipeSwapJson.Walk walk;

        Held(@Nullable JsonObject json) { this.json = json; }

        @Nullable RecipeSwapJson.Walk walk(Map<Identifier, List<Identifier>> tags) {
            if (json == null) { return null; }
            RecipeSwapJson.Walk held = walk;
            if (held == null) {
                held = RecipeSwapJson.walk(json, tags);
                walk = held;
            }
            return held;
        }
    }

    private static final class Entry extends Held {
        final String type;
        final AtomicReference<Recipe<?>> bound = new AtomicReference<>();

        Entry(JsonObject json, String type) {
            super(json);
            this.type = type;
        }
    }

    private static final class Cached extends Held {
        final Recipe<?> recipe;

        Cached(Recipe<?> recipe, @Nullable JsonObject json) {
            super(json);
            this.recipe = recipe;
        }
    }

    private record Stash(DynamicOps<JsonElement> ops, Codec<Recipe<?>> codec) {}

    private record State(Map<Identifier, Entry> index, @Nullable Stash stash, Map<Identifier, Cached> cache, Set<Identifier> told) {
        State(Map<Identifier, Entry> index, @Nullable Stash stash) { this(index, stash, new ConcurrentHashMap<>(), ConcurrentHashMap.newKeySet()); }
    }

    final Identifier id;
    final String group;
    @Nullable private final Recipe<?> recipe;
    @Nullable private final Function<JsonElement, Optional<Recipe<?>>> parse;
    @Nullable private Held held;
    private boolean resolved;
    @Nullable private String type;
    private boolean typed;

    private RecipeSubject(Identifier id, String group, @Nullable Recipe<?> recipe, @Nullable Held held, @Nullable Function<JsonElement, Optional<Recipe<?>>> parse) {
        this.id = id;
        this.group = group;
        this.recipe = recipe;
        this.held = held;
        this.parse = parse;
        this.resolved = held != null;
    }

    static RecipeSubject of(Identifier id, Recipe<?> recipe) { return new RecipeSubject(id, recipe.group(), recipe, null, null); }

    static RecipeSubject ofJson(Identifier id, JsonObject json, Function<JsonElement, Optional<Recipe<?>>> parse) {
        JsonElement group = json.get("group");
        String text = group != null && group.isJsonPrimitive() ? group.getAsString() : "";
        return new RecipeSubject(id, text, null, new Held(json), parse);
    }

    static void index(Map<Identifier, JsonElement> recipes, Predicate<Identifier> trusted) {
        Map<Identifier, Entry> built = new LinkedHashMap<>();
        for (Map.Entry<Identifier, JsonElement> each : recipes.entrySet()) {
            if (!each.getValue().isJsonObject() || !trusted.test(each.getKey())) { continue; }
            JsonObject json = each.getValue().getAsJsonObject();
            String type = RecipeSwaps.type(json);
            if (!type.isEmpty()) { built.put(each.getKey(), new Entry(json, type)); }
        }
        pending = Map.copyOf(built);
    }

    static void reset() {
        pending = Map.of();
        TYPES.clear();
        UNREADABLE.clear();
    }

    static void use(DynamicOps<JsonElement> ops, Codec<Recipe<?>> codec) { state = new State(pending, new Stash(ops, codec)); }

    static void bind(Identifier id, Recipe<?> recipe) {
        Entry entry = state.index.get(id);
        if (entry != null && entry.type.equals(serializerKey(recipe))) { entry.bound.compareAndSet(null, recipe); }
    }

    static void rebind(Identifier id, Recipe<?> from, Recipe<?> to) {
        Entry entry = state.index.get(id);
        if (entry != null) { entry.bound.compareAndSet(from, to); }
    }

    static boolean firstUnreadable(String jsonType) { return UNREADABLE.add(jsonType); }

    @Nullable static String liveType(Recipe<?> recipe) {
        Identifier key = BuiltInRegistries.RECIPE_TYPE.getKey(recipe.getType());
        return key == null ? null : key.toString();
    }

    @Nullable String type() {
        if (recipe != null) { return liveType(recipe); }
        if (!typed) {
            typed = true;
            type = parsedType();
        }
        return type;
    }

    @Nullable JsonObject json() {
        Held source = source();
        return source == null ? null : source.json;
    }

    String jsonType() {
        JsonObject json = json();
        return json == null ? "" : RecipeSwaps.type(json);
    }

    @Nullable RecipeSwapJson.Walk walk(Map<Identifier, List<Identifier>> tags) {
        Held source = source();
        return source == null ? null : source.walk(tags);
    }

    @Nullable private String parsedType() {
        JsonObject json = json();
        if (json == null || parse == null) { return null; }
        String jsonType = RecipeSwaps.type(json);
        String known = jsonType.isEmpty() ? null : TYPES.get(jsonType);
        if (known != null) { return known; }
        Optional<Recipe<?>> made = RecipeSwaps.parsed(id, json, parse, "selector");
        if (made.isEmpty()) { return null; }
        String live = liveType(made.get());
        if (live != null && !jsonType.isEmpty()) { TYPES.put(jsonType, live); }
        return live;
    }

    @Nullable private Held source() {
        if (!resolved) {
            resolved = true;
            held = recipe == null ? null : resolve(id, recipe);
        }
        return held;
    }

    @Nullable private static Held resolve(Identifier id, Recipe<?> recipe) {
        State current = state;
        Entry entry = current.index.get(id);
        if (entry != null && entry.bound.get() == recipe && entry.type.equals(serializerKey(recipe))) { return entry; }
        Cached cached = current.cache.get(id);
        if (cached != null && cached.recipe == recipe) { return cached; }
        Stash held = current.stash;
        if (held == null) {
            ContentLog.LOGGER.errorOnce(current.told, id, "Recipe {} cannot be read by a recipe selector, skipping it: {}", id, new IllegalStateException("the recipe did not encode").toString());
            return null;
        }
        Cached made = new Cached(recipe, encode(id, recipe, held, current.told));
        current.cache.put(id, made);
        return made;
    }

    @Nullable private static JsonObject encode(Identifier id, Recipe<?> recipe, Stash held, Set<Identifier> told) {
        String reason;
        try {
            Optional<JsonElement> json = held.codec.encodeStart(held.ops, recipe).result();
            if (json.isPresent() && json.get().isJsonObject()) { return json.get().getAsJsonObject(); }
            reason = new IllegalStateException("the recipe did not encode").toString();
        }
        catch (RuntimeException ex) { reason = ex.toString(); }
        ContentLog.LOGGER.errorOnce(told, id, "Recipe {} cannot be read by a recipe selector, skipping it: {}", id, reason);
        return null;
    }

    @Nullable private static String serializerKey(Recipe<?> recipe) {
        Identifier key = BuiltInRegistries.RECIPE_SERIALIZER.getKey(recipe.getSerializer());
        return key == null ? null : key.toString();
    }
}
