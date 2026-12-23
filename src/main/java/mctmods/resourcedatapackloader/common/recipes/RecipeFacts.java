package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.JsonTree;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.tags.ITagManager;

final class RecipeFacts {
    private static final Set<String> SKIPPED = Set.of("type", "group", "category", "pattern", "conditions", "neoforge:conditions", "components", "nbt", "count", "subtracted");
    private static final Set<String> NO_CONTENT = Set.of("type", "group", "category", "conditions", "neoforge:conditions");
    private static volatile Map<ResourceLocation, Core> INDEX = Map.of();
    private static final Map<ResourceLocation, Live> LIVE = new ConcurrentHashMap<>();
    private static final Map<ResourceLocation, Recipe<?>> AGREED = new ConcurrentHashMap<>();
    private static volatile boolean bound;

    private record Live(Recipe<?> recipe, Core core) {}

    private static final class Parsed {
        private final Supplier<Recipe<?>> source;
        private boolean done;
        @Nullable private Recipe<?> value;

        Parsed(Supplier<Recipe<?>> source) { this.source = source; }

        @Nullable synchronized Recipe<?> get() {
            if (!done) {
                done = true;
                try { value = source.get(); }
                catch (RuntimeException ex) { value = null; }
            }
            return value;
        }
    }

    private static final class Collector {
        final Set<ResourceLocation> inItems = new LinkedHashSet<>();
        final Set<ResourceLocation> inTags = new LinkedHashSet<>();
        final Set<ResourceLocation> outItems = new LinkedHashSet<>();
        final Set<ResourceLocation> outTags = new LinkedHashSet<>();

        void visit(@Nullable String key, JsonElement element, boolean result) {
            if (element.isJsonObject()) {
                for (Map.Entry<String, JsonElement> member : element.getAsJsonObject().entrySet()) {
                    if (!SKIPPED.contains(member.getKey())) { visit(member.getKey(), member.getValue(), result || RecipeSwapJson.resultKey(member.getKey())); }
                }
            } else if (element.isJsonArray()) {
                for (JsonElement child : element.getAsJsonArray()) { visit(key, child, result); }
            } else if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
                text(key, element.getAsString(), result);
            }
        }

        private void text(@Nullable String key, String text, boolean result) {
            if ("tag".equals(key) || text.startsWith("#")) {
                ResourceLocation tag = Registered.tagId(text);
                if (tag != null) { (result ? outTags : inTags).add(tag); }
                return;
            }
            ResourceLocation item = ResourceLocation.tryParse(text);
            if (item != null && ContentStacks.registered(item)) { (result ? outItems : inItems).add(item); }
        }
    }

    record Slot(Set<ResourceLocation> items, Set<ResourceLocation> tags) {}

    record Parts(Set<ResourceLocation> outItems, List<Slot> inputs) {}

    static Parts parts(JsonObject json) {
        Collector whole = new Collector();
        List<Slot> inputs = new ArrayList<>();
        for (Map.Entry<String, JsonElement> member : json.entrySet()) {
            if (SKIPPED.contains(member.getKey())) { continue; }
            whole.visit(member.getKey(), member.getValue(), RecipeSwapJson.resultKey(member.getKey()));
            slots(member.getKey(), member.getValue(), inputs);
        }
        return new Parts(Set.copyOf(whole.outItems), List.copyOf(inputs));
    }

    private static void slots(String key, JsonElement element, List<Slot> into) {
        if (SKIPPED.contains(key) || RecipeSwapJson.resultKey(key)) { return; }
        if (element.isJsonArray() && key.endsWith("s")) {
            for (JsonElement child : element.getAsJsonArray()) { slots("", child, into); }
            return;
        }
        if (element.isJsonObject() && container(element.getAsJsonObject())) {
            for (Map.Entry<String, JsonElement> member : element.getAsJsonObject().entrySet()) { slots(member.getKey(), member.getValue(), into); }
            return;
        }
        Collector found = new Collector();
        found.visit(key, element, false);
        if (!found.inItems.isEmpty() || !found.inTags.isEmpty()) { into.add(new Slot(Set.copyOf(found.inItems), Set.copyOf(found.inTags))); }
    }

    private static boolean container(JsonObject object) { return Stream.of("type", "item", "id", "tag").noneMatch(object::has); }

    private static final class Core {
        @Nullable private final Recipe<?> live;
        @Nullable private volatile Set<ResourceLocation> inItems;
        @Nullable private volatile RuntimeException failure;
        final Set<ResourceLocation> inTags;
        final Set<ResourceLocation> outItems;
        final Set<ResourceLocation> outTags;
        @Nullable final ResourceLocation serializer;
        @Nullable final String group;
        final boolean hasContent;
        @Nullable final JsonObject json;

        Core(@Nullable Recipe<?> live, @Nullable Set<ResourceLocation> inItems, Set<ResourceLocation> inTags, Set<ResourceLocation> outItems, Set<ResourceLocation> outTags,
             @Nullable ResourceLocation serializer, @Nullable String group, boolean hasContent, @Nullable JsonObject json) {
            this.live = live;
            this.inItems = inItems;
            this.inTags = inTags;
            this.outItems = outItems;
            this.outTags = outTags;
            this.serializer = serializer;
            this.group = group;
            this.hasContent = hasContent;
            this.json = json;
        }

        static Core ofRecipe(Recipe<?> recipe) { return new Core(recipe, null, Set.of(), Set.of(), Set.of(), null, null, false, null); }

        static Core walked(JsonObject json) {
            Collector found = new Collector();
            boolean content = false;
            for (Map.Entry<String, JsonElement> member : json.entrySet()) {
                if (!NO_CONTENT.contains(member.getKey())) { content = true; }
                if (!SKIPPED.contains(member.getKey())) { found.visit(member.getKey(), member.getValue(), RecipeSwapJson.resultKey(member.getKey())); }
            }
            boolean sparse = found.inItems.isEmpty() && found.inTags.isEmpty() || found.outItems.isEmpty() && found.outTags.isEmpty();
            JsonElement type = json.get("type");
            JsonElement group = json.get("group");
            ResourceLocation serializer = type != null && type.isJsonPrimitive() ? ResourceLocation.tryParse(type.getAsString()) : null;
            String groupName = group != null && group.isJsonPrimitive() && group.getAsJsonPrimitive().isString() ? group.getAsString() : null;
            return new Core(null, Set.copyOf(found.inItems), Set.copyOf(found.inTags), Set.copyOf(found.outItems), Set.copyOf(found.outTags), serializer, groupName, content, content && sparse ? json : null);
        }

        Set<ResourceLocation> inItems() {
            Set<ResourceLocation> keys = inItems;
            if (keys == null) {
                RuntimeException failed = failure;
                if (failed != null) { throw failed; }
                Set<ResourceLocation> made = new HashSet<>();
                try {
                    for (Ingredient ingredient : Objects.requireNonNull(live).getIngredients()) {
                        for (ItemStack stack : ingredient.getItems()) {
                            if (!stack.isEmpty()) { made.add(ForgeRegistries.ITEMS.getKey(stack.getItem())); }
                        }
                    }
                } catch (RuntimeException ex) {
                    failure = ex;
                    throw ex;
                }
                keys = Set.copyOf(made);
                inItems = keys;
            }
            return keys;
        }
    }

    @Nullable private Core core;
    @Nullable private final JsonObject source;
    @Nullable private final Recipe<?> recipe;
    @Nullable private final Parsed parsed;
    @Nullable private final Map<ResourceLocation, Set<ResourceLocation>> tagView;
    @Nullable private final ItemStack stack;

    private RecipeFacts(@Nullable Core core, @Nullable JsonObject source, @Nullable Recipe<?> recipe, @Nullable Parsed parsed,
                        @Nullable Map<ResourceLocation, Set<ResourceLocation>> tagView, @Nullable ItemStack stack) {
        this.core = core;
        this.source = source;
        this.recipe = recipe;
        this.parsed = parsed;
        this.tagView = tagView;
        this.stack = stack;
    }

    static void index(Map<ResourceLocation, JsonElement> recipes) {
        Map<ResourceLocation, Core> built = new HashMap<>();
        for (Map.Entry<ResourceLocation, JsonElement> entry : recipes.entrySet()) {
            if (entry.getValue().isJsonObject() && !entry.getKey().getPath().startsWith("_")) { built.put(entry.getKey(), Core.walked(entry.getValue().getAsJsonObject())); }
        }
        INDEX = built;
        LIVE.clear();
        AGREED.clear();
        bound = false;
    }

    static void bind() {
        bound = true;
        AGREED.clear();
    }

    static boolean unbound() { return !bound; }

    static void forget(ResourceLocation id) {
        LIVE.remove(id);
        AGREED.remove(id);
    }

    static RecipeFacts of(ResourceLocation id, Recipe<?> recipe, ItemStack result) { return of(id, recipe, result, result); }

    static RecipeFacts of(ResourceLocation id, Recipe<?> recipe, ItemStack actual, ItemStack shown) {
        Core filed = INDEX.get(id);
        Live live = LIVE.get(id);
        Core core;
        if (live != null && live.recipe() == recipe) { core = live.core(); }
        else if (filed != null && AGREED.get(id) == recipe) { core = filed; }
        else if (filed != null && agrees(filed, recipe, actual)) {
            AGREED.put(id, recipe);
            core = filed;
        } else {
            core = Core.ofRecipe(recipe);
            LIVE.put(id, new Live(recipe, core));
        }
        return new RecipeFacts(core, null, recipe, null, null, shown);
    }

    static RecipeFacts ofJson(JsonObject json, Map<ResourceLocation, Set<ResourceLocation>> tagView, Supplier<Recipe<?>> parsed) {
        return new RecipeFacts(null, json, null, new Parsed(parsed), tagView, null);
    }

    private static boolean agrees(Core filed, Recipe<?> recipe, ItemStack actual) {
        try {
            ResourceLocation serializer = ForgeRegistries.RECIPE_SERIALIZERS.getKey(recipe.getSerializer());
            if (filed.serializer == null || !filed.serializer.equals(serializer)) { return false; }
            if (!actual.isEmpty() && !filed.outItems.isEmpty() && !filed.outItems.contains(ForgeRegistries.ITEMS.getKey(actual.getItem()))) { return false; }
            return !bound || slotsAgree(filed, recipe);
        } catch (RuntimeException ex) {
            return false;
        }
    }

    private static boolean slotsAgree(Core filed, Recipe<?> recipe) {
        for (Ingredient ingredient : recipe.getIngredients()) {
            ItemStack[] stacks = ingredient.getItems();
            if (stacks.length > 0 && !covered(filed, stacks)) { return false; }
        }
        return true;
    }

    private static boolean covered(Core filed, ItemStack[] stacks) {
        for (ItemStack stack : stacks) {
            ResourceLocation key = ForgeRegistries.ITEMS.getKey(stack.getItem());
            if (filed.inItems().contains(key)) { return true; }
            for (ResourceLocation tag : filed.inTags) {
                if (inRegistryTag(tag, key)) { return true; }
            }
        }
        return false;
    }

    private static boolean inRegistryTag(ResourceLocation tag, ResourceLocation item) {
        ITagManager<Item> tags = ForgeRegistries.ITEMS.tags();
        Item value = ContentStacks.item(item);
        return tags != null && value != null && tags.getTag(TagKey.create(Registries.ITEM, tag)).contains(value);
    }

    private Core core() {
        Core made = core;
        if (made == null) {
            made = Core.walked(Objects.requireNonNull(source));
            core = made;
        }
        return made;
    }

    private Set<ResourceLocation> shown() {
        if (stack == null || stack.isEmpty()) { return Set.of(); }
        return Set.of(Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(stack.getItem())));
    }

    @Nullable Recipe<?> recipe() { return recipe; }

    @Nullable ItemStack judged() { return stack; }

    Set<ResourceLocation> inItems() { return core().inItems(); }

    Set<ResourceLocation> inTags() { return core().inTags; }

    Set<ResourceLocation> outItems() { return stack != null ? shown() : core().outItems; }

    Set<ResourceLocation> outTags() { return stack != null ? Set.of() : core().outTags; }

    @Nullable String group() { return recipe != null ? recipe.getGroup() : core().group; }

    boolean inUnreadable() { return inItems().isEmpty() && inTags().isEmpty(); }

    boolean outUnreadable() { return stack == null && outItems().isEmpty() && outTags().isEmpty(); }

    boolean hasContent() { return core().hasContent; }

    boolean crafting() { return typeOf() == RecipeType.CRAFTING; }

    @Nullable String typeLabel() {
        ResourceLocation serializer = core().serializer;
        if (serializer == null && recipe != null) { serializer = ForgeRegistries.RECIPE_SERIALIZERS.getKey(recipe.getSerializer()); }
        return serializer == null ? null : serializer.toString();
    }

    boolean typeHits(RecipeTypeFilter filter) {
        if (filter.isEmpty()) { return false; }
        RecipeType<?> type = typeOf();
        return type != null && filter.matches(ForgeRegistries.RECIPE_TYPES.getKey(type));
    }

    @Nullable private RecipeType<?> typeOf() {
        if (recipe != null) { return recipe.getType(); }
        Recipe<?> made = parsed == null ? null : parsed.get();
        return made == null ? null : made.getType();
    }

    boolean inTag(ResourceLocation tag, ResourceLocation item) {
        if (tagView != null) {
            Set<ResourceLocation> members = tagView.get(tag);
            return members != null && members.contains(item);
        }
        return bound && inRegistryTag(tag, item);
    }

    boolean tagsOverlap(ResourceLocation recipeTag, ResourceLocation selectorTag) {
        if (tagView != null) {
            Set<ResourceLocation> members = tagView.get(recipeTag);
            Set<ResourceLocation> wanted = tagView.get(selectorTag);
            return members != null && wanted != null && members.stream().anyMatch(wanted::contains);
        }
        ITagManager<Item> tags = ForgeRegistries.ITEMS.tags();
        if (!bound || tags == null) { return false; }
        var wanted = tags.getTag(TagKey.create(Registries.ITEM, selectorTag));
        for (Item member : tags.getTag(TagKey.create(Registries.ITEM, recipeTag))) {
            if (wanted.contains(member)) { return true; }
        }
        return false;
    }

    RecipeFacts withPaths(List<String> paths) {
        Core base = core();
        if (base.json == null) { return this; }
        Collector added = new Collector();
        for (String path : paths) {
            JsonElement found = JsonTree.get(base.json, path);
            if (found != null) { added.visit(JsonTree.last(path), found, resultPath(path)); }
        }
        Set<ResourceLocation> inItems = new LinkedHashSet<>(inItems());
        Set<ResourceLocation> inTags = new LinkedHashSet<>(inTags());
        Set<ResourceLocation> outItems = new LinkedHashSet<>(outItems());
        Set<ResourceLocation> outTags = new LinkedHashSet<>(outTags());
        inItems.addAll(added.inItems);
        inTags.addAll(added.inTags);
        outItems.addAll(added.outItems);
        outTags.addAll(added.outTags);
        Core merged = new Core(null, Set.copyOf(inItems), Set.copyOf(inTags), Set.copyOf(outItems), Set.copyOf(outTags), base.serializer, base.group, base.hasContent, base.json);
        return new RecipeFacts(merged, source, recipe, parsed, tagView, null);
    }

    private static boolean resultPath(String path) {
        for (String part : path.split("\\.", -1)) {
            if (RecipeSwapJson.resultKey(part)) { return true; }
        }
        return false;
    }
}
